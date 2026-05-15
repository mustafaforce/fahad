package com.fahad.knowledge.client.ui.members;

import com.fahad.knowledge.client.app.AppContext;
import com.fahad.knowledge.client.domain.model.MemberDto;
import com.fahad.knowledge.client.domain.model.Page;
import com.fahad.knowledge.client.util.Dialogs;
import com.fahad.knowledge.client.util.TableUtil;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

import java.util.HashMap;
import java.util.Map;

public class MembersController {

    @FXML private TextField searchField;
    @FXML private TableView<MemberDto> table;
    @FXML private TableColumn<MemberDto, String> noCol;
    @FXML private TableColumn<MemberDto, String> nameCol;
    @FXML private TableColumn<MemberDto, String> emailCol;
    @FXML private TableColumn<MemberDto, String> typeCol;
    @FXML private TableColumn<MemberDto, String> statusCol;
    @FXML private Label statusLabel;

    @FXML
    public void initialize() {
        noCol.setCellValueFactory(TableUtil.field(MemberDto::membershipNo));
        nameCol.setCellValueFactory(TableUtil.field(MemberDto::fullName));
        emailCol.setCellValueFactory(TableUtil.field(MemberDto::email));
        typeCol.setCellValueFactory(TableUtil.field(MemberDto::memberType));
        statusCol.setCellValueFactory(TableUtil.field(MemberDto::status));
        onSearch();
    }

    @FXML
    public void onSearch() {
        String q = searchField.getText();
        statusLabel.setText("Loading…");
        Task<Page<MemberDto>> t = new Task<>() {
            @Override protected Page<MemberDto> call() {
                return AppContext.get().members().search(q, 0, 100);
            }
        };
        t.setOnSucceeded(e -> Platform.runLater(() -> {
            table.setItems(FXCollections.observableArrayList(t.getValue().content()));
            statusLabel.setText(t.getValue().totalElements() + " members");
        }));
        t.setOnFailed(e -> Platform.runLater(() -> statusLabel.setText("Error: " + t.getException().getMessage())));
        new Thread(t, "member-search").start();
    }

    @FXML public void onNew() { openEditor(null); }

    @FXML
    public void onEdit() {
        MemberDto sel = table.getSelectionModel().getSelectedItem();
        if (sel == null) { Dialogs.info("Select a member first"); return; }
        openEditor(sel);
    }

    @FXML
    public void onSuspend() {
        MemberDto sel = table.getSelectionModel().getSelectedItem();
        if (sel == null) return;
        Task<Void> t = new Task<>() {
            @Override protected Void call() { AppContext.get().members().suspend(sel.id()); return null; }
        };
        t.setOnSucceeded(e -> Platform.runLater(this::onSearch));
        t.setOnFailed(e -> Platform.runLater(() -> Dialogs.error(t.getException().getMessage())));
        new Thread(t).start();
    }

    @FXML
    public void onActivate() {
        MemberDto sel = table.getSelectionModel().getSelectedItem();
        if (sel == null) return;
        Task<Void> t = new Task<>() {
            @Override protected Void call() { AppContext.get().members().activate(sel.id()); return null; }
        };
        t.setOnSucceeded(e -> Platform.runLater(this::onSearch));
        t.setOnFailed(e -> Platform.runLater(() -> Dialogs.error(t.getException().getMessage())));
        new Thread(t).start();
    }

    private void openEditor(MemberDto existing) {
        Dialog<Map<String, Object>> dlg = new Dialog<>();
        dlg.setTitle(existing == null ? "New Member" : "Edit Member");
        ButtonType save = new ButtonType("Save", ButtonBar.ButtonData.OK_DONE);
        dlg.getDialogPane().getButtonTypes().addAll(save, ButtonType.CANCEL);

        GridPane grid = new GridPane();
        grid.setHgap(10); grid.setVgap(10); grid.setPadding(new javafx.geometry.Insets(15));
        TextField nameF = new TextField(); TextField emailF = new TextField();
        TextField phoneF = new TextField(); TextField addrF = new TextField();
        ComboBox<String> typeF = new ComboBox<>(FXCollections.observableArrayList("STUDENT", "FACULTY", "GUEST"));
        typeF.setValue("STUDENT");

        if (existing != null) {
            nameF.setText(existing.fullName()); emailF.setText(existing.email());
            phoneF.setText(existing.phone() == null ? "" : existing.phone());
            addrF.setText(existing.address() == null ? "" : existing.address());
            if (existing.memberType() != null) typeF.setValue(existing.memberType());
        }

        grid.add(new Label("Full name"), 0, 0); grid.add(nameF, 1, 0);
        grid.add(new Label("Email"), 0, 1); grid.add(emailF, 1, 1);
        grid.add(new Label("Phone"), 0, 2); grid.add(phoneF, 1, 2);
        grid.add(new Label("Address"), 0, 3); grid.add(addrF, 1, 3);
        grid.add(new Label("Type"), 0, 4); grid.add(typeF, 1, 4);
        dlg.getDialogPane().setContent(grid);

        dlg.setResultConverter(bt -> {
            if (bt != save) return null;
            Map<String, Object> p = new HashMap<>();
            p.put("fullName", nameF.getText());
            p.put("email", emailF.getText());
            p.put("phone", phoneF.getText());
            p.put("address", addrF.getText());
            p.put("memberType", typeF.getValue());
            return p;
        });

        dlg.showAndWait().ifPresent(payload -> {
            Task<Void> t = new Task<>() {
                @Override protected Void call() {
                    if (existing == null) AppContext.get().members().create(payload);
                    else AppContext.get().members().update(existing.id(), payload);
                    return null;
                }
            };
            t.setOnSucceeded(e -> Platform.runLater(this::onSearch));
            t.setOnFailed(e -> Platform.runLater(() -> Dialogs.error(t.getException().getMessage())));
            new Thread(t).start();
        });
    }
}
