package org.example.view;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class AltaClasePanel extends JFrame {

    public JComboBox<String> comboAlumno;
    public JComboBox<String> comboProfesor;
    public JTextField txtFecha, txtHora;
    public JComboBox<String> comboTipoClase;

    public JButton btnGuardar, btnCancelar;

    public AltaClasePanel(List<String> alumnosDisponibles, List<String> profesoresDisponibles, List<String> tiposClase) {
        setTitle("✨ Nueva Clase");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        // ===== Panel principal =====
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(245, 247, 250));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        // ===== Título =====
        JLabel lblTitulo = new JLabel("Formulario de Nueva Clase", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setForeground(new Color(60, 60, 60));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(lblTitulo, gbc);

        gbc.gridwidth = 1;

        // ===== Alumno =====
        gbc.gridy++;
        gbc.gridx = 0;
        panel.add(createLabel("Alumno (DNI):"), gbc);
        gbc.gridx = 1;
        comboAlumno = createComboBox(alumnosDisponibles);
        panel.add(comboAlumno, gbc);

        // ===== Profesor =====
        gbc.gridy++;
        gbc.gridx = 0;
        panel.add(createLabel("Profesor (DNI):"), gbc);
        gbc.gridx = 1;
        comboProfesor = createComboBox(profesoresDisponibles);
        panel.add(comboProfesor, gbc);

        // ===== Fecha =====
        gbc.gridy++;
        gbc.gridx = 0;
        panel.add(createLabel("Fecha (YYYY-MM-DD):"), gbc);
        gbc.gridx = 1;
        txtFecha = createTextField();
        panel.add(txtFecha, gbc);

        // ===== Hora =====
        gbc.gridy++;
        gbc.gridx = 0;
        panel.add(createLabel("Hora (HH:mm):"), gbc);
        gbc.gridx = 1;
        txtHora = createTextField();
        panel.add(txtHora, gbc);

        // ===== Tipo de Clase =====
        gbc.gridy++;
        gbc.gridx = 0;
        panel.add(createLabel("Tipo de Clase:"), gbc);
        gbc.gridx = 1;
        comboTipoClase = createComboBox(tiposClase);
        panel.add(comboTipoClase, gbc);

        // ===== Botones =====
        gbc.gridy++;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setBackground(new Color(245, 247, 250));

        btnGuardar = createButton("💾 Guardar", new Color(0, 123, 255));
        btnCancelar = createButton("❌ Cancelar", new Color(200, 50, 50));

        buttonPanel.add(btnGuardar);
        buttonPanel.add(btnCancelar);
        panel.add(buttonPanel, gbc);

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

    private JComboBox<String> createComboBox(List<String> items) {
        JComboBox<String> combo = new JComboBox<>();
        for (String item : items) {
            combo.addItem(item);
        }
        combo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        return combo;
    }

    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFocusPainted(false);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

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
        SwingUtilities.invokeLater(() -> {
            List<String> alumnos = List.of("12345678A", "87654321B");
            List<String> profesores = List.of("11111111C", "22222222D");
            List<String> tiposClase = List.of("Matemáticas", "Física", "Química");

            new AltaClasePanel(alumnos, profesores, tiposClase).setVisible(true);
        });
    }
}
