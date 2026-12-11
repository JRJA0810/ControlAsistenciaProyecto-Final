package mx.pitalla.controldeasistencia.controllers;

import java.util.List;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import mx.pitalla.controldeasistencia.models.ClaseModel;
import mx.pitallacontroldeasistencia.entities.Clase;

public class ClaseController {

    ClaseModel claseModel;

    public ClaseController() {
        this.claseModel = new ClaseModel();
    }

    public void llenarTabla(JTable tabla) {

        List<Clase> clases = claseModel.listar();

        DefaultTableModel datosTabla = new DefaultTableModel();

        datosTabla.addColumn("ID");
        datosTabla.addColumn("Materia");
        datosTabla.addColumn("Maestro");
        datosTabla.addColumn("Horario");
        datosTabla.addColumn("Número de aula");
        datosTabla.addColumn("Días de semana");
        datosTabla.addColumn("Costo");
        datosTabla.addColumn("Ciclo escolar");
        datosTabla.addColumn("Modalidad");

        if (clases != null) {
            for (Clase c : clases) {

                datosTabla.addRow(new Object[]{
                    c.getId(),
                    c.getMateria() == null ? "" : c.getMateria().getNombre(),
                    c.getMaestro() == null ? "" : c.getMaestro().getNombre(),
                    c.getHorario(),
                    c.getNumeroAula(),
                    c.getDiasSemana(),
                    c.getCosto(),
                    c.getCicloEscolar(),
                    c.getModalidad() == null ? "" : c.getModalidad()
                });
            }
        }

        tabla.setModel(datosTabla);
    }

    public boolean insertar(Clase clase) {
        return claseModel.insertar(clase);
    }

    public boolean eliminar(int id) {
        return claseModel.eliminar(id);
    }

    public Clase obtenerPorId(int id) {
        return claseModel.obtenerPorId(id);
    }

    public boolean actualizar(Clase clase) {
        return claseModel.actualizar(clase);
    }

    public List<Clase> listar() {
        return claseModel.listar();
    }
}