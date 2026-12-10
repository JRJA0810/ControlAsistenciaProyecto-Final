package mx.pitalla.controldeasistencia.models;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import mx.pitallacontroldeasistencia.entities.Maestro;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

public class MaestroModel {
    
    private final QueryRunner runner = new QueryRunner();

    public List<Maestro> listar() {
        String sql = "SELECT ma.*, c.id AS carrera_id_ref, c.nombre AS carrera_nombre, c.campus AS carrera_campus, c.telefono AS carrera_telefono "
                + "FROM maestros ma LEFT JOIN carreras c ON ma.carrera_id = c.id ORDER BY ma.id";
        try (Connection con = ConexionDB.getConnection();
             java.sql.PreparedStatement ps = con.prepareStatement(sql);
             java.sql.ResultSet rs = ps.executeQuery()) {
            java.util.ArrayList<Maestro> lista = new java.util.ArrayList<>();
            while (rs.next()) {
                Maestro m = new Maestro();
                m.setId(rs.getInt("id")); m.setItson_id(rs.getString("itson_id"));
                m.setNombre(rs.getString("nombre")); m.setCorreo(rs.getString("correo"));
                m.setTelefono(rs.getString("telefono")); m.setRfc(rs.getString("rfc"));
                mx.pitallacontroldeasistencia.entities.Carrera c = new mx.pitallacontroldeasistencia.entities.Carrera();
                c.setId(rs.getInt("carrera_id_ref")); c.setNombre(rs.getString("carrera_nombre"));
                c.setCampus(rs.getString("carrera_campus")); c.setTelefono(rs.getString("carrera_telefono"));
                m.setCarrera(c); lista.add(m);
            }
            return lista;
        } catch (SQLException e) {
            System.err.println("Error al listar maestros: " + e.getMessage());
            return null;
        }
    }

    public boolean insertar(Maestro maestro) {
        String sql = "INSERT INTO maestros (carrera_id, itson_id, nombre, correo, telefono, rfc, password) "
                + "VALUES (?,?,?,?,?,?,SHA2(?,256))";
        try (Connection con = ConexionDB.getConnection()) {
            int filas = runner.update(con, sql,
                    maestro.getCarrera().getId(), maestro.getItson_id(), maestro.getNombre(),
                    maestro.getCorreo(), maestro.getTelefono(), maestro.getRfc(), 
                    maestro.getPassword());
            return filas > 0;
        } catch (SQLException e) {
            System.err.println("Error al insertar maestro: " + e.getMessage());
            return false;
        }
    }

    public Maestro obtenerPorId(int id) {
        List<Maestro> lista = listar();
        if (lista == null) return null;
        for (Maestro m : lista) if (m.getId() == id) return m;
        return null;
    }

    public boolean actualizar(Maestro maestro) {
        String sql = "UPDATE maestros SET carrera_id = ?, itson_id = ?, nombre = ?, correo = ?, "
                + "telefono = ?, rfc = ? WHERE id = ?";
        try (Connection con = ConexionDB.getConnection()) {
            int filas = runner.update(con, sql,
                    maestro.getCarrera().getId(), maestro.getItson_id(), maestro.getNombre(),
                    maestro.getCorreo(), maestro.getTelefono(), maestro.getRfc(), maestro.getId());
            if (maestro.getPassword() != null && !maestro.getPassword().isEmpty()) {
                runner.update(con, "UPDATE maestros SET password = SHA2(?,256) WHERE id = ?",
                        maestro.getPassword(), maestro.getId());
            }
            return filas > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar maestro: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM maestros WHERE id = ?";
        try (Connection con = ConexionDB.getConnection()) {
            int filas = runner.update(con, sql, id);
            return filas > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar maestro: " + e.getMessage());
            return false;
        }
    }

    private static String vacioANull(String s) {
        return (s == null || s.trim().isEmpty()) ? null : s.trim();
    }
}
