/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gui;

import clases.DetallePedido;
import clases.EstadoPedido;
import clases.ItemPaquete;
import clases.JefeProduccion;
import clases.Pedido;
import gestion.GestionPedido;
import java.time.LocalDate;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import utilitario.Fechas;
import utilitario.Validador;

/**
 *
 * @author Grupo POO 2026-2
 */
// Registro del avance de produccion y del control de calidad (RF06). Solo Jefe de Produccion.
public class frmProduccion extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(frmProduccion.class.getName());

    private DefaultTableModel modelo;
    private DefaultTableModel modeloCalidad;
    private GestionPedido gestionPedido;
    private JefeProduccion jefe;
    private Pedido[] pedidosTabla;
    private Pedido pedidoCalidad;

    /**
     * Creates new form frmProduccion
     */
    public frmProduccion(GestionPedido gestionPedido, JefeProduccion jefe) {
        initComponents();
        modelo = new DefaultTableModel();
        modelo.addColumn("N°");
        modelo.addColumn("Cliente");
        modelo.addColumn("Prendas");
        modelo.addColumn("Entrega");
        modelo.addColumn("Dias rest.");
        modelo.addColumn("Estado");
        modelo.addColumn("Acabado");
        modelo.addColumn("Jefe");
        tblProduccion.setModel(modelo);

        // En esta tabla el jefe escribe las prendas defectuosas (columna 4)
        modeloCalidad = new DefaultTableModel();
        modeloCalidad.addColumn("Linea");
        modeloCalidad.addColumn("Descripcion");
        modeloCalidad.addColumn("Talla");
        modeloCalidad.addColumn("Cantidad");
        modeloCalidad.addColumn("Defectuosas");
        tblCalidad.setModel(modeloCalidad);

        this.gestionPedido = gestionPedido;
        this.jefe = jefe;
        pedidosTabla = new Pedido[0];
        pedidoCalidad = null;
        listarPedidos();
    }

    // Solo se muestran los pedidos que estan en planta
    void listarPedidos() {
        EstadoPedido[] estadosProduccion = {EstadoPedido.CONFIRMADO, EstadoPedido.EN_CORTE, EstadoPedido.EN_CONFECCION,
            EstadoPedido.EN_ACABADO, EstadoPedido.CONTROL_CALIDAD, EstadoPedido.LISTO_DESPACHO};
        pedidosTabla = gestionPedido.pedidosEnEstados(estadosProduccion);
        modelo.setNumRows(0);
        for (int i = 0; i < pedidosTabla.length; i++) {
            Pedido p = pedidosTabla[i];
            Object[] fila = {
                p.getNumero(),
                p.getCliente().getNombre(),
                p.totalPrendas(),
                Fechas.mostrar(p.getFechaEntrega()),
                Fechas.diasEntre(LocalDate.now(), p.getFechaEntrega()),
                p.getEstado(),
                Validador.siNo(p.incluyeAcabado()),
                p.getNombreJefe()
            };
            modelo.addRow(fila);
        }
        txtDetalle.setText("");
        listarCalidad(null);
    }

    // Llena la tabla de control de calidad si el pedido esta en esa etapa
    void listarCalidad(Pedido p) {
        modeloCalidad.setNumRows(0);
        pedidoCalidad = null;
        if (p == null || p.getEstado() != EstadoPedido.CONTROL_CALIDAD) {
            return;
        }
        pedidoCalidad = p;
        for (int i = 0; i < p.getTotalDetalles(); i++) {
            DetallePedido d = p.getDetalles()[i];
            Object[] fila = {i + 1, d.getModelo().getNombre() + " " + d.getColor(), d.getTalla(), d.getCantidad(), 0};
            modeloCalidad.addRow(fila);
        }
        for (int i = 0; i < p.getTotalPaquetes(); i++) {
            ItemPaquete it = p.getPaquetes()[i];
            Object[] fila = {p.getTotalDetalles() + i + 1, "Paquete " + it.getPaquete().getNombre(),
                it.getTalla(), it.totalPrendas(), 0};
            modeloCalidad.addRow(fila);
        }
    }

    Pedido pedidoSeleccionado() {
        int fila = tblProduccion.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un pedido de la tabla");
            return null;
        }
        return pedidosTabla[fila];
    }

    // Revisa que el pedido este en el estado que pide el boton
    boolean estaEn(Pedido p, EstadoPedido esperado, String accion) {
        if (p.getEstado() != esperado) {
            JOptionPane.showMessageDialog(this, "No se puede " + accion + ": el pedido N° " + p.getNumero()
                    + " esta en " + p.getEstado() + " y debe estar en " + esperado, "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    // Vuelve a listar, deja marcado el pedido y muestra el mensaje
    void despuesDe(Pedido p, String mensaje) {
        listarPedidos();
        for (int i = 0; i < pedidosTabla.length; i++) {
            if (pedidosTabla[i] == p) {
                tblProduccion.setRowSelectionInterval(i, i);
                txtDetalle.setText(p.describir());
                txtDetalle.setCaretPosition(0);
                listarCalidad(p);
            }
        }
        JOptionPane.showMessageDialog(this, mensaje);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlCab = new javax.swing.JPanel();
        lblCabTitulo = new javax.swing.JLabel();
        lblCabSub = new javax.swing.JLabel();
        btnActualizar = new javax.swing.JButton();
        scrProduccion = new javax.swing.JScrollPane();
        tblProduccion = new javax.swing.JTable();
        scrDetalle = new javax.swing.JScrollPane();
        txtDetalle = new javax.swing.JTextArea();
        pnlAcciones = new javax.swing.JPanel();
        btnIniciarCorte = new javax.swing.JButton();
        btnIniciarConfeccion = new javax.swing.JButton();
        btnTerminarConfeccion = new javax.swing.JButton();
        btnTerminarAcabado = new javax.swing.JButton();
        pnlCalidad = new javax.swing.JPanel();
        scrCalidad = new javax.swing.JScrollPane();
        tblCalidad = new javax.swing.JTable();
        lblCalidad = new javax.swing.JLabel();
        btnRegistrarCalidad = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Avance de Produccion y Control de Calidad");
        setResizable(false);

        pnlCab.setBackground(new java.awt.Color(31, 58, 96));

        lblCabTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblCabTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblCabTitulo.setText("Avance de Produccion");

        lblCabSub.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblCabSub.setForeground(new java.awt.Color(255, 255, 255));
        lblCabSub.setText("Corte, confeccion, acabado y control de calidad de los pedidos confirmados");

        javax.swing.GroupLayout pnlCabLayout = new javax.swing.GroupLayout(pnlCab);
        pnlCab.setLayout(pnlCabLayout);
        pnlCabLayout.setHorizontalGroup(
            pnlCabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCabLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblCabTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 1150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlCabLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblCabSub, javax.swing.GroupLayout.PREFERRED_SIZE, 1150, javax.swing.GroupLayout.PREFERRED_SIZE)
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

        tblProduccion.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblProduccionMouseClicked(evt);
            }
        });
        scrProduccion.setViewportView(tblProduccion);

        txtDetalle.setEditable(false);
        txtDetalle.setColumns(20);
        txtDetalle.setFont(new java.awt.Font("Monospaced", 0, 12)); // NOI18N
        txtDetalle.setRows(5);
        scrDetalle.setViewportView(txtDetalle);

        pnlAcciones.setBorder(javax.swing.BorderFactory.createTitledBorder("Avance de produccion"));

        btnIniciarCorte.setText("1. Iniciar corte");
        btnIniciarCorte.setToolTipText("Descuenta tela e insumos");
        btnIniciarCorte.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIniciarCorteActionPerformed(evt);
            }
        });

        btnIniciarConfeccion.setText("2. Iniciar confeccion");
        btnIniciarConfeccion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIniciarConfeccionActionPerformed(evt);
            }
        });

        btnTerminarConfeccion.setText("3. Terminar confeccion");
        btnTerminarConfeccion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTerminarConfeccionActionPerformed(evt);
            }
        });

        btnTerminarAcabado.setText("4. Terminar acabado");
        btnTerminarAcabado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTerminarAcabadoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlAccionesLayout = new javax.swing.GroupLayout(pnlAcciones);
        pnlAcciones.setLayout(pnlAccionesLayout);
        pnlAccionesLayout.setHorizontalGroup(
            pnlAccionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlAccionesLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(btnIniciarCorte, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlAccionesLayout.createSequentialGroup()
                .addGap(225, 225, 225)
                .addComponent(btnIniciarConfeccion, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlAccionesLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(btnTerminarConfeccion, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlAccionesLayout.createSequentialGroup()
                .addGap(225, 225, 225)
                .addComponent(btnTerminarAcabado, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );
        pnlAccionesLayout.setVerticalGroup(
            pnlAccionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlAccionesLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(btnIniciarCorte, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlAccionesLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(btnIniciarConfeccion, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlAccionesLayout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addComponent(btnTerminarConfeccion, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlAccionesLayout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addComponent(btnTerminarAcabado, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        pnlCalidad.setBorder(javax.swing.BorderFactory.createTitledBorder("Control de calidad (prendas defectuosas por talla)"));

        scrCalidad.setViewportView(tblCalidad);

        lblCalidad.setFont(new java.awt.Font("Segoe UI", 2, 11)); // NOI18N
        lblCalidad.setForeground(new java.awt.Color(110, 110, 110));
        lblCalidad.setText("<html>Escriba las prendas defectuosas por linea (doble clic en la columna). Si todas son 0 el pedido pasa a Listo para Despacho.</html>");

        btnRegistrarCalidad.setText("5. Registrar control de calidad");
        btnRegistrarCalidad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarCalidadActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlCalidadLayout = new javax.swing.GroupLayout(pnlCalidad);
        pnlCalidad.setLayout(pnlCalidadLayout);
        pnlCalidadLayout.setHorizontalGroup(
            pnlCalidadLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCalidadLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(scrCalidad, javax.swing.GroupLayout.PREFERRED_SIZE, 430, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlCalidadLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(lblCalidad, javax.swing.GroupLayout.PREFERRED_SIZE, 430, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlCalidadLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(btnRegistrarCalidad, javax.swing.GroupLayout.PREFERRED_SIZE, 430, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );
        pnlCalidadLayout.setVerticalGroup(
            pnlCalidadLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCalidadLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(scrCalidad, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlCalidadLayout.createSequentialGroup()
                .addGap(155, 155, 155)
                .addComponent(lblCalidad, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlCalidadLayout.createSequentialGroup()
                .addGap(195, 195, 195)
                .addComponent(btnRegistrarCalidad, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(pnlCab, javax.swing.GroupLayout.PREFERRED_SIZE, 1190, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0))
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(btnActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(scrProduccion, javax.swing.GroupLayout.PREFERRED_SIZE, 690, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(scrDetalle, javax.swing.GroupLayout.PREFERRED_SIZE, 690, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(715, 715, 715)
                .addComponent(pnlAcciones, javax.swing.GroupLayout.PREFERRED_SIZE, 460, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(715, 715, 715)
                .addComponent(pnlCalidad, javax.swing.GroupLayout.PREFERRED_SIZE, 460, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                .addGap(110, 110, 110)
                .addComponent(scrProduccion, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(370, 370, 370)
                .addComponent(scrDetalle, javax.swing.GroupLayout.PREFERRED_SIZE, 315, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(105, 105, 105)
                .addComponent(pnlAcciones, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(220, 220, 220)
                .addComponent(pnlCalidad, javax.swing.GroupLayout.PREFERRED_SIZE, 265, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        // TODO add your handling code here:
        listarPedidos();
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void tblProduccionMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblProduccionMouseClicked
        // TODO add your handling code here:
        int fila = tblProduccion.getSelectedRow();
        if (fila != -1) {
            txtDetalle.setText(pedidosTabla[fila].describir());
            txtDetalle.setCaretPosition(0);
            listarCalidad(pedidosTabla[fila]);
        }
    }//GEN-LAST:event_tblProduccionMouseClicked

    private void btnIniciarCorteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIniciarCorteActionPerformed
        // TODO add your handling code here:
        Pedido p = pedidoSeleccionado();
        if (p == null || !estaEn(p, EstadoPedido.CONFIRMADO, "iniciar el corte")) {
            return;
        }
        if (gestionPedido.iniciarCorte(p, jefe)) {
            despuesDe(p, "Corte iniciado. Se descontaron la tela (con 5% de merma) y los insumos del inventario.");
        } else {
            JOptionPane.showMessageDialog(this, gestionPedido.getMensaje(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnIniciarCorteActionPerformed

    private void btnIniciarConfeccionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIniciarConfeccionActionPerformed
        // TODO add your handling code here:
        Pedido p = pedidoSeleccionado();
        if (p == null || !estaEn(p, EstadoPedido.EN_CORTE, "pasar a confeccion")) {
            return;
        }
        gestionPedido.iniciarConfeccion(p, jefe);
        despuesDe(p, "El pedido N° " + p.getNumero() + " paso a En Confeccion.");
    }//GEN-LAST:event_btnIniciarConfeccionActionPerformed

    private void btnTerminarConfeccionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTerminarConfeccionActionPerformed
        // TODO add your handling code here:
        Pedido p = pedidoSeleccionado();
        if (p == null || !estaEn(p, EstadoPedido.EN_CONFECCION, "terminar la confeccion")) {
            return;
        }
        gestionPedido.terminarConfeccion(p, jefe);
        despuesDe(p, "El pedido N° " + p.getNumero() + " paso a " + p.getEstado() + ".");
    }//GEN-LAST:event_btnTerminarConfeccionActionPerformed

    private void btnTerminarAcabadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTerminarAcabadoActionPerformed
        // TODO add your handling code here:
        Pedido p = pedidoSeleccionado();
        if (p == null || !estaEn(p, EstadoPedido.EN_ACABADO, "terminar el acabado")) {
            return;
        }
        gestionPedido.terminarAcabado(p, jefe);
        despuesDe(p, "El pedido N° " + p.getNumero() + " paso a Control de Calidad.");
    }//GEN-LAST:event_btnTerminarAcabadoActionPerformed

    private void btnRegistrarCalidadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarCalidadActionPerformed
        // TODO add your handling code here:
        if (pedidoCalidad == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un pedido que este en Control de Calidad");
            return;
        }
        if (tblCalidad.isEditing()) {
            tblCalidad.getCellEditor().stopCellEditing();
        }
        // leer las defectuosas que escribio el jefe en la tabla
        int[] defectuosas = new int[tblCalidad.getRowCount()];
        for (int i = 0; i < defectuosas.length; i++) {
            int cantidad = Integer.parseInt("" + tblCalidad.getValueAt(i, 3));
            defectuosas[i] = Validador.leerEntero("" + tblCalidad.getValueAt(i, 4));
            if (defectuosas[i] < 0 || defectuosas[i] > cantidad) {
                JOptionPane.showMessageDialog(this, "Las defectuosas de la linea " + (i + 1) + " deben estar entre 0 y "
                        + cantidad, "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }
        Pedido p = pedidoCalidad;
        gestionPedido.registrarControlCalidad(p, defectuosas, jefe);
        if (p.getEstado() == EstadoPedido.LISTO_DESPACHO) {
            despuesDe(p, "Todas las prendas fueron aprobadas: el pedido esta Listo para Despacho.");
        } else {
            despuesDe(p, "Se registraron prendas defectuosas. El pedido vuelve a confeccion para reprocesarlas.");
        }
    }//GEN-LAST:event_btnRegistrarCalidadActionPerformed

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
            new frmProduccion(login.getGestionPedido(),
                    (JefeProduccion) login.getGestionEmpleado().buscarPorUsuario("produccion")).setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnIniciarConfeccion;
    private javax.swing.JButton btnIniciarCorte;
    private javax.swing.JButton btnRegistrarCalidad;
    private javax.swing.JButton btnTerminarAcabado;
    private javax.swing.JButton btnTerminarConfeccion;
    private javax.swing.JLabel lblCabSub;
    private javax.swing.JLabel lblCabTitulo;
    private javax.swing.JLabel lblCalidad;
    private javax.swing.JPanel pnlAcciones;
    private javax.swing.JPanel pnlCab;
    private javax.swing.JPanel pnlCalidad;
    private javax.swing.JScrollPane scrCalidad;
    private javax.swing.JScrollPane scrDetalle;
    private javax.swing.JScrollPane scrProduccion;
    private javax.swing.JTable tblCalidad;
    private javax.swing.JTable tblProduccion;
    private javax.swing.JTextArea txtDetalle;
    // End of variables declaration//GEN-END:variables
}
