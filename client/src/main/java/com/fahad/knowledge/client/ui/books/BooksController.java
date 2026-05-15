package com.fahad.knowledge.client.ui.books;

import com.fahad.knowledge.client.app.AppContext;
import com.fahad.knowledge.client.domain.model.BookDto;
import com.fahad.knowledge.client.domain.model.CategoryDto;
import com.fahad.knowledge.client.domain.model.Page;
import com.fahad.knowledge.client.util.Dialogs;
import com.fahad.knowledge.client.util.TableUtil;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

import java.util.List;
import java.util.Map;

public class BooksController {

    @FXML private TextField searchField;
    @FXML private ComboBox<CategoryDto> categoryFilter;
    @FXML private CheckBox availableOnlyCheck;
    @FXML private TableView<BookDto> table;
    @FXML private TableColumn<BookDto, String> isbnCol;
    @FXML private TableColumn<BookDto, String> titleCol;
    @FXML private TableColumn<BookDto, String> authorCol;
    @FXML private TableColumn<BookDto, String> categoryCol;
    @FXML private TableColumn<BookDto, Number> totalCol;
    @FXML private TableColumn<BookDto, Number> availCol;
    @FXML private Button newButton;
    @FXML private Button editButton;
    @FXML private Button deleteButton;
    @FXML private Label statusLabel;

    @FXML
    public void initialize() {
        isbnCol.setCellValueFactory(TableUtil.field(BookDto::isbn));
        titleCol.setCellValueFactory(TableUtil.field(BookDto::title));
        authorCol.setCellValueFactory(TableUtil.field(BookDto::author));
        categoryCol.setCellValueFactory(TableUtil.field(b -> b.categoryName() == null ? "" : b.categoryName()));
        totalCol.setCellValueFactory(TableUtil.field(BookDto::totalCopies));
        availCol.setCellValueFactory(TableUtil.field(BookDto::availableCopies));

        boolean staff = AppContext.get().tokens().hasRole("ADMIN")
                || AppContext.get().tokens().hasRole("LIBRARIAN");
        newButton.setDisable(!staff);
        editButton.setDisable(!staff);
        deleteButton.setDisable(!AppContext.get().tokens().hasRole("ADMIN"));

        loadCategories();
        onSearch();
    }

    private void loadCategories() {
        Task<List<CategoryDto>> t = new Task<>() {
            @Override protected List<CategoryDto> call() { return AppContext.get().categories().all(); }
        };
        t.setOnSucceeded(e -> Platform.runLater(() -> {
            var items = FXCollections.<CategoryDto>observableArrayList();
            items.add(null);
            items.addAll(t.getValue());
            categoryFilter.setItems(items);
            categoryFilter.setConverter(new javafx.util.StringConverter<>() {
                @Override public String toString(CategoryDto c) { return c == null ? "All categories" : c.name(); }
                @Override public CategoryDto fromString(String s) { return null; }
            });
        }));
        new Thread(t, "categories").start();
    }

    @FXML
    public void onSearch() {
        String q = searchField.getText();
        Long catId = categoryFilter.getValue() == null ? null : categoryFilter.getValue().id();
        boolean avail = availableOnlyCheck.isSelected();
        statusLabel.setText("Loading…");
        Task<Page<BookDto>> t = new Task<>() {
            @Override protected Page<BookDto> call() {
                return AppContext.get().books().search(q, catId, avail, 0, 100);
            }
        };
        t.setOnSucceeded(e -> Platform.runLater(() -> {
            Page<BookDto> p = t.getValue();
            table.setItems(FXCollections.observableArrayList(p.content()));
            statusLabel.setText(p.totalElements() + " books");
        }));
        t.setOnFailed(e -> Platform.runLater(() -> {
            statusLabel.setText("Error: " + t.getException().getMessage());
        }));
        new Thread(t, "book-search").start();
    }

    @FXML
    public void onNew() { openEditor(null); }

    @FXML
    public void onEdit() {
        BookDto sel = table.getSelectionModel().getSelectedItem();
        if (sel == null) { Dialogs.info("Select a book first"); return; }
        openEditor(sel);
    }

