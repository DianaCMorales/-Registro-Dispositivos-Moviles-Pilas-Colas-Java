/* UNED I Cuatrimestre 2024
* Estructura de datos (00825)
 Proyecto 3: Registro de Dispositivo Movil
Estudiante: Diana Morales Fuentes Ced: 402550101
 */
//-----------------------------------------------------------------------------------
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class BuscarMovil extends javax.swing.JFrame {

    private DefaultTableModel modeloTabla;//modelo de la tabla
    private final ArbolBinario arbol;

    public BuscarMovil(ArbolBinario arbol) {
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

        jButton1 = new javax.swing.JButton();
        panel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        IDTextField = new javax.swing.JTextField();
        SalirButton = new javax.swing.JButton();
        BuscarButton = new javax.swing.JButton();

        jButton1.setText("jButton1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        panel1.setBackground(new java.awt.Color(13, 193, 103));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("BUSCAR NODOS");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("BUSQUEDA DE UN DISPOSITIVO MOVIL");

        jLabel3.setText("Digite el ID del dispositivo movil:");

        SalirButton.setBackground(new java.awt.Color(255, 102, 102));
        SalirButton.setText("Salir");
        SalirButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SalirButtonActionPerformed(evt);
            }
        });

        BuscarButton.setBackground(new java.awt.Color(204, 255, 51));
        BuscarButton.setText("Buscar");
        BuscarButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BuscarButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panel1Layout = new javax.swing.GroupLayout(panel1);
        panel1.setLayout(panel1Layout);
        panel1Layout.setHorizontalGroup(
            panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panel1Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(IDTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(33, 33, 33)
                        .addComponent(BuscarButton)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel1Layout.createSequentialGroup()
                        .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(panel1Layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(SalirButton))
                            .addGroup(panel1Layout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 86, Short.MAX_VALUE)
                                .addComponent(jLabel1)))
                        .addGap(24, 24, 24))))
        );
        panel1Layout.setVerticalGroup(
            panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2))
                .addGap(18, 18, 18)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel3)
                    .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(IDTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(BuscarButton)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 259, Short.MAX_VALUE)
                .addComponent(SalirButton)
                .addGap(29, 29, 29))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BuscarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BuscarButtonActionPerformed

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
        NodoArbol nodoBuscado = arbol.BuscarNodo(id);//LLAMADO DEL METODO DE BUSCAR NODO 
        //---------------------------------------------------------------------------------------------------
        // Verifica si se encontró el nodo
        if (nodoBuscado != null) {//si encontro algo lo agrega a la tabla
            
            // Limpia el modelo de la tabla antes de agregar los nuevos datos
            modeloTabla.setRowCount(0);
            //---------------------------------------------------------------------------------------------------
            // Agregar los datos del nodo al modelo de la tabla
            Object[] rowData = {nodoBuscado.ID, nodoBuscado.marca, nodoBuscado.anioCreacion, nodoBuscado.SO};
            modeloTabla.addRow(rowData);
            //---------------------------------------------------------------------------------------------------
        } else {
            // Mostrar un mensaje si el nodo no fue encontrado
            JOptionPane.showMessageDialog(this, "No se encontró ningún dispositivo móvil con el ID proporcionado.");
        }
        //-----------------------------------------------------------------------------------
        //LIMPIAR CAMPOS
        limpiarFormulario();//Llamado del método, limpia los campos luego de cada creación
        //-----------------------------------------------------------------------------------


    }//GEN-LAST:event_BuscarButtonActionPerformed

    private void SalirButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SalirButtonActionPerformed
        this.dispose();
    }//GEN-LAST:event_SalirButtonActionPerformed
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
    //LIMPIA LOS CAMPOS CADA SE BUSCA UNO

    private void limpiarFormulario() {
        IDTextField.setText("");
    }
    //---------------------------------------------------------------------------------------------------
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BuscarButton;
    private javax.swing.JTextField IDTextField;
    private javax.swing.JButton SalirButton;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel panel1;
    // End of variables declaration//GEN-END:variables
}
