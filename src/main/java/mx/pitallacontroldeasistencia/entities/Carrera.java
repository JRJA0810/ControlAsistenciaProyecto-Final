package mx.pitallacontroldeasistencia.entities;

public class Carrera {
    private int id;
    private String nombre;
    private String campus;
    private String telefono;
    
    public Carrera() {
    }

    public Carrera(int id, String nombre, String campus, String telefono) {
        this.id = id;
        this.nombre = nombre;
        this.campus = campus;
        this.telefono = telefono;
    }

    public Carrera(String nombre) {
        this(0, nombre, null, null);
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCampus() {
        return campus;
    }

    public void setCampus(String campus) {
        this.campus = campus;
    }

    @Override
    public String toString() {
        return nombre == null ? "Carrera #" + id : nombre;
    }
    
}