/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author Asus
 */
public class Minorista extends Cliente {


    public Minorista(String documento, String nombre, String telefono, String correo, String direccion) {
        super(documento, nombre, telefono, correo, direccion);
    }

    @Override
    public String getTipo() {
        return "Minorista";
    }

    @Override
    public double calcularDescuento(double subtotal, int cantidad, boolean conLogo) {
        return 0;
    }

    @Override
    public String describirDescuento() {
        return "Sin descuento";
    }
}
