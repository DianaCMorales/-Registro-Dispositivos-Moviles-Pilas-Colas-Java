
/* UNED I Cuatrimestre 2024
* Estructura de datos (00825)
 Proyecto 3: Registro de Dispositivo Movil
Estudiante: Diana Morales Fuentes Ced: 402550101
 */
import javax.swing.JOptionPane;

public class RegistroM extends javax.swing.JFrame {

    private final ArbolBinario arbol;

    public RegistroM(ArbolBinario arbol) {
        initComponents();
        this.arbol = arbol;
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        IDTextField = new javax.swing.JTextField();
        MarcaTextField = new javax.swing.JTextField();
        AnioTextField = new javax.swing.JTextField();
        SOCombobox = new javax.swing.JComboBox<>();
        GuardarButton = new javax.swing.JButton();
        SalirButton = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        panel1.setBackground(new java.awt.Color(153, 255, 102));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("REGISTRO DE DISPOSITIVOS MOVILES");

        jLabel2.setText("Numero de ID:");

        jLabel3.setText("Marca:");

        jLabel4.setText("Anio de creacion:");

        jLabel5.setText("Sistema Operativo: (SO)");

        SOCombobox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "• Android", "• iOS", "• Windows 10 Mobile", "• Symbian OS", "• Firefox OS", "• Ubuntu Touch", "• Harmony OS" }));
        SOCombobox.setSelectedIndex(-1);
        SOCombobox.setSelectedItem(null);

        GuardarButton.setBackground(new java.awt.Color(51, 204, 0));
        GuardarButton.setText("Guardar");
        GuardarButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                GuardarButtonActionPerformed(evt);
            }
        });

        SalirButton.setBackground(new java.awt.Color(255, 102, 102));
        SalirButton.setText("Salir");
        SalirButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SalirButtonActionPerformed(evt);
            }
        });

        jLabel6.setText("Creacion de nodos");

        javax.swing.GroupLayout panel1Layout = new javax.swing.GroupLayout(panel1);
        panel1.setLayout(panel1Layout);
        panel1Layout.setHorizontalGroup(
            panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panel1Layout.createSequentialGroup()
                        .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panel1Layout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addGap(18, 18, 18)
                                .addComponent(MarcaTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(panel1Layout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(SOCombobox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(panel1Layout.createSequentialGroup()
                                    .addComponent(jLabel4)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(AnioTextField))
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panel1Layout.createSequentialGroup()
                                    .addComponent(jLabel2)
                                    .addGap(30, 30, 30)
                                    .addComponent(IDTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel1Layout.createSequentialGroup()
                        .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(panel1Layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 108, Short.MAX_VALUE)
                                .addComponent(jLabel6))
                            .addGroup(panel1Layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(GuardarButton)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(SalirButton)))
                        .addGap(33, 33, 33))))
        );
        panel1Layout.setVerticalGroup(
            panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel6))
                .addGap(18, 18, 18)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(IDTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(MarcaTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(AnioTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(26, 26, 26)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(SOCombobox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(29, 29, 29)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(GuardarButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(SalirButton))
                .addGap(19, 19, 19))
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

    private void GuardarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_GuardarButtonActionPerformed
        //-----------------------------------------------------------------------------------
        //CAMPOS VACIOS
        // Verificar si algún campo está vacío o en blanco
        if (IDTextField.getText().trim().isEmpty() || MarcaTextField.getText().trim().isEmpty()
                || AnioTextField.getText().trim().isEmpty() || SOCombobox.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(this, "Por favor, complete todos los campos antes de guardar", "Campos Vacíos", JOptionPane.WARNING_MESSAGE);
            return;
        }
        //-----------------------------------------------------------------------------------
        //VALIDAR ANIO DE 4 DIGITOS
        String anioIngresado = AnioTextField.getText();
        try {
            int anio = Integer.parseInt(anioIngresado);
            if (!(anio > 1900 && anio <= 9999)) {
                JOptionPane.showMessageDialog(this, "Ingrese un año válido (mayor a 1900 y de 4 dígitos)", "Error", JOptionPane.ERROR_MESSAGE);
                AnioTextField.requestFocus();
                return;
            }
            //-----------------------------------------------------------------------------------
            //RECOGER DATOS
            //Al guardarse recoge cada dato según donde se ingresó
            int id = Integer.parseInt(IDTextField.getText());
            String marca = MarcaTextField.getText();
            int anioCreacion = anio; // Utilizamos la variable 'anio' validada
            String SO = SOCombobox.getSelectedItem().toString();

            //-----------------------------------------------------------------------------------
            //VERIFICAR ID EXISTENTE
            if (arbol.buscar(id) != null) {//llamado del metodo buscar si el id es diferente a nulo, o sea existe almenos un id
                JOptionPane.showMessageDialog(this, "El ID ya existe, ingrese un ID único", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            //-----------------------------------------------------------------------------------
            //CREACION DE OBJETO NUEVO
            Movil movil = new Movil(id, marca, anioCreacion, SO);

            //-----------------------------------------------------------------------------------
            //METODO DE AGREGAR AL ARBOL
            arbol.agregarNodo(id, marca, anioCreacion, SO);//datos que agrega al nuevo nodo
            JOptionPane.showMessageDialog(this, "Movil registrado correctamente.");
            //-----------------------------------------------------------------------------------
            //LIMPIAR CAMPOS
            limpiarFormulario();//Llamado del método, limpia los campos luego de cada creación
            //-----------------------------------------------------------------------------------

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Ingrese un año válido (mayor a 1900 y de 4 dígitos)", "Error", JOptionPane.ERROR_MESSAGE);
            AnioTextField.requestFocus();
        }

    }//GEN-LAST:event_GuardarButtonActionPerformed

    private void SalirButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SalirButtonActionPerformed
        this.dispose();
    }//GEN-LAST:event_SalirButtonActionPerformed

//-----------------------------------------------------------------------------------
    //LIMPIA LOS CAMPOS CADA QUE SE CREA UNO
    private void limpiarFormulario() {
        IDTextField.setText("");
        MarcaTextField.setText("");
        AnioTextField.setText("");
        SOCombobox.setSelectedIndex(-1);
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField AnioTextField;
    private javax.swing.JButton GuardarButton;
    private javax.swing.JTextField IDTextField;
    private javax.swing.JTextField MarcaTextField;
    private javax.swing.JComboBox<String> SOCombobox;
    private javax.swing.JButton SalirButton;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel panel1;
    // End of variables declaration//GEN-END:variables
}
