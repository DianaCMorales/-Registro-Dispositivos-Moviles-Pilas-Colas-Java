/* UNED I Cuatrimestre 2024
* Estructura de datos (00825)
 Proyecto 3: Registro de Dispositivo Movil
Estudiante: Diana Morales Fuentes Ced: 402550101
 */
//---------------------------------------------------------------------------------------------------
public class MenuPrincipal extends javax.swing.JFrame {

    private ArbolBinario arbol;

    public MenuPrincipal(ArbolBinario arbol) {
        initComponents();
        this.arbol = arbol;
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        AgregarButton = new javax.swing.JButton();
        EliminarButton = new javax.swing.JButton();
        BusquedaButton = new javax.swing.JButton();
        PreOrdenButton = new javax.swing.JButton();
        PostOrdenButton = new javax.swing.JButton();
        InOrdenButton = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();
        jButton9 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(0, 51, 51));

        AgregarButton.setBackground(new java.awt.Color(102, 255, 102));
        AgregarButton.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        AgregarButton.setText("Registro de Dispositivo");
        AgregarButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AgregarButtonActionPerformed(evt);
            }
        });

        EliminarButton.setBackground(new java.awt.Color(0, 255, 153));
        EliminarButton.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        EliminarButton.setText("Eliminacion de Dispositivo");
        EliminarButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EliminarButtonActionPerformed(evt);
            }
        });

        BusquedaButton.setBackground(new java.awt.Color(0, 204, 102));
        BusquedaButton.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        BusquedaButton.setText("Busqueda ID Dispositivo");
        BusquedaButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BusquedaButtonActionPerformed(evt);
            }
        });

        PreOrdenButton.setBackground(new java.awt.Color(51, 204, 255));
        PreOrdenButton.setText("Recorrido PRE-ORDEN ");
        PreOrdenButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PreOrdenButtonActionPerformed(evt);
            }
        });

        PostOrdenButton.setBackground(new java.awt.Color(97, 155, 242));
        PostOrdenButton.setText("Recorrido POST-ORDEN");
        PostOrdenButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PostOrdenButtonActionPerformed(evt);
            }
        });

        InOrdenButton.setBackground(new java.awt.Color(148, 148, 249));
        InOrdenButton.setText("Recorrido IN-ORDEN ");
        InOrdenButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                InOrdenButtonActionPerformed(evt);
            }
        });

        jButton7.setBackground(new java.awt.Color(255, 153, 51));
        jButton7.setText("Mostrar altura del árbol");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });

        jButton8.setBackground(new java.awt.Color(255, 255, 51));
        jButton8.setText("Mostrar nodos hojas");
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });

        jButton9.setBackground(new java.awt.Color(255, 102, 102));
        jButton9.setText("Salir");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("REGISTRO DE DISPOSITIVOS MOVILES");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(EliminarButton)
                    .addComponent(BusquedaButton)
                    .addComponent(AgregarButton))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(PostOrdenButton)
                    .addComponent(PreOrdenButton)
                    .addComponent(InOrdenButton))
                .addGap(60, 60, 60))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(104, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(114, 114, 114))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jButton8)
                        .addGap(51, 51, 51)
                        .addComponent(jButton7)
                        .addGap(109, 109, 109))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jButton9)
                        .addGap(27, 27, 27))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(jLabel1)
                .addGap(37, 37, 37)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(PreOrdenButton)
                    .addComponent(AgregarButton))
                .addGap(44, 44, 44)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(PostOrdenButton)
                    .addComponent(BusquedaButton))
                .addGap(42, 42, 42)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(InOrdenButton)
                    .addComponent(EliminarButton))
                .addGap(55, 55, 55)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton7)
                    .addComponent(jButton8))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 63, Short.MAX_VALUE)
                .addComponent(jButton9)
                .addGap(45, 45, 45))
        );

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

    private void AgregarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AgregarButtonActionPerformed
        RegistroM RM = new RegistroM(arbol);
        RM.setVisible(true);
        RM.setLocationRelativeTo(this);
    }//GEN-LAST:event_AgregarButtonActionPerformed

    private void BusquedaButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BusquedaButtonActionPerformed
        BuscarMovil BM = new BuscarMovil(arbol);
        BM.setVisible(true);
        BM.setLocationRelativeTo(this);
    }//GEN-LAST:event_BusquedaButtonActionPerformed

    private void PreOrdenButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PreOrdenButtonActionPerformed
        RecorridoPreOrden PREO = new RecorridoPreOrden(arbol);
        PREO.setVisible(true);
        PREO.setLocationRelativeTo(this);
    }//GEN-LAST:event_PreOrdenButtonActionPerformed

    private void InOrdenButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_InOrdenButtonActionPerformed
        RecorridoInOrden INO = new RecorridoInOrden(arbol);
        INO.setVisible(true);
        INO.setLocationRelativeTo(this);
    }//GEN-LAST:event_InOrdenButtonActionPerformed

    private void PostOrdenButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PostOrdenButtonActionPerformed
        RecorridoPostOrden POSTO = new RecorridoPostOrden(arbol);
        POSTO.setVisible(true);
        POSTO.setLocationRelativeTo(this);
    }//GEN-LAST:event_PostOrdenButtonActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        NodosHojas NH = new NodosHojas(arbol);
        NH.setVisible(true);
        NH.setLocationRelativeTo(this);
    }//GEN-LAST:event_jButton8ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        AlturaArbol AA = new AlturaArbol(arbol);
        AA.setVisible(true);
        AA.setLocationRelativeTo(this);
    }//GEN-LAST:event_jButton7ActionPerformed

    private void EliminarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EliminarButtonActionPerformed
        EliminarMovil EM = new EliminarMovil(arbol);
        EM.setVisible(true);
        EM.setLocationRelativeTo(this);
    }//GEN-LAST:event_EliminarButtonActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(MenuPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MenuPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MenuPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MenuPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        ArbolBinario arbol = new ArbolBinario();
        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MenuPrincipal(arbol).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AgregarButton;
    private javax.swing.JButton BusquedaButton;
    private javax.swing.JButton EliminarButton;
    private javax.swing.JButton InOrdenButton;
    private javax.swing.JButton PostOrdenButton;
    private javax.swing.JButton PreOrdenButton;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton9;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
