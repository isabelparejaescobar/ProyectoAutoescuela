package org.example.view;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ConsultaClasePanel extends JFrame {

    public JTable tablaClases;
    public JButton btnEditar, btnEliminar, btnVolver;

    public ConsultaClasePanel() {
        setTitle("Consulta, edición y baja de Clases");
        setSize(900, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        // ===== Panel principal =====
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panelPrincipal.setBackground(new Color(245, 247, 250));

        // ===== Título =====
        JLabel lblTitulo = new JLabel("Consulta de Clases", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setForeground(new Color(60, 60, 60));
        panelPrincipal.add(lblTitulo, BorderLayout.NORTH);

        // ===== Tabla =====
        tablaClases = new JTable();
        DefaultTableModel modelo = new DefaultTableModel(
                new Object[]{"ID", "DNI Alumno", "DNI Profesor", "Fecha", "Hora", "Tipo de Clase"}, 0
        );
        tablaClases.setModel(modelo);
        tablaClases.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tablaClases.setRowHeight(24);
        tablaClases.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        tablaClases.getTableHeader().setBackground(new Color(0, 123, 255));
        tablaClases.getTableHeader().setForeground(Color.WHITE);

        // Centrar columnas
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < tablaClases.getColumnCount(); i++) {
            tablaClases.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        panelPrincipal.add(new JScrollPane(tablaClases), BorderLayout.CENTER);

        // ===== Panel de botones =====
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panelBotones.setBackground(new Color(245, 247, 250));

        btnEditar = createButton("✏️ Editar", new Color(0, 123, 255));
        btnEliminar = createButton("🗑️ Eliminar", new Color(200, 50, 50));
        btnVolver = createButton("⬅️ Volver", new Color(108, 117, 125));

        panelBotones.add(btnEditar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnVolver);

        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        add(panelPrincipal);
    }

    // ===== Método auxiliar para botones =====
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
        SwingUtilities.invokeLater(() -> new ConsultaClasePanel().setVisible(true));
    }
}
