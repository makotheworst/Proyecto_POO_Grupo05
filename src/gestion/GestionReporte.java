/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;

import java.time.LocalDate;
import clases.DetallePedido;
import clases.Empleado;
import clases.EstadoPedido;
import clases.Insumo;
import clases.ItemPaquete;
import clases.ModeloPrenda;
import clases.Pedido;
import clases.Tela;
import clases.TablaReporte;

/**
 *
 * @author Gabriel Galvez
 */
// Reportes gerenciales calculados a partir de los arreglos de objetos (RF08).
public class GestionReporte {

    private GestionPedido gestionPedido;
    private GestionEmpleado gestionEmpleado;
    private GestionTela gestionTela;
    private GestionInsumo gestionInsumo;

    public GestionReporte(GestionPedido gestionPedido, GestionEmpleado gestionEmpleado,
            GestionTela gestionTela, GestionInsumo gestionInsumo) {
        this.gestionPedido = gestionPedido;
        this.gestionEmpleado = gestionEmpleado;
        this.gestionTela = gestionTela;
        this.gestionInsumo = gestionInsumo;
    }

    // Reporte 1: prendas producidas por modelo, talla y color en un rango de fechas.
    public TablaReporte produccion(LocalDate desde, LocalDate hasta) {
        int capacidad = 50;
        String[] claves = new String[capacidad];
        String[] modelos = new String[capacidad];
        String[] tipos = new String[capacidad];
        String[] tallas = new String[capacidad];
        String[] colores = new String[capacidad];
        int[] cantidades = new int[capacidad];
        int grupos = 0;

        Pedido[] lista = gestionPedido.obtenerPedidos();
        for (int i = 0; i < gestionPedido.obtenerTotalPedidos(); i++) {
            Pedido p = lista[i];
            if (!p.getEstado().equals(EstadoPedido.CANCELADO) && !p.getFecha().isBefore(desde) && !p.getFecha().isAfter(hasta)) {
                int lineas = p.getTotalDetalles();
                for (int j = 0; j < lineas + contarPrendasPaquetes(p); j++) {
                    ModeloPrenda m;
                    String talla;
                    String color;
                    int cantidad;
                    if (j < lineas) {
                        DetallePedido d = p.getDetalles()[j];
                        m = d.getModelo();
                        talla = d.getTalla();
                        color = d.getColor();
                        cantidad = d.getCantidad();
                    } else {
                        int[] pos = ubicarPrendaPaquete(p, j - lineas);
                        ItemPaquete item = p.getPaquetes()[pos[0]];
                        m = item.getPaquete().getPrendas()[pos[1]];
                        talla = item.getTalla();
                        color = m.getTela().getColor();
                        cantidad = item.getCantidad();
                    }
                    String clave = m.getCodigo() + "|" + talla + "|" + color;
                    int g = -1;
                    for (int k = 0; k < grupos; k++) {
                        if (claves[k].equalsIgnoreCase(clave)) {
                            g = k;
                            break;
                        }
                    }
                    if (g == -1) {
                        if (grupos == capacidad) {
                            break;
                        }
                        g = grupos++;
                        claves[g] = clave;
                        modelos[g] = m.getNombre();
                        tipos[g] = m.getTipo();
                        tallas[g] = talla;
                        colores[g] = color;
                    }
                    cantidades[g] += cantidad;
                }
            }
        }
        TablaReporte tabla = new TablaReporte(new String[]{"Modelo", "Tipo", "Talla", "Color", "Prendas"}, grupos + 1);
        int total = 0;
        for (int g = 0; g < grupos; g++) {
            tabla.agregarFila(new Object[]{modelos[g], tipos[g], tallas[g], colores[g], cantidades[g]});
            total += cantidades[g];
        }
        tabla.agregarFila(new Object[]{"TOTAL", "", "", "", total});
        return tabla;
    }

    private int contarPrendasPaquetes(Pedido p) {
        int n = 0;
        for (int i = 0; i < p.getTotalPaquetes(); i++) {
            n += p.getPaquetes()[i].getPaquete().getPrendas().length;
        }
        return n;
    }

    // Devuelve {indice del item, indice de la prenda dentro del paquete}.
    private int[] ubicarPrendaPaquete(Pedido p, int indice) {
        for (int i = 0; i < p.getTotalPaquetes(); i++) {
            int n = p.getPaquetes()[i].getPaquete().getPrendas().length;
            if (indice < n) {
                return new int[]{i, indice};
            }
            indice -= n;
        }
        return new int[]{0, 0};
    }

