package mx.pitalla.controldeasistencia;

import javax.swing.JOptionPane;
import static javax.swing.JOptionPane.YES_NO_OPTION;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import mx.pitalla.controldeasistencia.controllers.AsistenciaController;
import mx.pitalla.controldeasistencia.controllers.Sesion;
import mx.pitallacontroldeasistencia.entities.Clase;
import javax.swing.table.DefaultTableModel;
import mx.pitalla.controldeasistencia.models.ClaseModel;
import mx.pitallacontroldeasistencia.entities.Alumno;


public class MainJF extends javax.swing.JFrame {
    private static final DateTimeFormatter FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter HORA = DateTimeFormatter.ofPattern("HH:mm:ss");
    
    private Alumno alumno;
    private final AsistenciaController asistencia = new AsistenciaController();
    private DefaultTableModel modelo;
    
    private static final java.util.logging.Logger logger = 
            java.util.logging.Logger.getLogger(MainJF.class.getName());

    
public MainJF() {
    initComponents();
    if (Sesion.get().getAlumno() != null) {
        lblNombre.setText(Sesion.get().getAlumno().getNombre());
    }
    cargarClasesAlumno();

    // Inicializar el modelo de la tabla
    modelo = (DefaultTableModel) tblClases.getModel();

    // Configurar los menús
    jMenuCarrera.setText("Carreras");
    jMenuClases.setText("Clases");
    jMenuMaterias.setText("Materias");
    jMenuMaestros.setText("Maestros");
    jMenuAlumnos.setText("Alumnos");

    // Administrar carreras
    jMenuAdministrarCarreras.addActionListener(evt -> {
        CarrerasJD ventana = new CarrerasJD(this, true);
        ventana.setLocationRelativeTo(this);
        ventana.setVisible(true);
    });

    // Administrar clases
    jMenuAdministrarClases.addActionListener(evt -> {
        ClasesJD ventana = new ClasesJD(this, true);
        ventana.setLocationRelativeTo(this);
        ventana.setVisible(true);
    });

    // Administrar materias
    jMenuAdministrarMaterias.addActionListener(evt -> {
        MateriasJD ventana = new MateriasJD(this, true);
        ventana.setLocationRelativeTo(this);
        ventana.setVisible(true);
    });

    // Administrar maestros
    jMenuAdministrarMaestros.addActionListener(evt -> {
        MaestrosJD ventana = new MaestrosJD(this, true);
        ventana.setLocationRelativeTo(this);
        ventana.setVisible(true);
    });

    // Administrar alumnos
    jMenuAdministrarAlumnos.addActionListener(evt -> {
        AlumnosJD ventana = new AlumnosJD(this, true);
        ventana.setLocationRelativeTo(this);
        ventana.setVisible(true);
    });

    // Agregar menús
    jMenuCarrera.add(jMenuAdministrarCarreras);
    jMenuBar.add(jMenuCarrera);

    jMenuClases.add(jMenuAdministrarClases);
    jMenuBar.add(jMenuClases);

    jMenuMaterias.add(jMenuAdministrarMaterias);
    jMenuBar.add(jMenuMaterias);

    jMenuMaestros.add(jMenuAdministrarMaestros);
    jMenuBar.add(jMenuMaestros);

    jMenuAlumnos.add(jMenuAdministrarAlumnos);
    jMenuBar.add(jMenuAlumnos);

    

    // Cargar las clases en la tabla
    recargarTabla();
}

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        jMenu2 = new javax.swing.JMenu();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jButton4 = new javax.swing.JButton();
        lblNombre = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        btnEnviarCorreo = new javax.swing.JButton();
        btnJustificarFalta = new javax.swing.JButton();
        btnConsultarHistorial = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblClases = new javax.swing.JTable();
        jLabel6 = new javax.swing.JLabel();
        jMenuBar = new javax.swing.JMenuBar();
        jMenu5 = new javax.swing.JMenu();
        MenuCerrarSesion = new javax.swing.JMenuItem();
        jSeparator1 = new javax.swing.JPopupMenu.Separator();
        MenuSalir = new javax.swing.JMenuItem();
        jSeparator3 = new javax.swing.JPopupMenu.Separator();
        jMenuAlumnos = new javax.swing.JMenu();
        jMenuAdministrarAlumnos = new javax.swing.JMenuItem();
        jMenuMaestros = new javax.swing.JMenu();
        jMenuAdministrarMaestros = new javax.swing.JMenuItem();
        jMenuMaterias = new javax.swing.JMenu();
        jMenuAdministrarMaterias = new javax.swing.JMenuItem();
        jMenuClases = new javax.swing.JMenu();
        jMenuAdministrarClases = new javax.swing.JMenuItem();
        jMenuCarrera = new javax.swing.JMenu();
        jMenuAdministrarCarreras = new javax.swing.JMenuItem();

