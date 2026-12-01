/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author Lenovo
 */
// Clase abstracta de los modelos de prenda (RF02).
// Cada subclase calcula su costo de produccion de forma distinta (polimorfismo).
public abstract class ModeloPrenda {


    private String codigo;
    private String nombre;
    private Tela tela;                  // tela principal
    private double[] consumoPorTalla;   // metros por prenda: S, M, L, XL
    private double tiempoConfeccion;    // minutos por prenda
    private double costoCostura;        // mano de obra por prenda
    private double precioVenta;
    private String estado;
    private InsumoRequerido[] insumos;
    private int totalInsumos;

    public ModeloPrenda(String codigo, String nombre, Tela tela, double[] consumoPorTalla,
            double tiempoConfeccion, double costoCostura, double precioVenta, String estado) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.tela = tela;
        this.consumoPorTalla = consumoPorTalla;
        this.tiempoConfeccion = tiempoConfeccion;
        this.costoCostura = costoCostura;
        this.precioVenta = precioVenta;
        this.estado = estado;
        this.insumos = new InsumoRequerido[5];
        this.totalInsumos = 0;
    }

    // Tipo de prenda: Polo, Jean o Casaca.
    public abstract String getTipo();

    // Polimorfismo: cada tipo de prenda calcula su costo unitario a su manera.
    public abstract double calcularCostoProduccion(String talla);

    // Explica que conceptos suma el costo de la prenda.
    public abstract String describirCosto();

    // Posicion de la talla en el arreglo consumoPorTalla: S=0, M=1, L=2, XL=3.
    public int indiceTalla(String talla) {
        if (talla.equals("S")) {
            return 0;
        } else if (talla.equals("M")) {
            return 1;
        } else if (talla.equals("L")) {
            return 2;
        } else {
            return 3;
        }
    }

    // Metros de tela por prenda en una talla, sin merma.
    public double getConsumo(String talla) {
        return consumoPorTalla[indiceTalla(talla)];
    }

    // Costo de la tela de una prenda incluyendo la merma del corte.
    public double costoTela(String talla) {
        return getConsumo(talla) * (1 + 0.05) * tela.getCostoPorMetro();
    }

    public boolean estaActivo() {
        return "Activo".equals(estado);
    }

    public void agregarInsumo(Insumo insumo, int cantidadPorPrenda) {
        for (int i = 0; i < totalInsumos; i++) {
            if (insumos[i].getInsumo() == insumo) {
                insumos[i].setCantidadPorPrenda(cantidadPorPrenda);
                return;
            }
        }
        if (totalInsumos == insumos.length) {
            InsumoRequerido[] nuevo = new InsumoRequerido[insumos.length * 2];
            for (int i = 0; i < insumos.length; i++) {
                nuevo[i] = insumos[i];
            }
            insumos = nuevo;
        }
        insumos[totalInsumos] = new InsumoRequerido(insumo, cantidadPorPrenda);
        totalInsumos++;
    }

    public void limpiarInsumos() {
        insumos = new InsumoRequerido[5];
        totalInsumos = 0;
    }

    // Cantidad de un insumo que requiere una prenda de este modelo.
    public int cantidadInsumo(Insumo insumo) {
        for (int i = 0; i < totalInsumos; i++) {
            if (insumos[i].getInsumo() == insumo) {
                return insumos[i].getCantidadPorPrenda();
            }
        }
        return 0;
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

    public Tela getTela() {
        return tela;
    }

    public void setTela(Tela tela) {
        this.tela = tela;
    }

    public double[] getConsumoPorTalla() {
        return consumoPorTalla;
    }

    public void setConsumoPorTalla(double[] consumoPorTalla) {
        this.consumoPorTalla = consumoPorTalla;
    }

    public double getTiempoConfeccion() {
        return tiempoConfeccion;
    }

    public void setTiempoConfeccion(double tiempoConfeccion) {
        this.tiempoConfeccion = tiempoConfeccion;
    }

    public double getCostoCostura() {
        return costoCostura;
    }

    public void setCostoCostura(double costoCostura) {
        this.costoCostura = costoCostura;
    }

    public double getPrecioVenta() {
        return precioVenta;
    }

    public void setPrecioVenta(double precioVenta) {
        this.precioVenta = precioVenta;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public InsumoRequerido[] getInsumos() {
        return insumos;
    }

    public int getTotalInsumos() {
        return totalInsumos;
    }

    @Override
    public String toString() {
        return codigo + " - " + nombre + " (" + getTipo() + ")";
    }
}
