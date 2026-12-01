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
public class Boleta extends Comprobante {


    public Boleta(int numero, LocalDate fecha, Pedido pedido) {
        super(numero, fecha, pedido);
    }

    @Override
    public String getTipo() {
        return "Boleta";
    }

    @Override
    public String getSerie() {
        return "B001";
    }

    @Override
    public String datosCliente() {
        Cliente c = getPedido().getCliente();
        return "Cliente: " + c.getNombre() + "\nDocumento: " + c.getDocumento() + "\n";
    }
}
