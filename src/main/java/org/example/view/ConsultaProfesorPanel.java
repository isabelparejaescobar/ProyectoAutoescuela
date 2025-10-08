package org.example.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ConsultaProfesorPanel extends JFrame {
    public JTable tablaProfesores;
    public JButton btnEditar, btnEliminar, btnVolver;

    public ConsultaProfesorPanel() {
        setTitle("Consulta, edición y baja de Profesores");
        setSize(800, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        tablaProfesores = new JTable();
        tablaProfesores.setModel(new DefaultTableModel(
                new Object[]{"DNI","Nombre","Apellido","Teléfono"}, 0
        ));
        panelPrincipal.add(new JScrollPane(tablaProfesores), BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        btnEditar = new JButton("Editar");
        btnEliminar = new JButton("Eliminar");
        btnVolver = new JButton("Volver");
        panelBotones.add(btnEditar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnVolver);

        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);
        add(panelPrincipal);
    }
}
