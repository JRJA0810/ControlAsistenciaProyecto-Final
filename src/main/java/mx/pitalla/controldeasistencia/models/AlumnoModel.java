package mx.pitalla.controldeasistencia.models;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import mx.pitallacontroldeasistencia.entities.Alumno;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

public class AlumnoModel {
    
    private final QueryRunner runner = new QueryRunner();

    public List<Alumno> listar() {
        String sql = "SELECT a.*, c.id AS carrera_id_ref, c.nombre AS carrera_nombre, c.campus AS carrera_campus, c.telefono AS carrera_telefono FROM alumnos a LEFT JOIN carreras c ON a.carrera_id=c.id ORDER BY a.id";
        try (Connection con = ConexionDB.getConnection(); java.sql.PreparedStatement ps = con.prepareStatement(sql); java.sql.ResultSet rs = ps.executeQuery()) {
            java.util.ArrayList<Alumno> lista = new java.util.ArrayList<>();
            while (rs.next()) {
                Alumno a = new Alumno(); a.setId(rs.getInt("id")); a.setItson_id(rs.getString("itson_id"));
                a.setNombre(rs.getString("nombre")); a.setFecha_nacimiento(rs.getString("fecha_nacimiento"));
                a.setTelefono(rs.getString("telefono")); a.setCorreo(rs.getString("correo"));
                a.setSemestre(rs.getInt("semestre")); a.setAdeudo(rs.getDouble("adeudo"));
                a.setBecado(rs.getBoolean("becado")); a.setCreated_at(rs.getString("created_at"));
                mx.pitallacontroldeasistencia.entities.Carrera c = new mx.pitallacontroldeasistencia.entities.Carrera();
                c.setId(rs.getInt("carrera_id_ref")); c.setNombre(rs.getString("carrera_nombre"));
                c.setCampus(rs.getString("carrera_campus")); c.setTelefono(rs.getString("carrera_telefono"));
                a.setCarrera(c); lista.add(a);
            }
            return lista;
        } catch (SQLException e) { System.err.println("Error al listar alumnos: " + e.getMessage()); return null; }
    }

    public boolean insertar(Alumno alumno) {
        String sql = "INSERT INTO alumnos (carrera_id, itson_id, nombre, fecha_nacimiento, telefono, "
                + "correo, semestre, adeudo, becado, password) VALUES (?,?,?,?,?,?,?,?,?,SHA2(?,256))";
        try (Connection con = ConexionDB.getConnection()) {
            int filas = runner.update(con, sql,
                    alumno.getCarrera().getId(), alumno.getItson_id(), alumno.getNombre(),
                    vacioANull(alumno.getFecha_nacimiento()), alumno.getTelefono(), alumno.getCorreo(),
                    alumno.getSemestre(), alumno.getAdeudo(), alumno.isBecado(),
                    alumno.getPassword());
            return filas > 0;
        } catch (SQLException e) {
            System.err.println("Error al insertar alumno: " + e.getMessage());
            return false;
        }
    }

    public Alumno autenticar(String itsonId, String password) {
        String sql = "SELECT a.*, c.id AS carrera_id_ref, c.nombre AS carrera_nombre, c.campus AS carrera_campus, c.telefono AS carrera_telefono "
                + "FROM alumnos a LEFT JOIN carreras c ON a.carrera_id = c.id "
                + "WHERE a.itson_id = ? AND a.password = SHA2(?,256)";
        try (Connection con = ConexionDB.getConnection();
             java.sql.PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, itsonId); ps.setString(2, password);
            try (java.sql.ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                Alumno a = new Alumno(); a.setId(rs.getInt("id")); a.setItson_id(rs.getString("itson_id"));
                a.setNombre(rs.getString("nombre")); a.setFecha_nacimiento(rs.getString("fecha_nacimiento"));
                a.setTelefono(rs.getString("telefono")); a.setCorreo(rs.getString("correo"));
                a.setSemestre(rs.getInt("semestre")); a.setAdeudo(rs.getDouble("adeudo"));
                a.setBecado(rs.getBoolean("becado")); a.setCreated_at(rs.getString("created_at"));
                mx.pitallacontroldeasistencia.entities.Carrera c = new mx.pitallacontroldeasistencia.entities.Carrera();
                c.setId(rs.getInt("carrera_id_ref")); c.setNombre(rs.getString("carrera_nombre"));
                c.setCampus(rs.getString("carrera_campus")); c.setTelefono(rs.getString("carrera_telefono"));
                a.setCarrera(c); return a;
            }
        } catch (SQLException e) { System.err.println("Error al autenticar alumno: " + e.getMessage()); return null; }
    }

    public Alumno obtenerPorId(int id) {
        List<Alumno> lista = listar(); if (lista == null) return null;
        for (Alumno a : lista) if (a.getId() == id) return a;
        return null;
    }

    public boolean actualizar(Alumno alumno) {
        boolean cambiaPass = alumno.getPassword() != null && !alumno.getPassword().trim().isEmpty();
        String sql = cambiaPass
                ? "UPDATE alumnos SET carrera_id = ?, itson_id = ?, nombre = ?, fecha_nacimiento = ?, "
                  + "telefono = ?, correo = ?, semestre = ?, adeudo = ?, becado = ?, password = SHA2(?,256) WHERE id = ?"
                : "UPDATE alumnos SET carrera_id = ?, itson_id = ?, nombre = ?, fecha_nacimiento = ?, "
                  + "telefono = ?, correo = ?, semestre = ?, adeudo = ?, becado = ? WHERE id = ?";
        try (Connection con = ConexionDB.getConnection()) {
            int filas = cambiaPass
                    ? runner.update(con, sql,
                        alumno.getCarrera().getId(), alumno.getItson_id(), alumno.getNombre(),
                        vacioANull(alumno.getFecha_nacimiento()), alumno.getTelefono(), alumno.getCorreo(),
                        alumno.getSemestre(), alumno.getAdeudo(), alumno.isBecado(),
                        alumno.getPassword(), alumno.getId())
                    : runner.update(con, sql,
                        alumno.getCarrera().getId(), alumno.getItson_id(), alumno.getNombre(),
                        vacioANull(alumno.getFecha_nacimiento()), alumno.getTelefono(), alumno.getCorreo(),
                        alumno.getSemestre(), alumno.getAdeudo(), alumno.isBecado(),
                        alumno.getId());
            return filas > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar alumno: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int id) {
    Connection con = null;
    try {
        con = ConexionDB.getConnection();
        con.setAutoCommit(false);

        runner.update(con, "DELETE FROM calificaciones WHERE alumno_id = ?", id);
        runner.update(con, "DELETE FROM alumnos_clases WHERE alumno_id = ?", id);
        int filas = runner.update(con, "DELETE FROM alumnos WHERE id = ?", id);

        con.commit();
        return filas > 0;
    } catch (SQLException e) {
        if (con != null) {
            try {
                con.rollback();
            } catch (SQLException ex) {
                System.err.println("Error al revertir eliminación: " + ex.getMessage());
            }
        }
        System.err.println("Error al eliminar alumno: " + e.getMessage());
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


    private static String vacioANull(String s) {
        return (s == null || s.trim().isEmpty()) ? null : s.trim();
    }
}
