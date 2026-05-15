package com.fahad.knowledge.client.ui.main;

import com.fahad.knowledge.client.app.AppContext;
import com.fahad.knowledge.client.domain.model.DashboardStats;
import com.fahad.knowledge.client.util.Dialogs;
import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class DashboardController {

    @FXML private Label totalBooksLabel;
    @FXML private Label totalMembersLabel;
    @FXML private Label activeLoansLabel;
    @FXML private Label overdueLoansLabel;
    @FXML private Label unpaidFinesLabel;

    @FXML
    public void initialize() { onRefresh(); }

    @FXML
    public void onRefresh() {
        boolean staff = AppContext.get().tokens().hasRole("ADMIN")
                || AppContext.get().tokens().hasRole("LIBRARIAN");
        if (!staff) {
            totalBooksLabel.setText("—");
            totalMembersLabel.setText("—");
            activeLoansLabel.setText("—");
            overdueLoansLabel.setText("—");
            unpaidFinesLabel.setText("Admin / Librarian only");
            return;
        }
        Task<DashboardStats> t = new Task<>() {
            @Override protected DashboardStats call() { return AppContext.get().reports().dashboard(); }
        };
        t.setOnSucceeded(e -> Platform.runLater(() -> {
            DashboardStats s = t.getValue();
            totalBooksLabel.setText(String.valueOf(s.totalBooks()));
            totalMembersLabel.setText(String.valueOf(s.totalMembers()));
            activeLoansLabel.setText(String.valueOf(s.activeLoans()));
            overdueLoansLabel.setText(String.valueOf(s.overdueLoans()));
            unpaidFinesLabel.setText("$" + (s.unpaidFines() == null ? "0.00" : s.unpaidFines().toPlainString()));
        }));
        t.setOnFailed(e -> Platform.runLater(() ->
                Dialogs.error("Failed to load dashboard: " + t.getException().getMessage())));
        new Thread(t, "dashboard").start();
    }
}
