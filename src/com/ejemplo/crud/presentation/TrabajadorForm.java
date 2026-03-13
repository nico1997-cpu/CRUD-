package com.ejemplo.crud.presentation;
import com.ejemplo.crud.model.Trabajador;

import javax.swing.*;
import java.awt.*;

public class TrabajadorForm extends JDialog {

    private JTextField txtNombre;
    private JTextField txtEdad;
    private JTextField txtCargo;
    private JTextField txtSalario;

    private Trabajador trabajador = null;
    private boolean confirmado = false;

    public TrabajadorForm(Frame parent, String titulo) {
        super(parent, titulo, true);
        initComponents();
    }

    public TrabajadorForm(Frame parent, String titulo, Trabajador t) {
        this(parent, titulo);
        this.trabajador = t;
        cargarDatos();
    }

    private void initComponents() {
        setSize(420, 320);
        setLocationRelativeTo(getOwner());
        setLayout(new BorderLayout(10, 10));

        JPanel panelCentro = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.anchor = GridBagConstraints.WEST;

        // Nombre
        gbc.gridx = 0; gbc.gridy = 0;
        panelCentro.add(new JLabel("Nombre:"), gbc);
        txtNombre = new JTextField(25);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        panelCentro.add(txtNombre, gbc);

        // Edad
        gbc.gridx = 0; gbc.gridy = 1; gbc.fill = GridBagConstraints.NONE;
        panelCentro.add(new JLabel("Edad:"), gbc);
        txtEdad = new JTextField(10);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        panelCentro.add(txtEdad, gbc);

        // Cargo
        gbc.gridx = 0; gbc.gridy = 2; gbc.fill = GridBagConstraints.NONE;
        panelCentro.add(new JLabel("Cargo:"), gbc);
        txtCargo = new JTextField(25);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        panelCentro.add(txtCargo, gbc);

        // Salario
        gbc.gridx = 0; gbc.gridy = 3; gbc.fill = GridBagConstraints.NONE;
        panelCentro.add(new JLabel("Salario:"), gbc);
        txtSalario = new JTextField(12);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        panelCentro.add(txtSalario, gbc);

        add(panelCentro, BorderLayout.CENTER);

        // Botones
        JPanel pnlBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));
        JButton btnGuardar = new JButton("Guardar");
        JButton btnCancelar = new JButton("Cancelar");

        btnGuardar.addActionListener(e -> guardar());
        btnCancelar.addActionListener(e -> dispose());

        pnlBotones.add(btnGuardar);
        pnlBotones.add(btnCancelar);

        add(pnlBotones, BorderLayout.SOUTH);
    }

    private void cargarDatos() {
        if (trabajador != null) {
            txtNombre.setText(trabajador.getNombre());
            txtEdad.setText(String.valueOf(trabajador.getEdad()));
            txtCargo.setText(trabajador.getCargo());
            txtSalario.setText(String.format("%.0f", trabajador.getSalario()));
        }
    }

    private void guardar() {
        try {
            String nombre = txtNombre.getText().trim();
            String cargo = txtCargo.getText().trim();
            int edad = Integer.parseInt(txtEdad.getText().trim());
            double salario = Double.parseDouble(txtSalario.getText().trim());

            if (nombre.isEmpty() || cargo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nombre y cargo son obligatorios", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (edad < 18) {
                JOptionPane.showMessageDialog(this, "Edad mínima: 18 años", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (salario <= 0) {
                JOptionPane.showMessageDialog(this, "Salario debe ser mayor que 0", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (trabajador == null) {
                trabajador = new Trabajador(nombre, edad, cargo, salario);
            } else {
                trabajador.setNombre(nombre);
                trabajador.setEdad(edad);
                trabajador.setCargo(cargo);
                trabajador.setSalario(salario);
            }

            confirmado = true;
            dispose();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Edad y salario deben ser números válidos", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public Trabajador getTrabajador() {
        return trabajador;
    }

    public boolean isConfirmado() {
        return confirmado;
    }
}