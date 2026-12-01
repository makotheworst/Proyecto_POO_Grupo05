/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author Lenovo
 */
public class Jean extends ModeloPrenda {


    private double costoLavado;

    public Jean(String codigo, String nombre, Tela tela, double[] consumoPorTalla,
            double tiempoConfeccion, double costoCostura, double precioVenta, String estado,
            double costoLavado) {
        super(codigo, nombre, tela, consumoPorTalla, tiempoConfeccion, costoCostura, precioVenta, estado);
        this.costoLavado = costoLavado;
    }

    @Override
    public String getTipo() {
        return "Jean";
    }

    // Jean: tela + costura + proceso de lavado
    @Override
    public double calcularCostoProduccion(String talla) {
        return costoTela(talla) + getCostoCostura() + costoLavado;
    }

    @Override
    public String describirCosto() {
        return "Tela + costura + lavado";
    }

    public double getCostoLavado() {
        return costoLavado;
    }

    public void setCostoLavado(double costoLavado) {
        this.costoLavado = costoLavado;
    }

}
