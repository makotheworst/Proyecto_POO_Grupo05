/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author Lenovo
 */
public class Casaca extends ModeloPrenda {


    private double costoForro;
    private double costoAvios;   

    public Casaca(String codigo, String nombre, Tela tela, double[] consumoPorTalla,
            double tiempoConfeccion, double costoCostura, double precioVenta, String estado,
            double costoForro, double costoAvios) {
        super(codigo, nombre, tela, consumoPorTalla, tiempoConfeccion, costoCostura, precioVenta, estado);
        this.costoForro = costoForro;
        this.costoAvios = costoAvios;
    }

    @Override
    public String getTipo() {
        return "Casaca";
    }

    // Casaca: tela + costura + forro + avios
    @Override
    public double calcularCostoProduccion(String talla) {
        return costoTela(talla) + getCostoCostura() + costoForro + costoAvios;
    }

    @Override
    public String describirCosto() {
        return "Tela + costura + forro + avios";
    }

    public double getCostoForro() {
        return costoForro;
    }

    public void setCostoForro(double costoForro) {
        this.costoForro = costoForro;
    }

    public double getCostoAvios() {
        return costoAvios;
    }

    public void setCostoAvios(double costoAvios) {
        this.costoAvios = costoAvios;
    }

}
