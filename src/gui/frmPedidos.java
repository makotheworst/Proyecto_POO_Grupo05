/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gui;

import clases.Cliente;
import clases.DetallePedido;
import clases.EjecutivoVentas;
import clases.Insumo;
import clases.ItemPaquete;
import clases.ModeloPrenda;
import clases.PaqueteProm;
import clases.Pedido;
import clases.ServicioAcabado;
import clases.Tela;
import gestion.GestionCliente;
import gestion.GestionInsumo;
import gestion.GestionModelo;
import gestion.GestionPaquete;
import gestion.GestionPedido;
import gestion.GestionServicio;
import gestion.GestionTela;
import gui.frmStockTelas;
import java.time.LocalDate;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import utilitario.Fechas;
import utilitario.Validador;

/**
 *
 * @author Grupo POO 2026-2
 */
// Registro de pedidos con validacion de tela, insumos, capacidad, minimo y plazo (RF05).
// Solo Ejecutivo de Ventas.
public class frmPedidos extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(frmPedidos.class.getName());

    private DefaultTableModel modelo;
    private GestionPedido gestionPedido;
    private GestionCliente gestionCliente;
    private GestionTela gestionTela;
    private GestionInsumo gestionInsumo;
    private GestionModelo gestionModelo;
    private GestionServicio gestionServicio;
    private GestionPaquete gestionPaquete;
    private EjecutivoVentas ejecutivo;

    // Arreglos en el mismo orden que los combos y la lista de servicios
    private Cliente[] clientesCombo;
    private ModeloPrenda[] modelosCombo;
    private Tela[] coloresCombo;
    private PaqueteProm[] paquetesCombo;
    private ServicioAcabado[] serviciosLista;

    // Lineas del pedido que se esta armando
    private DetallePedido[] detallesTmp;
    private int totalDetallesTmp;
    private ItemPaquete[] paquetesTmp;
    private int totalPaquetesTmp;

    /**
     * Creates new form frmPedidos
     */
    public frmPedidos(GestionPedido gestionPedido, GestionCliente gestionCliente, GestionTela gestionTela,
            GestionInsumo gestionInsumo, GestionModelo gestionModelo, GestionServicio gestionServicio,
            GestionPaquete gestionPaquete, EjecutivoVentas ejecutivo) {
        initComponents();
        modelo = new DefaultTableModel();
        modelo.addColumn("Linea");
        modelo.addColumn("Descripcion");
        modelo.addColumn("Color");
        modelo.addColumn("Talla");
        modelo.addColumn("Cant.");
        modelo.addColumn("P. unit.");
        modelo.addColumn("Subtotal");
        modelo.addColumn("Tela req. (m)");
        tblDetalle.setModel(modelo);

        this.gestionPedido = gestionPedido;
        this.gestionCliente = gestionCliente;
        this.gestionTela = gestionTela;
        this.gestionInsumo = gestionInsumo;
        this.gestionModelo = gestionModelo;
        this.gestionServicio = gestionServicio;
        this.gestionPaquete = gestionPaquete;
        this.ejecutivo = ejecutivo;

        detallesTmp = new DetallePedido[20];
        totalDetallesTmp = 0;
        paquetesTmp = new ItemPaquete[10];
        totalPaquetesTmp = 0;
        coloresCombo = new Tela[0];

        cargarCombos();
        nuevoPedido();
    }

    void cargarCombos() {
        clientesCombo = new Cliente[gestionCliente.obtenerTotalClientes()];
        cboCliente.removeAllItems();
        for (int i = 0; i < clientesCombo.length; i++) {
            clientesCombo[i] = gestionCliente.obtenerClientes()[i];
            cboCliente.addItem(clientesCombo[i].getNombre() + " (" + clientesCombo[i].getTipo() + ")");
        }

        // Solo modelos activos: un modelo Descontinuado no puede incluirse (RF02)
        modelosCombo = gestionModelo.modelosActivos();
        cboModelo.removeAllItems();
        for (int i = 0; i < modelosCombo.length; i++) {
            cboModelo.addItem(modelosCombo[i].toString() + " - " + Validador.dinero(modelosCombo[i].getPrecioVenta()));
        }

        // Solo paquetes cuyas prendas siguen activas
        int disponibles = 0;
        for (int i = 0; i < gestionPaquete.obtenerTotalPaquetes(); i++) {
            if (gestionPaquete.obtenerPaquetes()[i].estaDisponible()) {
                disponibles++;
            }
        }
        paquetesCombo = new PaqueteProm[disponibles];
        cboPaquete.removeAllItems();
        int j = 0;
        for (int i = 0; i < gestionPaquete.obtenerTotalPaquetes(); i++) {
            PaqueteProm paquete = gestionPaquete.obtenerPaquetes()[i];
            if (paquete.estaDisponible()) {
                paquetesCombo[j] = paquete;
                cboPaquete.addItem(paquete.getNombre() + " - " + Validador.dinero(paquete.getPrecioPromocional()));
                j++;
            }
        }

        serviciosLista = new ServicioAcabado[gestionServicio.obtenerTotalServicios()];
        String[] nombres = new String[serviciosLista.length];
        for (int i = 0; i < serviciosLista.length; i++) {
            serviciosLista[i] = gestionServicio.obtenerServicios()[i];
            nombres[i] = serviciosLista[i].getNombre() + " - " + Validador.dinero(serviciosLista[i].getPrecioPorPrenda()) + " c/u";
        }
        lstServicios.setListData(nombres);
        cargarColores();
    }

    // Colores disponibles: telas del mismo tipo que la tela principal del modelo
    void cargarColores() {
        cboColor.removeAllItems();
        int indice = cboModelo.getSelectedIndex();
        if (indice == -1 || modelosCombo.length == 0) {
            coloresCombo = new Tela[0];
            return;
        }
        coloresCombo = gestionTela.telasDelTipo(modelosCombo[indice].getTela().getTipo());
        for (int i = 0; i < coloresCombo.length; i++) {
            cboColor.addItem(coloresCombo[i].getColor() + " (" + Validador.decimal(coloresCombo[i].getMetrosStock()) + " m en stock)");
        }
    }

    void nuevoPedido() {
        totalDetallesTmp = 0;
        totalPaquetesTmp = 0;
        lstServicios.clearSelection();
        txtCantidad.setText("");
        txtCantPaquete.setText("");
        LocalDate hoy = LocalDate.now();
        lblNumero.setText("Pedido N° " + gestionPedido.siguienteNumero() + "  (estado inicial: Registrado)");
        lblFecha.setText("Fecha del pedido: " + Fechas.mostrar(hoy));
        txtFechaEntrega.setText(Fechas.mostrar(hoy.plusDays(21)));
        mostrarTipoCliente();
        listarDetalle();
    }

    void mostrarTipoCliente() {
        int indice = cboCliente.getSelectedIndex();
        if (indice >= 0) {
            Cliente c = clientesCombo[indice];
            lblTipoCliente.setText(c.getTipo() + ": " + c.describirDescuento());
        }
    }

    // Arma un objeto Pedido con lo ingresado en la ventana
    Pedido crearPedido() {
        Cliente cliente = null;
        if (cboCliente.getSelectedIndex() != -1) {
            cliente = clientesCombo[cboCliente.getSelectedIndex()];
        }
        //Instanciamos
        Pedido p = new Pedido(gestionPedido.siguienteNumero(), LocalDate.now(),
                Fechas.leer(txtFechaEntrega.getText()), cliente, ejecutivo);
        for (int i = 0; i < totalDetallesTmp; i++) {
            p.agregarDetalle(detallesTmp[i]);
        }
        for (int i = 0; i < totalPaquetesTmp; i++) {
            p.agregarPaquete(paquetesTmp[i]);
        }
        int[] seleccionados = lstServicios.getSelectedIndices();
        for (int i = 0; i < seleccionados.length; i++) {
            p.agregarServicio(serviciosLista[seleccionados[i]]);
        }
        return p;
    }

    void listarDetalle() {
        modelo.setNumRows(0);
        for (int i = 0; i < totalDetallesTmp; i++) {
            DetallePedido d = detallesTmp[i];
            Object[] fila = {
                "Prenda",
                d.getModelo().getNombre(),
                d.getColor(),
                d.getTalla(),
                d.getCantidad(),
                Validador.decimal(d.getPrecioUnitario()),
                Validador.decimal(d.subtotal()),
                Validador.decimal(d.consumoTela())
            };
            modelo.addRow(fila);
        }
        for (int i = 0; i < totalPaquetesTmp; i++) {
            ItemPaquete it = paquetesTmp[i];
            double metros = 0;
            for (int t = 0; t < gestionTela.obtenerTotalTelas(); t++) {
                metros += it.metrosDeTela(gestionTela.obtenerTelas()[t]);
            }
            Object[] fila = {
                "Paquete",
                it.getPaquete().getNombre() + " (" + it.getPaquete().listarPrendas() + ")",
                "segun modelo",
                it.getTalla(),
                it.getCantidad(),
                Validador.decimal(it.getPrecioUnitario()),
                Validador.decimal(it.subtotal()),
                Validador.decimal(metros)
            };
            modelo.addRow(fila);
        }
        mostrarResumen(crearPedido());
    }

    void mostrarResumen(Pedido p) {
        String texto = "Prendas sueltas: " + p.prendasDeDetalle() + "   En paquetes: " + p.prendasDePaquetes()
                + "   TOTAL: " + p.totalPrendas() + " (minimo 50)\n";
        if (p.getCliente() != null) {
            texto += "Subtotal prendas: " + Validador.dinero(p.subtotalPrendas()) + "\n";
            texto += "Descuento " + p.getCliente().getTipo() + ": " + Validador.dinero(-p.descuento()) + "\n";
            texto += "Servicios de acabado: " + Validador.dinero(p.subtotalServicios()) + "\n";
            texto += "Paquetes promocionales: " + Validador.dinero(p.subtotalPaquetes()) + "\n";
            texto += "SUBTOTAL: " + Validador.dinero(p.calcularSubtotal()) + "\n";
            texto += "IGV 18%: " + Validador.dinero(p.calcularIGV()) + "\n";
            texto += "TOTAL: " + Validador.dinero(p.calcularTotal()) + "\n";
            texto += "Adelanto requerido (50%): " + Validador.dinero(p.adelantoRequerido()) + "\n";
        }
        texto += "\nMATERIA PRIMA REQUERIDA (incluye 5% de merma):\n";
        for (int i = 0; i < gestionTela.obtenerTotalTelas(); i++) {
            Tela t = gestionTela.obtenerTelas()[i];
            double requerido = p.metrosRequeridos(t);
            if (requerido > 0) {
                double disponible = t.getMetrosStock() - gestionPedido.metrosComprometidos(t, null);
                texto += "  " + t.getDescripcion() + ": requiere " + Validador.decimal(requerido)
                        + " m | disponible " + Validador.decimal(disponible) + " m\n";
            }
        }
        for (int i = 0; i < gestionInsumo.obtenerTotalInsumos(); i++) {
            Insumo ins = gestionInsumo.obtenerInsumos()[i];
            int requerido = p.unidadesRequeridas(ins);
            if (requerido > 0) {
                int disponible = ins.getStock() - gestionPedido.unidadesComprometidas(ins, null);
                texto += "  " + ins.getNombre() + ": requiere " + requerido + " u | disponible " + disponible + " u\n";
            }
        }
        if (p.getFechaEntrega() != null) {
            int dias = Fechas.diasHabiles(LocalDate.now(), p.getFechaEntrega());
            int capacidad = 150 * dias;
            int comprometidas = gestionPedido.prendasComprometidas(p.getFechaEntrega(), null);
            int libres = capacidad - comprometidas;
            if (libres < 0) {
                libres = 0;
            }
            texto += "\nCAPACIDAD DE PLANTA: 150 prendas/dia x " + dias + " dias habiles = " + capacidad + "\n";
            texto += "  Comprometidas hasta la entrega: " + comprometidas + "  ->  Libres: " + libres + "\n";
        }
        txtResumen.setText(texto);
        txtResumen.setCaretPosition(0);
    }

    // Revisa los datos basicos antes de mandar el pedido a validar
    boolean validarCampos() {
        if (cboCliente.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione el cliente del pedido");
            return false;
        }
        if (totalDetallesTmp == 0 && totalPaquetesTmp == 0) {
            JOptionPane.showMessageDialog(this, "Agregue al menos una prenda o un paquete al pedido");
            return false;
        }
        if (Fechas.leer(txtFechaEntrega.getText()) == null) {
            JOptionPane.showMessageDialog(this, "Ingrese una fecha de entrega valida (dd/mm/aaaa)");
            txtFechaEntrega.requestFocus();
            return false;
        }
        return true;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlCab = new javax.swing.JPanel();
        lblCabTitulo = new javax.swing.JLabel();
        lblCabSub = new javax.swing.JLabel();
        pnlDatos = new javax.swing.JPanel();
        lblNumero = new javax.swing.JLabel();
        lblCliente = new javax.swing.JLabel();
        cboCliente = new javax.swing.JComboBox<>();
        lblTipoCliente = new javax.swing.JLabel();
        lblFecha = new javax.swing.JLabel();
        lblEntrega = new javax.swing.JLabel();
        txtFechaEntrega = new javax.swing.JTextField();
        pnlPrendas = new javax.swing.JPanel();
        lblModelo = new javax.swing.JLabel();
        cboModelo = new javax.swing.JComboBox<>();
        lblColor = new javax.swing.JLabel();
        cboColor = new javax.swing.JComboBox<>();
        lblTalla = new javax.swing.JLabel();
        cboTalla = new javax.swing.JComboBox<>();
        lblCantidad = new javax.swing.JLabel();
        txtCantidad = new javax.swing.JTextField();
        btnAgregarPrenda = new javax.swing.JButton();
        pnlPaquetes = new javax.swing.JPanel();
        lblPaquete = new javax.swing.JLabel();
        cboPaquete = new javax.swing.JComboBox<>();
        lblTallaPaq = new javax.swing.JLabel();
        cboTallaPaquete = new javax.swing.JComboBox<>();
        lblCantPaq = new javax.swing.JLabel();
        txtCantPaquete = new javax.swing.JTextField();
        btnAgregarPaquete = new javax.swing.JButton();
        pnlServicios = new javax.swing.JPanel();
        scrServicios = new javax.swing.JScrollPane();
        lstServicios = new javax.swing.JList<>();
        scrDetalle = new javax.swing.JScrollPane();
        tblDetalle = new javax.swing.JTable();
        btnQuitar = new javax.swing.JButton();
        btnVerStock = new javax.swing.JButton();
        scrResumen = new javax.swing.JScrollPane();
        txtResumen = new javax.swing.JTextArea();
        btnValidar = new javax.swing.JButton();
        btnRegistrar = new javax.swing.JButton();
        btnNuevo = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Registro de Pedidos de Produccion");
        setResizable(false);

        pnlCab.setBackground(new java.awt.Color(31, 58, 96));

        lblCabTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblCabTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblCabTitulo.setText("Registro de Pedidos de Produccion");

        lblCabSub.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblCabSub.setForeground(new java.awt.Color(255, 255, 255));
        lblCabSub.setText("El pedido se registra solo si cumple todas las validaciones");

        javax.swing.GroupLayout pnlCabLayout = new javax.swing.GroupLayout(pnlCab);
        pnlCab.setLayout(pnlCabLayout);
        pnlCabLayout.setHorizontalGroup(
            pnlCabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCabLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblCabTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 1120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlCabLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblCabSub, javax.swing.GroupLayout.PREFERRED_SIZE, 1120, javax.swing.GroupLayout.PREFERRED_SIZE)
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

        pnlDatos.setBorder(javax.swing.BorderFactory.createTitledBorder("Datos del pedido"));

        lblNumero.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblNumero.setText("Pedido N° -");

        lblCliente.setText("Cliente:");

        cboCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboClienteActionPerformed(evt);
            }
        });

        lblTipoCliente.setForeground(new java.awt.Color(0, 102, 51));
        lblTipoCliente.setText("Tipo:");

        lblFecha.setText("Fecha:");

        lblEntrega.setText("Entrega (dd/mm/aaaa):");

        javax.swing.GroupLayout pnlDatosLayout = new javax.swing.GroupLayout(pnlDatos);
        pnlDatos.setLayout(pnlDatosLayout);
        pnlDatosLayout.setHorizontalGroup(
            pnlDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(lblNumero, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(lblCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(85, 85, 85)
                .addComponent(cboCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(lblTipoCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(lblFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(lblEntrega, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(160, 160, 160)
                .addComponent(txtFechaEntrega, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );
        pnlDatosLayout.setVerticalGroup(
            pnlDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(lblNumero, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(lblCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(cboCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(60, 60, 60)
                .addComponent(lblTipoCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(87, 87, 87)
                .addComponent(lblFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(117, 117, 117)
                .addComponent(lblEntrega, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(117, 117, 117)
                .addComponent(txtFechaEntrega, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        pnlPrendas.setBorder(javax.swing.BorderFactory.createTitledBorder("Agregar prendas (modelo, color, talla y cantidad)"));

        lblModelo.setText("Modelo:");

        cboModelo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboModeloActionPerformed(evt);
            }
        });

        lblColor.setText("Color:");

        lblTalla.setText("Talla:");

        cboTalla.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "S", "M", "L", "XL" }));

        lblCantidad.setText("Cantidad:");

        btnAgregarPrenda.setText("Agregar prenda al pedido");
        btnAgregarPrenda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarPrendaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlPrendasLayout = new javax.swing.GroupLayout(pnlPrendas);
        pnlPrendas.setLayout(pnlPrendasLayout);
        pnlPrendasLayout.setHorizontalGroup(
            pnlPrendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPrendasLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(lblModelo, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPrendasLayout.createSequentialGroup()
                .addGap(75, 75, 75)
                .addComponent(cboModelo, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPrendasLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(lblColor, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPrendasLayout.createSequentialGroup()
                .addGap(75, 75, 75)
                .addComponent(cboColor, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPrendasLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(lblTalla, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPrendasLayout.createSequentialGroup()
                .addGap(75, 75, 75)
                .addComponent(cboTalla, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPrendasLayout.createSequentialGroup()
                .addGap(155, 155, 155)
                .addComponent(lblCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPrendasLayout.createSequentialGroup()
                .addGap(220, 220, 220)
                .addComponent(txtCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPrendasLayout.createSequentialGroup()
                .addGap(75, 75, 75)
                .addComponent(btnAgregarPrenda, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );
        pnlPrendasLayout.setVerticalGroup(
            pnlPrendasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPrendasLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(lblModelo, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPrendasLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(cboModelo, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPrendasLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(lblColor, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPrendasLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(cboColor, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPrendasLayout.createSequentialGroup()
                .addGap(63, 63, 63)
                .addComponent(lblTalla, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPrendasLayout.createSequentialGroup()
                .addGap(63, 63, 63)
                .addComponent(cboTalla, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPrendasLayout.createSequentialGroup()
                .addGap(63, 63, 63)
                .addComponent(lblCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPrendasLayout.createSequentialGroup()
                .addGap(63, 63, 63)
                .addComponent(txtCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPrendasLayout.createSequentialGroup()
                .addGap(97, 97, 97)
                .addComponent(btnAgregarPrenda, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        pnlPaquetes.setBorder(javax.swing.BorderFactory.createTitledBorder("Agregar paquete promocional"));

        lblPaquete.setText("Paquete:");

        lblTallaPaq.setText("Talla:");

        cboTallaPaquete.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "S", "M", "L", "XL" }));

        lblCantPaq.setText("Cantidad:");

        btnAgregarPaquete.setText("Agregar paquete al pedido");
        btnAgregarPaquete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarPaqueteActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlPaquetesLayout = new javax.swing.GroupLayout(pnlPaquetes);
        pnlPaquetes.setLayout(pnlPaquetesLayout);
        pnlPaquetesLayout.setHorizontalGroup(
            pnlPaquetesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(lblPaquete, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(75, 75, 75)
                .addComponent(cboPaquete, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(lblTallaPaq, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(75, 75, 75)
                .addComponent(cboTallaPaquete, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(155, 155, 155)
                .addComponent(lblCantPaq, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(220, 220, 220)
                .addComponent(txtCantPaquete, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(75, 75, 75)
                .addComponent(btnAgregarPaquete, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );
        pnlPaquetesLayout.setVerticalGroup(
            pnlPaquetesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(lblPaquete, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(cboPaquete, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(lblTallaPaq, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(cboTallaPaquete, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(lblCantPaq, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(txtCantPaquete, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(63, 63, 63)
                .addComponent(btnAgregarPaquete, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        pnlServicios.setBorder(javax.swing.BorderFactory.createTitledBorder("Servicios de acabado (Ctrl + clic)"));

        lstServicios.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lstServiciosMouseClicked(evt);
            }
        });
        scrServicios.setViewportView(lstServicios);

        javax.swing.GroupLayout pnlServiciosLayout = new javax.swing.GroupLayout(pnlServicios);
        pnlServicios.setLayout(pnlServiciosLayout);
        pnlServiciosLayout.setHorizontalGroup(
            pnlServiciosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlServiciosLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(scrServicios, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );
        pnlServiciosLayout.setVerticalGroup(
            pnlServiciosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlServiciosLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(scrServicios, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        scrDetalle.setViewportView(tblDetalle);

        btnQuitar.setText("Quitar linea");
        btnQuitar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnQuitarActionPerformed(evt);
            }
        });

        btnVerStock.setText("Consultar stock de telas");
        btnVerStock.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVerStockActionPerformed(evt);
            }
        });

        txtResumen.setEditable(false);
        txtResumen.setColumns(20);
        txtResumen.setFont(new java.awt.Font("Monospaced", 0, 12)); // NOI18N
        txtResumen.setRows(5);
        scrResumen.setViewportView(txtResumen);

        btnValidar.setText("Validar pedido");
        btnValidar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnValidarActionPerformed(evt);
            }
        });

        btnRegistrar.setText("Registrar pedido");
        btnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarActionPerformed(evt);
            }
        });

        btnNuevo.setText("Nuevo pedido");
        btnNuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(pnlCab, javax.swing.GroupLayout.PREFERRED_SIZE, 1160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0))
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(pnlDatos, javax.swing.GroupLayout.PREFERRED_SIZE, 365, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(pnlPrendas, javax.swing.GroupLayout.PREFERRED_SIZE, 365, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(pnlPaquetes, javax.swing.GroupLayout.PREFERRED_SIZE, 365, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(pnlServicios, javax.swing.GroupLayout.PREFERRED_SIZE, 365, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(395, 395, 395)
                .addComponent(scrDetalle, javax.swing.GroupLayout.PREFERRED_SIZE, 750, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(395, 395, 395)
                .addComponent(btnQuitar, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(575, 575, 575)
                .addComponent(btnVerStock, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(395, 395, 395)
                .addComponent(scrResumen, javax.swing.GroupLayout.PREFERRED_SIZE, 750, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(395, 395, 395)
                .addComponent(btnValidar, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(590, 590, 590)
                .addComponent(btnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(785, 785, 785)
                .addComponent(btnNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(pnlCab, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0))
            .addGroup(layout.createSequentialGroup()
                .addGap(72, 72, 72)
                .addComponent(pnlDatos, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(262, 262, 262)
                .addComponent(pnlPrendas, javax.swing.GroupLayout.PREFERRED_SIZE, 168, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(435, 435, 435)
                .addComponent(pnlPaquetes, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(572, 572, 572)
                .addComponent(pnlServicios, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(78, 78, 78)
                .addComponent(scrDetalle, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(285, 285, 285)
                .addComponent(btnQuitar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(285, 285, 285)
                .addComponent(btnVerStock, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(325, 325, 325)
                .addComponent(scrResumen, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(640, 640, 640)
                .addComponent(btnValidar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(640, 640, 640)
                .addComponent(btnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(640, 640, 640)
                .addComponent(btnNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void cboClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboClienteActionPerformed
        // TODO add your handling code here:
        if (clientesCombo != null && serviciosLista != null) {
            mostrarTipoCliente();
            listarDetalle();
        }
    }//GEN-LAST:event_cboClienteActionPerformed

    private void cboModeloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboModeloActionPerformed
        // TODO add your handling code here:
        if (modelosCombo != null) {
            cargarColores();
        }
    }//GEN-LAST:event_cboModeloActionPerformed

    private void btnAgregarPrendaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarPrendaActionPerformed
        // TODO add your handling code here:
        int indiceModelo = cboModelo.getSelectedIndex();
        int indiceColor = cboColor.getSelectedIndex();
        if (indiceModelo == -1 || indiceColor == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione el modelo y el color");
            return;
        }
        int cantidad = Validador.leerEntero(txtCantidad.getText());
        if (cantidad <= 0) {
            JOptionPane.showMessageDialog(this, "Ingrese una cantidad entera mayor que cero");
            txtCantidad.requestFocus();
            return;
        }
        if (totalDetallesTmp == detallesTmp.length) {
            JOptionPane.showMessageDialog(this, "Se alcanzo el maximo de lineas por pedido");
            return;
        }
        //Instanciamos
        detallesTmp[totalDetallesTmp] = new DetallePedido(modelosCombo[indiceModelo], coloresCombo[indiceColor],
                cboTalla.getSelectedItem().toString(), cantidad);
        totalDetallesTmp++;
        txtCantidad.setText("");
        listarDetalle();
    }//GEN-LAST:event_btnAgregarPrendaActionPerformed

    private void btnAgregarPaqueteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarPaqueteActionPerformed
        // TODO add your handling code here:
        int indice = cboPaquete.getSelectedIndex();
        if (indice == -1) {
            JOptionPane.showMessageDialog(this, "No hay paquetes disponibles");
            return;
        }
        int cantidad = Validador.leerEntero(txtCantPaquete.getText());
        if (cantidad <= 0) {
            JOptionPane.showMessageDialog(this, "Ingrese una cantidad de paquetes mayor que cero");
            txtCantPaquete.requestFocus();
            return;
        }
        if (totalPaquetesTmp == paquetesTmp.length) {
            JOptionPane.showMessageDialog(this, "Se alcanzo el maximo de paquetes por pedido");
            return;
        }
        //Instanciamos
        paquetesTmp[totalPaquetesTmp] = new ItemPaquete(paquetesCombo[indice], cantidad,
                cboTallaPaquete.getSelectedItem().toString());
        totalPaquetesTmp++;
        txtCantPaquete.setText("");
        listarDetalle();
    }//GEN-LAST:event_btnAgregarPaqueteActionPerformed

    private void lstServiciosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lstServiciosMouseClicked
        // TODO add your handling code here:
        listarDetalle();
    }//GEN-LAST:event_lstServiciosMouseClicked

    private void btnQuitarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuitarActionPerformed
        // TODO add your handling code here:
        int fila = tblDetalle.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione la linea a quitar");
            return;
        }
        if (fila < totalDetallesTmp) {
            //es una prenda: correr las demas una posicion a la izquierda
            for (int i = fila; i < totalDetallesTmp - 1; i++) {
                detallesTmp[i] = detallesTmp[i + 1];
            }
            totalDetallesTmp--;
            detallesTmp[totalDetallesTmp] = null;
        } else {
            //es un paquete
            int posicion = fila - totalDetallesTmp;
            for (int i = posicion; i < totalPaquetesTmp - 1; i++) {
                paquetesTmp[i] = paquetesTmp[i + 1];
            }
            totalPaquetesTmp--;
            paquetesTmp[totalPaquetesTmp] = null;
        }
        listarDetalle();
    }//GEN-LAST:event_btnQuitarActionPerformed

    private void btnVerStockActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerStockActionPerformed
        // TODO add your handling code here:
        frmStockTelas frm = new frmStockTelas(gestionTela, gestionPedido);
        frm.setLocationRelativeTo(null);
        frm.setVisible(true);
    }//GEN-LAST:event_btnVerStockActionPerformed

    private void btnValidarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnValidarActionPerformed
        // TODO add your handling code here:
        if (!validarCampos()) {
            return;
        }
        Pedido p = crearPedido();
        mostrarResumen(p);
        if (gestionPedido.validar(p)) {
            JOptionPane.showMessageDialog(this, "El pedido cumple todas las validaciones: tela, insumos, capacidad, minimo y plazo");
        } else {
            JOptionPane.showMessageDialog(this, "Pedido rechazado:\n" + gestionPedido.getMensaje(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnValidarActionPerformed

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        // TODO add your handling code here:
        if (!validarCampos()) {
            return;
        }
        Pedido p = crearPedido();
        if (gestionPedido.registrar(p, ejecutivo)) {
            JOptionPane.showMessageDialog(this, "Pedido N° " + p.getNumero() + " registrado en estado Registrado.\n"
                    + "Total: " + Validador.dinero(p.calcularTotal()) + "\n"
                    + "Adelanto a cobrar para confirmar (50%): " + Validador.dinero(p.adelantoRequerido()));
            cargarCombos();
            nuevoPedido();
        } else {
            JOptionPane.showMessageDialog(this, "Pedido rechazado:\n" + gestionPedido.getMensaje(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoActionPerformed
        // TODO add your handling code here:
        if (totalDetallesTmp + totalPaquetesTmp == 0) {
            nuevoPedido();
            return;
        }
        int respuesta = JOptionPane.showConfirmDialog(this, "¿Descartar el pedido actual?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (respuesta == JOptionPane.YES_OPTION) {
            nuevoPedido();
        }
    }//GEN-LAST:event_btnNuevoActionPerformed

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
            new frmPedidos(login.getGestionPedido(), login.getGestionCliente(), login.getGestionTela(),
                    login.getGestionInsumo(), login.getGestionModelo(), login.getGestionServicio(),
                    login.getGestionPaquete(), (EjecutivoVentas) login.getGestionEmpleado().buscarPorUsuario("ventas")).setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregarPaquete;
    private javax.swing.JButton btnAgregarPrenda;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JButton btnQuitar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JButton btnValidar;
    private javax.swing.JButton btnVerStock;
    private javax.swing.JComboBox<String> cboCliente;
    private javax.swing.JComboBox<String> cboColor;
    private javax.swing.JComboBox<String> cboModelo;
    private javax.swing.JComboBox<String> cboPaquete;
    private javax.swing.JComboBox<String> cboTalla;
    private javax.swing.JComboBox<String> cboTallaPaquete;
    private javax.swing.JLabel lblCabSub;
    private javax.swing.JLabel lblCabTitulo;
    private javax.swing.JLabel lblCantPaq;
    private javax.swing.JLabel lblCantidad;
    private javax.swing.JLabel lblCliente;
    private javax.swing.JLabel lblColor;
    private javax.swing.JLabel lblEntrega;
    private javax.swing.JLabel lblFecha;
    private javax.swing.JLabel lblModelo;
    private javax.swing.JLabel lblNumero;
    private javax.swing.JLabel lblPaquete;
    private javax.swing.JLabel lblTalla;
    private javax.swing.JLabel lblTallaPaq;
    private javax.swing.JLabel lblTipoCliente;
    private javax.swing.JList<String> lstServicios;
    private javax.swing.JPanel pnlCab;
    private javax.swing.JPanel pnlDatos;
    private javax.swing.JPanel pnlPaquetes;
    private javax.swing.JPanel pnlPrendas;
    private javax.swing.JPanel pnlServicios;
    private javax.swing.JScrollPane scrDetalle;
    private javax.swing.JScrollPane scrResumen;
    private javax.swing.JScrollPane scrServicios;
    private javax.swing.JTable tblDetalle;
    private javax.swing.JTextField txtCantPaquete;
    private javax.swing.JTextField txtCantidad;
    private javax.swing.JTextField txtFechaEntrega;
    private javax.swing.JTextArea txtResumen;
    // End of variables declaration//GEN-END:variables
}
