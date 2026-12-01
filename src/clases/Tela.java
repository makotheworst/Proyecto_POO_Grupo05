/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author Lenovo
 */
// El stock se maneja en metros
public class Tela {

    private String codigo;
    private String tipo;
    private String color;
    private double metrosStock;
    private double metrosMinimo;
    private double costoPorMetro;

    public Tela(String codigo, String tipo, String color, double metrosStock,
            double metrosMinimo, double costoPorMetro) {
        this.codigo = codigo;
        this.tipo = tipo;
        this.color = color;
        this.metrosStock = metrosStock;
        this.metrosMinimo = metrosMinimo;
        this.costoPorMetro = costoPorMetro;
    }

    public boolean hayStock(double metros) {
        return metrosStock >= metros;
    }

    public void descontar(double metros) {
        if (hayStock(metros)) {
            metrosStock = metrosStock - metros;
        }
    }

    // Dos opciones de texto: "OK" o "BAJO MINIMO"
    public String getSituacionStock() {
        if (estaBajoMinimo()) {
            return "BAJO MINIMO";
        }
        return "OK";
    }

    public boolean estaBajoMinimo() {
        return metrosStock < metrosMinimo;
    }

    public String getDescripcion() {
        return tipo + " color " + color;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getMetrosStock() {
        return metrosStock;
    }

    public void setMetrosStock(double metrosStock) {
        this.metrosStock = metrosStock;
    }

    public double getMetrosMinimo() {
        return metrosMinimo;
    }

    public void setMetrosMinimo(double metrosMinimo) {
        this.metrosMinimo = metrosMinimo;
    }

    public double getCostoPorMetro() {
        return costoPorMetro;
    }

    public void setCostoPorMetro(double costoPorMetro) {
        this.costoPorMetro = costoPorMetro;
    }

    @Override
    public String toString() {
        return codigo + " - " + getDescripcion();
    }
}
