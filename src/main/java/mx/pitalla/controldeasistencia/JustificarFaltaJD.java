package mx.pitalla.controldeasistencia;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Queue;
import javax.swing.JOptionPane;
import mx.pitalla.controldeasistencia.controllers.AsistenciaController;
import mx.pitalla.controldeasistencia.controllers.Sesion;
import mx.pitalla.controldeasistencia.models.AsistenciaModel.ResultadoJustificar;
import mx.pitallacontroldeasistencia.entities.Clase;
import mx.pitallacontroldeasistencia.entities.Justificacion;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.table.DefaultTableModel;
import mx.pitalla.controldeasistencia.controllers.ClaseController;
import mx.pitalla.controldeasistencia.controllers.JustificacionController;
import mx.pitallacontroldeasistencia.entities.Alumno;
import java.util.ArrayList;
import java.util.List;


public class JustificarFaltaJD extends javax.swing.JDialog {
    private static final DateTimeFormatter FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter FECHA_HORA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final AsistenciaController controller = new AsistenciaController();
    private final Queue<Justificacion> cola = Sesion.get().getColaJustificaciones();
    private final ClaseController claseController = new ClaseController();
    private DefaultTableModel modeloCola;
    
        public boolean isCellEditable(int r, int c) {
            return false;
        }
    private Alumno alumno;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(JustificarFaltaJD.class.getName());

    public JustificarFaltaJD(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        alumno = Sesion.get().getAlumno();
        modeloCola = (DefaultTableModel) tblSolicitudes.getModel();
        modeloCola.setRowCount(0);
        if (alumno != null) {
            lblCorreo.setText(alumno.getCorreo());
        }
        cargarComboClases();
        cmbClases.addActionListener(e -> cargarSolicitudesBD());
        cargarSolicitudesBD();
    }

