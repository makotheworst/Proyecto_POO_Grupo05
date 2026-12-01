/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author Lenovo
 */
// Estampado, bordado de logo o acabado
public class ServicioAcabado {

    private String codigo;
    private String nombre;
    private double precioPorPrenda;
    private double costoPorPrenda;
    private boolean requiereAcabado;   // true para estampado o bordado (lleva logo)

    public ServicioAcabado(String codigo, String nombre, double precioPorPrenda,
            double costoPorPrenda, boolean requiereAcabado) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precioPorPrenda = precioPorPrenda;
        this.costoPorPrenda = costoPorPrenda;
        this.requiereAcabado = requiereAcabado;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecioPorPrenda() {
        return precioPorPrenda;
    }

    public void setPrecioPorPrenda(double precioPorPrenda) {
        this.precioPorPrenda = precioPorPrenda;
    }

    public double getCostoPorPrenda() {
        return costoPorPrenda;
    }

    public void setCostoPorPrenda(double costoPorPrenda) {
        this.costoPorPrenda = costoPorPrenda;
    }

    public boolean isRequiereAcabado() {
        return requiereAcabado;
    }

    public void setRequiereAcabado(boolean requiereAcabado) {
        this.requiereAcabado = requiereAcabado;
    }

    @Override
    public String toString() {
        return codigo + " - " + nombre;
    }
}
