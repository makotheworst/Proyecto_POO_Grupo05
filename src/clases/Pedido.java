/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

import java.time.LocalDate;
import interfaces.Facturable;


/**
 *
 * @author Marcelo Milla
 */
// Pedido de produccion (RF05, RF06, RF07).
// Compone sus detalles, sus paquetes y su historial en arreglos de objetos.
public class Pedido implements Facturable {


    private int numero;
    private LocalDate fecha;
    private LocalDate fechaEntrega;
    private LocalDate fechaDespacho;
    private Cliente cliente;
    private EjecutivoVentas ejecutivo;
    private JefeProduccion jefeProduccion;
    private EstadoPedido estado;
    private double adelanto;
    private boolean adelantoDevuelto;
    private boolean materialDescontado;

    private DetallePedido[] detalles = new DetallePedido[5];
    private int totalDetalles = 0;
    private ServicioAcabado[] servicios = new ServicioAcabado[5];
    private int totalServicios = 0;
    private ItemPaquete[] paquetes = new ItemPaquete[5];
    private int totalPaquetes = 0;
    private HistorialEstado[] historial = new HistorialEstado[10];
    private int totalHistorial = 0;

    private Comprobante comprobante;

    public Pedido(int numero, LocalDate fecha, LocalDate fechaEntrega, Cliente cliente,
            EjecutivoVentas ejecutivo) {
        this.numero = numero;
        this.fecha = fecha;
        this.fechaEntrega = fechaEntrega;
        this.cliente = cliente;
        this.ejecutivo = ejecutivo;
        this.estado = EstadoPedido.REGISTRADO;
    }

    // ------------------------------------------------------------------
    // Arreglos internos (se agrandan copiando a un arreglo mas grande)
    // ------------------------------------------------------------------
    public void agregarDetalle(DetallePedido detalle) {
        if (totalDetalles == detalles.length) {
            DetallePedido[] nuevo = new DetallePedido[detalles.length * 2];
            for (int i = 0; i < detalles.length; i++) {
                nuevo[i] = detalles[i];
            }
            detalles = nuevo;
        }
        detalles[totalDetalles] = detalle;
        totalDetalles++;
    }

    public void agregarServicio(ServicioAcabado servicio) {
        for (int i = 0; i < totalServicios; i++) {
            if (servicios[i] == servicio) {
                return;
            }
        }
        if (totalServicios == servicios.length) {
            ServicioAcabado[] nuevo = new ServicioAcabado[servicios.length * 2];
            for (int i = 0; i < servicios.length; i++) {
                nuevo[i] = servicios[i];
            }
            servicios = nuevo;
        }
        servicios[totalServicios] = servicio;
        totalServicios++;
    }

    public void agregarPaquete(ItemPaquete item) {
        if (totalPaquetes == paquetes.length) {
            ItemPaquete[] nuevo = new ItemPaquete[paquetes.length * 2];
            for (int i = 0; i < paquetes.length; i++) {
                nuevo[i] = paquetes[i];
            }
            paquetes = nuevo;
        }
        paquetes[totalPaquetes] = item;
        totalPaquetes++;
    }

    private void agregarHistorial(HistorialEstado registro) {
        if (totalHistorial == historial.length) {
            HistorialEstado[] nuevo = new HistorialEstado[historial.length * 2];
            for (int i = 0; i < historial.length; i++) {
                nuevo[i] = historial[i];
            }
            historial = nuevo;
        }
        historial[totalHistorial] = registro;
        totalHistorial++;
    }

    // ------------------------------------------------------------------
    // Estados (RF06)
    // ------------------------------------------------------------------
    // Nombre del jefe de produccion, o "-" si aun no se asigna.
    public String getNombreJefe() {
        if (jefeProduccion == null) {
            return "-";
        }
        return jefeProduccion.getNombreCompleto();
    }

    // Un pedido Entregado o Cancelado ya no puede modificarse.
    public boolean estaCerrado() {
        return estado == EstadoPedido.ENTREGADO || estado == EstadoPedido.CANCELADO;
    }

    // true si todavia no se corto la tela (la materia prima sigue comprometida).
    public boolean antesDelCorte() {
        return estado == EstadoPedido.REGISTRADO || estado == EstadoPedido.CONFIRMADO;
    }

    public void cambiarEstado(EstadoPedido nuevo, String usuario, String observacion) {
        cambiarEstado(nuevo, usuario, observacion, LocalDate.now());
    }

    public void cambiarEstado(EstadoPedido nuevo, String usuario, String observacion, LocalDate fecha) {
        // Un pedido Entregado o Cancelado ya no cambia de estado
        if (estaCerrado()) {
            return;
        }
        this.estado = nuevo;
        agregarHistorial(new HistorialEstado(nuevo, fecha, usuario, observacion));
    }

    // Registra el estado inicial sin validar (lo usa el registro del pedido).
    public void iniciarHistorial(String usuario, LocalDate fecha) {
        agregarHistorial(new HistorialEstado(estado, fecha, usuario, "Pedido registrado"));
    }

