
/* UNED I Cuatrimestre 2024
* Estructura de datos (00825)
 Proyecto 3: Registro de Dispositivo Movil
Estudiante: Diana Morales Fuentes Ced: 402550101
 */
//---------------------------------------------------------------------------------------------------
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
//---------------------------------------------------------------------------------------------------

public class NodosHojas extends javax.swing.JFrame {

    private DefaultTableModel modeloTabla;//modelo de la tabla
    private final ArbolBinario arbol;

    public NodosHojas(ArbolBinario arbol) {
        initComponents();
        this.arbol = arbol;

        String[] columnas = {"ID", "Marca", "anioCreacion", "Sistema Operativo"};
        modeloTabla = new DefaultTableModel(columnas, 0);

        // Recorrer el árbol en profundidad para encontrar los nodos hojas
        encontrarNodosHojas(arbol.raiz);
        //---------------------------------------------------------------------------------------------------
        //ANADIR JTABLE POR CODIGO

        JScrollPane scrollPane = crearTablaNodosHojas();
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

        panel1.setBackground(new java.awt.Color(255, 255, 102));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("MOSTRAR LOS NODOS HOJAS DEL ARBOL");

        jLabel2.setText("Nodos que no tienen hijos");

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
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panel1Layout.createSequentialGroup()
                        .addGap(66, 66, 66)
                        .addComponent(jLabel1))
                    .addGroup(panel1Layout.createSequentialGroup()
                        .addGap(118, 118, 118)
                        .addComponent(jLabel2)))
                .addContainerGap(104, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel1Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(SalirButton)
                .addGap(15, 15, 15))
        );
        panel1Layout.setVerticalGroup(
            panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel1Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 257, Short.MAX_VALUE)
                .addComponent(SalirButton)
                .addGap(17, 17, 17))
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

    private JScrollPane crearTablaNodosHojas() {

        // Crear la tabla y el JScrollPane
        JTable tabla = new JTable(modeloTabla);
        JScrollPane scrollPane = new JScrollPane(tabla);
        scrollPane.setBounds(15, 100, 410, 200);
        return scrollPane;

    }
//---------------------------------------------------------------------------------------------------

    private void encontrarNodosHojas(NodoArbol nodo) {
        if (nodo != null) {
            // Verificara primero si el nodo actual es una hoja (no tiene hijos)
            if (nodo.hijoIzquierdo == null && nodo.hijoDerecho == null) {//al ser nulo no existe

                // Agregar el nodo hoja al modelo de tabla
                Object[] rowData = {nodo.ID, nodo.marca, nodo.anioCreacion, nodo.SO};
                modeloTabla.addRow(rowData);
            }

            // Recorrer en profundidad los hijos izquierdo y derecho del nodo actual
            encontrarNodosHojas(nodo.hijoIzquierdo);
            encontrarNodosHojas(nodo.hijoDerecho);
        }
    }
//---------------------------------------------------------------------------------------------------
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton SalirButton;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel panel1;
    // End of variables declaration//GEN-END:variables
}
