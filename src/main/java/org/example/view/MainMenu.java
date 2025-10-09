package org.example.view;

import javax.swing.*;
import java.awt.*;

public class MainMenu extends JFrame {

    public JButton btnAlta;
    public JButton btnConsulta;
    public JButton btnSalir;
    public JButton btnAltaProfesor;
    public JButton btnConsultaProfesor;
    public JButton btnClase;
    public JButton btnConsultaClase;

    public MainMenu() {
        setTitle("Gestión de Autoescuela");
        setSize(800, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        root.setBackground(new Color(240, 250, 240)); // verde muy claro de fondo

        // ===== Título =====
        JLabel lblTitle = new JLabel("GESTIÓN DE AUTOESCUELA", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTitle.setForeground(new Color(34, 77, 34)); // verde oscuro para contraste
        root.add(lblTitle, BorderLayout.NORTH);

        // ===== Panel central =====
        JPanel center = new JPanel(new GridLayout(1, 2, 20, 20));
        center.setBackground(new Color(240, 250, 240));

        // ===== Panel izquierdo con botones =====
        JPanel left = new JPanel();
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        left.setBackground(new Color(240, 250, 240));

        Color verdePrincipal = new Color(92, 210, 124); // verde claro para botones principales
        Color verdeSalir = new Color(60, 163, 77);       // verde medio para botón salir

        btnAlta = createButton("Alta de alumnos", verdePrincipal);
        btnConsulta = createButton("Consulta, edición y baja de alumnos", verdePrincipal);
        btnAltaProfesor = createButton("Alta de profesor", verdePrincipal);
        btnConsultaProfesor = createButton("Consulta, edición y baja de profesores", verdePrincipal);
        btnClase = createButton("Citar clase", verdePrincipal);
        btnConsultaClase = createButton("Consulta, edición y baja de clases", verdePrincipal);
        btnSalir = createButton("Salir", verdeSalir);

        // Añadir botones con separación
        left.add(btnAlta);
        left.add(Box.createVerticalStrut(10));
        left.add(btnConsulta);
        left.add(Box.createVerticalStrut(10));
        left.add(btnAltaProfesor);
        left.add(Box.createVerticalStrut(10));
        left.add(btnConsultaProfesor);
        left.add(Box.createVerticalStrut(10));
        left.add(btnClase);
        left.add(Box.createVerticalStrut(10));
        left.add(btnConsultaClase);
        left.add(Box.createVerticalStrut(10));
        left.add(btnSalir);

        btnSalir.addActionListener(e -> System.exit(0));

        // ===== Panel derecho con logo =====
        JPanel right = new JPanel(new BorderLayout());
        right.setBackground(new Color(240, 250, 240));
        JLabel logo = new JLabel();
        logo.setHorizontalAlignment(SwingConstants.CENTER);

        java.net.URL imgURL = getClass().getResource("/images/gato.jpg");
        if (imgURL != null) {
            ImageIcon icon = new ImageIcon(imgURL);
            Image scaledImage = icon.getImage().getScaledInstance(400, 300, Image.SCALE_SMOOTH);
            logo.setIcon(new ImageIcon(scaledImage));
        } else {
            System.out.println("No se encontró la imagen.");
        }

        right.add(logo, BorderLayout.CENTER);

        center.add(left);
        center.add(right);
        root.add(center, BorderLayout.CENTER);

        add(root);
    }

    // ===== Método auxiliar para botones =====
    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFocusPainted(false);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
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
        SwingUtilities.invokeLater(() -> new MainMenu().setVisible(true));
    }
}