    @FXML
    public void onDelete() {
        BookDto sel = table.getSelectionModel().getSelectedItem();
        if (sel == null) return;
        if (!Dialogs.confirm("Delete '" + sel.title() + "'?")) return;
        Task<Void> t = new Task<>() {
            @Override protected Void call() { AppContext.get().books().delete(sel.id()); return null; }
        };
        t.setOnSucceeded(e -> Platform.runLater(this::onSearch));
        t.setOnFailed(e -> Platform.runLater(() -> Dialogs.error(t.getException().getMessage())));
        new Thread(t, "book-delete").start();
    }

    private void openEditor(BookDto existing) {
        Dialog<Map<String, Object>> dlg = new Dialog<>();
        dlg.setTitle(existing == null ? "New Book" : "Edit Book");
        ButtonType saveBtn = new ButtonType("Save", ButtonBar.ButtonData.OK_DONE);
        dlg.getDialogPane().getButtonTypes().addAll(saveBtn, ButtonType.CANCEL);

        GridPane grid = new GridPane();
        grid.setHgap(10); grid.setVgap(10); grid.setPadding(new javafx.geometry.Insets(15));
        TextField isbnF = new TextField(); TextField titleF = new TextField();
        TextField authorF = new TextField(); TextField pubF = new TextField();
        TextField yearF = new TextField(); TextField copiesF = new TextField("1");
        ComboBox<CategoryDto> catF = new ComboBox<>();
        catF.setItems(categoryFilter.getItems());
        catF.setConverter(categoryFilter.getConverter());

        if (existing != null) {
            isbnF.setText(existing.isbn()); titleF.setText(existing.title());
            authorF.setText(existing.author()); pubF.setText(existing.publisher() == null ? "" : existing.publisher());
            yearF.setText(existing.publishYear() == null ? "" : existing.publishYear().toString());
            copiesF.setText(String.valueOf(existing.totalCopies()));
            if (existing.categoryId() != null) {
                catF.getItems().stream().filter(c -> c != null && c.id().equals(existing.categoryId()))
                        .findFirst().ifPresent(catF::setValue);
            }
        }

        grid.add(new Label("ISBN"), 0, 0); grid.add(isbnF, 1, 0);
        grid.add(new Label("Title"), 0, 1); grid.add(titleF, 1, 1);
        grid.add(new Label("Author"), 0, 2); grid.add(authorF, 1, 2);
        grid.add(new Label("Publisher"), 0, 3); grid.add(pubF, 1, 3);
        grid.add(new Label("Year"), 0, 4); grid.add(yearF, 1, 4);
        grid.add(new Label("Category"), 0, 5); grid.add(catF, 1, 5);
        grid.add(new Label("Total copies"), 0, 6); grid.add(copiesF, 1, 6);
        dlg.getDialogPane().setContent(grid);

        dlg.setResultConverter(bt -> {
            if (bt != saveBtn) return null;
            Map<String, Object> payload = new java.util.HashMap<>();
            payload.put("isbn", isbnF.getText());
            payload.put("title", titleF.getText());
            payload.put("author", authorF.getText());
            payload.put("publisher", pubF.getText());
            try { payload.put("publishYear", yearF.getText().isBlank() ? null : Integer.parseInt(yearF.getText())); }
            catch (NumberFormatException ignored) { payload.put("publishYear", null); }
            payload.put("categoryId", catF.getValue() == null ? null : catF.getValue().id());
            try { payload.put("totalCopies", Integer.parseInt(copiesF.getText())); } catch (Exception e) { payload.put("totalCopies", 1); }
            return payload;
        });

        dlg.showAndWait().ifPresent(payload -> {
            Task<Void> t = new Task<>() {
                @Override protected Void call() {
                    if (existing == null) AppContext.get().books().create(payload);
                    else AppContext.get().books().update(existing.id(), payload);
                    return null;
                }
            };
            t.setOnSucceeded(e -> Platform.runLater(this::onSearch));
            t.setOnFailed(e -> Platform.runLater(() -> Dialogs.error(t.getException().getMessage())));
            new Thread(t, "book-save").start();
        });
    }
}
