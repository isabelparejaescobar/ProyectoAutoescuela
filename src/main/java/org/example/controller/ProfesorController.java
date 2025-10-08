package org.example.controller;

import org.example.dao.ProfesorDAO;
import org.example.model.Profesor;
import org.example.view.ConsultaProfesorPanel;
import org.example.view.MainMenu;
import org.example.dao.AlumnoDAO;
import org.example.model.Alumno;
import org.example.view.AltaProfesorPanel;
//import org.example.view.ConsultaUsuarioPanel;
import org.example.view.MainMenu;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class ProfesorController {
    private final ProfesorDAO dao;
    private final MainMenu menu;
    private AltaProfesorPanel altaPanel;
    private ConsultaProfesorPanel consultaPanel;

    public ProfesorController(MainMenu menu) {
        this.menu = menu;
        this.dao = new ProfesorDAO();
        initController();
    }

    private void initController() {
        menu.btnAltaProfesor.addActionListener(e -> openAlta());
        menu.btnConsultaProfesor.addActionListener(e -> openConsulta());
    }

    private void openAlta() {
        altaPanel = new AltaProfesorPanel();
        altaPanel.setVisible(true);

        altaPanel.btnGuardar.addActionListener(ev -> {
            try {
                String nombre = altaPanel.txtNombre.getText().trim();
                String apellido = altaPanel.txtApellido.getText().trim();
                String dni = altaPanel.txtDni.getText().trim();
                String telefono = altaPanel.txtTelefono.getText().trim();

                Profesor p = new Profesor(nombre,apellido,dni,telefono);
                dao.insertar(p);

                JOptionPane.showMessageDialog(altaPanel, "Profesor guardado correctamente");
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
                JOptionPane.showMessageDialog(consultaPanel, "Selecciona un profesor");
                return;
            }

            String dni = (String) consultaPanel.tablaProfesores.getValueAt(row, 0);
            int r = JOptionPane.showConfirmDialog(consultaPanel,
                    "¿Eliminar profesor " + dni + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (r == JOptionPane.YES_OPTION) {
                dao.eliminar(dni);
                cargarTabla();
            }
        });

        // Botón Editar
        consultaPanel.btnEditar.addActionListener(e -> {
            int row = consultaPanel.tablaProfesores.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(consultaPanel, "Selecciona un profesor");
                return;
            }

            String dni = (String) consultaPanel.tablaProfesores.getValueAt(row, 0);
            Profesor p = dao.buscarPorDni(dni);
            if (p == null) {
                JOptionPane.showMessageDialog(consultaPanel, "Profesor no encontrado");
                return;
            }

            JTextField tfNombre = new JTextField(p.getNombre());
            JTextField tfApellido = new JTextField(p.getApellidos());
            JTextField tfTelefono = new JTextField(p.getTelefono());

            JPanel panel = new JPanel();
            panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
            panel.add(new JLabel("Nombre:")); panel.add(tfNombre);
            panel.add(new JLabel("Apellido:")); panel.add(tfApellido);
            panel.add(new JLabel("Teléfono:")); panel.add(tfTelefono);

            int res = JOptionPane.showConfirmDialog(consultaPanel, panel,
                    "Editar profesor " + dni, JOptionPane.OK_CANCEL_OPTION);
            if (res == JOptionPane.OK_OPTION) {
                p.setNombre(tfNombre.getText().trim());
                p.setApellidos(tfApellido.getText().trim());
                p.setTelefono(tfTelefono.getText().trim());

                dao.actualizar(p);
                cargarTabla();
                JOptionPane.showMessageDialog(consultaPanel, "Profesor actualizado");
            }
        });
    }

    private void cargarTabla() {
        List<Profesor> lista = dao.listar();

        DefaultTableModel model = new DefaultTableModel(
                new Object[]{"DNI", "Nombre", "Apellido", "Teléfono"}, 0) {
            @Override public boolean isCellEditable(int row, int col) { return false; }
        };

        for (Profesor p : lista) {
            model.addRow(new Object[]{
                    p.getDni(),
                    p.getNombre(),
                    p.getApellidos(),
                    p.getTelefono()
            });
        }

        consultaPanel.tablaProfesores.setModel(model);
    }
}