    public LocalDate fechaDelEstado(EstadoPedido estadoBuscado) {
        for (int i = totalHistorial - 1; i >= 0; i--) {
            if (historial[i].getEstado() == estadoBuscado) {
                return historial[i].getFecha();
            }
        }
        return null;
    }

    // El pedido pasa por "En Acabado" si incluye estampado o bordado.
    public boolean incluyeAcabado() {
        for (int i = 0; i < totalServicios; i++) {
            if (servicios[i].isRequiereAcabado()) {
                return true;
            }
        }
        for (int i = 0; i < totalPaquetes; i++) {
            if (paquetes[i].getPaquete().requiereAcabado()) {
                return true;
            }
        }
        return false;
    }

    public boolean entregadoATiempo() {
        return estado == EstadoPedido.ENTREGADO && fechaDespacho != null
                && !fechaDespacho.isAfter(fechaEntrega);
    }

    // ------------------------------------------------------------------
    // Cantidades y materia prima (RF05)
    // ------------------------------------------------------------------
    public int prendasDeDetalle() {
        int total = 0;
        for (int i = 0; i < totalDetalles; i++) {
            total += detalles[i].getCantidad();
        }
        return total;
    }

    public int prendasDePaquetes() {
        int total = 0;
        for (int i = 0; i < totalPaquetes; i++) {
            total += paquetes[i].totalPrendas();
        }
        return total;
    }

    public int totalPrendas() {
        return prendasDeDetalle() + prendasDePaquetes();
    }

    public int totalDefectuosasPendientes() {
        int total = 0;
        for (int i = 0; i < totalDetalles; i++) {
            total += detalles[i].getDefectuosasPendientes();
        }
        for (int i = 0; i < totalPaquetes; i++) {
            total += paquetes[i].getDefectuosasPendientes();
        }
        return total;
    }

    public int totalDefectuosas() {
        int total = 0;
        for (int i = 0; i < totalDetalles; i++) {
            total += detalles[i].getDefectuosasTotal();
        }
        for (int i = 0; i < totalPaquetes; i++) {
            total += paquetes[i].getDefectuosasTotal();
        }
        return total;
    }

    // Metros de una tela (con 5% de merma) que necesita el pedido.
    public double metrosRequeridos(Tela tela) {
        double metros = 0;
        for (int i = 0; i < totalDetalles; i++) {
            if (detalles[i].getTela() == tela) {
                metros += detalles[i].consumoTela();
            }
        }
        for (int i = 0; i < totalPaquetes; i++) {
            metros += paquetes[i].metrosDeTela(tela);
        }
        return metros;
    }

    public double consumoBaseTotal() {
        double metros = 0;
        for (int i = 0; i < totalDetalles; i++) {
            metros += detalles[i].consumoBase();
        }
        for (int i = 0; i < totalPaquetes; i++) {
            ModeloPrenda[] prendas = paquetes[i].getPaquete().getPrendas();
            for (int j = 0; j < prendas.length; j++) {
                metros += prendas[j].getConsumo(paquetes[i].getTalla()) * paquetes[i].getCantidad();
            }
        }
        return metros;
    }

    // Unidades de un insumo que necesita el pedido.
    public int unidadesRequeridas(Insumo insumo) {
        int unidades = 0;
        for (int i = 0; i < totalDetalles; i++) {
            unidades += detalles[i].getModelo().cantidadInsumo(insumo) * detalles[i].getCantidad();
        }
        for (int i = 0; i < totalPaquetes; i++) {
            unidades += paquetes[i].unidadesDeInsumo(insumo);
        }
        return unidades;
    }

    // ------------------------------------------------------------------
    // Cuenta (RF07) - implementa Facturable
    // ------------------------------------------------------------------
    public double subtotalPrendas() {
        double total = 0;
        for (int i = 0; i < totalDetalles; i++) {
            total += detalles[i].subtotal();
        }
        return total;
    }

    // Polimorfismo: el cliente decide su propio descuento.
    public double descuento() {
        return cliente.calcularDescuento(subtotalPrendas(), totalPrendas(), incluyeAcabado());
    }

    // Los servicios se cobran por cada prenda suelta del pedido.
    public double subtotalServicios() {
        double total = 0;
        for (int i = 0; i < totalServicios; i++) {
            total += servicios[i].getPrecioPorPrenda() * prendasDeDetalle();
        }
        return total;
    }

    public double subtotalPaquetes() {
        double total = 0;
        for (int i = 0; i < totalPaquetes; i++) {
            total += paquetes[i].subtotal();
        }
        return total;
    }

    @Override
    public double calcularSubtotal() {
        return subtotalPrendas() - descuento() + subtotalServicios() + subtotalPaquetes();
    }

    @Override
    public double calcularIGV() {
        return calcularSubtotal() * 0.18;
    }

    @Override
    public double calcularTotal() {
        return calcularSubtotal() + calcularIGV();
    }

    public double adelantoRequerido() {
        return calcularTotal() * 0.50;
    }

    public double saldo() {
        return calcularTotal() - adelanto;
    }

