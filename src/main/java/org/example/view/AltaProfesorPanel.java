package org.example.view;

import javax.swing.*;
import java.awt.*;

public class AltaProfesorPanel extends JFrame {

    public JTextField txtDni, txtNombre, txtApellido, txtTelefono;
    public JButton btnGuardar, btnCancelar;

    public AltaProfesorPanel() {
        setTitle("Alta de Profesor");
        setSize(450, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panel.setBackground(new Color(245, 247, 250)); // fondo suave
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        // ===== Título =====
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        JLabel lblTitulo = new JLabel("Formulario de Alta de Profesor", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTitulo.setForeground(new Color(60, 60, 60));
        panel.add(lblTitulo, gbc);

        gbc.gridwidth = 1;

        // Campo DNI
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(createLabel("DNI:"), gbc);
        gbc.gridx = 1;
        txtDni = createTextField();
        panel.add(txtDni, gbc);

        // Campo Nombre
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(createLabel("Nombre:"), gbc);
        gbc.gridx = 1;
        txtNombre = createTextField();
        panel.add(txtNombre, gbc);

        // Campo Apellido
        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(createLabel("Apellido:"), gbc);
        gbc.gridx = 1;
        txtApellido = createTextField();
        panel.add(txtApellido, gbc);

        // Campo Teléfono
        gbc.gridx = 0;
        gbc.gridy = 4;
        panel.add(createLabel("Teléfono:"), gbc);
        gbc.gridx = 1;
        txtTelefono = createTextField();
        panel.add(txtTelefono, gbc);

        // Botones
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        buttons.setBackground(new Color(245, 247, 250)); // mismo fondo
        btnGuardar = createButton("💾 Guardar", new Color(0, 123, 255));
        btnCancelar = createButton("❌ Cancelar", new Color(200, 50, 50));
        buttons.add(btnGuardar);
        buttons.add(btnCancelar);
        panel.add(buttons, gbc);

        add(panel);
        pack(); // ajusta tamaño automáticamente
    }

    // ===== Métodos auxiliares =====
    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        label.setForeground(new Color(70, 70, 70));
        return label;
    }

    private JTextField createTextField() {
        JTextField field = new JTextField(20);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 180)),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
        return field;
    }

    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFocusPainted(false);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // efecto hover
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(color.darker());
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(color);
            }
        });

        return button;
    }

    // ===== Test rápido =====
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AltaProfesorPanel().setVisible(true));
    }
}
