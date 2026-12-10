package mx.pitallacontroldeasistencia.entities;

import java.time.LocalDate;
import java.time.LocalTime;

public class Asistencia {
    public static final String ASISTENCIA = "Asistencia";
    public static final String FALTA = "Falta";
    public static final String JUSTIFICADA = "Justificada";

    private int id;
    private int claseId;
    private int alumnoId;
    private LocalDate fecha;
    private LocalTime horaEntrada;
    private LocalTime horaSalida;
    private String estatus;
    private String motivoJustificacion;

    public Asistencia() {
    }

    public Asistencia(int id, int claseId, int alumnoId, LocalDate fecha, LocalTime horaEntrada, LocalTime horaSalida, String estatus, String motivoJustificacion) {
        this.id = id;
        this.claseId = claseId;
        this.alumnoId = alumnoId;
        this.fecha = fecha;
        this.horaEntrada = horaEntrada;
        this.horaSalida = horaSalida;
        this.estatus = estatus;
        this.motivoJustificacion = motivoJustificacion;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getClaseId() {
        return claseId;
    }

    public void setClaseId(int claseId) {
        this.claseId = claseId;
    }

    public int getAlumnoId() {
        return alumnoId;
    }

    public void setAlumnoId(int alumnoId) {
        this.alumnoId = alumnoId;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public LocalTime getHoraEntrada() {
        return horaEntrada;
    }

    public void setHoraEntrada(LocalTime horaEntrada) {
        this.horaEntrada = horaEntrada;
    }

    public LocalTime getHoraSalida() {
        return horaSalida;
    }

    public void setHoraSalida(LocalTime horaSalida) {
        this.horaSalida = horaSalida;
    }

    public String getEstatus() {
        return estatus;
    }

    public void setEstatus(String estatus) {
        this.estatus = estatus;
    }

    public String getMotivoJustificacion() {
        return motivoJustificacion;
    }

    public void setMotivoJustificacion(String motivoJustificacion) {
        this.motivoJustificacion = motivoJustificacion;
    }

    @Override
    public String toString() {
        return "Asistencia{" + "id=" + id + ", claseId=" + claseId + ", alumnoId=" + alumnoId 
                + ", fecha=" + fecha + ", horaEntrada=" + horaEntrada + ", horaSalida=" + horaSalida 
                + ", estatus=" + estatus + ", motivoJustificacion=" + motivoJustificacion + '}';
    }

}