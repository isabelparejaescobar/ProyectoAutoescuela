package org.example.view;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class AltaClasePanel extends JFrame{

    // Campos de formulario
    public JComboBox<String> comboAlumno;   // desplegable para alumnos (DNI)
    public JComboBox<String> comboProfesor; // desplegable para profesores (DNI)
    public JTextField txtFecha, txtHora;
    public JComboBox<String> comboTipoClase;

    // Botones
    public JButton btnGuardar, btnCancelar;

    // Constructor
    public AltaClasePanel (List<String> alumnosDisponibles, List<String> profesoresDisponibles, List<String> tiposClase) {
        setTitle("Nueva clase");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        // Alumno
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Alumno (DNI):"), gbc);
        gbc.gridx = 1;
        comboAlumno = new JComboBox<>();
        for (String alumno : alumnosDisponibles) {
            comboAlumno.addItem(alumno);
        }
        panel.add(comboAlumno, gbc);

        // Profesor
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Profesor (DNI):"), gbc);
        gbc.gridx = 1;
        comboProfesor = new JComboBox<>();
        for (String profesor : profesoresDisponibles) {
            comboProfesor.addItem(profesor);
        }
        panel.add(comboProfesor, gbc);

        // Fecha
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Fecha (YYYY-MM-DD):"), gbc);
        gbc.gridx = 1;
        txtFecha = new JTextField(20);
        panel.add(txtFecha, gbc);

        // Hora
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("Hora (HH:mm):"), gbc);
        gbc.gridx = 1;
        txtHora = new JTextField(20);
        panel.add(txtHora, gbc);

        // Tipo de Clase
        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(new JLabel("Tipo de Clase:"), gbc);
        gbc.gridx = 1;
        comboTipoClase = new JComboBox<>();
        for (String tipo : tiposClase) {
            comboTipoClase.addItem(tipo);
        }
        panel.add(comboTipoClase, gbc);

        // Botones
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        btnGuardar = new JButton("Guardar");
        btnCancelar = new JButton("Cancelar");
        buttons.add(btnGuardar);
        buttons.add(btnCancelar);
        panel.add(buttons, gbc);

        add(panel);
        pack(); // ajusta tamaño automáticamente
    }
}
