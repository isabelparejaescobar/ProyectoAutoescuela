package org.example.view;

import javax.swing.*;
import java.awt.*;

public class AltaAlumnoPanel extends JFrame {

    public JTextField txtDni, txtNombre, txtApellido, txtTelefono;
    public JButton btnGuardar, btnCancelar;

    public AltaAlumnoPanel() {
        setTitle("✨ Alta de Alumno");
        setSize(450, 330);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        // ===== Panel principal =====
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(245, 247, 250)); // fondo suave
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        // ===== Título =====
        JLabel lblTitulo = new JLabel("Formulario de Alta de Alumno", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setForeground(new Color(60, 60, 60));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(lblTitulo, gbc);

        // ===== Campo DNI =====
        gbc.gridwidth = 1;
        gbc.gridy++;
        gbc.gridx = 0;
        panel.add(createLabel("DNI:"), gbc);
        gbc.gridx = 1;
        txtDni = createTextField();
        panel.add(txtDni, gbc);

        // ===== Campo Nombre =====
        gbc.gridy++;
        gbc.gridx = 0;
        panel.add(createLabel("Nombre:"), gbc);
        gbc.gridx = 1;
        txtNombre = createTextField();
        panel.add(txtNombre, gbc);

        // ===== Campo Apellido =====
        gbc.gridy++;
        gbc.gridx = 0;
        panel.add(createLabel("Apellido:"), gbc);
        gbc.gridx = 1;
        txtApellido = createTextField();
        panel.add(txtApellido, gbc);

        // ===== Campo Teléfono =====
        gbc.gridy++;
        gbc.gridx = 0;
        panel.add(createLabel("Teléfono:"), gbc);
        gbc.gridx = 1;
        txtTelefono = createTextField();
        panel.add(txtTelefono, gbc);

        // ===== Botones =====
        gbc.gridy++;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setBackground(new Color(245, 247, 250));

        btnGuardar = createButton("Guardar", new Color(0, 123, 255));
        btnCancelar = createButton("Cancelar", new Color(200, 50, 50));

        buttonPanel.add(btnGuardar);
        buttonPanel.add(btnCancelar);

        panel.add(buttonPanel, gbc);

        // ===== Añadir panel al frame =====
        add(panel);
        pack();
    }

    // === Métodos de ayuda ===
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

        // Efecto hover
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

    // === Test rápido ===
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AltaAlumnoPanel().setVisible(true));
    }
}
