/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author Lenovo
 */
// Añade modelos y servicios que ya existen
public class PaqueteProm {

    private String codigo;
    private String nombre;
    private ModeloPrenda[] prendas;
    private ServicioAcabado[] servicios;
    private double precioPromocional;   // precio por paquete

    public PaqueteProm(String codigo, String nombre, ModeloPrenda[] prendas,
            ServicioAcabado[] servicios, double precioPromocional) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.prendas = prendas;
        this.servicios = servicios;
        this.precioPromocional = precioPromocional;
    }

    // Costo de produccion de un paquete en una talla
    public double calcularCosto(String talla) {
        double costo = 0;
        for (int i = 0; i < prendas.length; i++) {
            costo += prendas[i].calcularCostoProduccion(talla);
            for (int j = 0; j < servicios.length; j++) {
                costo += servicios[j].getCostoPorPrenda();
            }
        }
        return costo;
    }

    // Lo que costaría comprarlo por separado
    public double precioRegular() {
        double precio = 0;
        for (int i = 0; i < prendas.length; i++) {
            precio += prendas[i].getPrecioVenta();
            for (int j = 0; j < servicios.length; j++) {
                precio += servicios[j].getPrecioPorPrenda();
            }
        }
        return precio;
    }

    public boolean requiereAcabado() {
        for (int i = 0; i < servicios.length; i++) {
            if (servicios[i].isRequiereAcabado()) {
                return true;
            }
        }
        return false;
    }

    public boolean contieneModelo(ModeloPrenda modelo) {
        for (int i = 0; i < prendas.length; i++) {
            if (prendas[i] == modelo) {
                return true;
            }
        }
        return false;
    }

    public boolean contieneServicio(ServicioAcabado servicio) {
        for (int i = 0; i < servicios.length; i++) {
            if (servicios[i] == servicio) {
                return true;
            }
        }
        return false;
    }

    public boolean estaDisponible() {
        for (int i = 0; i < prendas.length; i++) {
            if (!prendas[i].estaActivo()) {
                return false;
            }
        }
        return true;
    }

    public String listarPrendas() {
        String texto = "";
        for (int i = 0; i < prendas.length; i++) {
            if (i > 0) {
                texto += ", ";
            }
            texto += prendas[i].getNombre();
        }
        return texto;
    }

    public String listarServicios() {
        String texto = "";
        for (int i = 0; i < servicios.length; i++) {
            if (i > 0) {
                texto += ", ";
            }
            texto += servicios[i].getNombre();
        }
        if (texto.isEmpty()) {
            return "-";
        }
        return texto;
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

    public ModeloPrenda[] getPrendas() {
        return prendas;
    }

    public void setPrendas(ModeloPrenda[] prendas) {
        this.prendas = prendas;
    }

    public ServicioAcabado[] getServicios() {
        return servicios;
    }

    public void setServicios(ServicioAcabado[] servicios) {
        this.servicios = servicios;
    }

    public double getPrecioPromocional() {
        return precioPromocional;
    }

    public void setPrecioPromocional(double precioPromocional) {
        this.precioPromocional = precioPromocional;
    }

    @Override
    public String toString() {
        return codigo + " - " + nombre;
    }
}