    private void cargarComboClases() {
        DefaultComboBoxModel<Clase> m = new DefaultComboBoxModel<>();
        List<Clase> misClases = Sesion.get().getMisClases();
        if (misClases == null || misClases.isEmpty()) {
            misClases = claseController.listar();
        }
        if (misClases != null) {
            for (Clase c : misClases) {
                m.addElement(c);
            }
        }
        cmbClases.setModel(m);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel5 = new javax.swing.JLabel();
        jButton4 = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        lblCorreo = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jButton5 = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        tfFecha = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        cmbClases = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblSolicitudes = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        taMotivo = new javax.swing.JTextArea();

        jLabel5.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Carlos Francisco López Torres");

        jButton4.setBackground(new java.awt.Color(51, 51, 255));
        jButton4.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setText("Cerrar Sesión");

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(51, 51, 255));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 2, Short.MAX_VALUE)
        );

        jLabel1.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("JUSTIFICAR FALTA");

        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/logos/logo-itson.png"))); // NOI18N
        jLabel7.setMaximumSize(new java.awt.Dimension(100, 38));
        jLabel7.setMinimumSize(new java.awt.Dimension(100, 38));

        lblCorreo.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblCorreo.setForeground(new java.awt.Color(255, 255, 255));
        lblCorreo.setText("carlos.lopez278943@potros.itson.edu.mx");

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(51, 51, 255));
        jLabel2.setText("Clase:");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(51, 51, 255));
        jLabel3.setText("Solicitudes:");

        jButton5.setBackground(new java.awt.Color(51, 255, 0));
        jButton5.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jButton5.setForeground(new java.awt.Color(255, 255, 255));
        jButton5.setText("Justificar Falta");
        jButton5.addActionListener(this::jButton5ActionPerformed);

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(51, 51, 255));
        jLabel4.setText("Fecha:");

        tfFecha.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        tfFecha.addActionListener(this::tfFechaActionPerformed);

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(51, 51, 255));
        jLabel8.setText("Motivo:");

        tblSolicitudes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Clase", "Fecha de la falta", "Motivo", "Estado"
            }
        ));
        jScrollPane1.setViewportView(tblSolicitudes);

        taMotivo.setColumns(20);
        taMotivo.setRows(5);
        jScrollPane2.setViewportView(taMotivo);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 387, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel3)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4)
                            .addComponent(jLabel2))
                        .addGap(23, 23, 23)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(tfFecha)
                            .addComponent(cmbClases, 0, 270, Short.MAX_VALUE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(58, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 597, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(66, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton5)
                .addGap(303, 303, 303))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(9, 9, 9)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(cmbClases, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(tfFecha))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jButton5)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblCorreo)
                .addGap(14, 14, 14))
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(8, Short.MAX_VALUE)
                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(lblCorreo))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void tfFechaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tfFechaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tfFechaActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
    int antes = cola.size();
        encolar();
        if (cola.size() > antes) {
            procesarCola();
        }
    }//GEN-LAST:event_jButton5ActionPerformed

    private void encolar() {
        Clase clase = (Clase) cmbClases.getSelectedItem();
            if (clase == null) {
                aviso("Selecciona una clase.");
                return;
            }
            LocalDate fecha;
            try {
                fecha = LocalDate.parse(tfFecha.getText().trim());
            } catch (DateTimeParseException ex) {
                aviso("La fecha debe tener formato aaaa-mm-dd (ej. 2026-12-09).");
                return;
            }
            if (fecha.isAfter(LocalDate.now())) {
                aviso("No puedes justificar una fecha futura.");
                return;
            }
            String motivo = taMotivo.getText().trim();
            if (motivo.length() < 5) {
                aviso("Escribe el motivo de la inasistencia.");
                return;
            }
            if (Sesion.get().getAlumno() == null) {
                aviso("Inicia sesión como alumno para justificar una falta.");
                return;
            }
            int alumnoId = Sesion.get().getAlumno().getId();
            cola.offer(new Justificacion(clase, alumnoId, fecha, motivo));
        }

        private void procesarCola() {
            if (cola.isEmpty()) {
                aviso("No hay solicitudes pendientes.");
                return;
            }
            StringBuilder resumen = new StringBuilder();
            try {
                while (!cola.isEmpty()) {
                    Justificacion j = cola.peek();
                    ResultadoJustificar r = controller.justificar(
                            j.getClase().getId(), j.getAlumnoId(), j.getFechaFalta(),
                            j.getMotivo());
                    if (r == ResultadoJustificar.CREADA || r == ResultadoJustificar.ACTUALIZADA) {
                        mx.pitalla.controldeasistencia.models.Db.ejecutar(
                                "INSERT INTO justificaciones (alumno_id, clase_id, fecha_falta, motivo, estado) "
                                + "VALUES (?, ?, ?, ?, 'Aprobada')",
                                j.getAlumnoId(), j.getClase().getId(), j.getFechaFalta(), j.getMotivo());
                    }
                    cola.poll();
                    resumen.append("• ").append(j.getClase().getNombre()).append(" (")
                            .append(j.getFechaFalta().format(FECHA)).append("): ")
                            .append(texto(r)).append("\n");
                }
            } catch (RuntimeException ex) {
                resumen.append("\nSe detuvo por un error: ").append(ex.getMessage())
                        .append("\nLas solicitudes restantes siguen en la cola.");
            }
            cargarSolicitudesBD();
            JOptionPane.showMessageDialog(this, resumen.toString(), "Resultado",
                    JOptionPane.INFORMATION_MESSAGE);
        }

        private static String texto(ResultadoJustificar r) {
            switch (r) {
                case ACTUALIZADA: return "falta justificada.";
                case CREADA: return "justificación registrada.";
                case YA_ASISTIO: return "ese día sí tienes asistencia; no se justifica.";
                default: return "ya estaba justificada.";
            }
        }

        private void refrescarCola() {
            modeloCola.setRowCount(0);
            for (Justificacion j : cola) {   // el recorrido de la cola respeta el orden FIFO
                modeloCola.addRow(new Object[]{j.getClase().getNombre(), j.getFechaFalta().format(FECHA),
                    j.getMotivo(), j.getSolicitadaEn().format(FECHA_HORA)});
            }
        }

        private void aviso(String m) {
            JOptionPane.showMessageDialog(this, m, "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    
    private void cargarSolicitudesBD() {
        modeloCola.setRowCount(0);
        if (alumno == null) {
            return;
        }
        List<Clase> clases = new ArrayList<>();
        Clase seleccionada = (Clase) cmbClases.getSelectedItem();
        if (seleccionada != null) {
            clases.add(seleccionada);
        } else {
            for (int i = 0; i < cmbClases.getItemCount(); i++) {
                clases.add(cmbClases.getItemAt(i));
            }
        }
        for (Clase c : clases) {
            ArrayList<mx.pitallacontroldeasistencia.entities.Asistencia> lista =
                    controller.historial(c.getId(), alumno.getId());
            if (lista != null) {
                for (mx.pitallacontroldeasistencia.entities.Asistencia a : lista) {
                    if (mx.pitallacontroldeasistencia.entities.Asistencia.JUSTIFICADA.equals(a.getEstatus())) {
                        modeloCola.addRow(new Object[]{
                            c.getNombre(),
                            a.getFecha().format(FECHA),
                            a.getMotivoJustificacion() == null ? "" : a.getMotivoJustificacion(),
                            a.getEstatus()
                        });
                    }
                }
            }
        }
    }

        
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                JustificarFaltaJD dialog = new JustificarFaltaJD(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<Clase> cmbClases;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblCorreo;
    private javax.swing.JTextArea taMotivo;
    private javax.swing.JTable tblSolicitudes;
    private javax.swing.JTextField tfFecha;
    // End of variables declaration//GEN-END:variables
}
