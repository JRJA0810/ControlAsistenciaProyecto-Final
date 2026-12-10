package mx.pitalla.controldeasistencia.models;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/** Utilidades JDBC compartidas por todos los modelos. */
public final class Db {

    private Db() {}

    @FunctionalInterface
    public interface Mapper<T> {
        T map(ResultSet rs) throws SQLException;
    }

    public static class DbException extends RuntimeException {
        public DbException(String mensaje, Throwable causa) {
            super(mensaje, causa);
        }
    }

    public static <T> ArrayList<T> consultar(String sql, Mapper<T> mapper, Object... params) {
        try (Connection con = ConexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            bind(ps, params);
            try (ResultSet rs = ps.executeQuery()) {
                ArrayList<T> lista = new ArrayList<>();
                while (rs.next()) {
                    lista.add(mapper.map(rs));
                }
                return lista;
            }
        } catch (SQLException e) {
            throw traducir(e);
        }
    }

    public static <T> T uno(String sql, Mapper<T> mapper, Object... params) {
        List<T> lista = consultar(sql, mapper, params);
        return lista.isEmpty() ? null : lista.get(0);
    }

    /** INSERT / UPDATE / DELETE. Devuelve las filas afectadas. */
    public static int ejecutar(String sql, Object... params) {
        try (Connection con = ConexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.NO_GENERATED_KEYS)) {
            bind(ps, params);
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw traducir(e);
        }
    }

    private static void bind(PreparedStatement ps, Object[] params) throws SQLException {
        for (int i = 0; i < params.length; i++) {
            ps.setObject(i + 1, params[i]);
        }
    }

    private static DbException traducir(SQLException e) {
        if (e instanceof SQLIntegrityConstraintViolationException) {
            return new DbException("La operacion viola una restriccion: el registro esta "
                    + "relacionado con otros datos, esta repetido o falta un dato obligatorio.", e);
        }
        return new DbException("Error de base de datos: " + e.getMessage(), e);
    }

    public static LocalTime hora(ResultSet rs, String col) throws SQLException {
        java.sql.Time t = rs.getTime(col);
        return t == null ? null : t.toLocalTime();
    }

    public static LocalDate fecha(ResultSet rs, String col) throws SQLException {
        java.sql.Date d = rs.getDate(col);
        return d == null ? null : d.toLocalDate();
    }
}