    // Reporte 2a: consumo de tela, merma y defectuosas por pedido.
    public TablaReporte consumoPorPedido() {
        TablaReporte tabla = new TablaReporte(new String[]{"Pedido", "Cliente", "Estado", "Prendas",
            "Tela (m)", "Merma 5% (m)", "Total tela (m)", "Defectuosas", "% Defect."}, gestionPedido.obtenerTotalPedidos() + 1);
        Pedido[] lista = gestionPedido.obtenerPedidos();
        double tBase = 0, tMerma = 0;
        int tPrendas = 0, tDef = 0;
        for (int i = 0; i < gestionPedido.obtenerTotalPedidos(); i++) {
            Pedido p = lista[i];
            if (!p.getEstado().equals(EstadoPedido.CANCELADO)) {
                double base = p.consumoBaseTotal();
                double merma = base * 0.05;
                int def = p.totalDefectuosas();
                tabla.agregarFila(new Object[]{p.getNumero(), p.getCliente().getNombre(), p.getEstado(),
                    p.totalPrendas(), "" + Math.round(base * 100) / 100.0, "" + Math.round(merma * 100) / 100.0,
                    "" + Math.round((base + merma) * 100) / 100.0, def,
                    "" + Math.round((100.0 * def / p.totalPrendas()) * 100) / 100.0 + "%"});
                tBase += base;
                tMerma += merma;
                tPrendas += p.totalPrendas();
                tDef += def;
            }
        }
        tabla.agregarFila(new Object[]{"TOTAL", "", "", tPrendas, "" + Math.round(tBase * 100) / 100.0,
            "" + Math.round(tMerma * 100) / 100.0, "" + Math.round((tBase + tMerma) * 100) / 100.0, tDef,
            porcentaje(tDef, tPrendas)});
        return tabla;
    }

    // Reporte 2b: telas e insumos por debajo del stock minimo.
    public TablaReporte stockMinimo() {
        TablaReporte tabla = new TablaReporte(new String[]{"Clase", "Codigo", "Descripcion", "Stock",
            "Minimo", "Faltante para el minimo"}, gestionTela.obtenerTotalTelas() + gestionInsumo.obtenerTotalInsumos() + 1);
        int cantidad = 0;
        Tela[] t = gestionTela.obtenerTelas();
        for (int i = 0; i < gestionTela.obtenerTotalTelas(); i++) {
            if (t[i].estaBajoMinimo()) {
                tabla.agregarFila(new Object[]{"Tela", t[i].getCodigo(), t[i].getDescripcion(),
                    "" + Math.round((t[i].getMetrosStock()) * 100) / 100.0 + " m", "" + Math.round((t[i].getMetrosMinimo()) * 100) / 100.0 + " m",
                    "" + Math.round((t[i].getMetrosMinimo() - t[i].getMetrosStock()) * 100) / 100.0 + " m"});
                cantidad++;
            }
        }
        Insumo[] ins = gestionInsumo.obtenerInsumos();
        for (int i = 0; i < gestionInsumo.obtenerTotalInsumos(); i++) {
            if (ins[i].estaBajoMinimo()) {
                tabla.agregarFila(new Object[]{"Insumo", ins[i].getCodigo(), ins[i].getNombre(),
                    ins[i].getStock() + " und", ins[i].getStockMinimo() + " und",
                    (ins[i].getStockMinimo() - ins[i].getStock()) + " und"});
                cantidad++;
            }
        }
        tabla.agregarFila(new Object[]{"TOTAL", cantidad + " items", "", "", "", ""});
        return tabla;
    }

    // Reporte 3a: pedidos vendidos por cada ejecutivo de ventas.
    public TablaReporte productividadEjecutivos() {
        TablaReporte tabla = new TablaReporte(new String[]{"Ejecutivo de Ventas", "Pedidos vendidos",
            "Prendas", "Monto vendido (con IGV)"}, gestionEmpleado.obtenerTotalEmpleados() + 1);
        Empleado[] lista = gestionEmpleado.obtenerEmpleados();
        int tPed = 0, tPren = 0;
        double tMonto = 0;
        for (int i = 0; i < gestionEmpleado.obtenerTotalEmpleados(); i++) {
            if (lista[i].getRol().equalsIgnoreCase("Ejecutivo de Ventas")) {
                int ped = 0, pren = 0;
                double monto = 0;
                Pedido[] ps = gestionPedido.obtenerPedidos();
                for (int j = 0; j < gestionPedido.obtenerTotalPedidos(); j++) {
                    if (ps[j].getEjecutivo() == lista[i] && !ps[j].getEstado().equals(EstadoPedido.CANCELADO)) {
                        ped++;
                        pren += ps[j].totalPrendas();
                        monto += ps[j].calcularTotal();
                    }
                }
                tabla.agregarFila(new Object[]{lista[i].getNombreCompleto(), ped, pren, "S/ " + Math.round(monto * 100) / 100.0});
                tPed += ped;
                tPren += pren;
                tMonto += monto;
            }
        }
        tabla.agregarFila(new Object[]{"TOTAL", tPed, tPren, "S/ " + Math.round(tMonto * 100) / 100.0});
        return tabla;
    }

