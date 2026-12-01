/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author Lenovo
 */
// Cantidad de un insumo que necesita cada prenda de un modelo (composicion).
public class InsumoRequerido {

    private Insumo insumo;
    private int cantidadPorPrenda;

    public InsumoRequerido(Insumo insumo, int cantidadPorPrenda) {
        this.insumo = insumo;
        this.cantidadPorPrenda = cantidadPorPrenda;
    }

    public Insumo getInsumo() {
        return insumo;
    }

    public int getCantidadPorPrenda() {
        return cantidadPorPrenda;
    }

    public void setCantidadPorPrenda(int cantidadPorPrenda) {
        this.cantidadPorPrenda = cantidadPorPrenda;
    }

    @Override
    public String toString() {
        return insumo.getNombre() + " x" + cantidadPorPrenda;
    }
}
