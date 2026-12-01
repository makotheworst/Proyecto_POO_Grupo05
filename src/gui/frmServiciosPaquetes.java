/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gui;

import clases.ModeloPrenda;
import clases.PaqueteProm;
import clases.ServicioAcabado;
import gestion.GestionModelo;
import gestion.GestionPaquete;
import gestion.GestionPedido;
import gestion.GestionServicio;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import utilitario.Validador;

/**
 *
 * @author Grupo POO 2026-2
 */
// Servicios de acabado y paquetes promocionales (RF04). Solo Administrador.
public class frmServiciosPaquetes extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(frmServiciosPaquetes.class.getName());

    private DefaultTableModel modeloServicios;
    private DefaultTableModel modeloPaquetes;
    private GestionServicio gestionServicio;
    private GestionPaquete gestionPaquete;
    private GestionModelo gestionModelo;
    private GestionPedido gestionPedido;
    // Arreglos en el mismo orden que las listas de la ventana
    private ModeloPrenda[] modelosLista;
    private ServicioAcabado[] serviciosLista;

    /**
     * Creates new form frmServiciosPaquetes
     */
    public frmServiciosPaquetes(GestionServicio gestionServicio, GestionPaquete gestionPaquete,
            GestionModelo gestionModelo, GestionPedido gestionPedido) {
        initComponents();
        modeloServicios = new DefaultTableModel();
        modeloServicios.addColumn("Codigo");
        modeloServicios.addColumn("Nombre");
        modeloServicios.addColumn("Precio/prenda");
        modeloServicios.addColumn("Costo/prenda");
        modeloServicios.addColumn("Acabado (logo)");
        tblServicios.setModel(modeloServicios);

        modeloPaquetes = new DefaultTableModel();
        modeloPaquetes.addColumn("Codigo");
        modeloPaquetes.addColumn("Nombre");
        modeloPaquetes.addColumn("Prendas");
        modeloPaquetes.addColumn("Servicios");
        modeloPaquetes.addColumn("Precio regular");
        modeloPaquetes.addColumn("Precio promo");
        modeloPaquetes.addColumn("Ahorro");
        tblPaquetes.setModel(modeloPaquetes);

        this.gestionServicio = gestionServicio;
        this.gestionPaquete = gestionPaquete;
        this.gestionModelo = gestionModelo;
        this.gestionPedido = gestionPedido;
        listarServicios();
        cargarListas();
        listarPaquetes();
    }

    void listarServicios() {
        modeloServicios.setNumRows(0);
        for (int i = 0; i < gestionServicio.obtenerTotalServicios(); i++) {
            ServicioAcabado s = gestionServicio.obtenerServicios()[i];
            Object[] fila = {
                s.getCodigo(),
                s.getNombre(),
                Validador.dinero(s.getPrecioPorPrenda()),
                Validador.dinero(s.getCostoPorPrenda()),
                Validador.siNo(s.isRequiereAcabado())
            };
            modeloServicios.addRow(fila);
        }
    }

    // Llena las listas de prendas (solo modelos activos) y de servicios
    void cargarListas() {
        modelosLista = gestionModelo.modelosActivos();
        String[] nombres = new String[modelosLista.length];
        for (int i = 0; i < modelosLista.length; i++) {
            nombres[i] = modelosLista[i].toString();
        }
        lstPrendas.setListData(nombres);

        int total = gestionServicio.obtenerTotalServicios();
        serviciosLista = new ServicioAcabado[total];
        String[] servicios = new String[total];
        for (int i = 0; i < total; i++) {
            serviciosLista[i] = gestionServicio.obtenerServicios()[i];
            servicios[i] = serviciosLista[i].toString();
        }
        lstServiciosPaq.setListData(servicios);
    }

    void listarPaquetes() {
        modeloPaquetes.setNumRows(0);
        for (int i = 0; i < gestionPaquete.obtenerTotalPaquetes(); i++) {
            PaqueteProm p = gestionPaquete.obtenerPaquetes()[i];
            Object[] fila = {
                p.getCodigo(),
                p.getNombre(),
                p.listarPrendas(),
                p.listarServicios(),
                Validador.dinero(p.precioRegular()),
                Validador.dinero(p.getPrecioPromocional()),
                Validador.dinero(p.precioRegular() - p.getPrecioPromocional())
            };
            modeloPaquetes.addRow(fila);
        }
    }

    ModeloPrenda[] prendasElegidas() {
        int[] indices = lstPrendas.getSelectedIndices();
        ModeloPrenda[] prendas = new ModeloPrenda[indices.length];
        for (int i = 0; i < indices.length; i++) {
            prendas[i] = modelosLista[indices[i]];
        }
        return prendas;
    }

    ServicioAcabado[] serviciosElegidos() {
        int[] indices = lstServiciosPaq.getSelectedIndices();
        ServicioAcabado[] servicios = new ServicioAcabado[indices.length];
        for (int i = 0; i < indices.length; i++) {
            servicios[i] = serviciosLista[indices[i]];
        }
        return servicios;
    }

    void mostrarPrecioRegular() {
        PaqueteProm temporal = new PaqueteProm("", "", prendasElegidas(), serviciosElegidos(), 0);
        lblPrecioRegular.setText("Precio regular de lo elegido: " + Validador.dinero(temporal.precioRegular()));
    }

    void limpiarServicio() {
        txtCodServicio.setText("");
        txtCodServicio.setEditable(true);
        txtNombreServicio.setText("");
        txtPrecioServicio.setText("");
        txtCostoServicio.setText("");
        chkAcabado.setSelected(false);
        tblServicios.clearSelection();
        txtCodServicio.requestFocus();
    }

    void limpiarPaquete() {
        txtCodPaquete.setText("");
        txtCodPaquete.setEditable(true);
        txtNombrePaquete.setText("");
        txtPrecioPaquete.setText("");
        lstPrendas.clearSelection();
        lstServiciosPaq.clearSelection();
        lblPrecioRegular.setText("Precio regular de lo elegido: S/ 0.00");
        tblPaquetes.clearSelection();
        txtCodPaquete.requestFocus();
    }

    // Valida los datos del servicio y lo devuelve, o null si algo esta mal
    ServicioAcabado leerServicio() {
        if (txtCodServicio.getText().trim().equals("")) {
            JOptionPane.showMessageDialog(this, "Ingrese el codigo del servicio");
            txtCodServicio.requestFocus();
            return null;
        }
        if (txtNombreServicio.getText().trim().equals("")) {
            JOptionPane.showMessageDialog(this, "Ingrese el nombre del servicio");
            txtNombreServicio.requestFocus();
            return null;
        }
        double precio = Validador.leerDecimal(txtPrecioServicio.getText());
        if (precio <= 0) {
            JOptionPane.showMessageDialog(this, "El precio por prenda debe ser mayor que cero");
            txtPrecioServicio.requestFocus();
            return null;
        }
        double costo = Validador.leerDecimal(txtCostoServicio.getText());
        if (costo < 0) {
            JOptionPane.showMessageDialog(this, "El costo por prenda no puede ser negativo");
            txtCostoServicio.requestFocus();
            return null;
        }
        //Instanciamos
        return new ServicioAcabado(txtCodServicio.getText().trim().toUpperCase(), txtNombreServicio.getText().trim(),
                precio, costo, chkAcabado.isSelected());
    }

    // Valida los datos del paquete y lo devuelve, o null si algo esta mal
    PaqueteProm leerPaquete() {
        if (txtCodPaquete.getText().trim().equals("")) {
            JOptionPane.showMessageDialog(this, "Ingrese el codigo del paquete");
            txtCodPaquete.requestFocus();
            return null;
        }
        if (txtNombrePaquete.getText().trim().equals("")) {
            JOptionPane.showMessageDialog(this, "Ingrese el nombre del paquete");
            txtNombrePaquete.requestFocus();
            return null;
        }
        if (prendasElegidas().length == 0) {
            JOptionPane.showMessageDialog(this, "El paquete debe incluir al menos una prenda");
            return null;
        }
        double precio = Validador.leerDecimal(txtPrecioPaquete.getText());
        if (precio <= 0) {
            JOptionPane.showMessageDialog(this, "El precio promocional debe ser mayor que cero");
            txtPrecioPaquete.requestFocus();
            return null;
        }
        //Instanciamos
        PaqueteProm paquete = new PaqueteProm(txtCodPaquete.getText().trim().toUpperCase(),
                txtNombrePaquete.getText().trim(), prendasElegidas(), serviciosElegidos(), precio);
        if (paquete.getPrecioPromocional() >= paquete.precioRegular()) {
            JOptionPane.showMessageDialog(this, "El precio promocional (" + Validador.dinero(precio)
                    + ") debe ser menor al precio regular de sus componentes (" + Validador.dinero(paquete.precioRegular()) + ")",
                    "Error", JOptionPane.ERROR_MESSAGE);
            txtPrecioPaquete.requestFocus();
            return null;
        }
        return paquete;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlCab = new javax.swing.JPanel();
        lblCabTitulo = new javax.swing.JLabel();
        lblCabSub = new javax.swing.JLabel();
        tabServicios = new javax.swing.JTabbedPane();
        pnlServicios = new javax.swing.JPanel();
        lblCodServicio = new javax.swing.JLabel();
        txtCodServicio = new javax.swing.JTextField();
        lblNombreServicio = new javax.swing.JLabel();
        txtNombreServicio = new javax.swing.JTextField();
        lblPrecioServicio = new javax.swing.JLabel();
        txtPrecioServicio = new javax.swing.JTextField();
        lblCostoServicio = new javax.swing.JLabel();
        txtCostoServicio = new javax.swing.JTextField();
        chkAcabado = new javax.swing.JCheckBox();
        btnRegistrarServicio = new javax.swing.JButton();
        btnModificarServicio = new javax.swing.JButton();
        btnEliminarServicio = new javax.swing.JButton();
        btnLimpiarServicio = new javax.swing.JButton();
        scrServicios = new javax.swing.JScrollPane();
        tblServicios = new javax.swing.JTable();
        pnlPaquetes = new javax.swing.JPanel();
        lblCodPaquete = new javax.swing.JLabel();
        txtCodPaquete = new javax.swing.JTextField();
        lblNombrePaquete = new javax.swing.JLabel();
        txtNombrePaquete = new javax.swing.JTextField();
        lblPrendas = new javax.swing.JLabel();
        scrPrendas = new javax.swing.JScrollPane();
        lstPrendas = new javax.swing.JList<>();
        lblServiciosPaq = new javax.swing.JLabel();
        scrServiciosPaq = new javax.swing.JScrollPane();
        lstServiciosPaq = new javax.swing.JList<>();
        lblPrecioRegular = new javax.swing.JLabel();
        lblPrecioPaquete = new javax.swing.JLabel();
        txtPrecioPaquete = new javax.swing.JTextField();
        btnRegistrarPaquete = new javax.swing.JButton();
        btnModificarPaquete = new javax.swing.JButton();
        btnEliminarPaquete = new javax.swing.JButton();
        btnLimpiarPaquete = new javax.swing.JButton();
        scrPaquetes = new javax.swing.JScrollPane();
        tblPaquetes = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Servicios de Acabado y Paquetes Promocionales");
        setResizable(false);

        pnlCab.setBackground(new java.awt.Color(31, 58, 96));

        lblCabTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblCabTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblCabTitulo.setText("Servicios y Paquetes");

        lblCabSub.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblCabSub.setForeground(new java.awt.Color(255, 255, 255));
        lblCabSub.setText("Servicios de acabado (estampado, bordado, empaque) y paquetes con precio cerrado");

        javax.swing.GroupLayout pnlCabLayout = new javax.swing.GroupLayout(pnlCab);
        pnlCab.setLayout(pnlCabLayout);
        pnlCabLayout.setHorizontalGroup(
            pnlCabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCabLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblCabTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 925, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlCabLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblCabSub, javax.swing.GroupLayout.PREFERRED_SIZE, 925, javax.swing.GroupLayout.PREFERRED_SIZE)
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

        lblCodServicio.setText("Codigo:");

        lblNombreServicio.setText("Nombre:");

        lblPrecioServicio.setText("Precio por prenda:");

        lblCostoServicio.setText("Costo por prenda:");

        chkAcabado.setText("Requiere etapa de acabado (estampado / bordado)");

        btnRegistrarServicio.setText("Registrar");
        btnRegistrarServicio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarServicioActionPerformed(evt);
            }
        });

        btnModificarServicio.setText("Modificar");
        btnModificarServicio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarServicioActionPerformed(evt);
            }
        });

        btnEliminarServicio.setText("Eliminar");
        btnEliminarServicio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarServicioActionPerformed(evt);
            }
        });

        btnLimpiarServicio.setText("Limpiar");
        btnLimpiarServicio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarServicioActionPerformed(evt);
            }
        });

        tblServicios.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblServiciosMouseClicked(evt);
            }
        });
        scrServicios.setViewportView(tblServicios);

        javax.swing.GroupLayout pnlServiciosLayout = new javax.swing.GroupLayout(pnlServicios);
        pnlServicios.setLayout(pnlServiciosLayout);
        pnlServiciosLayout.setHorizontalGroup(
            pnlServiciosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlServiciosLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblCodServicio, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlServiciosLayout.createSequentialGroup()
                .addGap(135, 135, 135)
                .addComponent(txtCodServicio, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlServiciosLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblNombreServicio, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlServiciosLayout.createSequentialGroup()
                .addGap(135, 135, 135)
                .addComponent(txtNombreServicio, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlServiciosLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblPrecioServicio, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlServiciosLayout.createSequentialGroup()
                .addGap(135, 135, 135)
                .addComponent(txtPrecioServicio, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlServiciosLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblCostoServicio, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlServiciosLayout.createSequentialGroup()
                .addGap(135, 135, 135)
                .addComponent(txtCostoServicio, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlServiciosLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(chkAcabado, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlServiciosLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(btnRegistrarServicio, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlServiciosLayout.createSequentialGroup()
                .addGap(165, 165, 165)
                .addComponent(btnModificarServicio, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlServiciosLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(btnEliminarServicio, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlServiciosLayout.createSequentialGroup()
                .addGap(165, 165, 165)
                .addComponent(btnLimpiarServicio, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlServiciosLayout.createSequentialGroup()
                .addGap(335, 335, 335)
                .addComponent(scrServicios, javax.swing.GroupLayout.PREFERRED_SIZE, 585, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );
        pnlServiciosLayout.setVerticalGroup(
            pnlServiciosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlServiciosLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblCodServicio, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlServiciosLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(txtCodServicio, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlServiciosLayout.createSequentialGroup()
                .addGap(53, 53, 53)
                .addComponent(lblNombreServicio, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlServiciosLayout.createSequentialGroup()
                .addGap(53, 53, 53)
                .addComponent(txtNombreServicio, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlServiciosLayout.createSequentialGroup()
                .addGap(91, 91, 91)
                .addComponent(lblPrecioServicio, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlServiciosLayout.createSequentialGroup()
                .addGap(91, 91, 91)
                .addComponent(txtPrecioServicio, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlServiciosLayout.createSequentialGroup()
                .addGap(129, 129, 129)
                .addComponent(lblCostoServicio, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlServiciosLayout.createSequentialGroup()
                .addGap(129, 129, 129)
                .addComponent(txtCostoServicio, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlServiciosLayout.createSequentialGroup()
                .addGap(170, 170, 170)
                .addComponent(chkAcabado, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlServiciosLayout.createSequentialGroup()
                .addGap(215, 215, 215)
                .addComponent(btnRegistrarServicio, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlServiciosLayout.createSequentialGroup()
                .addGap(215, 215, 215)
                .addComponent(btnModificarServicio, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlServiciosLayout.createSequentialGroup()
                .addGap(255, 255, 255)
                .addComponent(btnEliminarServicio, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlServiciosLayout.createSequentialGroup()
                .addGap(255, 255, 255)
                .addComponent(btnLimpiarServicio, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlServiciosLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(scrServicios, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        tabServicios.addTab("Servicios de acabado", pnlServicios);
        lblCodPaquete.setText("Codigo:");

        lblNombrePaquete.setText("Nombre:");

        lblPrendas.setText("Prendas incluidas (Ctrl + clic para varias):");

        lstPrendas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lstPrendasMouseClicked(evt);
            }
        });
        scrPrendas.setViewportView(lstPrendas);

        lblServiciosPaq.setText("Servicios incluidos:");

        lstServiciosPaq.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lstServiciosPaqMouseClicked(evt);
            }
        });
        scrServiciosPaq.setViewportView(lstServiciosPaq);

        lblPrecioRegular.setForeground(new java.awt.Color(0, 102, 51));
        lblPrecioRegular.setText("Precio regular de lo elegido: S/ 0.00");

        lblPrecioPaquete.setText("Precio promocional:");

        btnRegistrarPaquete.setText("Registrar");
        btnRegistrarPaquete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarPaqueteActionPerformed(evt);
            }
        });

        btnModificarPaquete.setText("Modificar");
        btnModificarPaquete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarPaqueteActionPerformed(evt);
            }
        });

        btnEliminarPaquete.setText("Eliminar");
        btnEliminarPaquete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarPaqueteActionPerformed(evt);
            }
        });

        btnLimpiarPaquete.setText("Limpiar");
        btnLimpiarPaquete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarPaqueteActionPerformed(evt);
            }
        });

        tblPaquetes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblPaquetesMouseClicked(evt);
            }
        });
        scrPaquetes.setViewportView(tblPaquetes);

        javax.swing.GroupLayout pnlPaquetesLayout = new javax.swing.GroupLayout(pnlPaquetes);
        pnlPaquetes.setLayout(pnlPaquetesLayout);
        pnlPaquetesLayout.setHorizontalGroup(
            pnlPaquetesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblCodPaquete, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(105, 105, 105)
                .addComponent(txtCodPaquete, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblNombrePaquete, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(105, 105, 105)
                .addComponent(txtNombrePaquete, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblPrendas, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(scrPrendas, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblServiciosPaq, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(scrServiciosPaq, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblPrecioRegular, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblPrecioPaquete, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(155, 155, 155)
                .addComponent(txtPrecioPaquete, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(btnRegistrarPaquete, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(165, 165, 165)
                .addComponent(btnModificarPaquete, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(btnEliminarPaquete, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(165, 165, 165)
                .addComponent(btnLimpiarPaquete, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(335, 335, 335)
                .addComponent(scrPaquetes, javax.swing.GroupLayout.PREFERRED_SIZE, 585, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );
        pnlPaquetesLayout.setVerticalGroup(
            pnlPaquetesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblCodPaquete, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(txtCodPaquete, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(51, 51, 51)
                .addComponent(lblNombrePaquete, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(51, 51, 51)
                .addComponent(txtNombrePaquete, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(90, 90, 90)
                .addComponent(lblPrendas, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(112, 112, 112)
                .addComponent(scrPrendas, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(212, 212, 212)
                .addComponent(lblServiciosPaq, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(234, 234, 234)
                .addComponent(scrServiciosPaq, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(310, 310, 310)
                .addComponent(lblPrecioRegular, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(338, 338, 338)
                .addComponent(lblPrecioPaquete, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(338, 338, 338)
                .addComponent(txtPrecioPaquete, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(375, 375, 375)
                .addComponent(btnRegistrarPaquete, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(375, 375, 375)
                .addComponent(btnModificarPaquete, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(410, 410, 410)
                .addComponent(btnEliminarPaquete, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(410, 410, 410)
                .addComponent(btnLimpiarPaquete, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlPaquetesLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(scrPaquetes, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        tabServicios.addTab("Paquetes promocionales", pnlPaquetes);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(pnlCab, javax.swing.GroupLayout.PREFERRED_SIZE, 965, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0))
            .addGroup(layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(tabServicios, javax.swing.GroupLayout.PREFERRED_SIZE, 940, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                .addComponent(tabServicios, javax.swing.GroupLayout.PREFERRED_SIZE, 470, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnRegistrarServicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarServicioActionPerformed
        // TODO add your handling code here:
        ServicioAcabado servicio = leerServicio();
        if (servicio == null) {
            return;
        }
        if (gestionServicio.registrar(servicio)) {
            listarServicios();
            cargarListas();
            limpiarServicio();
            JOptionPane.showMessageDialog(this, "Servicio registrado correctamente");
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo registrar: ya existe un servicio con el codigo " + servicio.getCodigo(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnRegistrarServicioActionPerformed

    private void btnModificarServicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarServicioActionPerformed
        // TODO add your handling code here:
        if (txtCodServicio.isEditable()) {
            JOptionPane.showMessageDialog(this, "Seleccione en la tabla el servicio a modificar");
            return;
        }
        ServicioAcabado servicio = leerServicio();
        if (servicio == null) {
            return;
        }
        if (gestionServicio.actualizar(servicio)) {
            listarServicios();
            cargarListas();
            listarPaquetes();
            limpiarServicio();
            JOptionPane.showMessageDialog(this, "Servicio modificado correctamente");
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo modificar");
        }
    }//GEN-LAST:event_btnModificarServicioActionPerformed

    private void btnEliminarServicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarServicioActionPerformed
        // TODO add your handling code here:
        if (txtCodServicio.isEditable()) {
            JOptionPane.showMessageDialog(this, "Seleccione en la tabla el servicio a eliminar");
            return;
        }
        String codigo = txtCodServicio.getText();
        ServicioAcabado servicio = gestionServicio.buscarPorCodigo(codigo);
        if (gestionPaquete.usaServicio(servicio) || gestionPedido.usaServicio(servicio)) {
            JOptionPane.showMessageDialog(this, "No se puede eliminar: el servicio esta en paquetes o pedidos",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        int respuesta = JOptionPane.showConfirmDialog(this, "¿Eliminar el servicio " + codigo + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (respuesta == JOptionPane.YES_OPTION) {
            if (gestionServicio.eliminar(codigo)) {
                listarServicios();
                cargarListas();
                limpiarServicio();
                JOptionPane.showMessageDialog(this, "Servicio eliminado");
            } else {
                JOptionPane.showMessageDialog(this, "No se encontro el servicio a eliminar");
            }
        }
    }//GEN-LAST:event_btnEliminarServicioActionPerformed

    private void btnLimpiarServicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarServicioActionPerformed
        // TODO add your handling code here:
        limpiarServicio();
    }//GEN-LAST:event_btnLimpiarServicioActionPerformed

    private void tblServiciosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblServiciosMouseClicked
        // TODO add your handling code here:
        int fila = tblServicios.getSelectedRow();
        if (fila == -1) {
            return;
        }
        ServicioAcabado s = gestionServicio.buscarPorCodigo("" + tblServicios.getValueAt(fila, 0));
        txtCodServicio.setText(s.getCodigo());
        txtCodServicio.setEditable(false);
        txtNombreServicio.setText(s.getNombre());
        txtPrecioServicio.setText(String.valueOf(s.getPrecioPorPrenda()));
        txtCostoServicio.setText(String.valueOf(s.getCostoPorPrenda()));
        chkAcabado.setSelected(s.isRequiereAcabado());
    }//GEN-LAST:event_tblServiciosMouseClicked

    private void lstPrendasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lstPrendasMouseClicked
        // TODO add your handling code here:
        mostrarPrecioRegular();
    }//GEN-LAST:event_lstPrendasMouseClicked

    private void lstServiciosPaqMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lstServiciosPaqMouseClicked
        // TODO add your handling code here:
        mostrarPrecioRegular();
    }//GEN-LAST:event_lstServiciosPaqMouseClicked

    private void btnRegistrarPaqueteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarPaqueteActionPerformed
        // TODO add your handling code here:
        PaqueteProm paquete = leerPaquete();
        if (paquete == null) {
            return;
        }
        if (gestionPaquete.registrar(paquete)) {
            listarPaquetes();
            limpiarPaquete();
            JOptionPane.showMessageDialog(this, "Paquete registrado correctamente");
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo registrar: ya existe un paquete con el codigo " + paquete.getCodigo(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnRegistrarPaqueteActionPerformed

    private void btnModificarPaqueteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarPaqueteActionPerformed
        // TODO add your handling code here:
        if (txtCodPaquete.isEditable()) {
            JOptionPane.showMessageDialog(this, "Seleccione en la tabla el paquete a modificar");
            return;
        }
        PaqueteProm paquete = leerPaquete();
        if (paquete == null) {
            return;
        }
        if (gestionPaquete.actualizar(paquete)) {
            listarPaquetes();
            limpiarPaquete();
            JOptionPane.showMessageDialog(this, "Paquete modificado correctamente");
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo modificar");
        }
    }//GEN-LAST:event_btnModificarPaqueteActionPerformed

    private void btnEliminarPaqueteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarPaqueteActionPerformed
        // TODO add your handling code here:
        if (txtCodPaquete.isEditable()) {
            JOptionPane.showMessageDialog(this, "Seleccione en la tabla el paquete a eliminar");
            return;
        }
        String codigo = txtCodPaquete.getText();
        if (gestionPedido.usaPaquete(gestionPaquete.buscarPorCodigo(codigo))) {
            JOptionPane.showMessageDialog(this, "No se puede eliminar: el paquete figura en pedidos",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        int respuesta = JOptionPane.showConfirmDialog(this, "¿Eliminar el paquete " + codigo + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (respuesta == JOptionPane.YES_OPTION) {
            if (gestionPaquete.eliminar(codigo)) {
                listarPaquetes();
                limpiarPaquete();
                JOptionPane.showMessageDialog(this, "Paquete eliminado");
            } else {
                JOptionPane.showMessageDialog(this, "No se encontro el paquete a eliminar");
            }
        }
    }//GEN-LAST:event_btnEliminarPaqueteActionPerformed

    private void btnLimpiarPaqueteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarPaqueteActionPerformed
        // TODO add your handling code here:
        limpiarPaquete();
    }//GEN-LAST:event_btnLimpiarPaqueteActionPerformed

    private void tblPaquetesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblPaquetesMouseClicked
        // TODO add your handling code here:
        int fila = tblPaquetes.getSelectedRow();
        if (fila == -1) {
            return;
        }
        PaqueteProm p = gestionPaquete.buscarPorCodigo("" + tblPaquetes.getValueAt(fila, 0));
        txtCodPaquete.setText(p.getCodigo());
        txtCodPaquete.setEditable(false);
        txtNombrePaquete.setText(p.getNombre());
        txtPrecioPaquete.setText(String.valueOf(p.getPrecioPromocional()));
        // marcar en las listas las prendas y servicios que tiene el paquete
        lstPrendas.clearSelection();
        for (int i = 0; i < modelosLista.length; i++) {
            if (p.contieneModelo(modelosLista[i])) {
                lstPrendas.addSelectionInterval(i, i);
            }
        }
        lstServiciosPaq.clearSelection();
        for (int i = 0; i < serviciosLista.length; i++) {
            if (p.contieneServicio(serviciosLista[i])) {
                lstServiciosPaq.addSelectionInterval(i, i);
            }
        }
        mostrarPrecioRegular();
    }//GEN-LAST:event_tblPaquetesMouseClicked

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
            new frmServiciosPaquetes(login.getGestionServicio(), login.getGestionPaquete(),
                    login.getGestionModelo(), login.getGestionPedido()).setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEliminarPaquete;
    private javax.swing.JButton btnEliminarServicio;
    private javax.swing.JButton btnLimpiarPaquete;
    private javax.swing.JButton btnLimpiarServicio;
    private javax.swing.JButton btnModificarPaquete;
    private javax.swing.JButton btnModificarServicio;
    private javax.swing.JButton btnRegistrarPaquete;
    private javax.swing.JButton btnRegistrarServicio;
    private javax.swing.JCheckBox chkAcabado;
    private javax.swing.JLabel lblCabSub;
    private javax.swing.JLabel lblCabTitulo;
    private javax.swing.JLabel lblCodPaquete;
    private javax.swing.JLabel lblCodServicio;
    private javax.swing.JLabel lblCostoServicio;
    private javax.swing.JLabel lblNombrePaquete;
    private javax.swing.JLabel lblNombreServicio;
    private javax.swing.JLabel lblPrecioPaquete;
    private javax.swing.JLabel lblPrecioRegular;
    private javax.swing.JLabel lblPrecioServicio;
    private javax.swing.JLabel lblPrendas;
    private javax.swing.JLabel lblServiciosPaq;
    private javax.swing.JList<String> lstPrendas;
    private javax.swing.JList<String> lstServiciosPaq;
    private javax.swing.JPanel pnlCab;
    private javax.swing.JPanel pnlPaquetes;
    private javax.swing.JPanel pnlServicios;
    private javax.swing.JScrollPane scrPaquetes;
    private javax.swing.JScrollPane scrPrendas;
    private javax.swing.JScrollPane scrServicios;
    private javax.swing.JScrollPane scrServiciosPaq;
    private javax.swing.JTabbedPane tabServicios;
    private javax.swing.JTable tblPaquetes;
    private javax.swing.JTable tblServicios;
    private javax.swing.JTextField txtCodPaquete;
    private javax.swing.JTextField txtCodServicio;
    private javax.swing.JTextField txtCostoServicio;
    private javax.swing.JTextField txtNombrePaquete;
    private javax.swing.JTextField txtNombreServicio;
    private javax.swing.JTextField txtPrecioPaquete;
    private javax.swing.JTextField txtPrecioServicio;
    // End of variables declaration//GEN-END:variables
}
