package mx.pitalla.controldeasistencia.controllers;

import java.time.LocalDate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import mx.pitallacontroldeasistencia.entities.Clase;
import mx.pitallacontroldeasistencia.entities.Justificacion;

public class JustificacionController {

    private static final Deque<Justificacion> COLA = new ArrayDeque<>();

    public Justificacion registrar(Clase clase, int alumnoId, LocalDate fechaFalta, String motivo) {
        if (clase == null) {
            throw new IllegalArgumentException("Selecciona una clase.");
        }
        if (alumnoId <= 0) {
            throw new IllegalArgumentException("Alumno inválido.");
        }
        if (fechaFalta == null) {
            throw new IllegalArgumentException("Selecciona la fecha de la falta.");
        }
        String motivoLimpio = motivo == null ? "" : motivo.trim();
        if (motivoLimpio.isEmpty()) {
            throw new IllegalArgumentException("Escribe el motivo de la justificación.");
        }

        Justificacion nueva = new Justificacion(clase, alumnoId, fechaFalta, motivoLimpio);
        COLA.addLast(nueva);
        return nueva;
    }

    public List<Justificacion> listarPorAlumno(int alumnoId) {
        List<Justificacion> resultado = new ArrayList<>();
        for (Justificacion j : COLA) {
            if (j.getAlumnoId() == alumnoId) {
                resultado.add(j);
            }
        }
        return resultado;
    }

    public List<Justificacion> listarPorAlumnoYClase(int alumnoId, int claseId) {
        List<Justificacion> resultado = new ArrayList<>();
        for (Justificacion j : COLA) {
            if (j.getAlumnoId() == alumnoId
                    && j.getClase() != null
                    && j.getClase().getId() == claseId) {
                resultado.add(j);
            }
        }
        return resultado;
    }

    public Justificacion atenderSiguiente() {
        return COLA.pollFirst();
    }

    public List<Justificacion> listarTodas() {
        return new ArrayList<>(COLA);
    }

    public void limpiar() {
        COLA.clear();
    }
}
