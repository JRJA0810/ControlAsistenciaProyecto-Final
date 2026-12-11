package mx.pitalla.controldeasistencia.controllers;

import java.util.List;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import mx.pitalla.controldeasistencia.models.MateriaModel;
import mx.pitallacontroldeasistencia.entities.Materia;
    
public class MateriaController{
    MateriaModel materiaModel;

    public MateriaController() {
        this.materiaModel = new MateriaModel();
    }
  
    public void llenarTabla(JTable tabla){
        List<Materia> materias = materiaModel.listar();
        
        DefaultTableModel datosTabla = new DefaultTableModel();
        datosTabla.addColumn("ID");
        datosTabla.addColumn("Nombre");
        datosTabla.addColumn("Carrera");
        datosTabla.addColumn("Clave Materia");
        datosTabla.addColumn("Créditos");
        datosTabla.addColumn("Horas Semana");
        datosTabla.addColumn("Semestre");
        
        if(materias != null){
            for(Materia ma: materias){
                datosTabla.addRow(new Object[]{
                    ma.getId(),
                    ma.getNombre(),
                    ma.getCarrera() == null ? "" : ma.getCarrera().getNombre(),
                    ma.getClaveMateria() == null ? "" : ma.getClaveMateria(),
                    ma.getCreditos(),
                    ma.getHoras_semana(),
                    ma.getSemestre()
                });

            }
        }
        tabla.setModel(datosTabla);
    
    }    
    
    public boolean insertar(Materia materia){
        return materiaModel.insertar(materia);
    }
   
    public boolean eliminar(int id){ return materiaModel.eliminar(id); }
    public boolean actualizar(Materia materia){ return materiaModel.actualizar(materia); }
    public Materia obtenerPorId(int id){ return materiaModel.obtenerPorId(id); }
    public List<Materia> listar(){ return materiaModel.listar(); }
}