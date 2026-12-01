/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

import java.time.LocalDate;
import interfaces.Facturable;

/**
 *
 * @author Lenovo
 */
// Comprobante de pago emitido al terminar un pedido
public abstract class Comprobante implements Facturable {

    private int numero;
    private LocalDate fecha;
    private Pedido pedido;
    private double subtotal;
    private double igv;
    private double total;
    private double adelanto;
    private double saldo;

    public Comprobante(int numero, LocalDate fecha, Pedido pedido) {
        this.numero = numero;
        this.fecha = fecha;
        this.pedido = pedido;
        // Los montos no se utilizan cuando se emite
        this.subtotal = pedido.calcularSubtotal();
        this.igv = pedido.calcularIGV();
        this.total = pedido.calcularTotal();
        this.adelanto = pedido.getAdelanto();
        this.saldo = total - adelanto;
    }

    public abstract String getTipo();

    // B001 para Boletas y F001 para Facturas
    public abstract String getSerie();

    public abstract String datosCliente();

    // Numero de serie
    public String getNumeroCompleto() {
        String texto = "" + numero;
        while (texto.length() < 6) {
            texto = "0" + texto;
        }
        return getSerie() + "-" + texto;
    }

    public String emitir() {
        String linea = "------------------------------------------------------------\n";
        String texto = "        CONFECCIONES GAMARRA S.A.C. - RUC 20512345678\n";
        texto += "        Jr. Gamarra 1050, La Victoria, Lima\n";
        texto += linea;
        texto += getTipo().toUpperCase() + " ELECTRONICA  " + getNumeroCompleto() + "\n";
        texto += "Fecha de emision: " + fecha + "\n";
        texto += datosCliente();
        texto += "Pedido N°: " + pedido.getNumero() + "\n";
        texto += linea;
        texto += "PRENDAS\n";
        DetallePedido[] detalles = pedido.getDetalles();
        for (int i = 0; i < pedido.getTotalDetalles(); i++) {
            DetallePedido d = detalles[i];
            texto += "  " + d.getModelo().getNombre() + " " + d.getColor() + " " + d.getTalla() + ":  "
                    + d.getCantidad() + " x " + Math.round(d.getPrecioUnitario() * 100) / 100.0
                    + " = " + Math.round(d.subtotal() * 100) / 100.0 + "\n";
        }
        double descuento = pedido.descuento();
        if (descuento > 0) {
            texto += "  Descuento cliente " + pedido.getCliente().getTipo() + ":  -" + Math.round(descuento * 100) / 100.0 + "\n";
            texto += "    (" + pedido.getCliente().describirDescuento() + ")\n";
        }
        if (pedido.getTotalServicios() > 0) {
            texto += "SERVICIOS DE ACABADO\n";
            ServicioAcabado[] servicios = pedido.getServicios();
            for (int i = 0; i < pedido.getTotalServicios(); i++) {
                ServicioAcabado s = servicios[i];
                texto += "  " + s.getNombre() + ":  " + pedido.prendasDeDetalle() + " x "
                        + Math.round(s.getPrecioPorPrenda() * 100) / 100.0 + " = "
                        + Math.round((s.getPrecioPorPrenda() * pedido.prendasDeDetalle()) * 100) / 100.0 + "\n";
            }
        }
        if (pedido.getTotalPaquetes() > 0) {
            texto += "PAQUETES PROMOCIONALES\n";
            ItemPaquete[] paquetes = pedido.getPaquetes();
            for (int i = 0; i < pedido.getTotalPaquetes(); i++) {
                ItemPaquete p = paquetes[i];
                texto += "  " + p.getPaquete().getNombre() + " " + p.getTalla() + ":  " + p.getCantidad() + " x "
                        + Math.round(p.getPrecioUnitario() * 100) / 100.0 + " = " + Math.round(p.subtotal() * 100) / 100.0 + "\n";
            }
        }
        texto += linea;
        texto += "  SUBTOTAL (Op. gravada):  " + Math.round(subtotal * 100) / 100.0 + "\n";
        texto += "  IGV 18%:  " + Math.round(igv * 100) / 100.0 + "\n";
        texto += "  TOTAL:  " + Math.round(total * 100) / 100.0 + "\n";
        texto += "  Adelanto pagado (50%):  -" + Math.round(adelanto * 100) / 100.0 + "\n";
        texto += "  SALDO A PAGAR:  " + Math.round(saldo * 100) / 100.0 + "\n";
        texto += linea;
        texto += "Son: " + "S/ " + Math.round(saldo * 100) / 100.0 + " por cancelar al despacho.\n";
        return texto;
    }

    @Override
    public double calcularSubtotal() {
        return subtotal;
    }

    @Override
    public double calcularIGV() {
        return igv;
    }

    @Override
    public double calcularTotal() {
        return total;
    }

    public int getNumero() {
        return numero;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public double getAdelanto() {
        return adelanto;
    }

    public double getSaldo() {
        return saldo;
    }

}
