package mx.pitalla.controldeasistencia.models;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import mx.pitallacontroldeasistencia.entities.Asistencia;

public class AsistenciaModel {

    public enum ResultadoJustificar { ACTUALIZADA, CREADA, YA_ASISTIO, YA_JUSTIFICADA }

    private static final String SELECT =
            "SELECT id, clase_id, alumno_id, fecha, hora_entrada, hora_salida, estatus, "
            + "motivo_justificacion FROM asistencias ";

    private static Asistencia mapear(ResultSet rs) throws SQLException {
        Asistencia a = new Asistencia();
        a.setId(rs.getInt("id"));
        a.setClaseId(rs.getInt("clase_id"));
        a.setAlumnoId(rs.getInt("alumno_id"));
        a.setFecha(Db.fecha(rs, "fecha"));
        a.setHoraEntrada(Db.hora(rs, "hora_entrada"));
        a.setHoraSalida(Db.hora(rs, "hora_salida"));
        a.setEstatus(rs.getString("estatus"));
        a.setMotivoJustificacion(rs.getString("motivo_justificacion"));
        return a;
    }

    public Asistencia buscar(int claseId, int alumnoId, LocalDate fecha) {
        return Db.uno(SELECT + "WHERE clase_id = ? AND alumno_id = ? AND fecha = ?",
                AsistenciaModel::mapear, claseId, alumnoId, fecha);
    }

    /** Historial de una clase para un alumno (se guarda en un ArrayList). */
    public ArrayList<Asistencia> historial(int claseId, int alumnoId) {
        return Db.consultar(SELECT + "WHERE clase_id = ? AND alumno_id = ? ORDER BY fecha DESC",
                AsistenciaModel::mapear, claseId, alumnoId);
    }

    public void registrarEntrada(int claseId, int alumnoId, LocalDate fecha, LocalTime hora) {
        Db.ejecutar("INSERT INTO asistencias (clase_id, alumno_id, fecha, hora_entrada, estatus) "
                + "VALUES (?, ?, ?, ?, 'Asistencia') "
                + "ON DUPLICATE KEY UPDATE hora_entrada = VALUES(hora_entrada), estatus = 'Asistencia'",
                claseId, alumnoId, fecha, hora);
    }

    public void registrarSalida(int claseId, int alumnoId, LocalDate fecha, LocalTime hora) {
        Db.ejecutar("UPDATE asistencias SET hora_salida = ? "
                + "WHERE clase_id = ? AND alumno_id = ? AND fecha = ?",
                hora, claseId, alumnoId, fecha);
    }

    /** Crea el registro de falta si todavia no existe uno para esa clase y fecha. */
    public void insertarFaltaSiNoExiste(int claseId, int alumnoId, LocalDate fecha) {
        Db.ejecutar("INSERT IGNORE INTO asistencias (clase_id, alumno_id, fecha, estatus) "
                + "VALUES (?, ?, ?, 'Falta')", claseId, alumnoId, fecha);
    }

    /** Actualiza el estatus del registro a Justificada y guarda el motivo. */
    public ResultadoJustificar justificar(int claseId, int alumnoId, LocalDate fecha, String motivo) {
        Asistencia existente = buscar(claseId, alumnoId, fecha);
        if (existente == null) {
            Db.ejecutar("INSERT INTO asistencias (clase_id, alumno_id, fecha, estatus, "
                    + "motivo_justificacion) VALUES (?, ?, ?, 'Justificada', ?)",
                    claseId, alumnoId, fecha, motivo);
            return ResultadoJustificar.CREADA;
        }
        if (Asistencia.ASISTENCIA.equals(existente.getEstatus())) {
            return ResultadoJustificar.YA_ASISTIO;
        }
        if (Asistencia.JUSTIFICADA.equals(existente.getEstatus())) {
            return ResultadoJustificar.YA_JUSTIFICADA;
        }
        Db.ejecutar("UPDATE asistencias SET estatus = 'Justificada', motivo_justificacion = ? "
                + "WHERE id = ?", motivo, existente.getId());
        return ResultadoJustificar.ACTUALIZADA;
    }
}