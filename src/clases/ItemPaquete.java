/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author Asus
 */
// detalles del paquete promocional
public class ItemPaquete {

    private PaqueteProm paquete;
    private int cantidad;
    private String talla;
    private double precioUnitario;
    private int defectuosasPendientes;
    private int defectuosasTotal;

    public ItemPaquete(PaqueteProm paquete, int cantidad, String talla) {
        this.paquete = paquete;
        this.cantidad = cantidad;
        this.talla = talla;
        this.precioUnitario = paquete.getPrecioPromocional();
    }

    //metodos creador por y para la clase
    public int totalPrendas() {
        return paquete.getPrendas().length * cantidad;
    }

    public double subtotal() {
        return precioUnitario * cantidad;
    }

    public double costoProduccion() {
        return paquete.calcularCosto(talla) * cantidad;
    }

    // Metros de tela (incluyendo merma)
    public double metrosDeTela(Tela tela) {
        double metros = 0;
        ModeloPrenda[] prendas = paquete.getPrendas();
        for (int i = 0; i < prendas.length; i++) {
            if (prendas[i].getTela() == tela) {
                metros += prendas[i].getConsumo(talla) * cantidad * (1 + 0.05);
            }
        }
        return metros;
    }

    public int unidadesDeInsumo(Insumo insumo) {
        int unidades = 0;
        ModeloPrenda[] prendas = paquete.getPrendas();
        for (int i = 0; i < prendas.length; i++) {
            unidades += prendas[i].cantidadInsumo(insumo) * cantidad;
        }
        return unidades;
    }

    public void registrarDefectuosas(int cantidadDefectuosas) {
        this.defectuosasPendientes = cantidadDefectuosas;
        this.defectuosasTotal += cantidadDefectuosas;
    }

    public void aprobarReproceso() {
        this.defectuosasPendientes = 0;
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

    public PaqueteProm getPaquete() {
        return paquete;
    }

    public int getCantidad() {
        return cantidad;
    }

    public String getTalla() {
        return talla;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    @Override
    public String toString() {
        return paquete.getNombre() + " talla " + talla + " x" + cantidad;
    }
}
