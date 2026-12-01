/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author Lenovo
 */
public class DetallePedido {

    private ModeloPrenda modelo;
    private Tela tela;              
    private String talla;
    private int cantidad;
    private double precioUnitario;  
    private int defectuosasPendientes;
    private int defectuosasTotal;

    public DetallePedido(ModeloPrenda modelo, Tela tela, String talla, int cantidad) {
        this.modelo = modelo;
        this.tela = tela;
        this.talla = talla;
        this.cantidad = cantidad;
        this.precioUnitario = modelo.getPrecioVenta();
    }

    public double consumoBase() {
        return modelo.getConsumo(talla) * cantidad;
    }

    public double merma() {
        return consumoBase() * 0.05;
    }

    // 5% de merma
    public double consumoTela() {
        return consumoBase() + merma();
    }

    public double subtotal() {
        return precioUnitario * cantidad;
    }

    public double costoProduccion() {
        return modelo.calcularCostoProduccion(talla) * cantidad;
    }

    public void registrarDefectuosas(int cantidadDefectuosas) {
        this.defectuosasPendientes = cantidadDefectuosas;
        this.defectuosasTotal += cantidadDefectuosas;
    }

    public void aprobarReproceso() {
        this.defectuosasPendientes = 0;
    }

    public ModeloPrenda getModelo() {
        return modelo;
    }

    public Tela getTela() {
        return tela;
    }

    public String getColor() {
        return tela.getColor();
    }

    public String getTalla() {
        return talla;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public int getDefectuosasPendientes() {
        return defectuosasPendientes;
    }

    public int getDefectuosasTotal() {
        return defectuosasTotal;
    }

    public void setDefectuosasTotal(int defectuosasTotal) {
        this.defectuosasTotal = defectuosasTotal;
    }

    @Override
    public String toString() {
        return modelo.getNombre() + " " + getColor() + " talla " + talla + " x" + cantidad;
    }
}
