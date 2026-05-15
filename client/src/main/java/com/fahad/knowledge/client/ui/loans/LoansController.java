package com.fahad.knowledge.client.ui.loans;

import com.fahad.knowledge.client.app.AppContext;
import com.fahad.knowledge.client.domain.model.LoanDto;
import com.fahad.knowledge.client.domain.model.Page;
import com.fahad.knowledge.client.util.Dialogs;
import com.fahad.knowledge.client.util.TableUtil;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class LoansController {

    @FXML private ComboBox<String> statusCombo;
    @FXML private TableView<LoanDto> table;
    @FXML private TableColumn<LoanDto, Number> idCol;
    @FXML private TableColumn<LoanDto, String> bookCol;
    @FXML private TableColumn<LoanDto, String> memberCol;
    @FXML private TableColumn<LoanDto, java.time.LocalDate> dueCol;
    @FXML private TableColumn<LoanDto, String> statusCol;
    @FXML private TableColumn<LoanDto, Number> renewCol;
    @FXML private TextField bookIdField;
    @FXML private TextField memberIdField;
    @FXML private Label statusLabel;

    @FXML
    public void initialize() {
        statusCombo.setItems(FXCollections.observableArrayList("ACTIVE", "RETURNED", "OVERDUE", "LOST"));
        statusCombo.setValue("ACTIVE");

        idCol.setCellValueFactory(TableUtil.field(LoanDto::id));
        bookCol.setCellValueFactory(TableUtil.field(LoanDto::bookTitle));
        memberCol.setCellValueFactory(TableUtil.field(LoanDto::memberName));
        dueCol.setCellValueFactory(TableUtil.field(LoanDto::dueDate));
        statusCol.setCellValueFactory(TableUtil.field(LoanDto::status));
        renewCol.setCellValueFactory(TableUtil.field(LoanDto::renewalCount));
        onRefresh();
    }

    @FXML
    public void onRefresh() {
        String s = statusCombo.getValue();
        statusLabel.setText("Loading…");
        Task<Page<LoanDto>> t = new Task<>() {
            @Override protected Page<LoanDto> call() { return AppContext.get().loans().listByStatus(s, 0, 100); }
        };
        t.setOnSucceeded(e -> Platform.runLater(() -> {
            table.setItems(FXCollections.observableArrayList(t.getValue().content()));
            statusLabel.setText(t.getValue().totalElements() + " " + s + " loans");
        }));
        t.setOnFailed(e -> Platform.runLater(() -> statusLabel.setText("Error: " + t.getException().getMessage())));
        new Thread(t, "loans-load").start();
    }

    @FXML
    public void onIssue() {
        Long bookId = parseLong(bookIdField.getText());
        Long memberId = parseLong(memberIdField.getText());
        if (bookId == null || memberId == null) { Dialogs.error("Book ID + Member ID required"); return; }
        Task<LoanDto> t = new Task<>() {
            @Override protected LoanDto call() { return AppContext.get().loans().issue(bookId, memberId); }
        };
        t.setOnSucceeded(e -> Platform.runLater(() -> { Dialogs.info("Loan #" + t.getValue().id() + " issued"); onRefresh(); }));
        t.setOnFailed(e -> Platform.runLater(() -> Dialogs.error(t.getException().getMessage())));
        new Thread(t).start();
    }

    @FXML
    public void onReturn() {
        LoanDto sel = table.getSelectionModel().getSelectedItem();
        if (sel == null) { Dialogs.info("Select a loan"); return; }
        Task<LoanDto> t = new Task<>() {
            @Override protected LoanDto call() { return AppContext.get().loans().returnLoan(sel.id()); }
        };
        t.setOnSucceeded(e -> Platform.runLater(this::onRefresh));
        t.setOnFailed(e -> Platform.runLater(() -> Dialogs.error(t.getException().getMessage())));
        new Thread(t).start();
    }

    @FXML
    public void onRenew() {
        LoanDto sel = table.getSelectionModel().getSelectedItem();
        if (sel == null) return;
        Task<LoanDto> t = new Task<>() {
            @Override protected LoanDto call() { return AppContext.get().loans().renew(sel.id()); }
        };
        t.setOnSucceeded(e -> Platform.runLater(this::onRefresh));
        t.setOnFailed(e -> Platform.runLater(() -> Dialogs.error(t.getException().getMessage())));
        new Thread(t).start();
    }

    @FXML
    public void onLost() {
        LoanDto sel = table.getSelectionModel().getSelectedItem();
        if (sel == null) return;
        if (!Dialogs.confirm("Mark loan #" + sel.id() + " as LOST?")) return;
        Task<LoanDto> t = new Task<>() {
            @Override protected LoanDto call() { return AppContext.get().loans().markLost(sel.id()); }
        };
        t.setOnSucceeded(e -> Platform.runLater(this::onRefresh));
        t.setOnFailed(e -> Platform.runLater(() -> Dialogs.error(t.getException().getMessage())));
        new Thread(t).start();
    }

    private Long parseLong(String s) {
        try { return Long.parseLong(s.trim()); } catch (Exception e) { return null; }
    }
}
