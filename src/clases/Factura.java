/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

import java.time.LocalDate;

/**
 *
 * @author Lenovo
 */
// RUC y razon social.
public class Factura extends Comprobante {


    private String ruc;
    private String razonSocial;

    public Factura(int numero, LocalDate fecha, Pedido pedido, String ruc, String razonSocial) {
        super(numero, fecha, pedido);
        this.ruc = ruc;
        this.razonSocial = razonSocial;
    }

    @Override
    public String getTipo() {
        return "Factura";
    }

    @Override
    public String getSerie() {
        return "F001";
    }

    @Override
    public String datosCliente() {
        return "Razon social: " + razonSocial + "\nRUC: " + ruc + "\n"
                + "Direccion: " + getPedido().getCliente().getDireccion() + "\n";
    }

    //metodos creado en la clase
    public String getRuc() {
        return ruc;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

}
