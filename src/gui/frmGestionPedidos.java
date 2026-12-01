/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gui;

import clases.Comprobante;
import clases.Empleado;
import clases.EstadoPedido;
import clases.Pedido;
import gestion.GestionPedido;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import utilitario.Fechas;
import utilitario.Validador;

/**
 *
 * @author Grupo POO 2026-2
 */
// Confirmacion con adelanto, cancelacion, facturacion y despacho de pedidos (RF06, RF07).
// Solo Ejecutivo de Ventas.
public class frmGestionPedidos extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(frmGestionPedidos.class.getName());

    private DefaultTableModel modelo;
    private GestionPedido gestionPedido;
    private Empleado usuario;
    private Pedido[] pedidosTabla;   // pedidos en el mismo orden que la tabla

    /**
     * Creates new form frmGestionPedidos
     */
    public frmGestionPedidos(GestionPedido gestionPedido, Empleado usuario) {
        initComponents();
        modelo = new DefaultTableModel();
        modelo.addColumn("N°");
        modelo.addColumn("Fecha");
        modelo.addColumn("Cliente");
        modelo.addColumn("Tipo");
        modelo.addColumn("Prendas");
        modelo.addColumn("Entrega");
        modelo.addColumn("Estado");
        modelo.addColumn("Total");
        modelo.addColumn("Adelanto");
        modelo.addColumn("Saldo");
        tblPedidos.setModel(modelo);

        this.gestionPedido = gestionPedido;
        this.usuario = usuario;
        pedidosTabla = new Pedido[0];

        //llenamos el filtro con los estados
        String[] filtros = {"Todos", "REGISTRADO", "CONFIRMADO", "EN_CORTE", "EN_CONFECCION", "EN_ACABADO",
            "CONTROL_CALIDAD", "LISTO_DESPACHO", "ENTREGADO", "CANCELADO"};
        cboFiltro.removeAllItems();
        for (int i = 0; i < filtros.length; i++) {
            cboFiltro.addItem(filtros[i]);
        }
        listarPedidos();
        habilitarFactura();
    }

    // Lista los pedidos (del mas nuevo al mas antiguo) segun el filtro de estado
    void listarPedidos() {
        String filtro = cboFiltro.getSelectedItem().toString();
        int cantidad = 0;
        for (int i = 0; i < gestionPedido.obtenerTotalPedidos(); i++) {
            Pedido p = gestionPedido.obtenerPedidos()[i];
            if (filtro.equals("Todos") || p.getEstado().toString().equals(filtro)) {
                cantidad++;
            }
        }
        pedidosTabla = new Pedido[cantidad];
        int j = 0;
        for (int i = gestionPedido.obtenerTotalPedidos() - 1; i >= 0; i--) {
            Pedido p = gestionPedido.obtenerPedidos()[i];
            if (filtro.equals("Todos") || p.getEstado().toString().equals(filtro)) {
                pedidosTabla[j] = p;
                j++;
            }
        }

        modelo.setNumRows(0);
        for (int i = 0; i < pedidosTabla.length; i++) {
            Pedido p = pedidosTabla[i];
            Object[] fila = {
                p.getNumero(),
                Fechas.mostrar(p.getFecha()),
                p.getCliente().getNombre(),
                p.getCliente().getTipo(),
                p.totalPrendas(),
                Fechas.mostrar(p.getFechaEntrega()),
                p.getEstado(),
                Validador.dinero(p.calcularTotal()),
                Validador.dinero(p.getAdelanto()),
                Validador.dinero(p.saldo())
            };
            modelo.addRow(fila);
        }
        txtDetalle.setText("");
    }

    Pedido pedidoSeleccionado() {
        int fila = tblPedidos.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un pedido de la tabla");
            return null;
        }
        return pedidosTabla[fila];
    }

    // La factura pide RUC y razon social; la boleta no
    void habilitarFactura() {
        boolean factura = cboComprobante.getSelectedItem().toString().equals("Factura");
        txtRuc.setEnabled(factura);
        txtRazon.setEnabled(factura);
    }

    void mostrarComprobante(Comprobante c) {
        javax.swing.JTextArea area = new javax.swing.JTextArea(c.emitir());
        area.setFont(new java.awt.Font("Monospaced", 0, 12));
        area.setEditable(false);
        javax.swing.JScrollPane scroll = new javax.swing.JScrollPane(area);
        scroll.setPreferredSize(new java.awt.Dimension(560, 460));
        JOptionPane.showMessageDialog(this, scroll, c.getTipo() + " " + c.getNumeroCompleto(), JOptionPane.PLAIN_MESSAGE);
    }

    // Vuelve a listar y deja marcado el mismo pedido
    void volverASeleccionar(Pedido p) {
        listarPedidos();
        for (int i = 0; i < pedidosTabla.length; i++) {
            if (pedidosTabla[i] == p) {
                tblPedidos.setRowSelectionInterval(i, i);
                txtDetalle.setText(p.describir());
                txtDetalle.setCaretPosition(0);
            }
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlCab = new javax.swing.JPanel();
        lblCabTitulo = new javax.swing.JLabel();
        lblCabSub = new javax.swing.JLabel();
        lblFiltro = new javax.swing.JLabel();
        cboFiltro = new javax.swing.JComboBox<>();
        btnActualizar = new javax.swing.JButton();
        scrPedidos = new javax.swing.JScrollPane();
        tblPedidos = new javax.swing.JTable();
        scrDetalle = new javax.swing.JScrollPane();
        txtDetalle = new javax.swing.JTextArea();
        pnlAcciones = new javax.swing.JPanel();
        btnConfirmar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        lblAyudaCancelar = new javax.swing.JLabel();
        pnlFactura = new javax.swing.JPanel();
        lblComprobante = new javax.swing.JLabel();
        cboComprobante = new javax.swing.JComboBox<>();
        lblRuc = new javax.swing.JLabel();
        txtRuc = new javax.swing.JTextField();
        lblRazon = new javax.swing.JLabel();
        txtRazon = new javax.swing.JTextField();
        btnDespachar = new javax.swing.JButton();
        btnVerComprobante = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Pedidos, Cobros y Despacho");
        setResizable(false);

        pnlCab.setBackground(new java.awt.Color(31, 58, 96));

        lblCabTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblCabTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblCabTitulo.setText("Pedidos, Cobros y Despacho");

        lblCabSub.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblCabSub.setForeground(new java.awt.Color(255, 255, 255));
        lblCabSub.setText("Confirmar con adelanto del 50%, cancelar, emitir Boleta o Factura y despachar");

        javax.swing.GroupLayout pnlCabLayout = new javax.swing.GroupLayout(pnlCab);
        pnlCab.setLayout(pnlCabLayout);
        pnlCabLayout.setHorizontalGroup(
            pnlCabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCabLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblCabTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 1140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlCabLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblCabSub, javax.swing.GroupLayout.PREFERRED_SIZE, 1140, javax.swing.GroupLayout.PREFERRED_SIZE)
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

        lblFiltro.setText("Filtrar por estado:");

        cboFiltro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboFiltroActionPerformed(evt);
            }
        });

        btnActualizar.setText("Actualizar");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });

        tblPedidos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblPedidosMouseClicked(evt);
            }
        });
        scrPedidos.setViewportView(tblPedidos);

        txtDetalle.setEditable(false);
        txtDetalle.setColumns(20);
        txtDetalle.setFont(new java.awt.Font("Monospaced", 0, 12)); // NOI18N
        txtDetalle.setRows(5);
        scrDetalle.setViewportView(txtDetalle);

        pnlAcciones.setBorder(javax.swing.BorderFactory.createTitledBorder("Flujo del pedido"));

        btnConfirmar.setText("Confirmar (registrar adelanto)");
        btnConfirmar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConfirmarActionPerformed(evt);
            }
        });

        btnCancelar.setText("Cancelar pedido");
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });

        lblAyudaCancelar.setFont(new java.awt.Font("Segoe UI", 2, 11)); // NOI18N
        lblAyudaCancelar.setForeground(new java.awt.Color(110, 110, 110));
        lblAyudaCancelar.setText("<html>Antes del corte se devuelve el adelanto; despues del corte queda retenido.</html>");

        javax.swing.GroupLayout pnlAccionesLayout = new javax.swing.GroupLayout(pnlAcciones);
        pnlAcciones.setLayout(pnlAccionesLayout);
        pnlAccionesLayout.setHorizontalGroup(
            pnlAccionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlAccionesLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(btnConfirmar, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlAccionesLayout.createSequentialGroup()
                .addGap(235, 235, 235)
                .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlAccionesLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(lblAyudaCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 445, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );
        pnlAccionesLayout.setVerticalGroup(
            pnlAccionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlAccionesLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(btnConfirmar, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlAccionesLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlAccionesLayout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addComponent(lblAyudaCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        pnlFactura.setBorder(javax.swing.BorderFactory.createTitledBorder("Facturacion y despacho (pedidos Listos para Despacho)"));

        lblComprobante.setText("Comprobante:");

        cboComprobante.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Boleta", "Factura" }));
        cboComprobante.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboComprobanteActionPerformed(evt);
            }
        });

        lblRuc.setText("RUC:");

        lblRazon.setText("Razon social:");

        btnDespachar.setText("Emitir comprobante y despachar");
        btnDespachar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDespacharActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlFacturaLayout = new javax.swing.GroupLayout(pnlFactura);
        pnlFactura.setLayout(pnlFacturaLayout);
        pnlFacturaLayout.setHorizontalGroup(
            pnlFacturaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFacturaLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(lblComprobante, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlFacturaLayout.createSequentialGroup()
                .addGap(100, 100, 100)
                .addComponent(cboComprobante, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlFacturaLayout.createSequentialGroup()
                .addGap(235, 235, 235)
                .addComponent(lblRuc, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlFacturaLayout.createSequentialGroup()
                .addGap(275, 275, 275)
                .addComponent(txtRuc, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlFacturaLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(lblRazon, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlFacturaLayout.createSequentialGroup()
                .addGap(100, 100, 100)
                .addComponent(txtRazon, javax.swing.GroupLayout.PREFERRED_SIZE, 305, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlFacturaLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(btnDespachar, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );
        pnlFacturaLayout.setVerticalGroup(
            pnlFacturaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFacturaLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(lblComprobante, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlFacturaLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(cboComprobante, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlFacturaLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(lblRuc, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlFacturaLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(txtRuc, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlFacturaLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(lblRazon, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlFacturaLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(txtRazon, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlFacturaLayout.createSequentialGroup()
                .addGap(65, 65, 65)
                .addComponent(btnDespachar, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        btnVerComprobante.setText("Ver comprobante emitido");
        btnVerComprobante.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVerComprobanteActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(pnlCab, javax.swing.GroupLayout.PREFERRED_SIZE, 1180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0))
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(125, 125, 125)
                .addComponent(cboFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(335, 335, 335)
                .addComponent(btnActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(scrPedidos, javax.swing.GroupLayout.PREFERRED_SIZE, 1150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(scrDetalle, javax.swing.GroupLayout.PREFERRED_SIZE, 660, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(690, 690, 690)
                .addComponent(pnlAcciones, javax.swing.GroupLayout.PREFERRED_SIZE, 475, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(690, 690, 690)
                .addComponent(pnlFactura, javax.swing.GroupLayout.PREFERRED_SIZE, 475, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(690, 690, 690)
                .addComponent(btnVerComprobante, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(pnlCab, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0))
            .addGroup(layout.createSequentialGroup()
                .addGap(75, 75, 75)
                .addComponent(lblFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(75, 75, 75)
                .addComponent(cboFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(74, 74, 74)
                .addComponent(btnActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(110, 110, 110)
                .addComponent(scrPedidos, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(350, 350, 350)
                .addComponent(scrDetalle, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(345, 345, 345)
                .addComponent(pnlAcciones, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(460, 460, 460)
                .addComponent(pnlFactura, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(605, 605, 605)
                .addComponent(btnVerComprobante, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void cboFiltroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboFiltroActionPerformed
        // TODO add your handling code here:
        if (gestionPedido != null && modelo != null && cboFiltro.getSelectedItem() != null) {
            listarPedidos();
        }
    }//GEN-LAST:event_cboFiltroActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        // TODO add your handling code here:
        listarPedidos();
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void tblPedidosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblPedidosMouseClicked
        // TODO add your handling code here:
        int fila = tblPedidos.getSelectedRow();
        if (fila == -1) {
            return;
        }
        Pedido p = pedidosTabla[fila];
        txtDetalle.setText(p.describir());
        txtDetalle.setCaretPosition(0);
        // si el cliente tiene RUC se llenan los datos de la factura
        if (p.getCliente().getDocumento().length() == 11) {
            txtRuc.setText(p.getCliente().getDocumento());
            txtRazon.setText(p.getCliente().getNombre());
        } else {
            txtRuc.setText("");
            txtRazon.setText("");
        }
    }//GEN-LAST:event_tblPedidosMouseClicked

    private void btnConfirmarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmarActionPerformed
        // TODO add your handling code here:
        Pedido p = pedidoSeleccionado();
        if (p == null) {
            return;
        }
        if (p.getEstado() != EstadoPedido.REGISTRADO) {
            JOptionPane.showMessageDialog(this, "Solo se confirman pedidos en estado REGISTRADO. El pedido N° "
                    + p.getNumero() + " esta " + p.getEstado(), "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        String texto = JOptionPane.showInputDialog(this, "Total del pedido: " + Validador.dinero(p.calcularTotal())
                + "\nAdelanto minimo (50%): " + Validador.dinero(p.adelantoRequerido()) + "\n\nMonto del adelanto pagado:",
                Validador.decimal(p.adelantoRequerido()));
        if (texto == null) {
            return;
        }
        double monto = Validador.leerDecimal(texto);
        if (monto < Validador.redondear(p.adelantoRequerido()) - 0.005) {
            JOptionPane.showMessageDialog(this, "El adelanto minimo es el 50% del total: "
                    + Validador.dinero(p.adelantoRequerido()), "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (monto > p.calcularTotal() + 0.005) {
            JOptionPane.showMessageDialog(this, "El adelanto no puede superar el total del pedido ("
                    + Validador.dinero(p.calcularTotal()) + ")", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        gestionPedido.confirmar(p, monto, usuario);
        volverASeleccionar(p);
        JOptionPane.showMessageDialog(this, "Pedido N° " + p.getNumero() + " confirmado. Adelanto registrado: " + Validador.dinero(monto));
    }//GEN-LAST:event_btnConfirmarActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        // TODO add your handling code here:
        Pedido p = pedidoSeleccionado();
        if (p == null) {
            return;
        }
        if (p.estaCerrado()) {
            JOptionPane.showMessageDialog(this, "El pedido N° " + p.getNumero() + " esta " + p.getEstado()
                    + " y ya no puede modificarse", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        String motivo = JOptionPane.showInputDialog(this, "Motivo de la cancelacion del pedido N° " + p.getNumero() + ":");
        if (motivo == null) {
            return;
        }
        String resultado = gestionPedido.cancelar(p, usuario, motivo);
        volverASeleccionar(p);
        JOptionPane.showMessageDialog(this, resultado);
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void cboComprobanteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboComprobanteActionPerformed
        // TODO add your handling code here:
        habilitarFactura();
    }//GEN-LAST:event_cboComprobanteActionPerformed

    private void btnDespacharActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDespacharActionPerformed
        // TODO add your handling code here:
        Pedido p = pedidoSeleccionado();
        if (p == null) {
            return;
        }
        if (p.getEstado() != EstadoPedido.LISTO_DESPACHO) {
            JOptionPane.showMessageDialog(this, "Solo se despachan pedidos LISTO_DESPACHO. El pedido N° "
                    + p.getNumero() + " esta " + p.getEstado(), "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        String tipo = cboComprobante.getSelectedItem().toString();
        if (tipo.equals("Factura")) {
            if (!Validador.esRucValido(txtRuc.getText())) {
                JOptionPane.showMessageDialog(this, "Para emitir Factura se exige un RUC valido de 11 digitos",
                        "Error", JOptionPane.ERROR_MESSAGE);
                txtRuc.requestFocus();
                return;
            }
            if (txtRazon.getText().trim().equals("")) {
                JOptionPane.showMessageDialog(this, "Para emitir Factura se exige la razon social",
                        "Error", JOptionPane.ERROR_MESSAGE);
                txtRazon.requestFocus();
                return;
            }
        }
        Comprobante c = gestionPedido.despachar(p, tipo, txtRuc.getText().trim(), txtRazon.getText().trim(), usuario);
        volverASeleccionar(p);
        mostrarComprobante(c);
    }//GEN-LAST:event_btnDespacharActionPerformed

    private void btnVerComprobanteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerComprobanteActionPerformed
        // TODO add your handling code here:
        Pedido p = pedidoSeleccionado();
        if (p == null) {
            return;
        }
        if (p.getComprobante() == null) {
            JOptionPane.showMessageDialog(this, "El pedido N° " + p.getNumero() + " aun no tiene comprobante (se emite al despachar)");
            return;
        }
        mostrarComprobante(p.getComprobante());
    }//GEN-LAST:event_btnVerComprobanteActionPerformed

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
            new frmGestionPedidos(login.getGestionPedido(), login.getGestionEmpleado().buscarPorUsuario("ventas")).setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnConfirmar;
    private javax.swing.JButton btnDespachar;
    private javax.swing.JButton btnVerComprobante;
    private javax.swing.JComboBox<String> cboComprobante;
    private javax.swing.JComboBox<String> cboFiltro;
    private javax.swing.JLabel lblAyudaCancelar;
    private javax.swing.JLabel lblCabSub;
    private javax.swing.JLabel lblCabTitulo;
    private javax.swing.JLabel lblComprobante;
    private javax.swing.JLabel lblFiltro;
    private javax.swing.JLabel lblRazon;
    private javax.swing.JLabel lblRuc;
    private javax.swing.JPanel pnlAcciones;
    private javax.swing.JPanel pnlCab;
    private javax.swing.JPanel pnlFactura;
    private javax.swing.JScrollPane scrDetalle;
    private javax.swing.JScrollPane scrPedidos;
    private javax.swing.JTable tblPedidos;
    private javax.swing.JTextArea txtDetalle;
    private javax.swing.JTextField txtRazon;
    private javax.swing.JTextField txtRuc;
    // End of variables declaration//GEN-END:variables
}
