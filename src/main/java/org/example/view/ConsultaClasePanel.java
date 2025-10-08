package org.example.view;

import javax.swing.*;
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

        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Configuración de tabla según el modelo Clase
        tablaClases = new JTable();
        tablaClases.setModel(new DefaultTableModel(
                new Object[]{"ID", "DNI Alumno", "DNI Profesor", "Fecha", "Hora", "Tipo de Clase"}, 0
        ));

        panelPrincipal.add(new JScrollPane(tablaClases), BorderLayout.CENTER);

        // Panel de botones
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
