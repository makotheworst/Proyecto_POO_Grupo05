/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author Asus
 */
public class Institucional extends Cliente {


    public Institucional(String documento, String nombre, String telefono, String correo, String direccion) {
        super(documento, nombre, telefono, correo, direccion);
    }

    @Override
    public String getTipo() {
        return "Institucional";
    }

    @Override
    public double calcularDescuento(double subtotal, int cantidad, boolean conLogo) {
        if (conLogo) {
            return subtotal * 0.15;
        }
        return 0;
    }

    @Override
    public String describirDescuento() {
        return "Precio especial 15% en uniformes con logo";
    }
}
