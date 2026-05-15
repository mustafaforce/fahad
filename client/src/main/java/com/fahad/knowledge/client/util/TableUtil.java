package com.fahad.knowledge.client.util;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.value.ObservableValue;
import javafx.scene.control.TableColumn.CellDataFeatures;
import javafx.util.Callback;

import java.util.function.Function;

/**
 * Adapter for record-based DTOs in TableView. PropertyValueFactory expects JavaBean getters
 * (getX), records have x() accessors → reflective lookup fails. This helper bridges both shapes
 * via a lambda over the record's accessor.
 */
public final class TableUtil {
    private TableUtil() {}

    public static <S, T> Callback<CellDataFeatures<S, T>, ObservableValue<T>> field(Function<S, T> getter) {
        return cd -> new SimpleObjectProperty<>(getter.apply(cd.getValue()));
    }
}
