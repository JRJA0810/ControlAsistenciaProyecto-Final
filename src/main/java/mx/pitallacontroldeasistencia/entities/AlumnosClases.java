package mx.pitallacontroldeasistencia.entities;

public class AlumnosClases {
    private int id;
    private int alumno_id;
    private int clase_id;
    private int calificacion_final;
    private String estado;
    private String estado_pago;

    public AlumnosClases() {
    }

    public AlumnosClases(int id, int alumno_id, int clase_id, int calificacion_final, String estado, String estado_pago) {
        this.id = id;
        this.alumno_id = alumno_id;
        this.clase_id = clase_id;
        this.calificacion_final = calificacion_final;
        this.estado = estado;
        this.estado_pago = estado_pago;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAlumno_id() {
        return alumno_id;
    }

    public void setAlumno_id(int alumno_id) {
        this.alumno_id = alumno_id;
    }

    public int getClase_id() {
        return clase_id;
    }

    public void setClase_id(int clase_id) {
        this.clase_id = clase_id;
    }

    public int getCalificacion_final() {
        return calificacion_final;
    }

    public void setCalificacion_final(int calificacion_final) {
        this.calificacion_final = calificacion_final;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getEstado_pago() {
        return estado_pago;
    }

    public void setEstado_pago(String estado_pago) {
        this.estado_pago = estado_pago;
    }

    @Override
    public String toString() {
        return "AlumnosClases{" + "id=" + id + ", alumno_id=" + alumno_id + 
                ", clase_id=" + clase_id + ", calificacion_final=" + calificacion_final + 
                ", estado=" + estado + ", estado_pago=" + estado_pago + '}';
    }
   
}
