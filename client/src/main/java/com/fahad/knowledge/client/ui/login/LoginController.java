package com.fahad.knowledge.client.ui.login;

import com.fahad.knowledge.client.app.AppContext;
import com.fahad.knowledge.client.app.ClientApp;
import com.fahad.knowledge.client.domain.model.AuthResult;
import com.fahad.knowledge.client.util.ApiException;
import com.fahad.knowledge.client.util.Dialogs;
import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Button loginButton;
    @FXML private Button registerButton;
    @FXML private Label statusLabel;

    @FXML
    public void initialize() {
        usernameField.setText("admin");
        passwordField.setText("admin123");
        passwordField.setOnAction(e -> onLogin());
    }

    @FXML
    public void onLogin() {
        String u = usernameField.getText();
        String p = passwordField.getText();
        if (u.isBlank() || p.isBlank()) { statusLabel.setText("Username + password required"); return; }
        setBusy(true, "Signing in…");

        Task<AuthResult> task = new Task<>() {
            @Override protected AuthResult call() {
                return AppContext.get().auth().login(u, p);
            }
        };
        task.setOnSucceeded(e -> Platform.runLater(() -> {
            AuthResult r = task.getValue();
            AppContext.get().tokens().set(r.accessToken(), r.username(), r.roles());
            try { ClientApp.showMain(); } catch (Exception ex) { Dialogs.error("Failed to open main view: " + ex.getMessage()); }
        }));
        task.setOnFailed(e -> Platform.runLater(() -> {
            setBusy(false, errorMessage(task.getException()));
        }));
        new Thread(task, "login").start();
    }

    @FXML
    public void onRegister() {
        String u = usernameField.getText();
        String p = passwordField.getText();
        if (u.isBlank() || p.isBlank()) { statusLabel.setText("Username + password required"); return; }
        setBusy(true, "Creating account…");

        Task<AuthResult> task = new Task<>() {
            @Override protected AuthResult call() {
                String email = u + "@local.test";
                return AppContext.get().auth().register(u, email, p, u);
            }
        };
        task.setOnSucceeded(e -> Platform.runLater(() -> {
            AuthResult r = task.getValue();
            AppContext.get().tokens().set(r.accessToken(), r.username(), r.roles());
            try { ClientApp.showMain(); } catch (Exception ex) { Dialogs.error("Failed to open main view: " + ex.getMessage()); }
        }));
        task.setOnFailed(e -> Platform.runLater(() -> setBusy(false, errorMessage(task.getException()))));
        new Thread(task, "register").start();
    }

    private void setBusy(boolean busy, String status) {
        loginButton.setDisable(busy);
        registerButton.setDisable(busy);
        statusLabel.setText(status == null ? "" : status);
    }

    private String errorMessage(Throwable t) {
        if (t instanceof ApiException e) return e.getMessage();
        return t == null ? "Unknown error" : t.getMessage();
    }
}
