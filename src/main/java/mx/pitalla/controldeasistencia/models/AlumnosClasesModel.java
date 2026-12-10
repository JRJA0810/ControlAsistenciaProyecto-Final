package mx.pitalla.controldeasistencia.models;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import mx.pitallacontroldeasistencia.entities.AlumnosClases;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

public class AlumnosClasesModel {
    private final QueryRunner runner = new QueryRunner();

    public List<AlumnosClases> listar() {
        String sql = "SELECT * FROM alumnos_clases";
       try (Connection con = ConexionDB.getConnection()){
            return runner.query(con, sql, new BeanListHandler<>(AlumnosClases.class));
        }catch(SQLException e){
            System.err.println("Error al listar alumnos en clases:" + e.getMessage());
            return null;
        
       }
    }
    
    public boolean insertar(AlumnosClases alumnosclases) {
    String sql = "INSERT INTO alumnos_clases (alumno_id, clase_id, calificacion_final, estado, estado_pago) "
               + "VALUES (?, ?, ?, ?, ?)";
    try (Connection con = ConexionDB.getConnection()) {
        int filas = runner.update(con, sql,
                alumnosclases.getAlumno_id(),
                alumnosclases.getClase_id(),
                alumnosclases.getCalificacion_final(),
                alumnosclases.getEstado(),
                alumnosclases.getEstado_pago());
        return filas > 0;
    } catch (SQLException e) {
        System.err.println("Error al insertar alumno en clase: " + e.getMessage());
        return false;
    }
}

    public AlumnosClases obtenerPorId(int id) {
        String sql = "SELECT * FROM alumnos_clases where id=?";
        try (Connection con = ConexionDB.getConnection()){
            return runner.query(con,sql, new BeanHandler<>(AlumnosClases.class),id);
        }catch(SQLException e){
            System.err.println("Error al obtener alumno en clase: " + e.getMessage());
            return null;
        }
    }

    public boolean actualizar(AlumnosClases alumnosclases) {
    String sql = "UPDATE alumnos_clases SET alumno_id = ?, clase_id = ?, calificacion_final = ?, "
               + "estado = ?, estado_pago = ? WHERE id = ?";
    try (Connection con = ConexionDB.getConnection()) {
        int filas = runner.update(con, sql,
                alumnosclases.getAlumno_id(),
                alumnosclases.getClase_id(),
                alumnosclases.getCalificacion_final(),
                alumnosclases.getEstado(),
                alumnosclases.getEstado_pago(),
                alumnosclases.getId());
        return filas > 0;
    } catch (SQLException e) {
        System.err.println("Error al actualizar alumno en clase: " + e.getMessage());
        return false;
    }
}


    public boolean eliminar(int id) {
        String sql = "DELETE FROM alumnos_clases WHERE id = ?";
        try (Connection con = ConexionDB.getConnection()) {
            int filas = runner.update(con, sql, id);
            return filas > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar alumno en clase: " + e.getMessage());
            return false;
        }
    }

    private static String vacioANull(String s) {
        return (s == null || s.trim().isEmpty()) ? null : s.trim();
    }
}