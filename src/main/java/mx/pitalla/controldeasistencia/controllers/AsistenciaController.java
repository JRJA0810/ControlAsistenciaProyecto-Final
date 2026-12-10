package mx.pitalla.controldeasistencia.controllers;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import mx.pitalla.controldeasistencia.models.AsistenciaModel;
import mx.pitallacontroldeasistencia.entities.Asistencia;
import mx.pitallacontroldeasistencia.entities.Clase;

public class AsistenciaController {

    public static final class Resultado {
        public final boolean ok;
        public final String mensaje;

        Resultado(boolean ok, String mensaje) {
            this.ok = ok;
            this.mensaje = mensaje;
        }
    }

    private final AsistenciaModel model = new AsistenciaModel();

    public Resultado registrarEntrada(Clase clase, int alumnoId, LocalDateTime ahora) {
        int m = ValidadorHorario.MARGEN_MINUTOS;
        if (clase == null || clase.getHoraInicio() == null || clase.getHoraFin() == null) {
            return new Resultado(false, "La clase no tiene un horario válido configurado.");
        }
        if (!clase.ocurreEn(ahora.getDayOfWeek())) {
            return new Resultado(false, "Esta clase no se imparte hoy.");
        }
        if (!ValidadorHorario.dentroDeMargen(ahora.toLocalTime(), clase.getHoraInicio(), m)) {
            return new Resultado(false, "Registro bloqueado. La entrada solo se permite de "
                    + ValidadorHorario.ventana(clase.getHoraInicio(), m) + ".");
        }
        LocalDate hoy = ahora.toLocalDate();
        Asistencia existente = model.buscar(clase.getId(), alumnoId, hoy);
        if (existente != null && existente.getHoraEntrada() != null) {
            return new Resultado(false, "Ya registraste tu entrada a las " + existente.getHoraEntrada() + ".");
        }
        if (existente != null && Asistencia.JUSTIFICADA.equals(existente.getEstatus())) {
            return new Resultado(false, "Esta clase ya esta justificada para hoy.");
        }
        LocalTime hora = ahora.toLocalTime().withNano(0);
        model.registrarEntrada(clase.getId(), alumnoId, hoy, hora);
        return new Resultado(true, "Entrada registrada a las " + hora + ".");
    }

    public Resultado registrarSalida(Clase clase, int alumnoId, LocalDateTime ahora) {
        int m = ValidadorHorario.MARGEN_MINUTOS;
        if (clase == null || clase.getHoraInicio() == null || clase.getHoraFin() == null) {
            return new Resultado(false, "La clase no tiene un horario válido configurado.");
        }
        if (!clase.ocurreEn(ahora.getDayOfWeek())) {
            return new Resultado(false, "Esta clase no se imparte hoy.");
        }
        if (!ValidadorHorario.dentroDeMargen(ahora.toLocalTime(), clase.getHoraFin(), m)) {
            return new Resultado(false, "Registro bloqueado. La salida solo se permite de "
                    + ValidadorHorario.ventana(clase.getHoraFin(), m) + ".");
        }
        LocalDate hoy = ahora.toLocalDate();
        Asistencia existente = model.buscar(clase.getId(), alumnoId, hoy);
        if (existente == null || existente.getHoraEntrada() == null) {
            return new Resultado(false, "Primero debes registrar tu entrada.");
        }
        if (existente.getHoraSalida() != null) {
            return new Resultado(false, "Ya registraste tu salida a las " + existente.getHoraSalida() + ".");
        }
        LocalTime hora = ahora.toLocalTime().withNano(0);
        model.registrarSalida(clase.getId(), alumnoId, hoy, hora);
        return new Resultado(true, "Salida registrada a las " + hora + ".");
    }

    public ArrayList<Asistencia> historial(int claseId, int alumnoId) {
        return model.historial(claseId, alumnoId);
    }

    public AsistenciaModel.ResultadoJustificar justificar(int claseId, int alumnoId,
            LocalDate fecha, String motivo) {
        return model.justificar(claseId, alumnoId, fecha, motivo);
    }
}
