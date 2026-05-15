package com.fahad.knowledge.client.ui.main;

import com.fahad.knowledge.client.app.AppContext;
import com.fahad.knowledge.client.app.ClientApp;
import com.fahad.knowledge.client.util.Dialogs;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;

public class MainController {

    @FXML private Label userLabel;
    @FXML private Label rolesLabel;
    @FXML private TabPane tabs;

    @FXML
    public void initialize() {
        var t = AppContext.get().tokens();
        userLabel.setText("👤 " + t.username());
        rolesLabel.setText("Roles: " + String.join(", ", t.roles()));

        boolean staff = t.hasRole("ADMIN") || t.hasRole("LIBRARIAN");
        // Restrict tabs by role
        tabs.getTabs().removeIf(tab -> {
            String id = tab.getId();
            if (id == null) return false;
            if ((id.equals("membersTab") || id.equals("loansTab") || id.equals("reportsTab")) && !staff) {
                return true;
            }
            return false;
        });
    }

    @FXML
    public void onLogout() {
        if (!Dialogs.confirm("Sign out?")) return;
        AppContext.get().tokens().clear();
        try { ClientApp.showLogin(); } catch (Exception ex) { Dialogs.error(ex.getMessage()); }
    }
}