    // Reporte 3b: pedidos entregados a tiempo por cada jefe de produccion.
    public TablaReporte productividadJefes() {
        TablaReporte tabla = new TablaReporte(new String[]{"Jefe de Produccion", "Pedidos entregados",
            "Entregados a tiempo", "Con retraso", "% a tiempo"}, gestionEmpleado.obtenerTotalEmpleados() + 1);
        Empleado[] lista = gestionEmpleado.obtenerEmpleados();
        int tEnt = 0, tTiempo = 0;
        for (int i = 0; i < gestionEmpleado.obtenerTotalEmpleados(); i++) {
            if (lista[i].getRol().equalsIgnoreCase("Jefe de Produccion")) {
                int ent = 0, aTiempo = 0;
                Pedido[] ps = gestionPedido.obtenerPedidos();
                for (int j = 0; j < gestionPedido.obtenerTotalPedidos(); j++) {
                    if (ps[j].getJefeProduccion() == lista[i] && ps[j].getEstado().equals(EstadoPedido.ENTREGADO)) {
                        ent++;
                        if (ps[j].entregadoATiempo()) {
                            aTiempo++;
                        }
                    }
                }
                tabla.agregarFila(new Object[]{lista[i].getNombreCompleto(), ent, aTiempo, ent - aTiempo,
                    porcentaje(aTiempo, ent)});
                tEnt += ent;
                tTiempo += aTiempo;
            }
        }
        tabla.agregarFila(new Object[]{"TOTAL", tEnt, tTiempo, tEnt - tTiempo,
            porcentaje(tTiempo, tEnt)});
        return tabla;
    }

    // Reporte 4: ingresos (sin IGV) y margen de los pedidos entregados en el rango,
    // desglosado por tipo de prenda, servicios de acabado y paquetes.
    public TablaReporte ingresosYMargen(LocalDate desde, LocalDate hasta) {
        String[] categorias = {"Polo", "Jean", "Casaca", "Servicios de acabado", "Paquetes promocionales"};
        double[] ingresos = new double[categorias.length];
        double[] costos = new double[categorias.length];
        int[] unidades = new int[categorias.length];

        Pedido[] ps = gestionPedido.obtenerPedidos();
        for (int i = 0; i < gestionPedido.obtenerTotalPedidos(); i++) {
            Pedido p = ps[i];
            if (p.getEstado().equals(EstadoPedido.ENTREGADO) && !p.getFechaDespacho().isBefore(desde) && !p.getFechaDespacho().isAfter(hasta)) {
                // El descuento del cliente se reparte en proporcion al subtotal de cada linea
                double factor = 1;
                if (p.subtotalPrendas() > 0) {
                    factor = 1 - p.descuento() / p.subtotalPrendas();
                }
                for (int j = 0; j < p.getTotalDetalles(); j++) {
                    DetallePedido d = p.getDetalles()[j];
                    int c = indiceCategoria(categorias, d.getModelo().getTipo());
                    ingresos[c] += d.subtotal() * factor;
                    costos[c] += d.costoProduccion();
                    unidades[c] += d.getCantidad();
                }
                ingresos[3] += p.subtotalServicios();
                costos[3] += p.costoServicios();
                unidades[3] += p.prendasDeDetalle() * p.getTotalServicios();
                for (int j = 0; j < p.getTotalPaquetes(); j++) {
                    ItemPaquete it = p.getPaquetes()[j];
                    ingresos[4] += it.subtotal();
                    costos[4] += it.costoProduccion();
                    unidades[4] += it.getCantidad();
                }
            }
        }
        TablaReporte tabla = new TablaReporte(new String[]{"Concepto", "Unidades", "Ingreso (sin IGV)",
            "Costo de produccion", "Margen", "Margen %"}, categorias.length + 1);
        double tIng = 0, tCos = 0;
        for (int c = 0; c < categorias.length; c++) {
            double margen = ingresos[c] - costos[c];
            tabla.agregarFila(new Object[]{categorias[c], unidades[c], "S/ " + Math.round((ingresos[c]) * 100) / 100.0,
                "S/ " + Math.round((costos[c]) * 100) / 100.0, "S/ " + Math.round(margen * 100) / 100.0,
                porcentaje(margen, ingresos[c])});
            tIng += ingresos[c];
            tCos += costos[c];
        }
        tabla.agregarFila(new Object[]{"TOTAL", "", "S/ " + Math.round(tIng * 100) / 100.0, "S/ " + Math.round(tCos * 100) / 100.0,
            "S/ " + Math.round((tIng - tCos) * 100) / 100.0, porcentaje(tIng - tCos, tIng)});
        return tabla;
    }

    private int indiceCategoria(String[] categorias, String tipo) {
        for (int i = 0; i < categorias.length; i++) {
            if (categorias[i].equalsIgnoreCase(tipo)) {
                return i;
            }
        }
        return 0;
    }

    String porcentaje(double parte, double total) {
        if (total == 0) {
            return "-";
        }
        return Math.round(parte / total * 10000) / 100.0 + "%";
    }
}
