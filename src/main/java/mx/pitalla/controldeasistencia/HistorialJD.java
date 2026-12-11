package mx.pitalla.controldeasistencia;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import mx.pitalla.controldeasistencia.controllers.ClaseController;

import mx.pitalla.controldeasistencia.controllers.AsistenciaController;
import mx.pitalla.controldeasistencia.controllers.Sesion;
import mx.pitalla.controldeasistencia.models.ClaseModel;
import mx.pitallacontroldeasistencia.entities.Alumno;
import mx.pitallacontroldeasistencia.entities.Asistencia;
import mx.pitallacontroldeasistencia.entities.Clase;

public class HistorialJD extends javax.swing.JDialog {

    private static final DateTimeFormatter FECHA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final AsistenciaController controller =
            new AsistenciaController();
    
    private Alumno alumno;
    private DefaultTableModel modelo;

    private static final java.util.logging.Logger logger =
            java.util.logging.Logger.getLogger(HistorialJD.class.getName());

    // Constructor principal
    public HistorialJD() {
        this(null, null);
    }

    // Constructor que recibe la ventana principal y la clase
    public HistorialJD(java.awt.Frame parent, Clase c) {
        super(parent, true);
        initComponents();
        modelo = (DefaultTableModel) tblResumen.getModel();
        alumno = Sesion.get().getAlumno();
        if (alumno == null) {
            lblResumen.setText("Inicia sesión como alumno para consultar tu historial.");
            return;
        }
        lblCorreo.setText(alumno.getCorreo());
        cargarComboClases();
        if (c != null) {                           // seleccionar por id: Clase no define equals()
            for (int i = 0; i < cmbClases.getItemCount(); i++) {
                if (cmbClases.getItemAt(i).getId() == c.getId()) { cmbClases.setSelectedIndex(i); break; }
            }
        }
        cmbClases.addActionListener(e -> cargar());
        cargar();
    }

    private void cargarComboClases() {
        DefaultComboBoxModel<Clase> m = new DefaultComboBoxModel<>();
        for (Clase c : Sesion.get().getMisClases()) m.addElement(c);
        cmbClases.setModel(m);

        Clase seleccionada = (Clase) cmbClases.getSelectedItem();
        if (seleccionada == null) {
            lblResumen.setText("Resumen: 0 registros");
            return;
        }
        // Cargar las clases del alumno (con respaldo si se entra sin sesión de alumno)
        List<Clase> misClases = Sesion.get().getMisClases();
            if (misClases != null) {
                for (Clase clase : misClases) {
                    cmbClases.addItem(clase);
         }
            Object c = null;

        // Seleccionar la clase recibida
        if (c != null) {
            cmbClases.setSelectedItem(c);
        }

        // Actualizar el historial cuando cambie la clase
        cmbClases.addActionListener(evt -> cargar());

        // Cargar el historial inicial
        cargar();
     }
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
        cmbClases = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblResumen = new javax.swing.JTable();
        lblResumen = new javax.swing.JLabel();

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
        jLabel1.setText("HISTORIAL");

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

        tblResumen.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Fecha", "Entrada", "Salida", "Estatus", "Justificación"
            }
        ));
        jScrollPane1.setViewportView(tblResumen);

        lblResumen.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblResumen.setForeground(new java.awt.Color(51, 51, 255));
        lblResumen.setText("Resumen:");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(jLabel2)
                        .addGap(26, 26, 26)
                        .addComponent(cmbClases, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(77, 77, 77)
                        .addComponent(lblResumen)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 624, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(45, 45, 45))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(9, 9, 9)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(cmbClases, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 257, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblResumen)
                .addContainerGap(27, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 378, Short.MAX_VALUE)
                .addComponent(lblCorreo)
                .addGap(14, 14, 14))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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
    private void cargar() {

        modelo.setRowCount(0);

        Clase clase = (Clase) cmbClases.getSelectedItem();

        if (clase == null) {
            lblResumen.setText("No estás inscrito en ninguna clase.");
            return;
        }

        try {

            if (Sesion.get().getAlumno() == null) {
                lblResumen.setText("Inicia sesión como alumno para consultar tu historial.");
                return;
            }
            int alumnoId = Sesion.get().getAlumno().getId();
            ArrayList<Asistencia> lista = controller.historial(clase.getId(), alumnoId);

            int asis = 0;
            int faltas = 0;
            int just = 0;

            for (Asistencia a : lista) {

                modelo.addRow(new Object[]{
                    a.getFecha().format(FECHA),
                    a.getHoraEntrada() == null ? "-" : a.getHoraEntrada(),
                    a.getHoraSalida() == null ? "-" : a.getHoraSalida(),
                    a.getEstatus(),
                    a.getMotivoJustificacion() == null
                    ? "" : a.getMotivoJustificacion()
                });

                switch (a.getEstatus()) {

                    case Asistencia.ASISTENCIA:
                        asis++;
                        break;

                    case Asistencia.JUSTIFICADA:
                        just++;
                        break;

                    default:
                        faltas++;
                        break;
                }
            }

            lblResumen.setText(
                    "Asistencias: " + asis
                    + "   Faltas: " + faltas
                    + "   Justificadas: " + just
            );

        } catch (RuntimeException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<Clase> cmbClases;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCorreo;
    private javax.swing.JLabel lblResumen;
    private javax.swing.JTable tblResumen;
    // End of variables declaration//GEN-END:variables
}
