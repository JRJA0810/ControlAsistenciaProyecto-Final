package mx.pitalla.controldeasistencia.models;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import mx.pitallacontroldeasistencia.entities.Carrera;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

public class CarreraModel {
    
    private final QueryRunner runner = new QueryRunner();
            
    public List<Carrera> listar(){
        String sql = "SELECT * FROM carreras";
        try (Connection con = ConexionDB.getConnection()){
            return runner.query(con, sql, new BeanListHandler<>(Carrera.class));
        }catch(SQLException e){
            System.err.println("Error al listar carreras:" + e.getMessage());
            return null;
        }
    }
    
    public boolean insertar(Carrera carrera){
        String sql ="INSERT INTO carreras (nombre, campus, telefono) values(?,?,?)";
            try( Connection con = ConexionDB.getConnection() ){
              int filas = runner.update(con,sql,carrera.getNombre(),
                      carrera.getCampus(),carrera.getTelefono());
            return filas >0;
        }catch(SQLException e){
            System.err.println("Error al listar carreras: "+e.getMessage());
            return false;
        } 
    }
    
    public Carrera obtenerPorId(int id){
        String sql= "SELECT * FROM carreras where id=?";
        try (Connection con = ConexionDB.getConnection()){
            return runner.query(con,sql, new BeanHandler<>(Carrera.class),id);
        }catch(SQLException e){
            System.err.println("Error al listar carreras: "+e.getMessage());
            return null;
        }
    }
    
    public boolean actualizar(Carrera carrera){
        String sql ="UPDATE carreras set nombre = ?, campus = ?, telefono = ? where id = ?";
        try( Connection con = ConexionDB.getConnection() ){
          int filas = runner.update(con,sql,carrera.getNombre(),
                  carrera.getCampus(),carrera.getTelefono(),carrera.getId());
        return filas >0;
        }catch(SQLException e){
        System.err.println("Error al listar carreras: "+e.getMessage());
        return false;
        }
    }
    
    public boolean eliminar(int id) {
    Connection con = null;
    try {
        con = ConexionDB.getConnection();
        con.setAutoCommit(false);

        runner.update(con,
                "DELETE FROM calificaciones WHERE alumno_id IN (SELECT id FROM alumnos WHERE carrera_id = ?)",
                id);
        runner.update(con,
                "DELETE FROM alumnos_clases WHERE alumno_id IN (SELECT id FROM alumnos WHERE carrera_id = ?)",
                id);
        runner.update(con,
                "DELETE FROM alumnos_clases WHERE clase_id IN (SELECT id FROM clases WHERE maestro_id IN (SELECT id FROM maestros WHERE carrera_id = ?))",
                id);
        runner.update(con,
                "DELETE FROM clases WHERE maestro_id IN (SELECT id FROM maestros WHERE carrera_id = ?)",
                id);
        runner.update(con, "DELETE FROM alumnos WHERE carrera_id = ?", id);
        runner.update(con, "DELETE FROM maestros WHERE carrera_id = ?", id);
        int filas = runner.update(con, "DELETE FROM carreras WHERE id = ?", id);

        con.commit();
        return filas > 0;
    } catch (SQLException e) {
        if (con != null) {
            try {
                con.rollback();
            } catch (SQLException ex) {
                System.err.println("Error al revertir eliminación de carrera: " + ex.getMessage());
            }
        }
        System.err.println("Error al eliminar carrera: " + e.getMessage());
        return false;
    } finally {
        if (con != null) {
            try {
                con.setAutoCommit(true);
                con.close();
            } catch (SQLException ex) {
                System.err.println("Error al cerrar conexión: " + ex.getMessage());
            }
        }
    }
    }

}