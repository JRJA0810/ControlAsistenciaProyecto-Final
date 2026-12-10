package mx.pitalla.controldeasistencia.controllers;

import java.util.List;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import mx.pitalla.controldeasistencia.models.CarreraModel;
import mx.pitallacontroldeasistencia.entities.Carrera;
    
public class CarreraController{
    CarreraModel carreraModel;

    public CarreraController() {
        this.carreraModel = new CarreraModel();
    }
  
    public void llenarTabla(JTable tabla){
        List<Carrera> carreras = carreraModel.listar();
        
        DefaultTableModel datosTabla = new DefaultTableModel();
        datosTabla.addColumn("ID");
        datosTabla.addColumn("Nombre");
        datosTabla.addColumn("Campus");
        datosTabla.addColumn("Teléfono");
        
        if(carreras != null){
            for(Carrera c: carreras){
                datosTabla.addRow(new Object[]{
                    c.getId(),
                    c.getNombre(),
                    c.getCampus(),
                    c.getTelefono()
                    }
                );
            }
        }
        tabla.setModel(datosTabla);
    
    }    
    
    public boolean insertar(Carrera carrera){
        return carreraModel.insertar(carrera);
    }
   
    public boolean eliminar(int id){
        return carreraModel.eliminar(id);
    }
    
    public Carrera obtenerPorId(int id){
        return carreraModel.obtenerPorId(id);
    }
   
    public boolean actualizar(Carrera carrera){
        return carreraModel.actualizar(carrera);
    }
    
    public List<Carrera>  listar(){  
       return  carreraModel.listar();
    }
}