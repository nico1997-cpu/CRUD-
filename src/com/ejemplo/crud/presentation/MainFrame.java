package com.ejemplo.crud.presentation;
import com.ejemplo.crud.model.Trabajador;
import com.ejemplo.crud.service.TrabajadorService;

import javax.swing.*;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.util.List;

public class MainFrame extends JFrame {

    private final TrabajadorService service = new TrabajadorService();
    private final TrabajadorTableModel tableModel = new TrabajadorTableModel();
    private JTable tabla;
    private JTextField txtFiltro;

    public MainFrame() {
        super("Gestión de Trabajadores - CRUD");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 580);
        setLocationRelativeTo(null);
        initComponents();
        cargarTodos();
    }

    private void initComponents() {
        // Toolbar superior
        JToolBar toolBar = new JToolBar();
        toolBar.setFloatable(false);

        JButton btnNuevo = new JButton("Nuevo");
        JButton btnEditar = new JButton("Editar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnActualizar = new JButton("Actualizar lista");

        btnNuevo.addActionListener(e -> nuevoTrabajador());
        btnEditar.addActionListener(e -> editarTrabajador());
        btnEliminar.addActionListener(e -> eliminarTrabajador());
        btnActualizar.addActionListener(e -> cargarTodos());

        toolBar.add(btnNuevo);
        toolBar.add(btnEditar);
        toolBar.add(btnEliminar);
        toolBar.addSeparator();
        toolBar.add(btnActualizar);

        add(toolBar, BorderLayout.NORTH);

        // Tabla
        tabla = new JTable(tableModel);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getColumnModel().getColumn(4).setCellRenderer(new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                setHorizontalAlignment(SwingConstants.RIGHT);
                return this;
            }
        });

        JScrollPane scrollPane = new JScrollPane(tabla);
        add(scrollPane, BorderLayout.CENTER);

        // Filtro inferior
        JPanel pnlFiltro = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlFiltro.add(new JLabel("Filtrar por nombre: "));
        txtFiltro = new JTextField(20);
        pnlFiltro.add(txtFiltro);

        txtFiltro.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
        });

        add(pnlFiltro, BorderLayout.SOUTH);
    }

    private void cargarTodos() {
        List<Trabajador> lista = service.findAll();
        tableModel.setData(lista);
    }

    private void nuevoTrabajador() {
        TrabajadorForm form = new TrabajadorForm(this, "Nuevo Trabajador");
        form.setVisible(true);

        if (form.isConfirmado()) {
            Trabajador t = form.getTrabajador();
            service.create(t);
            cargarTodos();
            JOptionPane.showMessageDialog(this, "Trabajador creado correctamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void editarTrabajador() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un trabajador", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Trabajador seleccionado = tableModel.getTrabajadorAt(tabla.convertRowIndexToModel(fila));

        TrabajadorForm form = new TrabajadorForm(this, "Editar Trabajador", seleccionado);
        form.setVisible(true);

        if (form.isConfirmado()) {
            service.update(seleccionado);
            cargarTodos();
            JOptionPane.showMessageDialog(this, "Trabajador actualizado", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void eliminarTrabajador() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un trabajador", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Trabajador t = tableModel.getTrabajadorAt(tabla.convertRowIndexToModel(fila));

        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Realmente desea eliminar a " + t.getNombre() + "?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION);

        if (respuesta == JOptionPane.YES_OPTION) {
            service.delete(t.getId());
            cargarTodos();
            JOptionPane.showMessageDialog(this, "Trabajador eliminado", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void filtrar() {
        String texto = txtFiltro.getText().trim().toLowerCase();
        TableRowSorter<TrabajadorTableModel> sorter = new TableRowSorter<>(tableModel);
        tabla.setRowSorter(sorter);

        if (texto.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.regexFilter("(?i)" + texto, 1)); // columna 1 = nombre
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainFrame().setVisible(true);
        });
    }
}