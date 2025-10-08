package org.example.controller;

import org.example.dao.AlumnoDAO;
import org.example.dao.ProfesorDAO;
import org.example.dao.ClaseDAO;
import org.example.model.Alumno;
import org.example.model.Profesor;
import org.example.model.Clase;
import org.example.model.TClase;
import org.example.view.AltaClasePanel;
import org.example.view.ConsultaClasePanel;
import org.example.view.MainMenu;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.List;

public class ClaseController {

    private final ClaseDAO dao;
    private final AlumnoDAO alumnoDao;
    private final ProfesorDAO profesorDao;
    private final MainMenu menu;

    private AltaClasePanel altaPanel;
    private ConsultaClasePanel consultaPanel;

    public ClaseController(MainMenu menu) {
        this.menu = menu;
        this.dao = new ClaseDAO();
        this.alumnoDao = new AlumnoDAO();
        this.profesorDao = new ProfesorDAO();
        initController();
    }

    private void initController() {
        menu.btnClase.addActionListener(e -> openAlta());
        menu.btnConsultaClase.addActionListener(e -> openConsulta());
    }

    private void openAlta() {
        List<String> alumnos = alumnoDao.listarDnis();
        List<String> profesores = profesorDao.listarDnis();
        List<String> tiposClase = List.of(TClase.values()).stream().map(Enum::name).toList();

        altaPanel = new AltaClasePanel(alumnos, profesores, tiposClase);
        altaPanel.setVisible(true);

        altaPanel.btnGuardar.addActionListener(e -> {
            try {
                String dniAlumno = (String) altaPanel.comboAlumno.getSelectedItem();
                String dniProfesor = (String) altaPanel.comboProfesor.getSelectedItem();
                String fechaStr = altaPanel.txtFecha.getText().trim();
                String horaStr = altaPanel.txtHora.getText().trim();
                String tipoClaseStr = (String) altaPanel.comboTipoClase.getSelectedItem();

                if (dniAlumno == null || dniProfesor == null || fechaStr.isEmpty() || horaStr.isEmpty() || tipoClaseStr == null) {
                    JOptionPane.showMessageDialog(altaPanel, "Todos los campos son obligatorios");
                    return;
                }

                Alumno alumno = alumnoDao.buscarPorDni(dniAlumno);
                Profesor profesor = profesorDao.buscarPorDni(dniProfesor);

                if (alumno == null) {
                    JOptionPane.showMessageDialog(altaPanel, "Alumno no encontrado");
                    return;
                }
                if (profesor == null) {
                    JOptionPane.showMessageDialog(altaPanel, "Profesor no encontrado");
                    return;
                }

                LocalDate fecha;
                LocalTime hora;
                try {
                    fecha = LocalDate.parse(fechaStr);
                    hora = LocalTime.parse(horaStr);
                } catch (DateTimeParseException ex) {
                    JOptionPane.showMessageDialog(altaPanel, "Formato de fecha u hora inválido (Fecha: YYYY-MM-DD, Hora: HH:mm)");
                    return;
                }

                TClase tipoClase = TClase.valueOf(tipoClaseStr);

                // Crear y guardar clase
                Clase clase = new Clase();
                clase.setAlumno(alumno);
                clase.setProfesor(profesor);
                clase.setFecha(fecha);
                clase.setHora(hora);
                clase.settClase(tipoClase);

                dao.insertar(clase);

                JOptionPane.showMessageDialog(altaPanel, "Clase registrada correctamente");
                altaPanel.dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(altaPanel, "Error: " + ex.getMessage());
                ex.printStackTrace();
            }
        });

        altaPanel.btnCancelar.addActionListener(e -> altaPanel.dispose());
    }

    private void openConsulta() {
        consultaPanel = new ConsultaClasePanel();
        cargarTabla();
        consultaPanel.setVisible(true);

        consultaPanel.btnVolver.addActionListener(e -> consultaPanel.dispose());

        consultaPanel.btnEliminar.addActionListener(e -> {
            int row = consultaPanel.tablaClases.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(consultaPanel, "Selecciona una clase");
                return;
            }

            Long idClase = ((Number) consultaPanel.tablaClases.getValueAt(row, 0)).longValue();
            int r = JOptionPane.showConfirmDialog(consultaPanel, "¿Eliminar clase #" + idClase + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (r == JOptionPane.YES_OPTION) {
                dao.eliminar(idClase);
                cargarTabla();
            }
        });

        consultaPanel.btnEditar.addActionListener(e -> {
            int row = consultaPanel.tablaClases.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(consultaPanel, "Selecciona una clase");
                return;
            }

            Long idClase = ((Number) consultaPanel.tablaClases.getValueAt(row, 0)).longValue();
            Clase clase = dao.buscarPorId(idClase);
            if (clase == null) {
                JOptionPane.showMessageDialog(consultaPanel, "Clase no encontrada");
                return;
            }

            // Campos editables
            JTextField tfFecha = new JTextField(clase.getFecha().toString());
            JTextField tfHora = new JTextField(clase.getHora().toString());

            JPanel panel = new JPanel();
            panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
            panel.add(new JLabel("Fecha (YYYY-MM-DD):")); panel.add(tfFecha);
            panel.add(new JLabel("Hora (HH:mm):")); panel.add(tfHora);

            int res = JOptionPane.showConfirmDialog(consultaPanel, panel,
                    "Editar Clase #" + idClase, JOptionPane.OK_CANCEL_OPTION);

            if (res == JOptionPane.OK_OPTION) {
                try {
                    LocalDate fecha = LocalDate.parse(tfFecha.getText().trim());
                    LocalTime hora = LocalTime.parse(tfHora.getText().trim());

                    clase.setFecha(fecha);
                    clase.setHora(hora);

                    dao.actualizar(clase);
                    cargarTabla();
                    JOptionPane.showMessageDialog(consultaPanel, "Clase actualizada");
                } catch (DateTimeParseException ex) {
                    JOptionPane.showMessageDialog(consultaPanel, "Formato de fecha u hora inválido");
                }
            }
        });
    }

    private void cargarTabla() {
        List<Clase> lista = dao.listar();

        DefaultTableModel model = new DefaultTableModel(
                new Object[]{"ID", "DNI Alumno", "DNI Profesor", "Fecha", "Hora", "Tipo Clase"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false; // ninguna celda editable
            }
        };

        for (Clase c : lista) {
            model.addRow(new Object[]{
                    c.getId(),
                    c.getAlumno().getDni(),
                    c.getProfesor().getDni(),
                    c.getFecha(),
                    c.getHora(),
                    c.gettClase().name()
            });
        }

        consultaPanel.tablaClases.setModel(model);
    }

}
