
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/* UNED I Cuatrimestre 2024
* Estructura de datos (00825)
 Proyecto 3: Registro de Dispositivo Movil
Estudiante: Diana Morales Fuentes Ced: 402550101
 */
//-----------------------------------------------------------------------------------
public class EliminarMovil extends javax.swing.JFrame {

    private DefaultTableModel modeloTabla;//modelo de la tabla
    private final ArbolBinario arbol;

    public EliminarMovil(ArbolBinario arbol) {
        initComponents();
        this.arbol = arbol;

        //---------------------------------------------------------------------------------------------------
        //ANADIR JTABLE POR CODIGO
        JScrollPane scrollPane = crearTablaMovil();
        panel1.add(scrollPane); // Agregar el JScrollPane al panel principal

        //---------------------------------------------------------------------------------------------------
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        SalirButton2 = new javax.swing.JButton();
        EliminarButton = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        IDTextField = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        panel1.setBackground(new java.awt.Color(51, 255, 153));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("ELIMINACION DE DISPOSITIVO MOVIL");

        jLabel2.setText("ELIMINAR NODOS");

        SalirButton2.setBackground(new java.awt.Color(255, 102, 102));
        SalirButton2.setText("Salir");
        SalirButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SalirButton2ActionPerformed(evt);
            }
        });

        EliminarButton.setBackground(new java.awt.Color(255, 255, 51));
        EliminarButton.setText("Eliminar Nodo");
        EliminarButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EliminarButtonActionPerformed(evt);
            }
        });

        jLabel3.setText("Digite el ID del dispositivo a eliminar");

        IDTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                IDTextFieldActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panel1Layout = new javax.swing.GroupLayout(panel1);
        panel1.setLayout(panel1Layout);
        panel1Layout.setHorizontalGroup(
            panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(SalirButton2)
                .addGap(32, 32, 32))
            .addGroup(panel1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addGroup(panel1Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(IDTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(36, 36, 36)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(EliminarButton)
                    .addComponent(jLabel2))
                .addContainerGap(38, Short.MAX_VALUE))
        );
        panel1Layout.setVerticalGroup(
            panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2))
                .addGap(28, 28, 28)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(EliminarButton)
                    .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel3)
                        .addComponent(IDTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 233, Short.MAX_VALUE)
                .addComponent(SalirButton2)
                .addGap(23, 23, 23))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void SalirButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SalirButton2ActionPerformed
        this.dispose();
    }//GEN-LAST:event_SalirButton2ActionPerformed

    private void IDTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_IDTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_IDTextFieldActionPerformed

    private void EliminarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EliminarButtonActionPerformed
        String idText = IDTextField.getText();// Obtiene primero el ID ingresado en el campo de texto
        //---------------------------------------------------------------------------------------------------
        //VERIFICAR CAMPOS VACIOS
        if (idText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, ingrese un ID válido.");
            return;
        }
        //---------------------------------------------------------------------------------------------------
        //CONVERTIR EL ID INGRESADO EN EL TEXTFIELD A UN INT
        int id;
        try {
            id = Integer.parseInt(idText); // aqui se convierte el texto del ID a un número entero

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El ID debe ser un número entero.");
            return;
        }
        //---------------------------------------------------------------------------------------------------
        //REALIZA LA BUSQUEDA LLAMANDO AL METODO 
        boolean eliminado = arbol.eliminar(id);
        //---------------------------------------------------------------------------------------------------
        // Verificar si se eliminó el nodo
        if (eliminado) {
            JOptionPane.showMessageDialog(this, "Nodo eliminado exitosamente.");
        } 
        //-----------------------------------------------------------------------------------
        //LIMPIAR CAMPOS
        limpiarFormulario();//Llamado del método, limpia los campos luego de cada creación
        //-----------------------------------------------------------------------------------
    }//GEN-LAST:event_EliminarButtonActionPerformed
//---------------------------------------------------------------------------------------------------

    private JScrollPane crearTablaMovil() {
        // Crear modelo de tabla
        String[] columnas = {"ID", "Marca", " AnioCreacion", " Sistema operativo"};
        modeloTabla = new DefaultTableModel(columnas, 0);

        // Crear la tabla y el JScrollPane
        JTable tabla = new JTable(modeloTabla);
        JScrollPane scrollPane = new JScrollPane(tabla);
        scrollPane.setBounds(15, 100, 410, 200);
        return scrollPane;

    }
//---------------------------------------------------------------------------------------------------

    //LIMPIA LOS CAMPOS CADA SE ELIMINA UNO

    private void limpiarFormulario() {
        IDTextField.setText("");
    }
    //---------------------------------------------------------------------------------------------------

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton EliminarButton;
    private javax.swing.JTextField IDTextField;
    private javax.swing.JButton SalirButton;
    private javax.swing.JButton SalirButton1;
    private javax.swing.JButton SalirButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel panel1;
    // End of variables declaration//GEN-END:variables
}
