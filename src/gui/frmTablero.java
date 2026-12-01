/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gui;

import clases.EstadoPedido;
import clases.Pedido;
import gestion.GestionPedido;
import java.time.LocalDate;
import javax.swing.table.DefaultTableModel;
import utilitario.Fechas;

/**
 *
 * @author Grupo POO 2026-2
 */
// Tablero con los pedidos activos agrupados por etapa de produccion y su fecha de entrega (RF10).
public class frmTablero extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(frmTablero.class.getName());

    private DefaultTableModel modelo;
    private GestionPedido gestionPedido;

    /**
     * Creates new form frmTablero
     */
    public frmTablero(GestionPedido gestionPedido) {
        initComponents();
        this.gestionPedido = gestionPedido;
        listarTablero();
    }

    // Cada columna es una etapa y cada celda un pedido con su fecha de entrega
    void listarTablero() {
        EstadoPedido[] etapas = {EstadoPedido.REGISTRADO, EstadoPedido.CONFIRMADO, EstadoPedido.EN_CORTE,
            EstadoPedido.EN_CONFECCION, EstadoPedido.EN_ACABADO, EstadoPedido.CONTROL_CALIDAD, EstadoPedido.LISTO_DESPACHO};
        LocalDate hoy = LocalDate.now();

        modelo = new DefaultTableModel();
        Pedido[][] columnas = new Pedido[etapas.length][];
        int maximo = 0;
        String resumen = "";
        for (int i = 0; i < etapas.length; i++) {
            modelo.addColumn(etapas[i].toString());
            columnas[i] = gestionPedido.pedidosEnEstados(new EstadoPedido[]{etapas[i]});
            if (columnas[i].length > maximo) {
                maximo = columnas[i].length;
            }
            resumen += etapas[i] + ": " + columnas[i].length + "   ";
        }

        for (int fila = 0; fila < maximo; fila++) {
            Object[] datos = new Object[etapas.length];
            for (int c = 0; c < etapas.length; c++) {
                if (fila < columnas[c].length) {
                    Pedido p = columnas[c][fila];
                    int dias = Fechas.diasEntre(hoy, p.getFechaEntrega());
                    String alerta = "";
                    if (dias < 0) {
                        alerta = " VENCIDO";
                    } else if (dias <= 3) {
                        alerta = " (!)";
                    }
                    datos[c] = "<html><b>N° " + p.getNumero() + "</b> " + p.getCliente().getNombre()
                            + "<br>" + p.totalPrendas() + " prendas - entrega " + Fechas.mostrar(p.getFechaEntrega())
                            + "<font color='red'>" + alerta + "</font></html>";
                }
            }
            modelo.addRow(datos);
        }
        tblTablero.setModel(modelo);
        tblTablero.setRowHeight(90);
        lblResumen.setText(resumen);
        lblActualizado.setText("Actualizado: " + Fechas.mostrar(hoy) + "   (!) = entrega en 3 dias o menos");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlCab = new javax.swing.JPanel();
        lblCabTitulo = new javax.swing.JLabel();
        lblCabSub = new javax.swing.JLabel();
        btnActualizar = new javax.swing.JButton();
        lblActualizado = new javax.swing.JLabel();
        scrTablero = new javax.swing.JScrollPane();
        tblTablero = new javax.swing.JTable();
        lblResumen = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Tablero de Pedidos por Etapa");
        setResizable(false);

        pnlCab.setBackground(new java.awt.Color(31, 58, 96));

        lblCabTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblCabTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblCabTitulo.setText("Tablero de Pedidos Activos");

        lblCabSub.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblCabSub.setForeground(new java.awt.Color(255, 255, 255));
        lblCabSub.setText("Pedidos agrupados por etapa de produccion con su fecha de entrega");

        javax.swing.GroupLayout pnlCabLayout = new javax.swing.GroupLayout(pnlCab);
        pnlCab.setLayout(pnlCabLayout);
        pnlCabLayout.setHorizontalGroup(
            pnlCabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCabLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblCabTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 1220, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlCabLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblCabSub, javax.swing.GroupLayout.PREFERRED_SIZE, 1220, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );
        pnlCabLayout.setVerticalGroup(
            pnlCabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCabLayout.createSequentialGroup()
                .addGap(6, 6, 6)
                .addComponent(lblCabTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlCabLayout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addComponent(lblCabSub, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        btnActualizar.setText("Actualizar");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });

        lblActualizado.setText(" ");

        scrTablero.setViewportView(tblTablero);

        lblResumen.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(pnlCab, javax.swing.GroupLayout.PREFERRED_SIZE, 1260, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0))
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(btnActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(150, 150, 150)
                .addComponent(lblActualizado, javax.swing.GroupLayout.PREFERRED_SIZE, 700, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(scrTablero, javax.swing.GroupLayout.PREFERRED_SIZE, 1230, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblResumen, javax.swing.GroupLayout.PREFERRED_SIZE, 1230, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(pnlCab, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0))
            .addGroup(layout.createSequentialGroup()
                .addGap(74, 74, 74)
                .addComponent(btnActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(74, 74, 74)
                .addComponent(lblActualizado, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(110, 110, 110)
                .addComponent(scrTablero, javax.swing.GroupLayout.PREFERRED_SIZE, 430, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(548, 548, 548)
                .addComponent(lblResumen, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        // TODO add your handling code here:
        listarTablero();
    }//GEN-LAST:event_btnActualizarActionPerformed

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            frmLogin login = new frmLogin();
            new frmTablero(login.getGestionPedido()).setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JLabel lblActualizado;
    private javax.swing.JLabel lblCabSub;
    private javax.swing.JLabel lblCabTitulo;
    private javax.swing.JLabel lblResumen;
    private javax.swing.JPanel pnlCab;
    private javax.swing.JScrollPane scrTablero;
    private javax.swing.JTable tblTablero;
    // End of variables declaration//GEN-END:variables
}
