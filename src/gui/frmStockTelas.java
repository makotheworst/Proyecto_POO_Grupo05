/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gui;

import clases.Tela;
import gestion.GestionPedido;
import gestion.GestionTela;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Gabriel Galvez
 */
// Consulta del stock de telas por tipo y color antes de registrar un pedido (RF10).
public class frmStockTelas extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(frmStockTelas.class.getName());

    private DefaultTableModel modelo;
    private GestionTela gestionTela;
    private GestionPedido gestionPedido;

    /**
     * Creates new form frmStockTelas
     */
    public frmStockTelas(GestionTela gestionTela, GestionPedido gestionPedido) {
        initComponents();
        modelo = new DefaultTableModel();
        modelo.addColumn("Codigo");
        modelo.addColumn("Tipo");
        modelo.addColumn("Color");
        modelo.addColumn("Stock (m)");
        modelo.addColumn("Reservado (m)");
        modelo.addColumn("Disponible (m)");
        modelo.addColumn("Minimo (m)");
        modelo.addColumn("Costo/m");
        modelo.addColumn("Estado");
        tblStock.setModel(modelo);

        this.gestionTela = gestionTela;
        this.gestionPedido = gestionPedido;

        //llenar los combos de tipo y color
        cboTipo.removeAllItems();
        cboTipo.addItem("Todos");
        String[] tipos = gestionTela.tiposDistintos();
        for (int i = 0; i < tipos.length; i++) {
            cboTipo.addItem(tipos[i]);
        }
        cboColor.removeAllItems();
        cboColor.addItem("Todos");
        String[] colores = gestionTela.coloresDistintos();
        for (int i = 0; i < colores.length; i++) {
            cboColor.addItem(colores[i]);
        }
        consultar();
    }

    void consultar() {
        String tipo = cboTipo.getSelectedItem().toString();
        String color = cboColor.getSelectedItem().toString();
        modelo.setNumRows(0);
        double totalStock = 0;
        double totalReservado = 0;
        for (int i = 0; i < gestionTela.obtenerTotalTelas(); i++) {
            Tela x = gestionTela.obtenerTelas()[i];
            if ((tipo.equalsIgnoreCase("Todos") || x.getTipo().equalsIgnoreCase(tipo))
                    && (color.equalsIgnoreCase("Todos") || x.getColor().equalsIgnoreCase(color))) {
                // Reservado: tela de pedidos Registrados o Confirmados que aun no pasan por corte
                double reservado = gestionPedido.metrosComprometidos(x, null);
                Object[] fila = {
                    x.getCodigo(),
                    x.getTipo(),
                    x.getColor(),
                    "" + Math.round(x.getMetrosStock() * 100) / 100.0,
                    "" + Math.round(reservado * 100) / 100.0,
                    "" + Math.round((x.getMetrosStock() - reservado) * 100) / 100.0,
                    "" + Math.round(x.getMetrosMinimo() * 100) / 100.0,
                    "S/ " + Math.round(x.getCostoPorMetro() * 100) / 100.0,
                    x.getSituacionStock()
                };
                modelo.addRow(fila);
                totalStock += x.getMetrosStock();
                totalReservado += reservado;
            }
        }
        Object[] total = {"TOTAL", "", "", "" + Math.round(totalStock * 100) / 100.0, "" + Math.round(totalReservado * 100) / 100.0,
            "" + Math.round((totalStock - totalReservado) * 100) / 100.0, "", "", ""};
        modelo.addRow(total);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlCab = new javax.swing.JPanel();
        lblCabTitulo = new javax.swing.JLabel();
        lblTipo = new javax.swing.JLabel();
        cboTipo = new javax.swing.JComboBox<>();
        lblColor = new javax.swing.JLabel();
        cboColor = new javax.swing.JComboBox<>();
        btnConsultar = new javax.swing.JButton();
        scrStock = new javax.swing.JScrollPane();
        tblStock = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Consulta de Stock de Telas");
        setResizable(false);

        pnlCab.setBackground(new java.awt.Color(31, 58, 96));

        lblCabTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblCabTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblCabTitulo.setText("Stock de Telas");

        javax.swing.GroupLayout pnlCabLayout = new javax.swing.GroupLayout(pnlCab);
        pnlCab.setLayout(pnlCabLayout);
        pnlCabLayout.setHorizontalGroup(
            pnlCabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCabLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblCabTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 940, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );
        pnlCabLayout.setVerticalGroup(
            pnlCabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCabLayout.createSequentialGroup()
                .addGap(6, 6, 6)
                .addComponent(lblCabTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        lblTipo.setText("Tipo:");

        cboTipo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboTipoActionPerformed(evt);
            }
        });

        lblColor.setText("Color:");

        cboColor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboColorActionPerformed(evt);
            }
        });

        btnConsultar.setText("Consultar");
        btnConsultar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConsultarActionPerformed(evt);
            }
        });

        scrStock.setViewportView(tblStock);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(pnlCab, javax.swing.GroupLayout.PREFERRED_SIZE, 980, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0))
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblTipo, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(55, 55, 55)
                .addComponent(cboTipo, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(300, 300, 300)
                .addComponent(lblColor, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(345, 345, 345)
                .addComponent(cboColor, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(560, 560, 560)
                .addComponent(btnConsultar, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(scrStock, javax.swing.GroupLayout.PREFERRED_SIZE, 950, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(pnlCab, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0))
            .addGroup(layout.createSequentialGroup()
                .addGap(76, 76, 76)
                .addComponent(lblTipo, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(76, 76, 76)
                .addComponent(cboTipo, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(76, 76, 76)
                .addComponent(lblColor, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(76, 76, 76)
                .addComponent(cboColor, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(75, 75, 75)
                .addComponent(btnConsultar, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(112, 112, 112)
                .addComponent(scrStock, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void cboTipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboTipoActionPerformed
        // TODO add your handling code here:
        if (modelo != null && cboTipo.getItemCount() > 0 && cboColor.getItemCount() > 0) {
            consultar();
        }
    }//GEN-LAST:event_cboTipoActionPerformed

    private void cboColorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboColorActionPerformed
        // TODO add your handling code here:
        if (modelo != null && cboTipo.getItemCount() > 0 && cboColor.getItemCount() > 0) {
            consultar();
        }
    }//GEN-LAST:event_cboColorActionPerformed

    private void btnConsultarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConsultarActionPerformed
        // TODO add your handling code here:
        consultar();
    }//GEN-LAST:event_btnConsultarActionPerformed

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
                if ("Nimbus".equalsIgnoreCase(info.getName())) {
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
            new frmStockTelas(login.getGestionTela(), login.getGestionPedido()).setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnConsultar;
    private javax.swing.JComboBox<String> cboColor;
    private javax.swing.JComboBox<String> cboTipo;
    private javax.swing.JLabel lblCabTitulo;
    private javax.swing.JLabel lblColor;
    private javax.swing.JLabel lblTipo;
    private javax.swing.JPanel pnlCab;
    private javax.swing.JScrollPane scrStock;
    private javax.swing.JTable tblStock;
    // End of variables declaration//GEN-END:variables
}
