package com.ejemplo.crud.presentation;
import com.ejemplo.crud.model.Trabajador;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

public class TrabajadorTableModel extends AbstractTableModel {

    private final List<Trabajador> trabajadores = new ArrayList<>();
    private final String[] columnas = {"ID", "Nombre", "Edad", "Cargo", "Salario"};

    public void setData(List<Trabajador> nuevosDatos) {
        trabajadores.clear();
        trabajadores.addAll(nuevosDatos);
        fireTableDataChanged();
    }

    public Trabajador getTrabajadorAt(int row) {
        return trabajadores.get(row);
    }

    @Override
    public int getRowCount() {
        return trabajadores.size();
    }

    @Override
    public int getColumnCount() {
        return columnas.length;
    }

    @Override
    public String getColumnName(int column) {
        return columnas[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Trabajador t = trabajadores.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> t.getId();
            case 1 -> t.getNombre();
            case 2 -> t.getEdad();
            case 3 -> t.getCargo();
            case 4 -> String.format("%,.0f", t.getSalario());
            default -> null;
        };
    }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
        return switch (columnIndex) {
            case 0, 2 -> Integer.class;
            case 4 -> Double.class;
            default -> String.class;
        };
    }
}