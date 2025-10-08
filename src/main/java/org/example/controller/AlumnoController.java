package org.example.controller;

import org.example.dao.AlumnoDAO;
import org.example.dao.ProfesorDAO;
import org.example.model.Alumno;
import org.example.model.Profesor;
import org.example.view.AltaAlumnoPanel;
import org.example.view.AltaProfesorPanel;
import org.example.view.ConsultaProfesorPanel;
import org.example.view.MainMenu;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class AlumnoController {
    private final AlumnoDAO dao;
    private final MainMenu menu;
    private AltaAlumnoPanel altaPanel;
    private ConsultaProfesorPanel consultaPanel;

    public AlumnoController(MainMenu menu) {
        this.menu = menu;
        this.dao = new AlumnoDAO();
        initController();
    }

    private void initController() {
        menu.btnAlta.addActionListener(e -> openAlta());
        menu.btnConsulta.addActionListener(e -> openConsulta());
    }

    private void openAlta() {
        altaPanel = new AltaAlumnoPanel();
        altaPanel.setVisible(true);

        altaPanel.btnGuardar.addActionListener(ev -> {
            try {
                String nombre = altaPanel.txtNombre.getText().trim();
                String apellido = altaPanel.txtApellido.getText().trim();
                String dni = altaPanel.txtDni.getText().trim();
                String telefono = altaPanel.txtTelefono.getText().trim();

                Alumno a = new Alumno(nombre,apellido,dni,telefono);
                dao.insertar(a);

                JOptionPane.showMessageDialog(altaPanel, "Alumno guardado correctamente");
                altaPanel.dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(altaPanel, "Error: " + ex.getMessage());
                ex.printStackTrace();
            }
        });

        altaPanel.btnCancelar.addActionListener(ev -> altaPanel.dispose());
    }

    private void openConsulta() {
        consultaPanel = new ConsultaProfesorPanel();
        cargarTabla();
        consultaPanel.setVisible(true);

        // Botón Volver
        consultaPanel.btnVolver.addActionListener(e -> consultaPanel.dispose());

        // Botón Eliminar
        consultaPanel.btnEliminar.addActionListener(e -> {
            int row = consultaPanel.tablaProfesores.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(consultaPanel, "Selecciona un alumno");
                return;
            }

            String dni = (String) consultaPanel.tablaProfesores.getValueAt(row, 0);
            int r = JOptionPane.showConfirmDialog(consultaPanel,
                    "¿Eliminar alumno " + dni + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (r == JOptionPane.YES_OPTION) {
                dao.eliminar(dni);
                cargarTabla();
            }
        });

        // Botón Editar
        consultaPanel.btnEditar.addActionListener(e -> {
            int row = consultaPanel.tablaProfesores.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(consultaPanel, "Selecciona un alumno");
                return;
            }

            String dni = (String) consultaPanel.tablaProfesores.getValueAt(row, 0);
            Alumno a = dao.buscarPorDni(dni);
            if (a == null) {
                JOptionPane.showMessageDialog(consultaPanel, "Alumno no encontrado");
                return;
            }

            JTextField tfNombre = new JTextField(a.getNombre());
            JTextField tfApellido = new JTextField(a.getApellidos());
            JTextField tfTelefono = new JTextField(a.getTelefono());

            JPanel panel = new JPanel();
            panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
            panel.add(new JLabel("Nombre:")); panel.add(tfNombre);
            panel.add(new JLabel("Apellido:")); panel.add(tfApellido);
            panel.add(new JLabel("Teléfono:")); panel.add(tfTelefono);

            int res = JOptionPane.showConfirmDialog(consultaPanel, panel,
                    "Editar profesor " + dni, JOptionPane.OK_CANCEL_OPTION);
            if (res == JOptionPane.OK_OPTION) {
                a.setNombre(tfNombre.getText().trim());
                a.setApellidos(tfApellido.getText().trim());
                a.setTelefono(tfTelefono.getText().trim());

                dao.actualizar(a);
                cargarTabla();
                JOptionPane.showMessageDialog(consultaPanel, "Alumno actualizado");
            }
        });
    }

    private void cargarTabla() {
        List<Alumno> lista = dao.listar();

        DefaultTableModel model = new DefaultTableModel(
                new Object[]{"DNI", "Nombre", "Apellido", "Teléfono"}, 0) {
            @Override public boolean isCellEditable(int row, int col) { return false; }
        };

        for (Alumno a : lista) {
            model.addRow(new Object[]{
                    a.getDni(),
                    a.getNombre(),
                    a.getApellidos(),
                    a.getTelefono()
            });
        }

        consultaPanel.tablaProfesores.setModel(model);
    }

}
