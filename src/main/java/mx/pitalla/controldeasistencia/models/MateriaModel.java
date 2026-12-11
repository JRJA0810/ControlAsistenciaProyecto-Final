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
            
    public List<Materia> listar() {
    String sql = "SELECT m.id, m.nombre, m.clave_materia, m.creditos, m.horas_semana, m.semestre, "
            + "c.id AS carrera_id_ref, c.nombre AS carrera_nombre, c.campus AS carrera_campus, c.telefono AS carrera_telefono "
            + "FROM materias m LEFT JOIN carreras c ON m.carrera_id = c.id ORDER BY m.id";
    List<Materia> lista = new java.util.ArrayList<>();
    try (Connection con = ConexionDB.getConnection();
         java.sql.PreparedStatement ps = con.prepareStatement(sql);
         java.sql.ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
            Materia m = new Materia();
            m.setId(rs.getInt("id"));
            m.setNombre(rs.getString("nombre"));
            m.setClaveMateria(rs.getString("clave_materia"));
            m.setCreditos(rs.getInt("creditos"));
            m.setHoras_semana(rs.getInt("horas_semana"));
            m.setSemestre(rs.getInt("semestre"));

            mx.pitallacontroldeasistencia.entities.Carrera c =
                    new mx.pitallacontroldeasistencia.entities.Carrera();
            c.setId(rs.getInt("carrera_id_ref"));
            c.setNombre(rs.getString("carrera_nombre"));
            c.setCampus(rs.getString("carrera_campus"));
            c.setTelefono(rs.getString("carrera_telefono"));
            m.setCarrera(c);

            lista.add(m);
        }
        return lista;
    } catch (SQLException e) {
        System.err.println("Error al listar materias: " + e.getMessage());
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
    
    public boolean eliminar(int id) {
    Connection con = null;
    try {
        con = ConexionDB.getConnection();
        con.setAutoCommit(false);

        runner.update(con,
                "DELETE FROM alumnos_clases WHERE clase_id IN (SELECT id FROM clases WHERE materia_id = ?)",
                id);
        runner.update(con, "DELETE FROM clases WHERE materia_id = ?", id);
        int filas = runner.update(con, "DELETE FROM materias WHERE id = ?", id);

        con.commit();
        return filas > 0;
    } catch (SQLException e) {
        if (con != null) {
            try {
                con.rollback();
            } catch (SQLException ex) {
                System.err.println("Error al revertir eliminación de materia: " + ex.getMessage());
            }
        }
        System.err.println("Error al eliminar materia: " + e.getMessage());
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
