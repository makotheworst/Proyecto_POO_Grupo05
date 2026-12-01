/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gui;

import clases.Insumo;
import clases.Tela;
import gestion.GestionInsumo;
import gestion.GestionModelo;
import gestion.GestionPedido;
import gestion.GestionTela;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import utilitario.Validador;

/**
 *
 * @author Grupo POO 2026-2
 */
// Gestion de telas e insumos/avios con stock y stock minimo (RF04). Solo Administrador.
public class frmMateriaPrima extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(frmMateriaPrima.class.getName());

    private DefaultTableModel modeloTelas;
    private DefaultTableModel modeloInsumos;
    private GestionTela gestionTela;
    private GestionInsumo gestionInsumo;
    private GestionModelo gestionModelo;
    private GestionPedido gestionPedido;

    /**
     * Creates new form frmMateriaPrima
     */
    public frmMateriaPrima(GestionTela gestionTela, GestionInsumo gestionInsumo,
            GestionModelo gestionModelo, GestionPedido gestionPedido) {
        initComponents();
        modeloTelas = new DefaultTableModel();
        modeloTelas.addColumn("Codigo");
        modeloTelas.addColumn("Tipo");
        modeloTelas.addColumn("Color");
        modeloTelas.addColumn("Stock (m)");
        modeloTelas.addColumn("Minimo (m)");
        modeloTelas.addColumn("Costo/m");
        modeloTelas.addColumn("Estado");
        tblTelas.setModel(modeloTelas);

        modeloInsumos = new DefaultTableModel();
        modeloInsumos.addColumn("Codigo");
        modeloInsumos.addColumn("Nombre");
        modeloInsumos.addColumn("Stock");
        modeloInsumos.addColumn("Minimo");
        modeloInsumos.addColumn("Costo unit.");
        modeloInsumos.addColumn("Estado");
        tblInsumos.setModel(modeloInsumos);

        this.gestionTela = gestionTela;
        this.gestionInsumo = gestionInsumo;
        this.gestionModelo = gestionModelo;
        this.gestionPedido = gestionPedido;
        listarTelas();
        listarInsumos();
    }

    void listarTelas() {
        modeloTelas.setNumRows(0);
        for (int i = 0; i < gestionTela.obtenerTotalTelas(); i++) {
            Tela t = gestionTela.obtenerTelas()[i];
            Object[] fila = {
                t.getCodigo(),
                t.getTipo(),
                t.getColor(),
                Validador.decimal(t.getMetrosStock()),
                Validador.decimal(t.getMetrosMinimo()),
                Validador.dinero(t.getCostoPorMetro()),
                t.getSituacionStock()
            };
            modeloTelas.addRow(fila);
        }
    }

    void listarInsumos() {
        modeloInsumos.setNumRows(0);
        for (int i = 0; i < gestionInsumo.obtenerTotalInsumos(); i++) {
            Insumo x = gestionInsumo.obtenerInsumos()[i];
            Object[] fila = {
                x.getCodigo(),
                x.getNombre(),
                x.getStock(),
                x.getStockMinimo(),
                Validador.dinero(x.getCostoUnitario()),
                x.getSituacionStock()
            };
            modeloInsumos.addRow(fila);
        }
    }

    void limpiarTela() {
        txtCodTela.setText("");
        txtCodTela.setEditable(true);
        txtTipoTela.setText("");
        txtColor.setText("");
        txtMetros.setText("");
        txtMinimoTela.setText("");
        txtCostoMetro.setText("");
        tblTelas.clearSelection();
        txtCodTela.requestFocus();
    }

    void limpiarInsumo() {
        txtCodInsumo.setText("");
        txtCodInsumo.setEditable(true);
        txtNombreInsumo.setText("");
        txtStock.setText("");
        txtMinimoInsumo.setText("");
        txtCostoInsumo.setText("");
        tblInsumos.clearSelection();
        txtCodInsumo.requestFocus();
    }

    // Valida los datos de la tela y la devuelve, o null si algo esta mal
    Tela leerTela() {
        if (txtCodTela.getText().trim().equals("")) {
            JOptionPane.showMessageDialog(this, "Ingrese el codigo de la tela");
            txtCodTela.requestFocus();
            return null;
        }
        if (txtTipoTela.getText().trim().equals("")) {
            JOptionPane.showMessageDialog(this, "Ingrese el tipo de tela");
            txtTipoTela.requestFocus();
            return null;
        }
        if (txtColor.getText().trim().equals("")) {
            JOptionPane.showMessageDialog(this, "Ingrese el color");
            txtColor.requestFocus();
            return null;
        }
        double metros = Validador.leerDecimal(txtMetros.getText());
        if (metros < 0) {
            JOptionPane.showMessageDialog(this, "Los metros en stock deben ser un numero positivo");
            txtMetros.requestFocus();
            return null;
        }
        double minimo = Validador.leerDecimal(txtMinimoTela.getText());
        if (minimo < 0) {
            JOptionPane.showMessageDialog(this, "El stock minimo debe ser un numero positivo");
            txtMinimoTela.requestFocus();
            return null;
        }
        double costo = Validador.leerDecimal(txtCostoMetro.getText());
        if (costo <= 0) {
            JOptionPane.showMessageDialog(this, "El costo por metro debe ser mayor que cero");
            txtCostoMetro.requestFocus();
            return null;
        }
        //Instanciamos
        return new Tela(txtCodTela.getText().trim().toUpperCase(), txtTipoTela.getText().trim(),
                txtColor.getText().trim(), metros, minimo, costo);
    }

    // Valida los datos del insumo y lo devuelve, o null si algo esta mal
    Insumo leerInsumo() {
        if (txtCodInsumo.getText().trim().equals("")) {
            JOptionPane.showMessageDialog(this, "Ingrese el codigo del insumo");
            txtCodInsumo.requestFocus();
            return null;
        }
        if (txtNombreInsumo.getText().trim().equals("")) {
            JOptionPane.showMessageDialog(this, "Ingrese el nombre del insumo");
            txtNombreInsumo.requestFocus();
            return null;
        }
        int stock = Validador.leerEntero(txtStock.getText());
        if (stock < 0) {
            JOptionPane.showMessageDialog(this, "El stock debe ser un numero entero positivo");
            txtStock.requestFocus();
            return null;
        }
        int minimo = Validador.leerEntero(txtMinimoInsumo.getText());
        if (minimo < 0) {
            JOptionPane.showMessageDialog(this, "El stock minimo debe ser un numero entero positivo");
            txtMinimoInsumo.requestFocus();
            return null;
        }
        double costo = Validador.leerDecimal(txtCostoInsumo.getText());
        if (costo < 0) {
            JOptionPane.showMessageDialog(this, "El costo unitario no puede ser negativo");
            txtCostoInsumo.requestFocus();
            return null;
        }
        //Instanciamos
        return new Insumo(txtCodInsumo.getText().trim().toUpperCase(), txtNombreInsumo.getText().trim(),
                stock, minimo, costo);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlCab = new javax.swing.JPanel();
        lblCabTitulo = new javax.swing.JLabel();
        lblCabSub = new javax.swing.JLabel();
        tabMateria = new javax.swing.JTabbedPane();
        pnlTelas = new javax.swing.JPanel();
        lblCodTela = new javax.swing.JLabel();
        txtCodTela = new javax.swing.JTextField();
        lblTipoTela = new javax.swing.JLabel();
        txtTipoTela = new javax.swing.JTextField();
        lblColor = new javax.swing.JLabel();
        txtColor = new javax.swing.JTextField();
        lblMetros = new javax.swing.JLabel();
        txtMetros = new javax.swing.JTextField();
        lblMinimoTela = new javax.swing.JLabel();
        txtMinimoTela = new javax.swing.JTextField();
        lblCostoMetro = new javax.swing.JLabel();
        txtCostoMetro = new javax.swing.JTextField();
        btnRegistrarTela = new javax.swing.JButton();
        btnModificarTela = new javax.swing.JButton();
        btnEliminarTela = new javax.swing.JButton();
        btnLimpiarTela = new javax.swing.JButton();
        scrTelas = new javax.swing.JScrollPane();
        tblTelas = new javax.swing.JTable();
        pnlInsumos = new javax.swing.JPanel();
        lblCodInsumo = new javax.swing.JLabel();
        txtCodInsumo = new javax.swing.JTextField();
        lblNombreInsumo = new javax.swing.JLabel();
        txtNombreInsumo = new javax.swing.JTextField();
        lblStock = new javax.swing.JLabel();
        txtStock = new javax.swing.JTextField();
        lblMinimoInsumo = new javax.swing.JLabel();
        txtMinimoInsumo = new javax.swing.JTextField();
        lblCostoInsumo = new javax.swing.JLabel();
        txtCostoInsumo = new javax.swing.JTextField();
        btnRegistrarInsumo = new javax.swing.JButton();
        btnModificarInsumo = new javax.swing.JButton();
        btnEliminarInsumo = new javax.swing.JButton();
        btnLimpiarInsumo = new javax.swing.JButton();
        scrInsumos = new javax.swing.JScrollPane();
        tblInsumos = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Telas e Insumos");
        setResizable(false);

        pnlCab.setBackground(new java.awt.Color(31, 58, 96));

        lblCabTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblCabTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblCabTitulo.setText("Telas e Insumos");

        lblCabSub.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblCabSub.setForeground(new java.awt.Color(255, 255, 255));
        lblCabSub.setText("Inventario de materia prima: telas por metro e insumos o avios por unidad");

        javax.swing.GroupLayout pnlCabLayout = new javax.swing.GroupLayout(pnlCab);
        pnlCab.setLayout(pnlCabLayout);
        pnlCabLayout.setHorizontalGroup(
            pnlCabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCabLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblCabTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 865, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlCabLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblCabSub, javax.swing.GroupLayout.PREFERRED_SIZE, 865, javax.swing.GroupLayout.PREFERRED_SIZE)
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

        lblCodTela.setText("Codigo:");

        lblTipoTela.setText("Tipo:");

        lblColor.setText("Color:");

        lblMetros.setText("Metros en stock:");

        lblMinimoTela.setText("Stock minimo (m):");

        lblCostoMetro.setText("Costo por metro:");

        btnRegistrarTela.setText("Registrar");
        btnRegistrarTela.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarTelaActionPerformed(evt);
            }
        });

        btnModificarTela.setText("Modificar");
        btnModificarTela.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarTelaActionPerformed(evt);
            }
        });

        btnEliminarTela.setText("Eliminar");
        btnEliminarTela.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarTelaActionPerformed(evt);
            }
        });

        btnLimpiarTela.setText("Limpiar");
        btnLimpiarTela.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarTelaActionPerformed(evt);
            }
        });

        tblTelas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblTelasMouseClicked(evt);
            }
        });
        scrTelas.setViewportView(tblTelas);

        javax.swing.GroupLayout pnlTelasLayout = new javax.swing.GroupLayout(pnlTelas);
        pnlTelas.setLayout(pnlTelasLayout);
        pnlTelasLayout.setHorizontalGroup(
            pnlTelasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTelasLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblCodTela, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlTelasLayout.createSequentialGroup()
                .addGap(130, 130, 130)
                .addComponent(txtCodTela, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlTelasLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblTipoTela, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlTelasLayout.createSequentialGroup()
                .addGap(130, 130, 130)
                .addComponent(txtTipoTela, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlTelasLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblColor, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlTelasLayout.createSequentialGroup()
                .addGap(130, 130, 130)
                .addComponent(txtColor, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlTelasLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblMetros, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlTelasLayout.createSequentialGroup()
                .addGap(130, 130, 130)
                .addComponent(txtMetros, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlTelasLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblMinimoTela, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlTelasLayout.createSequentialGroup()
                .addGap(130, 130, 130)
                .addComponent(txtMinimoTela, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlTelasLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblCostoMetro, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlTelasLayout.createSequentialGroup()
                .addGap(130, 130, 130)
                .addComponent(txtCostoMetro, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlTelasLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(btnRegistrarTela, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlTelasLayout.createSequentialGroup()
                .addGap(160, 160, 160)
                .addComponent(btnModificarTela, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlTelasLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(btnEliminarTela, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlTelasLayout.createSequentialGroup()
                .addGap(160, 160, 160)
                .addComponent(btnLimpiarTela, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlTelasLayout.createSequentialGroup()
                .addGap(315, 315, 315)
                .addComponent(scrTelas, javax.swing.GroupLayout.PREFERRED_SIZE, 545, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );
        pnlTelasLayout.setVerticalGroup(
            pnlTelasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTelasLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblCodTela, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlTelasLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(txtCodTela, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlTelasLayout.createSequentialGroup()
                .addGap(53, 53, 53)
                .addComponent(lblTipoTela, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlTelasLayout.createSequentialGroup()
                .addGap(53, 53, 53)
                .addComponent(txtTipoTela, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlTelasLayout.createSequentialGroup()
                .addGap(91, 91, 91)
                .addComponent(lblColor, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlTelasLayout.createSequentialGroup()
                .addGap(91, 91, 91)
                .addComponent(txtColor, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlTelasLayout.createSequentialGroup()
                .addGap(129, 129, 129)
                .addComponent(lblMetros, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlTelasLayout.createSequentialGroup()
                .addGap(129, 129, 129)
                .addComponent(txtMetros, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlTelasLayout.createSequentialGroup()
                .addGap(167, 167, 167)
                .addComponent(lblMinimoTela, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlTelasLayout.createSequentialGroup()
                .addGap(167, 167, 167)
                .addComponent(txtMinimoTela, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlTelasLayout.createSequentialGroup()
                .addGap(205, 205, 205)
                .addComponent(lblCostoMetro, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlTelasLayout.createSequentialGroup()
                .addGap(205, 205, 205)
                .addComponent(txtCostoMetro, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlTelasLayout.createSequentialGroup()
                .addGap(255, 255, 255)
                .addComponent(btnRegistrarTela, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlTelasLayout.createSequentialGroup()
                .addGap(255, 255, 255)
                .addComponent(btnModificarTela, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlTelasLayout.createSequentialGroup()
                .addGap(295, 295, 295)
                .addComponent(btnEliminarTela, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlTelasLayout.createSequentialGroup()
                .addGap(295, 295, 295)
                .addComponent(btnLimpiarTela, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlTelasLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(scrTelas, javax.swing.GroupLayout.PREFERRED_SIZE, 370, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        tabMateria.addTab("Telas", pnlTelas);
        lblCodInsumo.setText("Codigo:");

        lblNombreInsumo.setText("Nombre:");

        lblStock.setText("Stock (unid.):");

        lblMinimoInsumo.setText("Stock minimo:");

        lblCostoInsumo.setText("Costo unitario:");

        btnRegistrarInsumo.setText("Registrar");
        btnRegistrarInsumo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarInsumoActionPerformed(evt);
            }
        });

        btnModificarInsumo.setText("Modificar");
        btnModificarInsumo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarInsumoActionPerformed(evt);
            }
        });

        btnEliminarInsumo.setText("Eliminar");
        btnEliminarInsumo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarInsumoActionPerformed(evt);
            }
        });

        btnLimpiarInsumo.setText("Limpiar");
        btnLimpiarInsumo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarInsumoActionPerformed(evt);
            }
        });

        tblInsumos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblInsumosMouseClicked(evt);
            }
        });
        scrInsumos.setViewportView(tblInsumos);

        javax.swing.GroupLayout pnlInsumosLayout = new javax.swing.GroupLayout(pnlInsumos);
        pnlInsumos.setLayout(pnlInsumosLayout);
        pnlInsumosLayout.setHorizontalGroup(
            pnlInsumosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblCodInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(130, 130, 130)
                .addComponent(txtCodInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblNombreInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(130, 130, 130)
                .addComponent(txtNombreInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblStock, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(130, 130, 130)
                .addComponent(txtStock, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblMinimoInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(130, 130, 130)
                .addComponent(txtMinimoInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblCostoInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(130, 130, 130)
                .addComponent(txtCostoInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(btnRegistrarInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(160, 160, 160)
                .addComponent(btnModificarInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(btnEliminarInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(160, 160, 160)
                .addComponent(btnLimpiarInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(315, 315, 315)
                .addComponent(scrInsumos, javax.swing.GroupLayout.PREFERRED_SIZE, 545, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );
        pnlInsumosLayout.setVerticalGroup(
            pnlInsumosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblCodInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(txtCodInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(53, 53, 53)
                .addComponent(lblNombreInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(53, 53, 53)
                .addComponent(txtNombreInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(91, 91, 91)
                .addComponent(lblStock, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(91, 91, 91)
                .addComponent(txtStock, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(129, 129, 129)
                .addComponent(lblMinimoInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(129, 129, 129)
                .addComponent(txtMinimoInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(167, 167, 167)
                .addComponent(lblCostoInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(167, 167, 167)
                .addComponent(txtCostoInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(215, 215, 215)
                .addComponent(btnRegistrarInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(215, 215, 215)
                .addComponent(btnModificarInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(255, 255, 255)
                .addComponent(btnEliminarInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(255, 255, 255)
                .addComponent(btnLimpiarInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlInsumosLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(scrInsumos, javax.swing.GroupLayout.PREFERRED_SIZE, 370, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        tabMateria.addTab("Insumos y avios", pnlInsumos);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(pnlCab, javax.swing.GroupLayout.PREFERRED_SIZE, 905, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0))
            .addGroup(layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(tabMateria, javax.swing.GroupLayout.PREFERRED_SIZE, 880, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(pnlCab, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0))
            .addGroup(layout.createSequentialGroup()
                .addGap(70, 70, 70)
                .addComponent(tabMateria, javax.swing.GroupLayout.PREFERRED_SIZE, 440, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnRegistrarTelaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarTelaActionPerformed
        // TODO add your handling code here:
        Tela tela = leerTela();
        if (tela == null) {
            return;
        }
        if (gestionTela.buscarPorTipoYColor(tela.getTipo(), tela.getColor()) != null) {
            JOptionPane.showMessageDialog(this, "Ya existe la tela " + tela.getDescripcion(), "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (gestionTela.registrar(tela)) {
            listarTelas();
            limpiarTela();
            JOptionPane.showMessageDialog(this, "Tela registrada correctamente");
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo registrar: ya existe una tela con el codigo " + tela.getCodigo(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnRegistrarTelaActionPerformed

    private void btnModificarTelaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarTelaActionPerformed
        // TODO add your handling code here:
        if (txtCodTela.isEditable()) {
            JOptionPane.showMessageDialog(this, "Seleccione en la tabla la tela a modificar");
            return;
        }
        Tela tela = leerTela();
        if (tela == null) {
            return;
        }
        Tela otra = gestionTela.buscarPorTipoYColor(tela.getTipo(), tela.getColor());
        if (otra != null && !otra.getCodigo().equals(tela.getCodigo())) {
            JOptionPane.showMessageDialog(this, "Ya existe la tela " + otra.getDescripcion(), "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (gestionTela.actualizar(tela)) {
            listarTelas();
            limpiarTela();
            JOptionPane.showMessageDialog(this, "Tela modificada correctamente");
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo modificar");
        }
    }//GEN-LAST:event_btnModificarTelaActionPerformed

    private void btnEliminarTelaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarTelaActionPerformed
        // TODO add your handling code here:
        if (txtCodTela.isEditable()) {
            JOptionPane.showMessageDialog(this, "Seleccione en la tabla la tela a eliminar");
            return;
        }
        String codigo = txtCodTela.getText();
        Tela tela = gestionTela.buscarPorCodigo(codigo);
        if (gestionModelo.usaTela(tela) || gestionPedido.usaTela(tela)) {
            JOptionPane.showMessageDialog(this, "No se puede eliminar: la tela esta asignada a modelos o pedidos",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        int respuesta = JOptionPane.showConfirmDialog(this, "¿Eliminar la tela " + codigo + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (respuesta == JOptionPane.YES_OPTION) {
            if (gestionTela.eliminar(codigo)) {
                listarTelas();
                limpiarTela();
                JOptionPane.showMessageDialog(this, "Tela eliminada");
            } else {
                JOptionPane.showMessageDialog(this, "No se encontro la tela a eliminar");
            }
        }
    }//GEN-LAST:event_btnEliminarTelaActionPerformed

    private void btnLimpiarTelaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarTelaActionPerformed
        // TODO add your handling code here:
        limpiarTela();
    }//GEN-LAST:event_btnLimpiarTelaActionPerformed

    private void tblTelasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblTelasMouseClicked
        // TODO add your handling code here:
        int fila = tblTelas.getSelectedRow();
        if (fila == -1) {
            return;
        }
        Tela t = gestionTela.buscarPorCodigo("" + tblTelas.getValueAt(fila, 0));
        txtCodTela.setText(t.getCodigo());
        txtCodTela.setEditable(false);
        txtTipoTela.setText(t.getTipo());
        txtColor.setText(t.getColor());
        txtMetros.setText(String.valueOf(t.getMetrosStock()));
        txtMinimoTela.setText(String.valueOf(t.getMetrosMinimo()));
        txtCostoMetro.setText(String.valueOf(t.getCostoPorMetro()));
    }//GEN-LAST:event_tblTelasMouseClicked

    private void btnRegistrarInsumoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarInsumoActionPerformed
        // TODO add your handling code here:
        Insumo insumo = leerInsumo();
        if (insumo == null) {
            return;
        }
        if (gestionInsumo.registrar(insumo)) {
            listarInsumos();
            limpiarInsumo();
            JOptionPane.showMessageDialog(this, "Insumo registrado correctamente");
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo registrar: ya existe un insumo con el codigo " + insumo.getCodigo(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnRegistrarInsumoActionPerformed

    private void btnModificarInsumoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarInsumoActionPerformed
        // TODO add your handling code here:
        if (txtCodInsumo.isEditable()) {
            JOptionPane.showMessageDialog(this, "Seleccione en la tabla el insumo a modificar");
            return;
        }
        Insumo insumo = leerInsumo();
        if (insumo == null) {
            return;
        }
        if (gestionInsumo.actualizar(insumo)) {
            listarInsumos();
            limpiarInsumo();
            JOptionPane.showMessageDialog(this, "Insumo modificado correctamente");
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo modificar");
        }
    }//GEN-LAST:event_btnModificarInsumoActionPerformed

    private void btnEliminarInsumoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarInsumoActionPerformed
        // TODO add your handling code here:
        if (txtCodInsumo.isEditable()) {
            JOptionPane.showMessageDialog(this, "Seleccione en la tabla el insumo a eliminar");
            return;
        }
        String codigo = txtCodInsumo.getText();
        if (gestionModelo.usaInsumo(gestionInsumo.buscarPorCodigo(codigo))) {
            JOptionPane.showMessageDialog(this, "No se puede eliminar: el insumo lo usa algun modelo de prenda",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        int respuesta = JOptionPane.showConfirmDialog(this, "¿Eliminar el insumo " + codigo + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (respuesta == JOptionPane.YES_OPTION) {
            if (gestionInsumo.eliminar(codigo)) {
                listarInsumos();
                limpiarInsumo();
                JOptionPane.showMessageDialog(this, "Insumo eliminado");
            } else {
                JOptionPane.showMessageDialog(this, "No se encontro el insumo a eliminar");
            }
        }
    }//GEN-LAST:event_btnEliminarInsumoActionPerformed

    private void btnLimpiarInsumoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarInsumoActionPerformed
        // TODO add your handling code here:
        limpiarInsumo();
    }//GEN-LAST:event_btnLimpiarInsumoActionPerformed

    private void tblInsumosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblInsumosMouseClicked
        // TODO add your handling code here:
        int fila = tblInsumos.getSelectedRow();
        if (fila == -1) {
            return;
        }
        Insumo x = gestionInsumo.buscarPorCodigo("" + tblInsumos.getValueAt(fila, 0));
        txtCodInsumo.setText(x.getCodigo());
        txtCodInsumo.setEditable(false);
        txtNombreInsumo.setText(x.getNombre());
        txtStock.setText(String.valueOf(x.getStock()));
        txtMinimoInsumo.setText(String.valueOf(x.getStockMinimo()));
        txtCostoInsumo.setText(String.valueOf(x.getCostoUnitario()));
    }//GEN-LAST:event_tblInsumosMouseClicked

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
            new frmMateriaPrima(login.getGestionTela(), login.getGestionInsumo(),
                    login.getGestionModelo(), login.getGestionPedido()).setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEliminarInsumo;
    private javax.swing.JButton btnEliminarTela;
    private javax.swing.JButton btnLimpiarInsumo;
    private javax.swing.JButton btnLimpiarTela;
    private javax.swing.JButton btnModificarInsumo;
    private javax.swing.JButton btnModificarTela;
    private javax.swing.JButton btnRegistrarInsumo;
    private javax.swing.JButton btnRegistrarTela;
    private javax.swing.JLabel lblCabSub;
    private javax.swing.JLabel lblCabTitulo;
    private javax.swing.JLabel lblCodInsumo;
    private javax.swing.JLabel lblCodTela;
    private javax.swing.JLabel lblColor;
    private javax.swing.JLabel lblCostoInsumo;
    private javax.swing.JLabel lblCostoMetro;
    private javax.swing.JLabel lblMetros;
    private javax.swing.JLabel lblMinimoInsumo;
    private javax.swing.JLabel lblMinimoTela;
    private javax.swing.JLabel lblNombreInsumo;
    private javax.swing.JLabel lblStock;
    private javax.swing.JLabel lblTipoTela;
    private javax.swing.JPanel pnlCab;
    private javax.swing.JPanel pnlInsumos;
    private javax.swing.JPanel pnlTelas;
    private javax.swing.JScrollPane scrInsumos;
    private javax.swing.JScrollPane scrTelas;
    private javax.swing.JTabbedPane tabMateria;
    private javax.swing.JTable tblInsumos;
    private javax.swing.JTable tblTelas;
    private javax.swing.JTextField txtCodInsumo;
    private javax.swing.JTextField txtCodTela;
    private javax.swing.JTextField txtColor;
    private javax.swing.JTextField txtCostoInsumo;
    private javax.swing.JTextField txtCostoMetro;
    private javax.swing.JTextField txtMetros;
    private javax.swing.JTextField txtMinimoInsumo;
    private javax.swing.JTextField txtMinimoTela;
    private javax.swing.JTextField txtNombreInsumo;
    private javax.swing.JTextField txtStock;
    private javax.swing.JTextField txtTipoTela;
    // End of variables declaration//GEN-END:variables
}
