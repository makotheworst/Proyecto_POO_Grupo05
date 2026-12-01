/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author Lenovo
 */
public class Polo extends ModeloPrenda {


    public Polo(String codigo, String nombre, Tela tela, double[] consumoPorTalla,
            double tiempoConfeccion, double costoCostura, double precioVenta, String estado) {
        super(codigo, nombre, tela, consumoPorTalla, tiempoConfeccion, costoCostura, precioVenta, estado);
    }

    @Override
    public String getTipo() {
        return "Polo";
    }

    // Tela + Costura
    @Override
    public double calcularCostoProduccion(String talla) {
        return costoTela(talla) + getCostoCostura();
    }

    @Override
    public String describirCosto() {
        return "Tela + costura";
    }
}
