package mx.pitalla.controldeasistencia.models;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import mx.pitallacontroldeasistencia.entities.Materia;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

public class MateriaModel {
    
    private final QueryRunner runner = new QueryRunner();
            
    public List<Materia> listar(){
        String sql = "SELECT m.*, c.id AS carrera_id_ref, c.nombre AS carrera_nombre, c.campus AS carrera_campus, c.telefono AS carrera_telefono FROM materias m LEFT JOIN carreras c ON m.carrera_id=c.id";
        try (Connection con = ConexionDB.getConnection()){
            java.util.List<Materia> filas = runner.query(con, sql, new BeanListHandler<>(Materia.class));
            for (Materia ma : filas) {
                // La relación se completa por consulta independiente para mantener el bean sencillo.
                if (ma.getCarrera() == null) {
                    String carreraSql = "SELECT c.id,c.nombre,c.campus,c.telefono FROM carreras c JOIN materias m ON m.carrera_id=c.id WHERE m.id=?";
                    ma.setCarrera(runner.query(con, carreraSql, new BeanHandler<>(mx.pitallacontroldeasistencia.entities.Carrera.class), ma.getId()));
                }
            }
            return filas;
        }catch(SQLException e){
            System.err.println("Error al listar materias:" + e.getMessage());
            return null;
        }
    }
    
    public boolean insertar(Materia materia){
        String sql = "INSERT INTO materias (nombre, carrera_id, clave_materia, creditos, horas_semana, semestre) values(?, ?, ?, ?, ?, ?)";
        try (Connection con = ConexionDB.getConnection()){
            int filas = runner.update(con, sql, materia.getNombre(),
                    materia.getCarrera().getId(), materia.getClaveMateria(),
                    materia.getCreditos(),materia.getHoras_semana(), 
                    materia.getSemestre());
            return filas > 0;
        }catch(SQLException e){
            System.err.println("Error al listar materias:" + e.getMessage());
            return false;
        }
    }
    
    public Materia obtenerPorId(int id){
        List<Materia> lista = listar();
        if (lista == null) return null;
        for (Materia m : lista) if (m.getId() == id) return m;
        return null;
    }

    public boolean actualizar(Materia materia){
        String sql = "UPDATE materias SET nombre = ?, carrera_id = ?, clave_materia = ?, creditos = ?, "
                + "horas_semana = ?, semestre = ? WHERE id = ?";
        try (Connection con = ConexionDB.getConnection()) {
            int filas = runner.update(con, sql, materia.getNombre(), materia.getCarrera().getId(),
                    materia.getClaveMateria(), materia.getCreditos(),
                    materia.getHoras_semana(), materia.getSemestre(), materia.getId());
            return filas > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar materia: " + e.getMessage());
            return false;
        }
    }
    
    public boolean eliminar(int id){
        String sql = "DELETE FROM materias where id = ?";
        try (Connection con = ConexionDB.getConnection()){
            int filas = runner.update(con, sql, id);
            return filas > 0;
        }catch(SQLException e){
            System.err.println("Error al listar materias:" + e.getMessage());
            return false;
        }
    }
}
