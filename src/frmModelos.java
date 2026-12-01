/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */


import clases.Casaca;
import clases.Insumo;
import clases.InsumoRequerido;
import clases.Jean;
import clases.ModeloPrenda;
import clases.Polo;
import clases.Tela;
import gestion.GestionInsumo;
import gestion.GestionModelo;
import gestion.GestionPaquete;
import gestion.GestionPedido;
import gestion.GestionTela;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import utilitario.Validador;

/**
 *
 * @author Grupo POO 2026-2
 */
// Registro de modelos de prenda (RF02). El costo de produccion se calcula por polimorfismo.
public class frmModelos extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(frmModelos.class.getName());

    private DefaultTableModel modelo;
    private DefaultTableModel modeloInsumos;
    private GestionModelo gestionModelo;
    private GestionTela gestionTela;
    private GestionInsumo gestionInsumo;
    private GestionPaquete gestionPaquete;
    private GestionPedido gestionPedido;
    private String codigoSeleccionado;
    // Insumos que se van agregando al modelo (arreglos paralelos)
    private Insumo[] insumosTmp;
    private int[] cantidadesTmp;
    private int totalTmp;

    /**
     * Creates new form frmModelos
     */
    public frmModelos(GestionModelo gestionModelo, GestionTela gestionTela, GestionInsumo gestionInsumo,
            GestionPaquete gestionPaquete, GestionPedido gestionPedido) {
        initComponents();
        modelo = new DefaultTableModel();
        modelo.addColumn("Codigo");
        modelo.addColumn("Nombre");
        modelo.addColumn("Tipo");
        modelo.addColumn("Tela");
        modelo.addColumn("Precio");
        modelo.addColumn("Costo S");
        modelo.addColumn("Costo M");
        modelo.addColumn("Costo L");
        modelo.addColumn("Costo XL");
        modelo.addColumn("Estado");
        tblModelos.setModel(modelo);

        modeloInsumos = new DefaultTableModel();
        modeloInsumos.addColumn("Insumo");
        modeloInsumos.addColumn("Cant./prenda");
        tblInsumosModelo.setModel(modeloInsumos);

        this.gestionModelo = gestionModelo;
        this.gestionTela = gestionTela;
        this.gestionInsumo = gestionInsumo;
        this.gestionPaquete = gestionPaquete;
        this.gestionPedido = gestionPedido;
        codigoSeleccionado = "";
        insumosTmp = new Insumo[10];
        cantidadesTmp = new int[10];
        totalTmp = 0;

        cargarCombos();
        listarModelos();
        habilitarExtras();
    }

    void cargarCombos() {
        cboTela.removeAllItems();
        for (int i = 0; i < gestionTela.obtenerTotalTelas(); i++) {
            cboTela.addItem(gestionTela.obtenerTelas()[i].toString());
        }
        cboInsumo.removeAllItems();
        for (int i = 0; i < gestionInsumo.obtenerTotalInsumos(); i++) {
            cboInsumo.addItem(gestionInsumo.obtenerInsumos()[i].toString());
        }
    }

    void listarModelos() {
        modelo.setNumRows(0);
        for (int i = 0; i < gestionModelo.obtenerTotalModelos(); i++) {
            ModeloPrenda p = gestionModelo.obtenerModelos()[i];
            // Polimorfismo: calcularCostoProduccion se ejecuta segun la subclase (Polo, Jean o Casaca)
            Object[] fila = {
                p.getCodigo(),
                p.getNombre(),
                p.getTipo(),
                p.getTela().getDescripcion(),
                Validador.dinero(p.getPrecioVenta()),
                Validador.decimal(p.calcularCostoProduccion("S")),
                Validador.decimal(p.calcularCostoProduccion("M")),
                Validador.decimal(p.calcularCostoProduccion("L")),
                Validador.decimal(p.calcularCostoProduccion("XL")),
                p.getEstado()
            };
            modelo.addRow(fila);
        }
    }

    void listarInsumosTmp() {
        modeloInsumos.setNumRows(0);
        for (int i = 0; i < totalTmp; i++) {
            Object[] fila = {insumosTmp[i].getNombre(), cantidadesTmp[i]};
            modeloInsumos.addRow(fila);
        }
    }

    // Solo se puede escribir el costo extra que corresponde al tipo de prenda
    void habilitarExtras() {
        String tipo = cboTipo.getSelectedItem().toString();
        txtLavado.setEnabled(tipo.equals("Jean"));
        txtForro.setEnabled(tipo.equals("Casaca"));
        txtAvios.setEnabled(tipo.equals("Casaca"));
    }

    void limpiar() {
        txtCodigo.setText("");
        txtNombre.setText("");
        cboTipo.setSelectedIndex(0);
        txtConsumoS.setText("");
        txtConsumoM.setText("");
        txtConsumoL.setText("");
        txtConsumoXL.setText("");
        txtTiempo.setText("");
        txtCostura.setText("");
        txtPrecio.setText("");
        cboEstado.setSelectedIndex(0);
        txtLavado.setText("");
        txtForro.setText("");
        txtAvios.setText("");
        totalTmp = 0;
        listarInsumosTmp();
        codigoSeleccionado = "";
        lblCostos.setText("Costo de produccion: -");
        tblModelos.clearSelection();
        txtCodigo.requestFocus();
    }

    // Valida el formulario y crea el objeto de la subclase segun el tipo elegido.
    // Si falta un dato muestra el mensaje y devuelve null.
    ModeloPrenda leerModelo() {
        if (txtCodigo.getText().trim().equals("")) {
            JOptionPane.showMessageDialog(this, "Ingrese el codigo del modelo");
            txtCodigo.requestFocus();
            return null;
        }
        if (txtNombre.getText().trim().equals("")) {
            JOptionPane.showMessageDialog(this, "Ingrese el nombre del modelo");
            txtNombre.requestFocus();
            return null;
        }
        if (cboTela.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione la tela principal del modelo");
            return null;
        }
        double consumoS = Validador.leerDecimal(txtConsumoS.getText());
        double consumoM = Validador.leerDecimal(txtConsumoM.getText());
        double consumoL = Validador.leerDecimal(txtConsumoL.getText());
        double consumoXL = Validador.leerDecimal(txtConsumoXL.getText());
        if (consumoS <= 0 || consumoM <= 0 || consumoL <= 0 || consumoXL <= 0) {
            JOptionPane.showMessageDialog(this, "El consumo de tela de cada talla (S, M, L, XL) debe ser mayor que cero");
            txtConsumoS.requestFocus();
            return null;
        }
        double tiempo = Validador.leerDecimal(txtTiempo.getText());
        if (tiempo <= 0) {
            JOptionPane.showMessageDialog(this, "El tiempo de confeccion debe ser mayor que cero");
            txtTiempo.requestFocus();
            return null;
        }
        double costura = Validador.leerDecimal(txtCostura.getText());
        if (costura < 0) {
            JOptionPane.showMessageDialog(this, "Ingrese un costo de costura valido");
            txtCostura.requestFocus();
            return null;
        }
        double precio = Validador.leerDecimal(txtPrecio.getText());
        if (precio <= 0) {
            JOptionPane.showMessageDialog(this, "El precio de venta debe ser mayor que cero");
            txtPrecio.requestFocus();
            return null;
        }

        String codigo = txtCodigo.getText().trim().toUpperCase();
        String nombre = txtNombre.getText().trim();
        Tela tela = gestionTela.obtenerTelas()[cboTela.getSelectedIndex()];
        double[] consumo = {consumoS, consumoM, consumoL, consumoXL};
        String estado = cboEstado.getSelectedItem().toString();

        //Instanciamos segun el tipo
        ModeloPrenda m;
        if (cboTipo.getSelectedIndex() == 1) {
            double lavado = Validador.leerDecimal(txtLavado.getText());
            if (lavado <= 0) {
                JOptionPane.showMessageDialog(this, "El Jean requiere el costo del proceso de lavado");
                txtLavado.requestFocus();
                return null;
            }
            m = new Jean(codigo, nombre, tela, consumo, tiempo, costura, precio, estado, lavado);
        } else if (cboTipo.getSelectedIndex() == 2) {
            double forro = Validador.leerDecimal(txtForro.getText());
            double avios = Validador.leerDecimal(txtAvios.getText());
            if (forro <= 0 || avios <= 0) {
                JOptionPane.showMessageDialog(this, "La Casaca requiere el costo del forro y de los avios");
                txtForro.requestFocus();
                return null;
            }
            m = new Casaca(codigo, nombre, tela, consumo, tiempo, costura, precio, estado, forro, avios);
        } else {
            m = new Polo(codigo, nombre, tela, consumo, tiempo, costura, precio, estado);
        }
        for (int i = 0; i < totalTmp; i++) {
            m.agregarInsumo(insumosTmp[i], cantidadesTmp[i]);
        }
        return m;
    }

    // El precio de venta debe cubrir el costo de produccion (se revisa con la talla M)
    boolean precioCubreCosto(ModeloPrenda m) {
        if (m.getPrecioVenta() <= m.calcularCostoProduccion("M")) {
            JOptionPane.showMessageDialog(this, "El precio de venta (" + Validador.dinero(m.getPrecioVenta())
                    + ") no cubre el costo de produccion en talla M (" + Validador.dinero(m.calcularCostoProduccion("M")) + ")",
                    "Error", JOptionPane.ERROR_MESSAGE);
            txtPrecio.requestFocus();
            return false;
        }
        return true;
    }

    void mostrarCostos(ModeloPrenda m) {
        String texto = m.getTipo() + " (" + m.describirCosto() + "):";
        texto += "  S " + Validador.dinero(m.calcularCostoProduccion("S"));
        texto += "  M " + Validador.dinero(m.calcularCostoProduccion("M"));
        texto += "  L " + Validador.dinero(m.calcularCostoProduccion("L"));
        texto += "  XL " + Validador.dinero(m.calcularCostoProduccion("XL"));
        lblCostos.setText(texto);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlCab = new javax.swing.JPanel();
        lblCabTitulo = new javax.swing.JLabel();
        lblCabSub = new javax.swing.JLabel();
        pnlDatos = new javax.swing.JPanel();
        lblCodigo = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblTipo = new javax.swing.JLabel();
        cboTipo = new javax.swing.JComboBox<>();
        lblTela = new javax.swing.JLabel();
        cboTela = new javax.swing.JComboBox<>();
        lblConsumo = new javax.swing.JLabel();
        lblTallaS = new javax.swing.JLabel();
        txtConsumoS = new javax.swing.JTextField();
        lblTallaM = new javax.swing.JLabel();
        txtConsumoM = new javax.swing.JTextField();
        lblTallaL = new javax.swing.JLabel();
        txtConsumoL = new javax.swing.JTextField();
        lblTallaXL = new javax.swing.JLabel();
        txtConsumoXL = new javax.swing.JTextField();
        lblTiempo = new javax.swing.JLabel();
        txtTiempo = new javax.swing.JTextField();
        lblCostura = new javax.swing.JLabel();
        txtCostura = new javax.swing.JTextField();
        lblPrecio = new javax.swing.JLabel();
        txtPrecio = new javax.swing.JTextField();
        lblEstado = new javax.swing.JLabel();
        cboEstado = new javax.swing.JComboBox<>();
        lblLavado = new javax.swing.JLabel();
        txtLavado = new javax.swing.JTextField();
        lblForro = new javax.swing.JLabel();
        txtForro = new javax.swing.JTextField();
        lblAvios = new javax.swing.JLabel();
        txtAvios = new javax.swing.JTextField();
        pnlInsumos = new javax.swing.JPanel();
        cboInsumo = new javax.swing.JComboBox<>();
        txtCantInsumo = new javax.swing.JTextField();
        btnAgregarInsumo = new javax.swing.JButton();
        scrInsumosModelo = new javax.swing.JScrollPane();
        tblInsumosModelo = new javax.swing.JTable();
        btnQuitarInsumo = new javax.swing.JButton();
        btnCalcularCosto = new javax.swing.JButton();
        lblCostos = new javax.swing.JLabel();
        scrModelos = new javax.swing.JScrollPane();
        tblModelos = new javax.swing.JTable();
        btnRegistrar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Gestion de Modelos de Prendas");
        setResizable(false);

        pnlCab.setBackground(new java.awt.Color(31, 58, 96));

        lblCabTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblCabTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblCabTitulo.setText("Modelos de Prendas");

        lblCabSub.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblCabSub.setForeground(new java.awt.Color(255, 255, 255));
        lblCabSub.setText("Polo: tela + costura  |  Jean: + lavado  |  Casaca: + forro + avios");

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

        pnlDatos.setBorder(javax.swing.BorderFactory.createTitledBorder("Datos del modelo"));

        lblCodigo.setText("Codigo:");

        lblNombre.setText("Nombre:");

        lblTipo.setText("Tipo:");

        cboTipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Polo", "Jean", "Casaca" }));
        cboTipo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboTipoActionPerformed(evt);
            }
        });

        lblTela.setText("Tela principal:");

        lblConsumo.setText("Consumo (m):");

        lblTallaS.setText("S");

        lblTallaM.setText("M");

        lblTallaL.setText("L");

        lblTallaXL.setText("XL");

        lblTiempo.setText("Tiempo (min):");

        lblCostura.setText("Costo costura:");

        lblPrecio.setText("Precio venta:");

        lblEstado.setText("Estado:");

        cboEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Activo", "Descontinuado" }));

        lblLavado.setText("Costo lavado:");

        lblForro.setText("Costo forro:");

        lblAvios.setText("Avios:");

        javax.swing.GroupLayout pnlDatosLayout = new javax.swing.GroupLayout(pnlDatos);
        pnlDatos.setLayout(pnlDatosLayout);
        pnlDatosLayout.setHorizontalGroup(
            pnlDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(lblCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(115, 115, 115)
                .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(lblNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(115, 115, 115)
                .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(lblTipo, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(115, 115, 115)
                .addComponent(cboTipo, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(lblTela, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(115, 115, 115)
                .addComponent(cboTela, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(lblConsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(115, 115, 115)
                .addComponent(lblTallaS, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(133, 133, 133)
                .addComponent(txtConsumoS, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(173, 173, 173)
                .addComponent(lblTallaM, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(191, 191, 191)
                .addComponent(txtConsumoM, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(231, 231, 231)
                .addComponent(lblTallaL, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(249, 249, 249)
                .addComponent(txtConsumoL, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(289, 289, 289)
                .addComponent(lblTallaXL, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(307, 307, 307)
                .addComponent(txtConsumoXL, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(lblTiempo, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(115, 115, 115)
                .addComponent(txtTiempo, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(lblCostura, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(115, 115, 115)
                .addComponent(txtCostura, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(lblPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(115, 115, 115)
                .addComponent(txtPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(lblEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(115, 115, 115)
                .addComponent(cboEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(lblLavado, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(115, 115, 115)
                .addComponent(txtLavado, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(lblForro, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(115, 115, 115)
                .addComponent(txtForro, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(190, 190, 190)
                .addComponent(lblAvios, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(260, 260, 260)
                .addComponent(txtAvios, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );
        pnlDatosLayout.setVerticalGroup(
            pnlDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(lblCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addComponent(lblNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(68, 68, 68)
                .addComponent(lblTipo, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(68, 68, 68)
                .addComponent(cboTipo, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(102, 102, 102)
                .addComponent(lblTela, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(102, 102, 102)
                .addComponent(cboTela, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(136, 136, 136)
                .addComponent(lblConsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(134, 134, 134)
                .addComponent(lblTallaS, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(136, 136, 136)
                .addComponent(txtConsumoS, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(134, 134, 134)
                .addComponent(lblTallaM, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(136, 136, 136)
                .addComponent(txtConsumoM, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(134, 134, 134)
                .addComponent(lblTallaL, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(136, 136, 136)
                .addComponent(txtConsumoL, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(134, 134, 134)
                .addComponent(lblTallaXL, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(136, 136, 136)
                .addComponent(txtConsumoXL, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(170, 170, 170)
                .addComponent(lblTiempo, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(170, 170, 170)
                .addComponent(txtTiempo, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(204, 204, 204)
                .addComponent(lblCostura, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(204, 204, 204)
                .addComponent(txtCostura, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(238, 238, 238)
                .addComponent(lblPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(238, 238, 238)
                .addComponent(txtPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(272, 272, 272)
                .addComponent(lblEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(272, 272, 272)
                .addComponent(cboEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(306, 306, 306)
                .addComponent(lblLavado, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(306, 306, 306)
                .addComponent(txtLavado, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(340, 340, 340)
                .addComponent(lblForro, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(340, 340, 340)
                .addComponent(txtForro, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(340, 340, 340)
                .addComponent(lblAvios, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(340, 340, 340)
                .addComponent(txtAvios, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        pnlInsumos.setBorder(javax.swing.BorderFactory.createTitledBorder("Insumos por prenda"));

        txtCantInsumo.setToolTipText("Cantidad por prenda");

        btnAgregarInsumo.setText("Agregar");
        btnAgregarInsumo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarInsumoActionPerformed(evt);
            }
        });

        scrInsumosModelo.setViewportView(tblInsumosModelo);

        btnQuitarInsumo.setText("Quitar");
        btnQuitarInsumo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnQuitarInsumoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlInsumosLayout = new javax.swing.GroupLayout(pnlInsumos);
        pnlInsumos.setLayout(pnlInsumosLayout);
        pnlInsumosLayout.setHorizontalGroup(
            pnlInsumosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(cboInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(200, 200, 200)
                .addComponent(txtCantInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(250, 250, 250)
                .addComponent(btnAgregarInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(scrInsumosModelo, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(260, 260, 260)
                .addComponent(btnQuitarInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );
        pnlInsumosLayout.setVerticalGroup(
            pnlInsumosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(cboInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(txtCantInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(btnAgregarInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addComponent(scrInsumosModelo, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addComponent(btnQuitarInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        btnCalcularCosto.setText("Calcular costo");
        btnCalcularCosto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCalcularCostoActionPerformed(evt);
            }
        });

        lblCostos.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblCostos.setForeground(new java.awt.Color(0, 102, 51));
        lblCostos.setText("Costo de produccion: -");

        tblModelos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblModelosMouseClicked(evt);
            }
        });
        scrModelos.setViewportView(tblModelos);

        btnRegistrar.setText("Registrar");
        btnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarActionPerformed(evt);
            }
        });

        btnModificar.setText("Modificar");
        btnModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarActionPerformed(evt);
            }
        });

        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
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
                .addComponent(pnlDatos, javax.swing.GroupLayout.PREFERRED_SIZE, 370, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(pnlInsumos, javax.swing.GroupLayout.PREFERRED_SIZE, 370, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(400, 400, 400)
                .addComponent(btnCalcularCosto, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(560, 560, 560)
                .addComponent(lblCostos, javax.swing.GroupLayout.PREFERRED_SIZE, 600, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(400, 400, 400)
                .addComponent(scrModelos, javax.swing.GroupLayout.PREFERRED_SIZE, 765, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(400, 400, 400)
                .addComponent(btnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(540, 540, 540)
                .addComponent(btnModificar, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(680, 680, 680)
                .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(820, 820, 820)
                .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                .addComponent(pnlDatos, javax.swing.GroupLayout.PREFERRED_SIZE, 460, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(537, 537, 537)
                .addComponent(pnlInsumos, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(78, 78, 78)
                .addComponent(btnCalcularCosto, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(78, 78, 78)
                .addComponent(lblCostos, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(118, 118, 118)
                .addComponent(scrModelos, javax.swing.GroupLayout.PREFERRED_SIZE, 535, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(667, 667, 667)
                .addComponent(btnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(667, 667, 667)
                .addComponent(btnModificar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(667, 667, 667)
                .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(667, 667, 667)
                .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void cboTipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboTipoActionPerformed
        // TODO add your handling code here:
        habilitarExtras();
    }//GEN-LAST:event_cboTipoActionPerformed

    private void btnAgregarInsumoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarInsumoActionPerformed
        // TODO add your handling code here:
        int indice = cboInsumo.getSelectedIndex();
        int cantidad = Validador.leerEntero(txtCantInsumo.getText());
        if (indice == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un insumo");
            return;
        }
        if (cantidad <= 0) {
            JOptionPane.showMessageDialog(this, "Ingrese una cantidad por prenda mayor que cero");
            txtCantInsumo.requestFocus();
            return;
        }
        Insumo insumo = gestionInsumo.obtenerInsumos()[indice];
        // si el insumo ya estaba en la lista solo se cambia la cantidad
        for (int i = 0; i < totalTmp; i++) {
            if (insumosTmp[i] == insumo) {
                cantidadesTmp[i] = cantidad;
                listarInsumosTmp();
                return;
            }
        }
        if (totalTmp == insumosTmp.length) {
            JOptionPane.showMessageDialog(this, "Se alcanzo el maximo de insumos por modelo");
            return;
        }
        insumosTmp[totalTmp] = insumo;
        cantidadesTmp[totalTmp] = cantidad;
        totalTmp++;
        txtCantInsumo.setText("");
        listarInsumosTmp();
    }//GEN-LAST:event_btnAgregarInsumoActionPerformed

    private void btnQuitarInsumoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuitarInsumoActionPerformed
        // TODO add your handling code here:
        int fila = tblInsumosModelo.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione el insumo a quitar");
            return;
        }
        //correr los demas una posicion a la izquierda
        for (int i = fila; i < totalTmp - 1; i++) {
            insumosTmp[i] = insumosTmp[i + 1];
            cantidadesTmp[i] = cantidadesTmp[i + 1];
        }
        totalTmp--;
        listarInsumosTmp();
    }//GEN-LAST:event_btnQuitarInsumoActionPerformed

    private void btnCalcularCostoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCalcularCostoActionPerformed
        // TODO add your handling code here:
        ModeloPrenda m = leerModelo();
        if (m != null) {
            mostrarCostos(m);
        }
    }//GEN-LAST:event_btnCalcularCostoActionPerformed

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        // TODO add your handling code here:
        ModeloPrenda m = leerModelo();
        if (m == null || !precioCubreCosto(m)) {
            return;
        }
        if (gestionModelo.registrar(m)) {
            listarModelos();
            limpiar();
            JOptionPane.showMessageDialog(this, "Modelo registrado correctamente");
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo registrar: ya existe un modelo con el codigo " + m.getCodigo(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        // TODO add your handling code here:
        if (codigoSeleccionado.equals("")) {
            JOptionPane.showMessageDialog(this, "Seleccione en la tabla el modelo a modificar");
            return;
        }
        ModeloPrenda m = leerModelo();
        if (m == null || !precioCubreCosto(m)) {
            return;
        }
        ModeloPrenda anterior = gestionModelo.buscarPorCodigo(codigoSeleccionado);
        ModeloPrenda otro = gestionModelo.buscarPorCodigo(m.getCodigo());
        if (otro != null && otro != anterior) {
            JOptionPane.showMessageDialog(this, "Ya existe otro modelo con el codigo " + m.getCodigo(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (gestionModelo.actualizar(codigoSeleccionado, m)) {
            // los paquetes pasan a usar el modelo nuevo
            gestionPaquete.reemplazarModelo(anterior, m);
            listarModelos();
            limpiar();
            JOptionPane.showMessageDialog(this, "Modelo modificado. Los pedidos ya registrados conservan su precio original");
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo modificar");
        }
    }//GEN-LAST:event_btnModificarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        // TODO add your handling code here:
        if (codigoSeleccionado.equals("")) {
            JOptionPane.showMessageDialog(this, "Seleccione en la tabla el modelo a eliminar");
            return;
        }
        ModeloPrenda m = gestionModelo.buscarPorCodigo(codigoSeleccionado);
        if (gestionPedido.usaModelo(m) || gestionPaquete.usaModelo(m)) {
            JOptionPane.showMessageDialog(this, "El modelo tiene pedidos o paquetes asociados. "
                    + "Cambie su estado a Descontinuado en lugar de eliminarlo", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        int respuesta = JOptionPane.showConfirmDialog(this, "¿Eliminar el modelo " + codigoSeleccionado + "?",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        if (respuesta == JOptionPane.YES_OPTION) {
            if (gestionModelo.eliminar(codigoSeleccionado)) {
                listarModelos();
                limpiar();
                JOptionPane.showMessageDialog(this, "Modelo eliminado");
            } else {
                JOptionPane.showMessageDialog(this, "No se encontro el modelo a eliminar");
            }
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        // TODO add your handling code here:
        limpiar();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void tblModelosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblModelosMouseClicked
        // TODO add your handling code here:
        navegar();
    }//GEN-LAST:event_tblModelosMouseClicked

    void navegar() {
        int fila = tblModelos.getSelectedRow();
        if (fila == -1) {
            return;
        }
        ModeloPrenda m = gestionModelo.buscarPorCodigo("" + tblModelos.getValueAt(fila, 0));
        codigoSeleccionado = m.getCodigo();
        txtCodigo.setText(m.getCodigo());
        txtNombre.setText(m.getNombre());
        cboTipo.setSelectedItem(m.getTipo());
        for (int i = 0; i < gestionTela.obtenerTotalTelas(); i++) {
            if (gestionTela.obtenerTelas()[i] == m.getTela()) {
                cboTela.setSelectedIndex(i);
            }
        }
        txtConsumoS.setText(String.valueOf(m.getConsumoPorTalla()[0]));
        txtConsumoM.setText(String.valueOf(m.getConsumoPorTalla()[1]));
        txtConsumoL.setText(String.valueOf(m.getConsumoPorTalla()[2]));
        txtConsumoXL.setText(String.valueOf(m.getConsumoPorTalla()[3]));
        txtTiempo.setText(String.valueOf(m.getTiempoConfeccion()));
        txtCostura.setText(String.valueOf(m.getCostoCostura()));
        txtPrecio.setText(String.valueOf(m.getPrecioVenta()));
        cboEstado.setSelectedItem(m.getEstado());
        txtLavado.setText("");
        txtForro.setText("");
        txtAvios.setText("");
        if (m.getTipo().equals("Jean")) {
            Jean jean = (Jean) m;
            txtLavado.setText(String.valueOf(jean.getCostoLavado()));
        }
        if (m.getTipo().equals("Casaca")) {
            Casaca casaca = (Casaca) m;
            txtForro.setText(String.valueOf(casaca.getCostoForro()));
            txtAvios.setText(String.valueOf(casaca.getCostoAvios()));
        }
        // copiar los insumos del modelo a la tabla de abajo
        totalTmp = 0;
        InsumoRequerido[] requeridos = m.getInsumos();
        for (int i = 0; i < m.getTotalInsumos() && i < insumosTmp.length; i++) {
            insumosTmp[totalTmp] = requeridos[i].getInsumo();
            cantidadesTmp[totalTmp] = requeridos[i].getCantidadPorPrenda();
            totalTmp++;
        }
        listarInsumosTmp();
        habilitarExtras();
        mostrarCostos(m);
    }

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
            new frmModelos(login.getGestionModelo(), login.getGestionTela(), login.getGestionInsumo(),
                    login.getGestionPaquete(), login.getGestionPedido()).setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregarInsumo;
    private javax.swing.JButton btnCalcularCosto;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btnQuitarInsumo;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JComboBox<String> cboEstado;
    private javax.swing.JComboBox<String> cboInsumo;
    private javax.swing.JComboBox<String> cboTela;
    private javax.swing.JComboBox<String> cboTipo;
    private javax.swing.JLabel lblAvios;
    private javax.swing.JLabel lblCabSub;
    private javax.swing.JLabel lblCabTitulo;
    private javax.swing.JLabel lblCodigo;
    private javax.swing.JLabel lblConsumo;
    private javax.swing.JLabel lblCostos;
    private javax.swing.JLabel lblCostura;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JLabel lblForro;
    private javax.swing.JLabel lblLavado;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblPrecio;
    private javax.swing.JLabel lblTallaL;
    private javax.swing.JLabel lblTallaM;
    private javax.swing.JLabel lblTallaS;
    private javax.swing.JLabel lblTallaXL;
    private javax.swing.JLabel lblTela;
    private javax.swing.JLabel lblTiempo;
    private javax.swing.JLabel lblTipo;
    private javax.swing.JPanel pnlCab;
    private javax.swing.JPanel pnlDatos;
    private javax.swing.JPanel pnlInsumos;
    private javax.swing.JScrollPane scrInsumosModelo;
    private javax.swing.JScrollPane scrModelos;
    private javax.swing.JTable tblInsumosModelo;
    private javax.swing.JTable tblModelos;
    private javax.swing.JTextField txtAvios;
    private javax.swing.JTextField txtCantInsumo;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtConsumoL;
    private javax.swing.JTextField txtConsumoM;
    private javax.swing.JTextField txtConsumoS;
    private javax.swing.JTextField txtConsumoXL;
    private javax.swing.JTextField txtCostura;
    private javax.swing.JTextField txtForro;
    private javax.swing.JTextField txtLavado;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtPrecio;
    private javax.swing.JTextField txtTiempo;
    // End of variables declaration//GEN-END:variables
}
