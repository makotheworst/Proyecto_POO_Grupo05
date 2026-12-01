/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author Asus
 */
public class Insumo {

    private String codigo;
    private String nombre;
    private int stock;
    private int stockMinimo;
    private double costoUnitario;

    public Insumo(String codigo, String nombre, int stock, int stockMinimo, double costoUnitario) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.stock = stock;
        this.stockMinimo = stockMinimo;
        this.costoUnitario = costoUnitario;
    }

    public boolean hayStock(int cantidad) {
        return stock >= cantidad;
    }

    public void descontar(int cantidad) {
        if (hayStock(cantidad)) {
            stock = stock - cantidad;
        }
    }

    // Texto para las tablas: "BAJO MINIMO" u "OK".
    public String getSituacionStock() {
        if (estaBajoMinimo()) {
            return "BAJO MINIMO";
        }
        return "OK";
    }

    public boolean estaBajoMinimo() {
        return stock < stockMinimo;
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

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public int getStockMinimo() {
        return stockMinimo;
    }

    public void setStockMinimo(int stockMinimo) {
        this.stockMinimo = stockMinimo;
    }

    public double getCostoUnitario() {
        return costoUnitario;
    }

    public void setCostoUnitario(double costoUnitario) {
        this.costoUnitario = costoUnitario;
    }

    @Override
    public String toString() {
        return codigo + " - " + nombre;
    }
}