        jMenu1.setText("File");
        jMenuBar1.add(jMenu1);

        jMenu2.setText("Edit");
        jMenuBar1.add(jMenu2);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jPanel2.setBackground(new java.awt.Color(51, 51, 255));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 2, Short.MAX_VALUE)
        );

        jLabel1.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Control de Asistencia");

        jLabel2.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Instituto Tecnológico de Sonora");

        jLabel3.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Inicio");

        jButton4.setBackground(new java.awt.Color(51, 51, 255));
        jButton4.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setText("Cerrar Sesión");
        jButton4.addActionListener(this::jButton4ActionPerformed);

        lblNombre.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        lblNombre.setForeground(new java.awt.Color(255, 255, 255));
        lblNombre.setText("Carlos Francisco López Torres");

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/logos/logo-itson.png"))); // NOI18N
        jLabel7.setMaximumSize(new java.awt.Dimension(100, 38));
        jLabel7.setMinimumSize(new java.awt.Dimension(100, 38));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2))
                        .addGap(0, 433, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblNombre)
                        .addGap(18, 18, 18)
                        .addComponent(jButton4)))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel2))
                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNombre))
                .addGap(15, 15, 15))
        );

        btnEnviarCorreo.setBackground(new java.awt.Color(0, 204, 0));
        btnEnviarCorreo.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnEnviarCorreo.setForeground(new java.awt.Color(255, 255, 255));
        btnEnviarCorreo.setText("Enviar Correo");
        btnEnviarCorreo.addActionListener(this::btnEnviarCorreoActionPerformed);

        btnJustificarFalta.setBackground(new java.awt.Color(255, 204, 0));
        btnJustificarFalta.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnJustificarFalta.setForeground(new java.awt.Color(255, 255, 255));
        btnJustificarFalta.setText("Justificar Falta");
        btnJustificarFalta.addActionListener(this::btnJustificarFaltaActionPerformed);

        btnConsultarHistorial.setBackground(new java.awt.Color(0, 204, 255));
        btnConsultarHistorial.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnConsultarHistorial.setForeground(new java.awt.Color(255, 255, 255));
        btnConsultarHistorial.setText("Consultar Historial");
        btnConsultarHistorial.addActionListener(this::btnConsultarHistorialActionPerformed);

        jLabel4.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel4.setText("Menú Principal");

        tblClases.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "N. Clase", "Nombre de Clase", "Fecha", "Hora Inicio", "Hora Fin", "Aula", "Registrar"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblClases);

        jLabel6.setBackground(new java.awt.Color(0, 51, 255));
        jLabel6.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 51, 204));
        jLabel6.setText("Lista de Clases");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGap(26, 26, 26)
                                .addComponent(jLabel4)
                                .addGap(294, 294, 294)
                                .addComponent(btnEnviarCorreo)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnJustificarFalta)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnConsultarHistorial))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGap(365, 365, 365)
                                .addComponent(jLabel6)))
                        .addGap(0, 21, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(btnEnviarCorreo)
                    .addComponent(btnJustificarFalta)
                    .addComponent(btnConsultarHistorial))
                .addGap(18, 18, 18)
                .addComponent(jLabel6)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 192, Short.MAX_VALUE)
                .addGap(11, 11, 11))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        jMenu5.setText("Archivo");

        MenuCerrarSesion.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_C, java.awt.event.InputEvent.ALT_DOWN_MASK | java.awt.event.InputEvent.CTRL_DOWN_MASK));
        MenuCerrarSesion.setText("Cerrar Sesión");
        MenuCerrarSesion.addActionListener(this::MenuCerrarSesionActionPerformed);
        jMenu5.add(MenuCerrarSesion);
        jMenu5.add(jSeparator1);

        MenuSalir.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_S, java.awt.event.InputEvent.ALT_DOWN_MASK | java.awt.event.InputEvent.CTRL_DOWN_MASK));
        MenuSalir.setText("Salir");
        MenuSalir.addActionListener(this::MenuSalirActionPerformed);
        jMenu5.add(MenuSalir);
        jMenu5.add(jSeparator3);

        jMenuBar.add(jMenu5);

        jMenuAlumnos.setText("Alumnos");
        jMenuAlumnos.addActionListener(this::jMenuAlumnosActionPerformed);

        jMenuAdministrarAlumnos.setText("Administar alumnos");
        jMenuAlumnos.add(jMenuAdministrarAlumnos);

        jMenuBar.add(jMenuAlumnos);

        jMenuMaestros.setText("Maestros");
        jMenuMaestros.addActionListener(this::jMenuMaestrosActionPerformed);

        jMenuAdministrarMaestros.setText("Administrar maestros");
        jMenuMaestros.add(jMenuAdministrarMaestros);

        jMenuBar.add(jMenuMaestros);

        jMenuMaterias.setText("Materias");
        jMenuMaterias.addActionListener(this::jMenuMateriasActionPerformed);

        jMenuAdministrarMaterias.setText("Administar materias");
        jMenuAdministrarMaterias.addActionListener(this::jMenuAdministrarMateriasActionPerformed);
        jMenuMaterias.add(jMenuAdministrarMaterias);

        jMenuBar.add(jMenuMaterias);

        jMenuClases.setText("Clases");
        jMenuClases.addActionListener(this::jMenuClasesActionPerformed);

        jMenuAdministrarClases.setText("Administrar clases");
        jMenuAdministrarClases.addActionListener(this::jMenuAdministrarClasesActionPerformed);
        jMenuClases.add(jMenuAdministrarClases);

        jMenuBar.add(jMenuClases);

        jMenuCarrera.setText("Carreras");
        jMenuCarrera.addActionListener(this::jMenuCarreraActionPerformed);

        jMenuAdministrarCarreras.setText("Administrar carreras");
        jMenuAdministrarCarreras.addActionListener(this::jMenuAdministrarCarrerasActionPerformed);
        jMenuCarrera.add(jMenuAdministrarCarreras);

        jMenuBar.add(jMenuCarrera);

        setJMenuBar(jMenuBar);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnEnviarCorreoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEnviarCorreoActionPerformed
        EnviarCorreoJD ventana = new EnviarCorreoJD(this, true);
        System.out.println("Abriendo ventana...");
        ventana.setVisible(true);
        System.out.println("Codigo continuado");
        System.out.println("Cargando tabla");
    }//GEN-LAST:event_btnEnviarCorreoActionPerformed

    private void MenuSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MenuSalirActionPerformed
        System.exit(0);
    }//GEN-LAST:event_MenuSalirActionPerformed

    private void MenuCerrarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MenuCerrarSesionActionPerformed
        jButton4ActionPerformed(evt);
    
    }//GEN-LAST:event_MenuCerrarSesionActionPerformed

    private void jMenuCarreraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuCarreraActionPerformed
        CarrerasJD ventana = new CarrerasJD(this, true);
        ventana.setLocationRelativeTo(this);
        ventana.setVisible(true);
    }//GEN-LAST:event_jMenuCarreraActionPerformed

    private void jMenuAdministrarCarrerasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuAdministrarCarrerasActionPerformed

    }//GEN-LAST:event_jMenuAdministrarCarrerasActionPerformed

    private void jMenuAdministrarClasesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuAdministrarClasesActionPerformed
      
    }//GEN-LAST:event_jMenuAdministrarClasesActionPerformed

    private void jMenuClasesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuClasesActionPerformed
        ClasesJD ventana = new ClasesJD(this, true);
        ventana.setLocationRelativeTo(this);
        ventana.setVisible(true);
    }//GEN-LAST:event_jMenuClasesActionPerformed

    private void jMenuAdministrarMateriasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuAdministrarMateriasActionPerformed

    }//GEN-LAST:event_jMenuAdministrarMateriasActionPerformed

    private void jMenuMateriasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuMateriasActionPerformed
        MateriasJD ventana = new MateriasJD(this, true);
        ventana.setLocationRelativeTo(this);
        ventana.setVisible(true);
    }//GEN-LAST:event_jMenuMateriasActionPerformed

    private void jMenuMaestrosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuMaestrosActionPerformed
        MaestrosJD ventana = new MaestrosJD(this, true);
        ventana.setLocationRelativeTo(this);
        ventana.setVisible(true);
    }//GEN-LAST:event_jMenuMaestrosActionPerformed

    private void jMenuAlumnosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuAlumnosActionPerformed
        AlumnosJD ventana = new AlumnosJD(this, true);
        ventana.setLocationRelativeTo(this);
        ventana.setVisible(true);
    }//GEN-LAST:event_jMenuAlumnosActionPerformed

    private void btnConsultarHistorialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConsultarHistorialActionPerformed
    verHistorial(false);
    }//GEN-LAST:event_btnConsultarHistorialActionPerformed

    private void btnJustificarFaltaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnJustificarFaltaActionPerformed
    JustificarFaltaJD dialog = new JustificarFaltaJD(this, true);
    dialog.setLocationRelativeTo(this);
    dialog.setVisible(true);
    }//GEN-LAST:event_btnJustificarFaltaActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
    int confirmar = JOptionPane.showConfirmDialog(
                this,
                "¿Deseas cerrar sesión?",
                "Cerrar Sesión",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmar == JOptionPane.YES_OPTION) {
            Sesion.get().cerrar();
            this.setVisible(false);

            LoginJD login = new LoginJD(this, true);
            login.setLocationRelativeTo(null);
            login.setVisible(true);

            if (login.isAutenticado()) {
                if (login.getAlumnoAutenticado() != null) {
                    lblNombre.setText(login.getAlumnoAutenticado().getNombre());
                }
                recargarTabla();
                this.setVisible(true);
            } else {
                this.dispose();
                System.exit(0);
            }
        }
    
    }//GEN-LAST:event_jButton4ActionPerformed

    private void cargarTabla() {
        modelo.setRowCount(0);
        String hoy = LocalDate.now().format(FECHA);
        for (Clase c : Sesion.get().getClasesDelDia()) {
            modelo.addRow(new Object[]{c.getId(), c.getNombre(), hoy,
                c.getHoraInicio(), c.getHoraFin(), c.getNumeroAula()});
        }
    }

    private void recargarTabla() {
        try {
            Sesion.get().recargar();
            cargarTabla();
        } catch (RuntimeException ex) {
            error(ex);
        }
    }

    private Clase claseSeleccionada() {
        int fila = tblClases.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona una clase de la tabla.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        int id = (Integer) modelo.getValueAt(tblClases.convertRowIndexToModel(fila), 0);
        for (Clase c : Sesion.get().getClasesDelDia()) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    private void registrar(boolean entrada) {
        Clase c = claseSeleccionada();
        if (c == null) {
            return;
        }
        try {
            int alumnoId = Sesion.get().getAlumno().getId();
            AsistenciaController.Resultado r = entrada
                    ? asistencia.registrarEntrada(c, alumnoId, LocalDateTime.now())
                    : asistencia.registrarSalida(c, alumnoId, LocalDateTime.now());
            JOptionPane.showMessageDialog(this, r.mensaje, entrada ? "Entrada" : "Salida",
                    r.ok ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.WARNING_MESSAGE);
        } catch (RuntimeException ex) {
            error(ex);
        }
    }

    private void verHistorial(boolean conSeleccion) {
        Clase c = null;
        if (conSeleccion) {
            c = claseSeleccionada();
            if (c == null) {
                return;
            }
        }
        new HistorialJD(this, c).setVisible(true);
        cargarTabla();
    }

    private void error(RuntimeException ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
    
    private String idUsuario;

        public MainJF(String idUsuario) {
        this();
        this.idUsuario = idUsuario;
        }
        
    private void cargarClasesAlumno() {
    DefaultTableModel modelo = new DefaultTableModel(
            new Object[]{"N. Clase", "Nombre de Clase", "Fecha", "Hora Inicio", 
                "Hora Fin", "Aula", "Registrar"}, 0
    ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    Alumno alumnoActual = Sesion.get().getAlumno(); // ajusta al getter real de Sesion
    if (alumnoActual == null) {
        return;
    }
    
    String hoy = java.time.LocalDate.now().toString();
    List<Clase> clases = new ClaseModel().listarPorAlumno(alumnoActual.getId());
    if (clases != null) {
        for (Clase c : clases) {
            String[] horas = partirHorario(c.getHorario());
            modelo.addRow(new Object[]{
                c.getId(),
                c.getMateria() != null ? c.getMateria().getNombre() : "",
                hoy,
                horas[0],
                horas[1],
                c.getNumeroAula(),
                "Registrar"
            });
        }
    }
        tblClases.setModel(modelo);
}

        private String[] partirHorario(String horario) {
            if (horario == null || horario.isBlank()) return new String[]{"", ""};
            String[] partes = horario.split("\\s*[-a]\\s*", 2);
            String inicio = partes[0].trim();
            String fin = partes.length > 1 ? partes[1].trim() : "";
            return new String[]{inicio, fin};
        }

    
    public static void main(String args[]) {
        App.main(args);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem MenuCerrarSesion;
    private javax.swing.JMenuItem MenuSalir;
    private javax.swing.JButton btnConsultarHistorial;
    private javax.swing.JButton btnEnviarCorreo;
    private javax.swing.JButton btnJustificarFalta;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenu jMenu5;
    private javax.swing.JMenuItem jMenuAdministrarAlumnos;
    private javax.swing.JMenuItem jMenuAdministrarCarreras;
    private javax.swing.JMenuItem jMenuAdministrarClases;
    private javax.swing.JMenuItem jMenuAdministrarMaestros;
    private javax.swing.JMenuItem jMenuAdministrarMaterias;
    private javax.swing.JMenu jMenuAlumnos;
    private javax.swing.JMenuBar jMenuBar;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenu jMenuCarrera;
    private javax.swing.JMenu jMenuClases;
    private javax.swing.JMenu jMenuMaestros;
    private javax.swing.JMenu jMenuMaterias;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPopupMenu.Separator jSeparator1;
    private javax.swing.JPopupMenu.Separator jSeparator3;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JTable tblClases;
    // End of variables declaration//GEN-END:variables
}
