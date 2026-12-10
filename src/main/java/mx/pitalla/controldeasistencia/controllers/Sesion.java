package mx.pitalla.controldeasistencia.controllers;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
import mx.pitalla.controldeasistencia.models.AsistenciaModel;
import mx.pitalla.controldeasistencia.models.ClaseModel;
import mx.pitallacontroldeasistencia.entities.Alumno;
import mx.pitallacontroldeasistencia.entities.Clase;
import mx.pitallacontroldeasistencia.entities.Justificacion;
import mx.pitallacontroldeasistencia.entities.Mensaje;

public final class Sesion {

    private static final Sesion INSTANCIA = new Sesion();

    public static Sesion get() {
        return INSTANCIA;
    }

    private Alumno alumno;
    private final LinkedList<Clase> clasesDelDia = new LinkedList<>();
    private final ArrayList<Clase> misClases = new ArrayList<>();
    private final Queue<Justificacion> colaJustificaciones = new LinkedList<>();
    private final Stack<Mensaje> pilaMensajes = new Stack<>();
    private final CatalogoCache catalogos = new CatalogoCache();

    private Sesion() {}

    public void iniciar(Alumno a) {
        this.alumno = a;
        colaJustificaciones.clear();
        pilaMensajes.clear();
        recargar();
    }

    public void cerrar() {
        alumno = null;
        clasesDelDia.clear();
        misClases.clear();
        colaJustificaciones.clear();
        pilaMensajes.clear();
    }

    public void recargar() {
        if (alumno == null) {
            return;
        }
        misClases.clear();
        misClases.addAll(new ClaseModel().listarPorAlumno(alumno.getId()));

        clasesDelDia.clear();
        LocalDate hoy = LocalDate.now();
        for (Clase c : misClases) {
            if (c.ocurreEn(hoy.getDayOfWeek())) {
                clasesDelDia.addLast(c);
            }
        }
        generarFaltasVencidas();
    }

    /** Las clases de hoy cuya ventana de salida ya paso y sin registro quedan como Falta. */
    private void generarFaltasVencidas() {
        AsistenciaModel model = new AsistenciaModel();
        LocalDateTime ahora = LocalDateTime.now();
        for (Clase c : clasesDelDia) {
            if (c.getHoraFin() == null) continue;
            LocalDateTime limite = ahora.toLocalDate().atTime(c.getHoraFin())
                    .plusMinutes(ValidadorHorario.MARGEN_MINUTOS);
            if (ahora.isAfter(limite)) {
                model.insertarFaltaSiNoExiste(c.getId(), alumno.getId(), ahora.toLocalDate());
            }
        }
    }

    public void agregarClaseDelDia(Clase c) {
        clasesDelDia.addLast(c);
    }

    public void quitarClaseDelDia(int claseId) {
        clasesDelDia.removeIf(c -> c.getId() == claseId);
    }

    public Alumno getAlumno() { return alumno; }
    public LinkedList<Clase> getClasesDelDia() { return clasesDelDia; }
    public ArrayList<Clase> getMisClases() { return misClases; }
    public Queue<Justificacion> getColaJustificaciones() { return colaJustificaciones; }
    public Stack<Mensaje> getPilaMensajes() { return pilaMensajes; }
    public CatalogoCache getCatalogos() { return catalogos; }
}