    public double costoServicios() {
        double total = 0;
        for (int i = 0; i < totalServicios; i++) {
            total += servicios[i].getCostoPorPrenda() * prendasDeDetalle();
        }
        return total;
    }

    public double costoProduccion() {
        double total = costoServicios();
        for (int i = 0; i < totalDetalles; i++) {
            total += detalles[i].costoProduccion();
        }
        for (int i = 0; i < totalPaquetes; i++) {
            total += paquetes[i].costoProduccion();
        }
        return total;
    }

    // ------------------------------------------------------------------
    // Getters y setters
    // ------------------------------------------------------------------
    public int getNumero() {
        return numero;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public LocalDate getFechaEntrega() {
        return fechaEntrega;
    }

    public LocalDate getFechaDespacho() {
        return fechaDespacho;
    }

    public void setFechaDespacho(LocalDate fechaDespacho) {
        this.fechaDespacho = fechaDespacho;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public EjecutivoVentas getEjecutivo() {
        return ejecutivo;
    }

    public JefeProduccion getJefeProduccion() {
        return jefeProduccion;
    }

    public void setJefeProduccion(JefeProduccion jefeProduccion) {
        this.jefeProduccion = jefeProduccion;
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public double getAdelanto() {
        return adelanto;
    }

    public void setAdelanto(double adelanto) {
        this.adelanto = adelanto;
    }

    public boolean isAdelantoDevuelto() {
        return adelantoDevuelto;
    }

    public void setAdelantoDevuelto(boolean adelantoDevuelto) {
        this.adelantoDevuelto = adelantoDevuelto;
    }

    public boolean isMaterialDescontado() {
        return materialDescontado;
    }

    public void setMaterialDescontado(boolean materialDescontado) {
        this.materialDescontado = materialDescontado;
    }

    public DetallePedido[] getDetalles() {
        return detalles;
    }

    public int getTotalDetalles() {
        return totalDetalles;
    }

    public ServicioAcabado[] getServicios() {
        return servicios;
    }

    public int getTotalServicios() {
        return totalServicios;
    }

    public ItemPaquete[] getPaquetes() {
        return paquetes;
    }

    public int getTotalPaquetes() {
        return totalPaquetes;
    }

    public HistorialEstado[] getHistorial() {
        return historial;
    }

    public int getTotalHistorial() {
        return totalHistorial;
    }

    public Comprobante getComprobante() {
        return comprobante;
    }

    public void setComprobante(Comprobante comprobante) {
        this.comprobante = comprobante;
    }

    // Texto con el detalle del pedido y su historial de estados (RF06).
    public String describir() {
        String texto = "PEDIDO N° " + numero + "   Estado: " + estado + "\n";
        texto += "Cliente: " + cliente.getNombre() + " (" + cliente.getTipo() + ")\n";
        texto += "Fecha: " + fecha + "   Entrega solicitada: " + fechaEntrega;
        if (fechaDespacho != null) {
            texto += "   Despacho: " + fechaDespacho;
            if (entregadoATiempo()) {
                texto += " (a tiempo)";
            } else {
                texto += " (con retraso)";
            }
        }
        texto += "\nEjecutivo: " + ejecutivo.getNombreCompleto();
        texto += "   Jefe de produccion: " + getNombreJefe();
        texto += "\n\nLINEAS:\n";
        for (int i = 0; i < totalDetalles; i++) {
            DetallePedido d = detalles[i];
            texto += "  " + (i + 1) + ". " + d.getModelo().getNombre() + " - " + d.getColor()
                    + " - talla " + d.getTalla() + " x " + d.getCantidad()
                    + "   tela " + Math.round(d.consumoTela() * 100) / 100.0 + " m   defectuosas " + d.getDefectuosasTotal() + "\n";
        }
        for (int i = 0; i < totalPaquetes; i++) {
            ItemPaquete it = paquetes[i];
            texto += "  " + (totalDetalles + i + 1) + ". Paquete " + it.getPaquete().getNombre()
                    + " - talla " + it.getTalla() + " x " + it.getCantidad()
                    + " (" + it.totalPrendas() + " prendas)   defectuosas " + it.getDefectuosasTotal() + "\n";
        }
        for (int i = 0; i < totalServicios; i++) {
            texto += "  + Servicio: " + servicios[i].getNombre() + "\n";
        }
        texto += "\nTotal: " + "S/ " + Math.round(calcularTotal() * 100) / 100.0 + "   Adelanto: " + "S/ " + Math.round(adelanto * 100) / 100.0;
        if (adelantoDevuelto) {
            texto += " (devuelto)";
        }
        texto += "   Saldo: " + "S/ " + Math.round(saldo() * 100) / 100.0 + "\n";
        texto += "\nHISTORIAL DE ESTADOS:\n";
        for (int i = 0; i < totalHistorial; i++) {
            texto += "  " + historial[i].getFechaTexto() + "  " + historial[i].getEstado() + "  "
                    + historial[i].getUsuario() + "  " + historial[i].getObservacion() + "\n";
        }
        return texto;
    }

    @Override
    public String toString() {
        return "Pedido N° " + numero + " - " + cliente.getNombre();
    }
}
