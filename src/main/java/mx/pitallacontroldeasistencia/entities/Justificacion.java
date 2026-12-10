package mx.pitallacontroldeasistencia.entities;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Justificacion {
    private final Clase clase;
    private final int alumnoId;
    private final LocalDate fechaFalta;
    private final String motivo;
    private final LocalDateTime solicitadaEn;

    public Justificacion(Clase clase, int alumnoId, LocalDate fechaFalta, String motivo) {
        this.clase = clase;
        this.alumnoId = alumnoId;
        this.fechaFalta = fechaFalta;
        this.motivo = motivo;
        this.solicitadaEn = LocalDateTime.now();
    }

    public Clase getClase() {
        return clase;
    }

    public int getAlumnoId() {
        return alumnoId;
    }

    public LocalDate getFechaFalta() {
        return fechaFalta;
    }

    public String getMotivo() {
        return motivo;
    }

    public LocalDateTime getSolicitadaEn() {
        return solicitadaEn;
    }

    @Override
    public String toString() {
        return "Justificacion{" + "clase=" + clase + ", alumnoId=" + alumnoId + 
                ", fechaFalta=" + fechaFalta + ", motivo=" + motivo + 
                ", solicitadaEn=" + solicitadaEn + '}';
    }
    
}
