
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;


/* UNED I Cuatrimestre 2024
* Estructura de datos (00825)
 Proyecto 3: Registro de Dispositivo Movil
Estudiante: Diana Morales Fuentes Ced: 402550101
 */
//---------------------------------------------------------------------------------------------------
public class AlturaArbol extends javax.swing.JFrame {

    private DefaultTableModel modeloTabla;//modelo de la tabla
    private final ArbolBinario arbol;

    public AlturaArbol(ArbolBinario arbol) {
        initComponents();
        this.arbol = arbol;

        String[] columnas = {"Altura del Árbol"};
        modeloTabla = new DefaultTableModel(columnas, 0);

        // Mostrar la altura del árbol en la tabla
        mostrarAltura();

        //---------------------------------------------------------------------------------------------------
        //ANADIR JTABLE POR CODIGO
        JScrollPane scrollPane = crearTablaAltura();
        panel1.add(scrollPane); // Agregar el JScrollPane al panel principal

        //---------------------------------------------------------------------------------------------------
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        SalirButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        panel1.setBackground(new java.awt.Color(255, 204, 102));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("MOSTRAR ALTURA DEL ARBOL");

        jLabel2.setText("ES LA RAIZ O SERA CERO SI EL ARBOL ESTA VACIO");

        SalirButton.setBackground(new java.awt.Color(255, 102, 102));
        SalirButton.setText("Salir");
        SalirButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SalirButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panel1Layout = new javax.swing.GroupLayout(panel1);
        panel1.setLayout(panel1Layout);
        panel1Layout.setHorizontalGroup(
            panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel1Layout.createSequentialGroup()
                .addGap(95, 95, 95)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel1Layout.createSequentialGroup()
                .addContainerGap(80, Short.MAX_VALUE)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel1Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(75, 75, 75))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel1Layout.createSequentialGroup()
                        .addComponent(SalirButton)
                        .addGap(21, 21, 21))))
        );
        panel1Layout.setVerticalGroup(
            panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 213, Short.MAX_VALUE)
                .addComponent(SalirButton)
                .addGap(16, 16, 16))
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

    private void SalirButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SalirButtonActionPerformed
        this.dispose();
    }//GEN-LAST:event_SalirButtonActionPerformed
//---------------------------------------------------------------------------------------------------

    private JScrollPane crearTablaAltura() {

        // Crear la tabla y el JScrollPane
        JTable tabla = new JTable(modeloTabla);
        JScrollPane scrollPane = new JScrollPane(tabla);
        scrollPane.setBounds(150, 70, 100, 150);
        return scrollPane;

    }
//---------------------------------------------------------------------------------------------------
    //MUESTTRA A LA ALTURA EN LA TABLE 

    private void mostrarAltura() {
        // La variable altura sera igual al metodo de obtener altura que tiene como parametro la raiz del arbol
        int altura = obtenerAltura(arbol.raiz);

        // aqui motsrara la altura en la tabla
        Object[] rowData = {altura, "", "", ""}; // Altura es la única información que se muestra
        modeloTabla.addRow(rowData);
    }
    //---------------------------------------------------------------------------------------------------

    private int obtenerAltura(NodoArbol nodo) {
        if (nodo == null) {//SI ES NULO ES PORQUE NO HAY NADA
            return 0; // Altura de un árbol vacío es 0
        } else {
            // Calculara la altura de los subárboles izquierdo y derecho
            int alturaIzquierda = obtenerAltura(nodo.hijoIzquierdo);
            int alturaDerecha = obtenerAltura(nodo.hijoDerecho);

            // La altura del árbol es la máxima altura de los subárboles izquierdo y derecho más 1
            return Math.max(alturaIzquierda, alturaDerecha) + 1;
        }
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton SalirButton;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel panel1;
    // End of variables declaration//GEN-END:variables
}
