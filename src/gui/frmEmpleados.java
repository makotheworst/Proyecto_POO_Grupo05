/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gui;

import clases.Administrador;
import clases.EjecutivoVentas;
import clases.Empleado;
import clases.JefeProduccion;
import gestion.GestionEmpleado;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import utilitario.Validador;

/**
 *
 * @author Grupo POO 2026-2
 */
// Registro, modificacion y eliminacion de empleados (RF01). Solo Administrador.
public class frmEmpleados extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(frmEmpleados.class.getName());

    private DefaultTableModel modelo;
    private GestionEmpleado gestionEmpleado;
    private Empleado usuarioActual;
    private String dniSeleccionado;

    /**
     * Creates new form frmEmpleados
     */
    public frmEmpleados(GestionEmpleado gestionEmpleado, Empleado usuarioActual) {
        initComponents();
        modelo = new DefaultTableModel();
        modelo.addColumn("DNI");
        modelo.addColumn("Nombres");
        modelo.addColumn("Apellidos");
        modelo.addColumn("Usuario");
        modelo.addColumn("Rol");
        //asociar a la tabla
        tblEmpleados.setModel(modelo);

        this.gestionEmpleado = gestionEmpleado;
        this.usuarioActual = usuarioActual;
        dniSeleccionado = "";
        listarEmpleados();
    }

    void listarEmpleados() {
        modelo.setNumRows(0);
        for (int i = 0; i < gestionEmpleado.obtenerTotalEmpleados(); i++) {
            //crear la fila segun la cantidad de objetos
            Object[] fila = {
                gestionEmpleado.obtenerEmpleados()[i].getDni(),
                gestionEmpleado.obtenerEmpleados()[i].getNombres(),
                gestionEmpleado.obtenerEmpleados()[i].getApellidos(),
                gestionEmpleado.obtenerEmpleados()[i].getUsuario(),
                gestionEmpleado.obtenerEmpleados()[i].getRol()
            };
            //agregar al modelo
            modelo.addRow(fila);
        }
        lblTotal.setText("Empleados registrados: " + gestionEmpleado.obtenerTotalEmpleados());
    }

    void limpiar() {
        txtDni.setText("");
        txtNombres.setText("");
        txtApellidos.setText("");
        txtUsuario.setText("");
        txtPassword.setText("");
        cboRol.setSelectedIndex(0);
        dniSeleccionado = "";
        tblEmpleados.clearSelection();
        txtDni.requestFocus();
    }

    // Revisa que los campos esten bien llenados
    boolean validarCampos() {
        if (!Validador.esDniValido(txtDni.getText())) {
            JOptionPane.showMessageDialog(this, "El DNI debe tener 8 digitos");
            txtDni.requestFocus();
            return false;
        }
        if (txtNombres.getText().trim().equals("")) {
            JOptionPane.showMessageDialog(this, "Ingrese los nombres");
            txtNombres.requestFocus();
            return false;
        }
        if (txtApellidos.getText().trim().equals("")) {
            JOptionPane.showMessageDialog(this, "Ingrese los apellidos");
            txtApellidos.requestFocus();
            return false;
        }
        if (txtUsuario.getText().trim().equals("")) {
            JOptionPane.showMessageDialog(this, "Ingrese el usuario");
            txtUsuario.requestFocus();
            return false;
        }
        if (String.valueOf(txtPassword.getPassword()).length() < 4) {
            JOptionPane.showMessageDialog(this, "La contraseña debe tener al menos 4 caracteres");
            txtPassword.requestFocus();
            return false;
        }
        return true;
    }

    // Crea el objeto de la subclase segun el rol elegido (polimorfismo)
    Empleado crearEmpleado() {
        String dni = txtDni.getText().trim();
        String nombres = txtNombres.getText().trim();
        String apellidos = txtApellidos.getText().trim();
        String usuario = txtUsuario.getText().trim();
        String clave = String.valueOf(txtPassword.getPassword());

        //Instanciamos
        if (cboRol.getSelectedIndex() == 0) {
            return new Administrador(dni, nombres, apellidos, usuario, clave);
        } else if (cboRol.getSelectedIndex() == 1) {
            return new EjecutivoVentas(dni, nombres, apellidos, usuario, clave);
        } else {
            return new JefeProduccion(dni, nombres, apellidos, usuario, clave);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlCab = new javax.swing.JPanel();
        lblCabTitulo = new javax.swing.JLabel();
        lblCabSub = new javax.swing.JLabel();
        pnlDatos = new javax.swing.JPanel();
        lblDni = new javax.swing.JLabel();
        txtDni = new javax.swing.JTextField();
        lblNombres = new javax.swing.JLabel();
        txtNombres = new javax.swing.JTextField();
        lblApellidos = new javax.swing.JLabel();
        txtApellidos = new javax.swing.JTextField();
        lblUsuario = new javax.swing.JLabel();
        txtUsuario = new javax.swing.JTextField();
        lblPassword = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        lblRol = new javax.swing.JLabel();
        cboRol = new javax.swing.JComboBox<>();
        btnRegistrar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        scrEmpleados = new javax.swing.JScrollPane();
        tblEmpleados = new javax.swing.JTable();
        lblTotal = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Gestion de Personal");
        setResizable(false);

        pnlCab.setBackground(new java.awt.Color(49, 88, 150));

        lblCabTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblCabTitulo.setText("Gestion de Personal");

        lblCabSub.setText("Registrar, modificar y eliminar empleados del sistema");

        javax.swing.GroupLayout pnlCabLayout = new javax.swing.GroupLayout(pnlCab);
        pnlCab.setLayout(pnlCabLayout);
        pnlCabLayout.setHorizontalGroup(
            pnlCabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCabLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblCabTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 840, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlCabLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblCabSub, javax.swing.GroupLayout.PREFERRED_SIZE, 840, javax.swing.GroupLayout.PREFERRED_SIZE)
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

        pnlDatos.setBorder(javax.swing.BorderFactory.createTitledBorder("Datos del empleado"));

        lblDni.setText("DNI:");

        lblNombres.setText("Nombres:");

        lblApellidos.setText("Apellidos:");

        lblUsuario.setText("Usuario:");

        lblPassword.setText("Contraseña:");

        lblRol.setText("Rol:");

        cboRol.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Administrador", "Ejecutivo de Ventas", "Jefe de Produccion" }));

        javax.swing.GroupLayout pnlDatosLayout = new javax.swing.GroupLayout(pnlDatos);
        pnlDatos.setLayout(pnlDatosLayout);
        pnlDatosLayout.setHorizontalGroup(
            pnlDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(lblDni, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(100, 100, 100)
                .addComponent(txtDni, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(lblNombres, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(100, 100, 100)
                .addComponent(txtNombres, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(lblApellidos, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(100, 100, 100)
                .addComponent(txtApellidos, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(lblUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(100, 100, 100)
                .addComponent(txtUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(lblPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(100, 100, 100)
                .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(lblRol, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(100, 100, 100)
                .addComponent(cboRol, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );
        pnlDatosLayout.setVerticalGroup(
            pnlDatosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(lblDni, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(txtDni, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addComponent(lblNombres, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addComponent(txtNombres, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(85, 85, 85)
                .addComponent(lblApellidos, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(85, 85, 85)
                .addComponent(txtApellidos, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(125, 125, 125)
                .addComponent(lblUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(125, 125, 125)
                .addComponent(txtUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(165, 165, 165)
                .addComponent(lblPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(165, 165, 165)
                .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(205, 205, 205)
                .addComponent(lblRol, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(pnlDatosLayout.createSequentialGroup()
                .addGap(205, 205, 205)
                .addComponent(cboRol, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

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

        tblEmpleados.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblEmpleadosMouseClicked(evt);
            }
        });
        scrEmpleados.setViewportView(tblEmpleados);

        lblTotal.setText("Empleados registrados: 0");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(pnlCab, javax.swing.GroupLayout.PREFERRED_SIZE, 880, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0))
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(pnlDatos, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(btnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(185, 185, 185)
                .addComponent(btnModificar, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(185, 185, 185)
                .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(360, 360, 360)
                .addComponent(scrEmpleados, javax.swing.GroupLayout.PREFERRED_SIZE, 505, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(360, 360, 360)
                .addComponent(lblTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                .addComponent(pnlDatos, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(385, 385, 385)
                .addComponent(btnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(385, 385, 385)
                .addComponent(btnModificar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(425, 425, 425)
                .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(425, 425, 425)
                .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(80, 80, 80)
                .addComponent(scrEmpleados, javax.swing.GroupLayout.PREFERRED_SIZE, 340, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
            .addGroup(layout.createSequentialGroup()
                .addGap(428, 428, 428)
                .addComponent(lblTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        // TODO add your handling code here:
        if (!validarCampos()) {
            return;
        }
        if (gestionEmpleado.buscarPorDni(txtDni.getText().trim()) != null) {
            JOptionPane.showMessageDialog(this, "Ya existe un empleado con el DNI " + txtDni.getText().trim(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            txtDni.requestFocus();
            return;
        }
        if (gestionEmpleado.buscarPorUsuario(txtUsuario.getText().trim()) != null) {
            JOptionPane.showMessageDialog(this, "El usuario " + txtUsuario.getText().trim() + " ya esta en uso",
                    "Error", JOptionPane.ERROR_MESSAGE);
            txtUsuario.requestFocus();
            return;
        }

        Empleado empleado = crearEmpleado();
        if (gestionEmpleado.registrar(empleado)) {
            listarEmpleados();
            limpiar();
            JOptionPane.showMessageDialog(this, "Empleado registrado correctamente");
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo registrar");
        }
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        // TODO add your handling code here:
        if (dniSeleccionado.equals("")) {
            JOptionPane.showMessageDialog(this, "Seleccione en la tabla el empleado a modificar");
            return;
        }
        if (!validarCampos()) {
            return;
        }
        Empleado actual = gestionEmpleado.buscarPorDni(dniSeleccionado);
        Empleado otroDni = gestionEmpleado.buscarPorDni(txtDni.getText().trim());
        if (otroDni != null && otroDni != actual) {
            JOptionPane.showMessageDialog(this, "Ya existe otro empleado con ese DNI", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        Empleado otroUsuario = gestionEmpleado.buscarPorUsuario(txtUsuario.getText().trim());
        if (otroUsuario != null && otroUsuario != actual) {
            JOptionPane.showMessageDialog(this, "Ese usuario ya esta en uso", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Empleado empleado = crearEmpleado();
        if (actual.getRol().equals("Administrador") && !empleado.getRol().equals("Administrador")
                && gestionEmpleado.contarAdministradores() == 1) {
            JOptionPane.showMessageDialog(this, "Debe quedar al menos un Administrador en el sistema",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (gestionEmpleado.actualizar(dniSeleccionado, empleado)) {
            listarEmpleados();
            limpiar();
            JOptionPane.showMessageDialog(this, "Empleado modificado correctamente");
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo modificar");
        }
    }//GEN-LAST:event_btnModificarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        // TODO add your handling code here:
        if (dniSeleccionado.equals("")) {
            JOptionPane.showMessageDialog(this, "Seleccione en la tabla el empleado a eliminar");
            return;
        }
        Empleado empleado = gestionEmpleado.buscarPorDni(dniSeleccionado);
        if (empleado == usuarioActual) {
            JOptionPane.showMessageDialog(this, "No puede eliminar su propio usuario mientras esta conectado",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (empleado.getRol().equals("Administrador") && gestionEmpleado.contarAdministradores() == 1) {
            JOptionPane.showMessageDialog(this, "Debe quedar al menos un Administrador en el sistema",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        int respuesta = JOptionPane.showConfirmDialog(this, "¿Eliminar al empleado con DNI " + dniSeleccionado + "?",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }

        if (gestionEmpleado.eliminar(dniSeleccionado)) {
            listarEmpleados();
            limpiar();
            JOptionPane.showMessageDialog(this, "Empleado eliminado");
        } else {
            JOptionPane.showMessageDialog(this, "No se encontro el empleado a eliminar");
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        // TODO add your handling code here:
        limpiar();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void tblEmpleadosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblEmpleadosMouseClicked
        // TODO add your handling code here:
        navegar();
    }//GEN-LAST:event_tblEmpleadosMouseClicked

    void navegar() {
        int fila = tblEmpleados.getSelectedRow();
        if (fila == -1) {
            return;
        }
        Empleado empleado = gestionEmpleado.buscarPorDni("" + tblEmpleados.getValueAt(fila, 0));
        dniSeleccionado = empleado.getDni();
        txtDni.setText(empleado.getDni());
        txtNombres.setText(empleado.getNombres());
        txtApellidos.setText(empleado.getApellidos());
        txtUsuario.setText(empleado.getUsuario());
        txtPassword.setText(empleado.getPassword());
        if (empleado.getRol().equals("Administrador")) {
            cboRol.setSelectedIndex(0);
        } else if (empleado.getRol().equals("Ejecutivo de Ventas")) {
            cboRol.setSelectedIndex(1);
        } else {
            cboRol.setSelectedIndex(2);
        }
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
            GestionEmpleado gestion = new GestionEmpleado();
            new frmEmpleados(gestion, gestion.buscarPorUsuario("admin")).setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JComboBox<String> cboRol;
    private javax.swing.JLabel lblApellidos;
    private javax.swing.JLabel lblCabSub;
    private javax.swing.JLabel lblCabTitulo;
    private javax.swing.JLabel lblDni;
    private javax.swing.JLabel lblNombres;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JLabel lblRol;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JLabel lblUsuario;
    private javax.swing.JPanel pnlCab;
    private javax.swing.JPanel pnlDatos;
    private javax.swing.JScrollPane scrEmpleados;
    private javax.swing.JTable tblEmpleados;
    private javax.swing.JTextField txtApellidos;
    private javax.swing.JTextField txtDni;
    private javax.swing.JTextField txtNombres;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtUsuario;
    // End of variables declaration//GEN-END:variables
}
