/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gui;

import clases.TablaReporte;
import gestion.GestionEmpleado;
import gestion.GestionInsumo;
import gestion.GestionPedido;
import gestion.GestionReporte;
import gestion.GestionTela;
import java.time.LocalDate;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import utilitario.Fechas;

/**
 *
 * @author Grupo POO 2026-2
 */
// Reportes para la toma de decisiones, calculados desde los arreglos de objetos (RF08).
// Solo Administrador.
public class frmReportes extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(frmReportes.class.getName());

    private DefaultTableModel modelo;
    private GestionReporte gestionReporte;
    private String[] descripciones = {
        "Prendas de los pedidos registrados en el rango (por fecha de pedido), agrupadas por modelo, talla y color.",
        "Metros de tela usados por pedido, merma del 5% y prendas defectuosas detectadas en control de calidad.",
        "Telas e insumos cuyo stock actual esta por debajo del stock minimo definido.",
        "Pedidos vendidos (no cancelados) por cada Ejecutivo de Ventas, con prendas y monto con IGV.",
        "Pedidos entregados por cada Jefe de Produccion y cuantos se despacharon a tiempo.",
        "Ingresos sin IGV y margen (precio de venta menos costo de produccion) de los pedidos despachados en el rango."
    };

    /**
     * Creates new form frmReportes
     */
    public frmReportes(GestionPedido gestionPedido, GestionEmpleado gestionEmpleado,
            GestionTela gestionTela, GestionInsumo gestionInsumo) {
        initComponents();
        //Instanciamos
        gestionReporte = new GestionReporte(gestionPedido, gestionEmpleado, gestionTela, gestionInsumo);
        LocalDate hoy = LocalDate.now();
        txtDesde.setText(Fechas.mostrar(hoy.minusDays(60)));
        txtHasta.setText(Fechas.mostrar(hoy.plusDays(30)));
        generar();
    }

    void generar() {
        int tipo = cboReporte.getSelectedIndex();
        lblDescripcion.setText("<html>" + descripciones[tipo] + "</html>");

        // solo el reporte 1 y el 6 usan el rango de fechas
        boolean usaFechas = tipo == 0 || tipo == 5;
        txtDesde.setEnabled(usaFechas);
        txtHasta.setEnabled(usaFechas);
        LocalDate desde = Fechas.leer(txtDesde.getText());
        LocalDate hasta = Fechas.leer(txtHasta.getText());
        if (usaFechas) {
            if (desde == null) {
                JOptionPane.showMessageDialog(this, "Ingrese la fecha Desde (dd/mm/aaaa)");
                txtDesde.requestFocus();
                return;
            }
            if (hasta == null || hasta.isBefore(desde)) {
                JOptionPane.showMessageDialog(this, "Ingrese la fecha Hasta (dd/mm/aaaa), posterior a Desde");
                txtHasta.requestFocus();
                return;
            }
        }

        TablaReporte tabla;
        if (tipo == 0) {
            tabla = gestionReporte.produccion(desde, hasta);
        } else if (tipo == 1) {
            tabla = gestionReporte.consumoPorPedido();
        } else if (tipo == 2) {
            tabla = gestionReporte.stockMinimo();
        } else if (tipo == 3) {
            tabla = gestionReporte.productividadEjecutivos();
        } else if (tipo == 4) {
            tabla = gestionReporte.productividadJefes();
        } else {
            tabla = gestionReporte.ingresosYMargen(desde, hasta);
        }

        // pasar el reporte a la tabla
        modelo = new DefaultTableModel();
        for (int i = 0; i < tabla.getColumnas().length; i++) {
            modelo.addColumn(tabla.getColumnas()[i]);
        }
        for (int i = 0; i < tabla.getTotalFilas(); i++) {
            modelo.addRow(tabla.getFilas()[i]);
        }
        tblReporte.setModel(modelo);
        lblFilas.setText("Filas: " + (tabla.getTotalFilas() - 1) + " + total");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlCab = new javax.swing.JPanel();
        lblCabTitulo = new javax.swing.JLabel();
        lblCabSub = new javax.swing.JLabel();
        lblReporte = new javax.swing.JLabel();
        cboReporte = new javax.swing.JComboBox<>();
        lblDesde = new javax.swing.JLabel();
        txtDesde = new javax.swing.JTextField();
        lblHasta = new javax.swing.JLabel();
        txtHasta = new javax.swing.JTextField();
        btnGenerar = new javax.swing.JButton();
        lblDescripcion = new javax.swing.JLabel();
        scrReporte = new javax.swing.JScrollPane();
        tblReporte = new javax.swing.JTable();
        lblFilas = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Reportes Gerenciales");
        setResizable(false);

        pnlCab.setBackground(new java.awt.Color(31, 58, 96));

        lblCabTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblCabTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblCabTitulo.setText("Reportes Gerenciales");

        lblCabSub.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblCabSub.setForeground(new java.awt.Color(255, 255, 255));
        lblCabSub.setText("Produccion, consumo y merma, stock minimo, productividad e ingresos");

        javax.swing.GroupLayout pnlCabLayout = new javax.swing.GroupLayout(pnlCab);
        pnlCab.setLayout(pnlCabLayout);
        pnlCabLayout.setHorizontalGroup(
            pnlCabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCabLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblCabTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 1060, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlCabLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblCabSub, javax.swing.GroupLayout.PREFERRED_SIZE, 1060, javax.swing.GroupLayout.PREFERRED_SIZE)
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

        lblReporte.setText("Reporte:");

        cboReporte.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1. Produccion por modelo, talla y color", "2. Consumo de tela, merma y defectuosas por pedido", "3. Telas e insumos bajo stock minimo", "4. Productividad: pedidos vendidos por ejecutivo", "5. Productividad: entregas a tiempo por jefe de produccion", "6. Ingresos y margen por tipo de prenda" }));
        cboReporte.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboReporteActionPerformed(evt);
            }
        });

        lblDesde.setText("Desde:");

        lblHasta.setText("Hasta:");

        btnGenerar.setText("Generar");
        btnGenerar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGenerarActionPerformed(evt);
            }
        });

        lblDescripcion.setForeground(new java.awt.Color(60, 60, 60));

        scrReporte.setViewportView(tblReporte);

        lblFilas.setText("Filas: 0");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(pnlCab, javax.swing.GroupLayout.PREFERRED_SIZE, 1100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0))
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblReporte, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(75, 75, 75)
                .addComponent(cboReporte, javax.swing.GroupLayout.PREFERRED_SIZE, 380, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(470, 470, 470)
                .addComponent(lblDesde, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(520, 520, 520)
                .addComponent(txtDesde, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(635, 635, 635)
                .addComponent(lblHasta, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(680, 680, 680)
                .addComponent(txtHasta, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(795, 795, 795)
                .addComponent(btnGenerar, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblDescripcion, javax.swing.GroupLayout.PREFERRED_SIZE, 1070, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(scrReporte, javax.swing.GroupLayout.PREFERRED_SIZE, 1070, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblFilas, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(pnlCab, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0))
            .addGroup(layout.createSequentialGroup()
                .addGap(78, 78, 78)
                .addComponent(lblReporte, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(78, 78, 78)
                .addComponent(cboReporte, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(78, 78, 78)
                .addComponent(lblDesde, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(78, 78, 78)
                .addComponent(txtDesde, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(78, 78, 78)
                .addComponent(lblHasta, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(78, 78, 78)
                .addComponent(txtHasta, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(77, 77, 77)
                .addComponent(btnGenerar, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(110, 110, 110)
                .addComponent(lblDescripcion, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(150, 150, 150)
                .addComponent(scrReporte, javax.swing.GroupLayout.PREFERRED_SIZE, 420, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(578, 578, 578)
                .addComponent(lblFilas, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void cboReporteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboReporteActionPerformed
        // TODO add your handling code here:
        if (gestionReporte != null) {
            generar();
        }
    }//GEN-LAST:event_cboReporteActionPerformed

    private void btnGenerarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerarActionPerformed
        // TODO add your handling code here:
        generar();
    }//GEN-LAST:event_btnGenerarActionPerformed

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
            new frmReportes(login.getGestionPedido(), login.getGestionEmpleado(),
                    login.getGestionTela(), login.getGestionInsumo()).setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnGenerar;
    private javax.swing.JComboBox<String> cboReporte;
    private javax.swing.JLabel lblCabSub;
    private javax.swing.JLabel lblCabTitulo;
    private javax.swing.JLabel lblDescripcion;
    private javax.swing.JLabel lblDesde;
    private javax.swing.JLabel lblFilas;
    private javax.swing.JLabel lblHasta;
    private javax.swing.JLabel lblReporte;
    private javax.swing.JPanel pnlCab;
    private javax.swing.JScrollPane scrReporte;
    private javax.swing.JTable tblReporte;
    private javax.swing.JTextField txtDesde;
    private javax.swing.JTextField txtHasta;
    // End of variables declaration//GEN-END:variables
}
