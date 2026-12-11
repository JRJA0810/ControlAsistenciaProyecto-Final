package mx.pitallacontroldeasistencia.entities;

import java.time.DayOfWeek;
import java.time.LocalTime;

public class Clase {
    private int id;
    private Materia materia;
    private Maestro maestro;
    private String horario;
    private String numeroAula;
    private String diasSemana;
    private double costo;
    private String cicloEscolar;
    private String modalidad;
    
    public Clase() {
    }

    public Clase(int id, Materia materia, Maestro maestro, String horario, String numeroAula, 
            String diasSemana, double costo, String cicloEscolar, String modalidad) {
        this.id = id;
        this.materia = materia;
        this.maestro = maestro;
        this.horario = horario;
        this.numeroAula = numeroAula;
        this.diasSemana = diasSemana;
        this.costo = costo;
        this.cicloEscolar = cicloEscolar;
        this.modalidad = modalidad;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Materia getMateria() {
        return materia;
    }

    public void setMateria(Materia materia) {
        this.materia = materia;
    }

    public Maestro getMaestro() {
        return maestro;
    }

    public void setMaestro(Maestro maestro) {
        this.maestro = maestro;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public String getNumeroAula() {
        return numeroAula;
    }

    public void setNumeroAula(String numeroAula) {
        this.numeroAula = numeroAula;
    }

    public String getDiasSemana() {
        return diasSemana;
    }

    public void setDiasSemana(String diasSemana) {
        this.diasSemana = diasSemana;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }

    public String getCicloEscolar() {
        return cicloEscolar;
    }

    public void setCicloEscolar(String cicloEscolar) {
        this.cicloEscolar = cicloEscolar;
    }

    public String getModalidad() {
        return modalidad;
    }

    public void setModalidad(String modalidad) {
        this.modalidad = modalidad;
    }

    public boolean ocurreEn(DayOfWeek dayOfWeek) {
        if (diasSemana == null || diasSemana.isBlank() || dayOfWeek == null) return false;
        String d = diasSemana.toLowerCase(java.util.Locale.ROOT)
                .replace("á", "a").replace("é", "e").replace("í", "i")
                .replace("ó", "o").replace("ú", "u");
        String[] nombres = {"lunes", "martes", "miercoles", "jueves", "viernes", "sabado", "domingo"};
        String nombre = nombres[dayOfWeek.getValue() - 1];
        for (String parte : d.split("[,;|/\\s]+")) {
            if (parte.equals(nombre) || parte.equals(nombre.substring(0, 3))
                    || parte.equals(String.valueOf(dayOfWeek.getValue()))) return true;
        }
        return d.contains("todos") || d.contains("diario");
    }

    private LocalTime horaEnIndice(int indice) {
        if (horario == null || horario.isBlank()) return null;
        java.util.regex.Matcher m = java.util.regex.Pattern
                .compile("(?<!\\d)([0-2]?\\d:[0-5]\\d)(?!\\d)").matcher(horario);
        java.util.ArrayList<String> horas = new java.util.ArrayList<>();
        while (m.find()) horas.add(m.group(1));
        if (horas.size() <= indice) return null;
        try { return LocalTime.parse(horas.get(indice)); }
        catch (java.time.format.DateTimeParseException ex) { return null; }
    }

    public LocalTime getHoraInicio() { return horaEnIndice(0); }

    public LocalTime getHoraFin() { return horaEnIndice(1); }

    public String getNombre() {
        if (materia != null && materia.getNombre() != null && !materia.getNombre().isBlank()) {
            return materia.getNombre();
        }
        return "Clase #" + id;
    }
    
    @Override
    public String toString() {
    String mat = (materia != null && materia.getNombre() != null) ? materia.getNombre() : "Clase #" + id;
    return mat + (horario != null && !horario.isEmpty() ? " (" + horario + ")" : "");
}

     
}
