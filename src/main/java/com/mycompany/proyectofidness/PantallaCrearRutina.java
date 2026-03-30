/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.proyectofidness;

/**
 *
 * @author yoder
 */
public class PantallaCrearRutina extends javax.swing.JFrame {
    
private Usuario usuarioActual;
    private GestorFidness gestor;
    private javax.swing.table.DefaultTableModel modeloTabla;
    
    private java.util.List<DetalleRutina> rutinaTemporal; 


    public PantallaCrearRutina(Usuario usuarioLogueado, GestorFidness gestorSistema) {
        initComponents();
        this.usuarioActual = usuarioLogueado;
        this.gestor = gestorSistema;
        this.rutinaTemporal = new java.util.ArrayList<>();
        this.setLocationRelativeTo(null);
        
        modeloTabla = (javax.swing.table.DefaultTableModel) tblRutinaTemporal.getModel();
        
        cargarEjerciciosEnCombo(); 
    }
    private void cargarEjerciciosEnCombo() {
        cmbEjercicios.removeAllItems();
        for (Ejercicio ej : gestor.getCatalogoEjercicios()) {
            cmbEjercicios.addItem(ej.getNombre());
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtNombreRutina = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        cmbEjercicios = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        txtSets = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtReps = new javax.swing.JTextField();
        btnAgregar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblRutinaTemporal = new javax.swing.JTable();
        btnGuardar = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();
        btnExportar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Ebrima", 1, 18)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("CREA UNA RUTINA");

        jLabel2.setFont(new java.awt.Font("Ebrima", 1, 12)); // NOI18N
        jLabel2.setText("Nombre de rutina:");

        txtNombreRutina.setFont(new java.awt.Font("Ebrima", 0, 12)); // NOI18N
        txtNombreRutina.addActionListener(this::txtNombreRutinaActionPerformed);

        jLabel3.setFont(new java.awt.Font("Ebrima", 1, 12)); // NOI18N
        jLabel3.setText("Seleccione el ejercicio");

        cmbEjercicios.setFont(new java.awt.Font("Ebrima", 0, 12)); // NOI18N
        cmbEjercicios.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbEjercicios.addActionListener(this::cmbEjerciciosActionPerformed);

        jLabel4.setFont(new java.awt.Font("Ebrima", 1, 12)); // NOI18N
        jLabel4.setText("Sets");

        txtSets.setFont(new java.awt.Font("Ebrima", 0, 12)); // NOI18N
        txtSets.addActionListener(this::txtSetsActionPerformed);

        jLabel5.setFont(new java.awt.Font("Ebrima", 1, 12)); // NOI18N
        jLabel5.setText("Reps");

        txtReps.setFont(new java.awt.Font("Ebrima", 0, 12)); // NOI18N
        txtReps.addActionListener(this::txtRepsActionPerformed);

        btnAgregar.setFont(new java.awt.Font("Ebrima", 1, 14)); // NOI18N
        btnAgregar.setText("Agregar a la Lista");
        btnAgregar.addActionListener(this::btnAgregarActionPerformed);

        tblRutinaTemporal.setFont(new java.awt.Font("Ebrima", 1, 14)); // NOI18N
        tblRutinaTemporal.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Ejercicio", "Sets", "Repeticiones"
            }
        ));
        jScrollPane1.setViewportView(tblRutinaTemporal);

        btnGuardar.setFont(new java.awt.Font("Ebrima", 1, 14)); // NOI18N
        btnGuardar.setText("Guardar Rutina");
        btnGuardar.addActionListener(this::btnGuardarActionPerformed);

        btnVolver.setFont(new java.awt.Font("Ebrima", 1, 14)); // NOI18N
        btnVolver.setText("Volver al Menú");
        btnVolver.addActionListener(this::btnVolverActionPerformed);

        btnExportar.setFont(new java.awt.Font("Ebrima", 1, 14)); // NOI18N
        btnExportar.setText("Exportar a txt");
        btnExportar.addActionListener(this::btnExportarActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnVolver, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnExportar, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(txtReps, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(txtSets, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(txtNombreRutina, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(cmbEjercicios, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addComponent(btnGuardar, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(btnAgregar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(36, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNombreRutina, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(36, 36, 36)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbEjercicios, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(29, 29, 29)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtSets, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(txtReps, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 51, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnExportar, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnVolver, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtNombreRutinaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNombreRutinaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNombreRutinaActionPerformed

    private void txtSetsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSetsActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSetsActionPerformed

    private void txtRepsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtRepsActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtRepsActionPerformed

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
      try {
            String nombreEjercicioSel = cmbEjercicios.getSelectedItem().toString();
            int sets = Integer.parseInt(txtSets.getText());
            int reps = Integer.parseInt(txtReps.getText());
            
            Ejercicio ejercicioEncontrado = null;
            for (Ejercicio ej : gestor.getCatalogoEjercicios()) {
                if (ej.getNombre().equals(nombreEjercicioSel)) {
                    ejercicioEncontrado = ej;
                    break;
                }
            }
        
            if (ejercicioEncontrado != null) {

                DetalleRutina nuevoDetalle = new DetalleRutina(ejercicioEncontrado, sets, reps, 60);
                rutinaTemporal.add(nuevoDetalle);
                
                Object[] fila = {
                    ejercicioEncontrado.getNombre(),
                    sets,
                    reps
                };
                modeloTabla.addRow(fila);
                
                txtSets.setText("");
                txtReps.setText("");
            }

        } catch (NumberFormatException ex) {

            javax.swing.JOptionPane.showMessageDialog(this, "Por favor, ingrese números válidos para Sets y Repeticiones.", "Error de formato", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
    String nombreRutina = txtNombreRutina.getText();
        
       
        if (nombreRutina.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Debe ponerle un nombre a la rutina.");
            return;
        }
        if (rutinaTemporal.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Debe agregar al menos un ejercicio a la rutina.");
            return;
        }

        int nuevoId = 100 + ((Cliente)usuarioActual).getMisRutinas().size(); 
        Rutina nuevaRutina = new Rutina(nuevoId, nombreRutina);
        
        for (DetalleRutina detalle : rutinaTemporal) {
            nuevaRutina.agregarDetalle(detalle);
        }

        if (usuarioActual instanceof Cliente) {
            ((Cliente) usuarioActual).agregarRutina(nuevaRutina);
            javax.swing.JOptionPane.showMessageDialog(this, "¡Rutina guardada exitosamente!");
            
            txtNombreRutina.setText("");
            modeloTabla.setRowCount(0);
            rutinaTemporal.clear();
        }
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void cmbEjerciciosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbEjerciciosActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbEjerciciosActionPerformed

    private void btnExportarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExportarActionPerformed
        String nombreRutina = txtNombreRutina.getText();
        
     
        if (nombreRutina.isEmpty() || rutinaTemporal.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Debe ponerle un nombre y agregar ejercicios antes de exportar.");
            return;
        }

        try {
           
            java.io.FileWriter writer = new java.io.FileWriter(nombreRutina + ".txt");
            
            writer.write("=== RUTINA DE ENTRENAMIENTO: " + nombreRutina.toUpperCase() + " ===\n");
            writer.write("Cliente: " + usuarioActual.getNombreCompleto() + "\n");
            writer.write("Fecha: " + java.time.LocalDate.now() + "\n");
            writer.write("--------------------------------------------------\n");
            
       
            for (DetalleRutina detalle : rutinaTemporal) {
                writer.write("- Ejercicio: " + detalle.getEjercicio().getNombre() + "\n");
                writer.write("  Tipo: " + detalle.getEjercicio().getTipoMuscular() + "\n");
                writer.write("  Series: " + detalle.getCantidadSets() + " | Repeticiones: " + detalle.getRepeticiones() + "\n\n");
            }
            
            writer.write("--------------------------------------------------\n");
            writer.write("¡A entrenar duro!\n");
            
            writer.close(); 
            
            javax.swing.JOptionPane.showMessageDialog(this, "¡Rutina exportada exitosamente como " + nombreRutina + ".txt!");
            
        } catch (java.io.IOException ex) {

            javax.swing.JOptionPane.showMessageDialog(this, "Error al crear el archivo: " + ex.getMessage(), "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnExportarActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
    
    PantallaMenuPrincipal menu = new PantallaMenuPrincipal(usuarioActual, gestor);
    menu.setVisible(true);

    this.dispose();
    }//GEN-LAST:event_btnVolverActionPerformed

    /**
     * @param args the command line arguments
     */


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnExportar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnVolver;
    private javax.swing.JComboBox<String> cmbEjercicios;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblRutinaTemporal;
    private javax.swing.JTextField txtNombreRutina;
    private javax.swing.JTextField txtReps;
    private javax.swing.JTextField txtSets;
    // End of variables declaration//GEN-END:variables
}
