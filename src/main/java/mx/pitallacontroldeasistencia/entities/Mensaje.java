package mx.pitallacontroldeasistencia.entities;

import java.time.LocalDateTime;

public class Mensaje {
    private final String destinatario;
    private final String correo;
    private final String claseNombre;
    private final String asunto;
    private final String cuerpo;
    private final LocalDateTime enviadoEn;

    public Mensaje(String destinatario, String correo, String claseNombre, String asunto, String cuerpo) {
        this.destinatario = destinatario;
        this.correo = correo;
        this.claseNombre = claseNombre;
        this.asunto = asunto;
        this.cuerpo = cuerpo;
        this.enviadoEn = LocalDateTime.now();
    }

    public String getDestinatario() {
        return destinatario;
    }

    public String getCorreo() {
        return correo;
    }

    public String getClaseNombre() {
        return claseNombre;
    }

    public String getAsunto() {
        return asunto;
    }

    public String getCuerpo() {
        return cuerpo;
    }

    public LocalDateTime getEnviadoEn() {
        return enviadoEn;
    }

    @Override
    public String toString() {
        return "Mensaje{" + "destinatario=" + destinatario + ", correo=" + correo + 
                ", claseNombre=" + claseNombre + ", asunto=" + asunto + 
                ", cuerpo=" + cuerpo + ", enviadoEn=" + enviadoEn + '}';
    }
    
}