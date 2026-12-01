/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gui;

import clases.EjecutivoVentas;
import clases.Empleado;
import clases.JefeProduccion;
import java.time.LocalDate;
import javax.swing.JOptionPane;

/**
 *
 * @author Gabriel Galvez
 */
// Menu principal. Muestra solo el panel de opciones del rol del usuario (RF09).
public class frmPrincipal extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(frmPrincipal.class.getName());

    private frmLogin login;      // tiene todas las gestiones
    private Empleado empleado;   // usuario conectado

    /**
     * Creates new form frmPrincipal
     */
    public frmPrincipal(frmLogin login, Empleado empleado) {
        initComponents();
        this.login = login;
        this.empleado = empleado;
        lblMenuTitulo.setText("Bienvenido(a), " + empleado.getNombreCompleto());
        lblMenuSub.setText("Rol: " + empleado.getRol() + "   |   Fecha: " + LocalDate.now());
        cargarPermisos();
    }

    private void cargarPermisos() {
        if (empleado.getRol().equalsIgnoreCase("Administrador")) {
            pnlAdmin.setVisible(true);
            pnlVentas.setVisible(false);
            pnlProduccion.setVisible(false);
        } else if (empleado.getRol().equalsIgnoreCase("Ejecutivo de Ventas")) {
            pnlAdmin.setVisible(false);
            pnlVentas.setVisible(true);
            pnlProduccion.setVisible(false);
        } else if (empleado.getRol().equalsIgnoreCase("Jefe de Produccion")) {
            pnlAdmin.setVisible(false);
            pnlVentas.setVisible(false);
            pnlProduccion.setVisible(true);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlMenu = new javax.swing.JPanel();
        lblMenuTitulo = new javax.swing.JLabel();
        lblMenuSub = new javax.swing.JLabel();
        pnlAdmin = new javax.swing.JPanel();
        btnEmpleados = new javax.swing.JButton();
        btnModelos = new javax.swing.JButton();
        btnMateriaPrima = new javax.swing.JButton();
        btnServicios = new javax.swing.JButton();
        btnReportes = new javax.swing.JButton();
        pnlVentas = new javax.swing.JPanel();
        btnClientes = new javax.swing.JButton();
        btnPedidos = new javax.swing.JButton();
        btnGestionPedidos = new javax.swing.JButton();
        pnlProduccion = new javax.swing.JPanel();
        btnProduccion = new javax.swing.JButton();
        pnlComun = new javax.swing.JPanel();
        btnTablero = new javax.swing.JButton();
        btnStock = new javax.swing.JButton();
        btnCerrarSesion = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Menu principal - Sistema de Gestion Textil");
        setResizable(false);

        pnlMenu.setBackground(new java.awt.Color(31, 58, 96));

        lblMenuTitulo.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblMenuTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblMenuTitulo.setText("Bienvenido(a)");

        lblMenuSub.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblMenuSub.setForeground(new java.awt.Color(255, 255, 255));
        lblMenuSub.setText("Rol");

        javax.swing.GroupLayout pnlMenuLayout = new javax.swing.GroupLayout(pnlMenu);
        pnlMenu.setLayout(pnlMenuLayout);
        pnlMenuLayout.setHorizontalGroup(
            pnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMenuLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblMenuTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 655, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlMenuLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblMenuSub, javax.swing.GroupLayout.PREFERRED_SIZE, 655, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );
        pnlMenuLayout.setVerticalGroup(
            pnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMenuLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(lblMenuTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlMenuLayout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addComponent(lblMenuSub, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        pnlAdmin.setBorder(javax.swing.BorderFactory.createTitledBorder("Administrador"));

        btnEmpleados.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnEmpleados.setText("Gestion de Personal");
        btnEmpleados.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEmpleadosActionPerformed(evt);
            }
        });

        btnModelos.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnModelos.setText("Modelos de Prendas");
        btnModelos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModelosActionPerformed(evt);
            }
        });

        btnMateriaPrima.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnMateriaPrima.setText("Telas e Insumos");
        btnMateriaPrima.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMateriaPrimaActionPerformed(evt);
            }
        });

        btnServicios.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnServicios.setText("Servicios y Paquetes");
        btnServicios.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnServiciosActionPerformed(evt);
            }
        });

        btnReportes.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnReportes.setText("Reportes Gerenciales");
        btnReportes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReportesActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlAdminLayout = new javax.swing.GroupLayout(pnlAdmin);
        pnlAdmin.setLayout(pnlAdminLayout);
        pnlAdminLayout.setHorizontalGroup(
            pnlAdminLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlAdminLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(btnEmpleados, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlAdminLayout.createSequentialGroup()
                .addGap(215, 215, 215)
                .addComponent(btnModelos, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlAdminLayout.createSequentialGroup()
                .addGap(425, 425, 425)
                .addComponent(btnMateriaPrima, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlAdminLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(btnServicios, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlAdminLayout.createSequentialGroup()
                .addGap(215, 215, 215)
                .addComponent(btnReportes, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );
        pnlAdminLayout.setVerticalGroup(
            pnlAdminLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlAdminLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(btnEmpleados, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlAdminLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(btnModelos, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlAdminLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(btnMateriaPrima, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlAdminLayout.createSequentialGroup()
                .addGap(55, 55, 55)
                .addComponent(btnServicios, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlAdminLayout.createSequentialGroup()
                .addGap(55, 55, 55)
                .addComponent(btnReportes, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        pnlVentas.setBorder(javax.swing.BorderFactory.createTitledBorder("Ejecutivo de Ventas"));

        btnClientes.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnClientes.setText("Gestion de Clientes");
        btnClientes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClientesActionPerformed(evt);
            }
        });

        btnPedidos.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnPedidos.setText("Registrar Pedido");
        btnPedidos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPedidosActionPerformed(evt);
            }
        });

        btnGestionPedidos.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnGestionPedidos.setText("Pedidos, Cobros y Despacho");
        btnGestionPedidos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGestionPedidosActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlVentasLayout = new javax.swing.GroupLayout(pnlVentas);
        pnlVentas.setLayout(pnlVentasLayout);
        pnlVentasLayout.setHorizontalGroup(
            pnlVentasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlVentasLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(btnClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlVentasLayout.createSequentialGroup()
                .addGap(215, 215, 215)
                .addComponent(btnPedidos, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlVentasLayout.createSequentialGroup()
                .addGap(425, 425, 425)
                .addComponent(btnGestionPedidos, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );
        pnlVentasLayout.setVerticalGroup(
            pnlVentasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlVentasLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(btnClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlVentasLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(btnPedidos, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlVentasLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(btnGestionPedidos, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        pnlProduccion.setBorder(javax.swing.BorderFactory.createTitledBorder("Jefe de Produccion"));

        btnProduccion.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnProduccion.setText("Avance de Produccion y Calidad");
        btnProduccion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProduccionActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlProduccionLayout = new javax.swing.GroupLayout(pnlProduccion);
        pnlProduccion.setLayout(pnlProduccionLayout);
        pnlProduccionLayout.setHorizontalGroup(
            pnlProduccionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlProduccionLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(btnProduccion, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );
        pnlProduccionLayout.setVerticalGroup(
            pnlProduccionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlProduccionLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(btnProduccion, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        pnlComun.setBorder(javax.swing.BorderFactory.createTitledBorder("Consultas"));

        btnTablero.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnTablero.setText("Tablero de Pedidos");
        btnTablero.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTableroActionPerformed(evt);
            }
        });

        btnStock.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnStock.setText("Consultar Stock de Telas");
        btnStock.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnStockActionPerformed(evt);
            }
        });

        btnCerrarSesion.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCerrarSesion.setText("Cerrar Sesion");
        btnCerrarSesion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCerrarSesionActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlComunLayout = new javax.swing.GroupLayout(pnlComun);
        pnlComun.setLayout(pnlComunLayout);
        pnlComunLayout.setHorizontalGroup(
            pnlComunLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlComunLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(btnTablero, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlComunLayout.createSequentialGroup()
                .addGap(215, 215, 215)
                .addComponent(btnStock, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlComunLayout.createSequentialGroup()
                .addGap(425, 425, 425)
                .addComponent(btnCerrarSesion, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );
        pnlComunLayout.setVerticalGroup(
            pnlComunLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlComunLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(btnTablero, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlComunLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(btnStock, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlComunLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(btnCerrarSesion, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(pnlMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 695, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0))
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(pnlAdmin, javax.swing.GroupLayout.PREFERRED_SIZE, 660, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(pnlVentas, javax.swing.GroupLayout.PREFERRED_SIZE, 660, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(pnlProduccion, javax.swing.GroupLayout.PREFERRED_SIZE, 660, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(pnlComun, javax.swing.GroupLayout.PREFERRED_SIZE, 660, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(pnlMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0))
            .addGroup(layout.createSequentialGroup()
                .addGap(85, 85, 85)
                .addComponent(pnlAdmin, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(85, 85, 85)
                .addComponent(pnlVentas, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(85, 85, 85)
                .addComponent(pnlProduccion, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(235, 235, 235)
                .addComponent(pnlComun, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnEmpleadosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEmpleadosActionPerformed
        // TODO add your handling code here:
        frmEmpleados frm = new frmEmpleados(login.getGestionEmpleado(), empleado);
        frm.setLocationRelativeTo(null);
        frm.setVisible(true);
    }//GEN-LAST:event_btnEmpleadosActionPerformed

    private void btnModelosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModelosActionPerformed
        // TODO add your handling code here:
        frmModelos frm = new frmModelos(login.getGestionModelo(), login.getGestionTela(), login.getGestionInsumo(),
                login.getGestionPaquete(), login.getGestionPedido());
        frm.setLocationRelativeTo(null);
        frm.setVisible(true);
    }//GEN-LAST:event_btnModelosActionPerformed

    private void btnMateriaPrimaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMateriaPrimaActionPerformed
        // TODO add your handling code here:
        frmMateriaPrima frm = new frmMateriaPrima(login.getGestionTela(), login.getGestionInsumo(),
                login.getGestionModelo(), login.getGestionPedido());
        frm.setLocationRelativeTo(null);
        frm.setVisible(true);
    }//GEN-LAST:event_btnMateriaPrimaActionPerformed

    private void btnServiciosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnServiciosActionPerformed
        // TODO add your handling code here:
        frmServiciosPaquetes frm = new frmServiciosPaquetes(login.getGestionServicio(), login.getGestionPaquete(),
                login.getGestionModelo(), login.getGestionPedido());
        frm.setLocationRelativeTo(null);
        frm.setVisible(true);
    }//GEN-LAST:event_btnServiciosActionPerformed

    private void btnReportesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReportesActionPerformed
        // TODO add your handling code here:
        frmReportes frm = new frmReportes(login.getGestionPedido(), login.getGestionEmpleado(),
                login.getGestionTela(), login.getGestionInsumo());
        frm.setLocationRelativeTo(null);
        frm.setVisible(true);
    }//GEN-LAST:event_btnReportesActionPerformed

    private void btnClientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClientesActionPerformed
        // TODO add your handling code here:
        frmClientes frm = new frmClientes(login.getGestionCliente(), login.getGestionPedido());
        frm.setLocationRelativeTo(null);
        frm.setVisible(true);
    }//GEN-LAST:event_btnClientesActionPerformed

    private void btnPedidosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPedidosActionPerformed
        // TODO add your handling code here:
        frmPedidos frm = new frmPedidos(login.getGestionPedido(), login.getGestionCliente(), login.getGestionTela(),
                login.getGestionInsumo(), login.getGestionModelo(), login.getGestionServicio(),
                login.getGestionPaquete(), (EjecutivoVentas) empleado);
        frm.setLocationRelativeTo(null);
        frm.setVisible(true);
    }//GEN-LAST:event_btnPedidosActionPerformed

    private void btnGestionPedidosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGestionPedidosActionPerformed
        // TODO add your handling code here:
        frmGestionPedidos frm = new frmGestionPedidos(login.getGestionPedido(), empleado);
        frm.setLocationRelativeTo(null);
        frm.setVisible(true);
    }//GEN-LAST:event_btnGestionPedidosActionPerformed

    private void btnProduccionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProduccionActionPerformed
        // TODO add your handling code here:
        frmProduccion frm = new frmProduccion(login.getGestionPedido(), (JefeProduccion) empleado);
        frm.setLocationRelativeTo(null);
        frm.setVisible(true);
    }//GEN-LAST:event_btnProduccionActionPerformed

    private void btnTableroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTableroActionPerformed
        // TODO add your handling code here:
        frmTablero frm = new frmTablero(login.getGestionPedido());
        frm.setLocationRelativeTo(null);
        frm.setVisible(true);
    }//GEN-LAST:event_btnTableroActionPerformed

    private void btnStockActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnStockActionPerformed
        // TODO add your handling code here:
        frmStockTelas frm = new frmStockTelas(login.getGestionTela(), login.getGestionPedido());
        frm.setLocationRelativeTo(null);
        frm.setVisible(true);
    }//GEN-LAST:event_btnStockActionPerformed

    private void btnCerrarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarSesionActionPerformed
        // TODO add your handling code here:
        int respuesta = JOptionPane.showConfirmDialog(this, "¿Desea cerrar sesion?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (respuesta == JOptionPane.YES_OPTION) {
            //cerramos las ventanas que abrio este usuario
            java.awt.Window[] ventanas = java.awt.Window.getWindows();
            for (int i = 0; i < ventanas.length; i++) {
                if (ventanas[i] != this && ventanas[i] != login) {
                    ventanas[i].dispose();
                }
            }
            login.setVisible(true);
            dispose();
        }
    }//GEN-LAST:event_btnCerrarSesionActionPerformed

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
            // Para probar esta ventana sola (Shift + F6) se entra con el administrador
            frmLogin login = new frmLogin();
            frmPrincipal frm = new frmPrincipal(login, login.getGestionEmpleado().buscarPorUsuario("admin"));
            frm.setLocationRelativeTo(null);
            frm.setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCerrarSesion;
    private javax.swing.JButton btnClientes;
    private javax.swing.JButton btnEmpleados;
    private javax.swing.JButton btnGestionPedidos;
    private javax.swing.JButton btnMateriaPrima;
    private javax.swing.JButton btnModelos;
    private javax.swing.JButton btnPedidos;
    private javax.swing.JButton btnProduccion;
    private javax.swing.JButton btnReportes;
    private javax.swing.JButton btnServicios;
    private javax.swing.JButton btnStock;
    private javax.swing.JButton btnTablero;
    private javax.swing.JLabel lblMenuSub;
    private javax.swing.JLabel lblMenuTitulo;
    private javax.swing.JPanel pnlAdmin;
    private javax.swing.JPanel pnlComun;
    private javax.swing.JPanel pnlMenu;
    private javax.swing.JPanel pnlProduccion;
    private javax.swing.JPanel pnlVentas;
    // End of variables declaration//GEN-END:variables
}
