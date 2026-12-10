package mx.pitalla.controldeasistencia.controllers;

import java.time.Duration;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/** Regla de tolerancia: se permite registrar +/- N minutos respecto a una hora de referencia. */
public final class ValidadorHorario {

    public static final int MARGEN_MINUTOS = 10;
    private static final DateTimeFormatter HM = DateTimeFormatter.ofPattern("HH:mm");

    private ValidadorHorario() {}

    public static boolean dentroDeMargen(LocalTime ahora, LocalTime referencia, int minutos) {
        long segundos = Math.abs(Duration.between(referencia, ahora).getSeconds());
        return segundos <= minutos * 60L;
    }

    /** Texto con la ventana permitida, p. ej. "08:50 a 09:10". */
    public static String ventana(LocalTime referencia, int minutos) {
        return referencia.minusMinutes(minutos).format(HM) + " a "
                + referencia.plusMinutes(minutos).format(HM);
    }
}