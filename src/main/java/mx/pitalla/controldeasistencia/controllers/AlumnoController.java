package mx.pitalla.controldeasistencia.controllers;

import java.util.List;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import mx.pitalla.controldeasistencia.models.AlumnoModel;
import mx.pitallacontroldeasistencia.entities.Alumno;

public class AlumnoController {

    AlumnoModel alumnoModel;

    public AlumnoController() {
        this.alumnoModel = new AlumnoModel();
    }

    public void llenarTabla(JTable tabla) {

        List<Alumno> alumnos = alumnoModel.listar();

        DefaultTableModel datosTabla = new DefaultTableModel();

        datosTabla.addColumn("ID");
        datosTabla.addColumn("Carrera");
        datosTabla.addColumn("ITSON ID");
        datosTabla.addColumn("Nombre");
        datosTabla.addColumn("Fecha de nacimiento");
        datosTabla.addColumn("Teléfono");
        datosTabla.addColumn("Correo");
        datosTabla.addColumn("Semestre");
        datosTabla.addColumn("Adeudo");
        datosTabla.addColumn("Becado");
        datosTabla.addColumn("Fecha de creación");

        if (alumnos != null) {
            for (Alumno a : alumnos) {

                datosTabla.addRow(new Object[]{
                    a.getId(),
                    a.getCarrera(),
                    a.getItson_id(),
                    a.getNombre(),
                    a.getFecha_nacimiento(),
                    a.getTelefono(),
                    a.getCorreo(),
                    a.getSemestre(),
                    a.getAdeudo(),
                    a.isBecado(),
                    a.getCreated_at()
                });
            }
        }

        tabla.setModel(datosTabla);
    }

    public boolean insertar(Alumno alumno) {
        return alumnoModel.insertar(alumno);
    }

    public boolean eliminar(int id) {
        return alumnoModel.eliminar(id);
    }

    public Alumno obtenerPorId(int id) {
        return alumnoModel.obtenerPorId(id);
    }

    public boolean actualizar(Alumno alumno) {
        return alumnoModel.actualizar(alumno);
    }

    public List<Alumno> listar() {
        return alumnoModel.listar();
    }
}