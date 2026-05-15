package com.fahad.knowledge.client.ui.reports;

import com.fahad.knowledge.client.app.AppContext;
import com.fahad.knowledge.client.util.Dialogs;
import javafx.application.Platform;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.util.Callback;

import java.util.List;
import java.util.Map;

public class ReportsController {

    @FXML private TableView<Map<String, Object>> topBooksTable;
    @FXML private TableColumn<Map<String, Object>, Object> topTitleCol;
    @FXML private TableColumn<Map<String, Object>, Object> topAuthorCol;
    @FXML private TableColumn<Map<String, Object>, Object> topCountCol;

    @FXML private TableView<Map<String, Object>> defaultersTable;
    @FXML private TableColumn<Map<String, Object>, Object> defNameCol;
    @FXML private TableColumn<Map<String, Object>, Object> defMemberCol;
    @FXML private TableColumn<Map<String, Object>, Object> defOverdueCol;
    @FXML private TableColumn<Map<String, Object>, Object> defUnpaidCol;

    @FXML private Label statusLabel;

    @FXML
    public void initialize() {
        topTitleCol.setCellValueFactory(mapField("title"));
        topAuthorCol.setCellValueFactory(mapField("author"));
        topCountCol.setCellValueFactory(mapField("issueCount"));

        defNameCol.setCellValueFactory(mapField("memberName"));
        defMemberCol.setCellValueFactory(mapField("membershipNo"));
        defOverdueCol.setCellValueFactory(mapField("overdueCount"));
        defUnpaidCol.setCellValueFactory(mapField("unpaidFines"));

        onRefresh();
    }

    private static Callback<TableColumn.CellDataFeatures<Map<String, Object>, Object>,
            javafx.beans.value.ObservableValue<Object>> mapField(String key) {
        return cd -> new SimpleObjectProperty<>(cd.getValue().get(key));
    }

    @FXML
    public void onRefresh() {
        statusLabel.setText("Loading…");
        Task<Result> t = new Task<>() {
            @Override protected Result call() {
                List<Map<String, Object>> top = AppContext.get().reports().topBooks(10);
                List<Map<String, Object>> def = AppContext.get().reports().defaulters();
                return new Result(top, def);
            }
        };
        t.setOnSucceeded(e -> Platform.runLater(() -> {
            Result r = t.getValue();
            topBooksTable.setItems(FXCollections.observableArrayList(r.top()));
            defaultersTable.setItems(FXCollections.observableArrayList(r.def()));
            statusLabel.setText("Top books: " + r.top().size() + " · Defaulters: " + r.def().size());
        }));
        t.setOnFailed(e -> Platform.runLater(() -> {
            statusLabel.setText("Error: " + t.getException().getMessage());
            Dialogs.error(t.getException().getMessage());
        }));
        new Thread(t, "reports").start();
    }

    private record Result(List<Map<String, Object>> top, List<Map<String, Object>> def) {}
}
