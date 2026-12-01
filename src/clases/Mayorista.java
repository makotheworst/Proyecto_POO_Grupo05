/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author Asus
 */
public class Mayorista extends Cliente {


    public Mayorista(String documento, String nombre, String telefono, String correo, String direccion) {
        super(documento, nombre, telefono, correo, direccion);
    }

    @Override
    public String getTipo() {
        return "Mayorista";
    }

    @Override
    public double calcularDescuento(double subtotal, int cantidad, boolean conLogo) {
        if (cantidad >= 200) {
            return subtotal * 0.10;
        }
        return 0;
    }

    @Override
    public String describirDescuento() {
        return "10% por volumen desde 200 prendas";
    }
}
