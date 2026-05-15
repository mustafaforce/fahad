package com.fahad.knowledge.client.util;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

public final class Dialogs {
    private Dialogs() {}

    public static void error(String message) {
        Alert a = new Alert(AlertType.ERROR);
        a.setHeaderText(null);
        a.setContentText(message);
        a.showAndWait();
    }

    public static void info(String message) {
        Alert a = new Alert(AlertType.INFORMATION);
        a.setHeaderText(null);
        a.setContentText(message);
        a.showAndWait();
    }

    public static boolean confirm(String message) {
        Alert a = new Alert(AlertType.CONFIRMATION);
        a.setHeaderText(null);
        a.setContentText(message);
        return a.showAndWait().filter(b -> b == javafx.scene.control.ButtonType.OK).isPresent();
    }
}
