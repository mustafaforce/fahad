package com.fahad.knowledge.client.app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class ClientApp extends Application {

    private static Stage primary;

    @Override
    public void start(Stage stage) throws Exception {
        primary = stage;
        stage.setTitle("Fahad's Knowledge — Library");
        showLogin();
        stage.show();
    }

    public static void showLogin() throws Exception {
        FXMLLoader loader = new FXMLLoader(ClientApp.class.getResource("/fxml/login.fxml"));
        Parent root = loader.load();
        primary.setScene(new Scene(root, 420, 420));
    }

    public static void showMain() throws Exception {
        FXMLLoader loader = new FXMLLoader(ClientApp.class.getResource("/fxml/main.fxml"));
        Parent root = loader.load();
        primary.setScene(new Scene(root, 1100, 700));
    }

    public static void main(String[] args) { launch(args); }
}
