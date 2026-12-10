package mx.pitalla.controldeasistencia;

import javax.swing.SwingUtilities;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            LoginJD login = new LoginJD(null, true);
            login.setLocationRelativeTo(null);
            login.setVisible(true);

            if (login.isAutenticado()) {
                mx.pitalla.controldeasistencia.controllers.Sesion.get().iniciar(login.getAlumnoAutenticado());
                MainJF mainWindow = new MainJF(login.getIdUsuario());
                mainWindow.setLocationRelativeTo(null);
                mainWindow.setVisible(true);
            } else {
                System.exit(0);
            }
        });
    }
}