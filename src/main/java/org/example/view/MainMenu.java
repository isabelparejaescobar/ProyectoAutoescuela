package org.example.view;

import javax.swing.*;
import java.awt.*;

public class MainMenu extends JFrame  {

    // Declaración de botones públicos
    public JButton btnAlta;
    public JButton btnConsulta;
    public JButton btnSalir;
    public JButton btnAltaProfesor;
    public JButton btnConsultaProfesor;

    // 👉 NUEVOS BOTONES
    public JButton btnClase;
    public JButton btnConsultaClase;

    public MainMenu() {
        setTitle("Gestion datos Autoescuela");
        setSize(800, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel lblTitle = new JLabel("GESTION DE AUTOESCUELA", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 28));
        root.add(lblTitle, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridLayout(1, 2, 20, 20));

        JPanel left = new JPanel();
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Botones existentes
        btnAlta = new JButton("Alta de alumnos");
        btnAlta.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        btnConsulta = new JButton("Consulta, edición y baja de alumnos");
        btnConsulta.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        btnAltaProfesor = new JButton("Alta de profesor");
        btnAltaProfesor.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        btnConsultaProfesor = new JButton("Consulta, edición y baja de profesores");
        btnConsultaProfesor.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        // 👉 Nuevo botón: fechar clases
        btnClase = new JButton("Citar clase");
        btnClase.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        // 👉 Nuevo botón: Consulta/edición/baja de clases
        btnConsultaClase = new JButton("Consulta, edición y baja de clases");
        btnConsultaClase.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        btnSalir = new JButton("Salir");
        btnSalir.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        // Añadir botones al panel izquierdo
        left.add(btnAlta);
        left.add(Box.createVerticalStrut(10));
        left.add(btnConsulta);
        left.add(Box.createVerticalStrut(10));
        left.add(btnAltaProfesor);
        left.add(Box.createVerticalStrut(10));
        left.add(btnConsultaProfesor);
        left.add(Box.createVerticalStrut(10));

        // 👉 Insertamos los nuevos aquí
        left.add(btnClase);
        left.add(Box.createVerticalStrut(10));
        left.add(btnConsultaClase);
        left.add(Box.createVerticalStrut(10));

        left.add(btnSalir);
        btnSalir.addActionListener(e -> System.exit(0));


        // Panel derecho con logo
        JPanel right = new JPanel(new BorderLayout());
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
}


