package mx.pitalla.controldeasistencia.controllers;

import java.util.List;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import mx.pitalla.controldeasistencia.models.MaestroModel;
import mx.pitallacontroldeasistencia.entities.Maestro;

public class MaestroController {

    MaestroModel maestroModel;

    public MaestroController() {
        this.maestroModel = new MaestroModel();
    }

    public void llenarTabla(JTable tabla) {

        List<Maestro> maestros = maestroModel.listar();

        DefaultTableModel datosTabla = new DefaultTableModel();

        datosTabla.addColumn("ID");
        datosTabla.addColumn("Carrera");
        datosTabla.addColumn("ITSON ID");
        datosTabla.addColumn("Nombre");
        datosTabla.addColumn("Correo");
        datosTabla.addColumn("Teléfono");
        datosTabla.addColumn("RFC");

        if (maestros != null) {
            for (Maestro m : maestros) {

                datosTabla.addRow(new Object[]{
                    m.getId(),
                    m.getCarrera(),
                    m.getItson_id(),
                    m.getNombre(),
                    m.getCorreo(),
                    m.getTelefono(),
                    m.getRfc()
                });
            }
        }

        tabla.setModel(datosTabla);
    }

    public boolean insertar(Maestro maestro) {
        return maestroModel.insertar(maestro);
    }

    public boolean eliminar(int id) {
        return maestroModel.eliminar(id);
    }

    public Maestro obtenerPorId(int id) {
        return maestroModel.obtenerPorId(id);
    }

    public boolean actualizar(Maestro maestro) {
        return maestroModel.actualizar(maestro);
    }

    public List<Maestro> listar() {
        return maestroModel.listar();
    }
}