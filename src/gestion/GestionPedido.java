/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;

import clases.Boleta;
import clases.Cliente;
import clases.Comprobante;
import clases.DetallePedido;
import clases.EjecutivoVentas;
import clases.Empleado;
import clases.Factura;
import clases.Insumo;
import clases.ItemPaquete;
import clases.JefeProduccion;
import clases.ModeloPrenda;
import clases.PaqueteProm;
import clases.Pedido;
import clases.ServicioAcabado;
import clases.Tela;
import java.time.LocalDate;
import clases.EstadoPedido;

/**
 *
 * @author Marcelo Milla
 */
// Registro de pedidos con sus validaciones (RF05), cambios de estado (RF06)
// y emision de comprobantes (RF07). Todo se guarda en arreglos de objetos.
public class GestionPedido {

    private Pedido[] pedidos;
    private int totalPedidos;
    private Comprobante[] comprobantes;
    private int totalComprobantes;

    // Se necesitan para revisar el stock de tela e insumos
    private GestionTela gestionTela;
    private GestionInsumo gestionInsumo;

    // Mensaje del ultimo error (por ejemplo, por que se rechazo un pedido)
    private String mensaje;

    public GestionPedido(GestionCliente gestionCliente, GestionEmpleado gestionEmpleado,
            GestionTela gestionTela, GestionInsumo gestionInsumo, GestionModelo gestionModelo,
            GestionServicio gestionServicio, GestionPaquete gestionPaquete) {
        pedidos = new Pedido[50];
        totalPedidos = 0;
        comprobantes = new Comprobante[50];
        totalComprobantes = 0;
        mensaje = "";
        this.gestionTela = gestionTela;
        this.gestionInsumo = gestionInsumo;

        //Datos de prueba: pedidos en todas las etapas
        EjecutivoVentas luis = (EjecutivoVentas) gestionEmpleado.buscarPorUsuario("ventas");
        EjecutivoVentas carla = (EjecutivoVentas) gestionEmpleado.buscarPorUsuario("ventas2");
        JefeProduccion jorge = (JefeProduccion) gestionEmpleado.buscarPorUsuario("produccion");
        JefeProduccion ana = (JefeProduccion) gestionEmpleado.buscarPorUsuario("produccion2");

        Cliente maria = gestionCliente.buscarPorDocumento("45678912");
        Cliente boutique = gestionCliente.buscarPorDocumento("10456789123");
        Cliente norte = gestionCliente.buscarPorDocumento("20601234567");
        Cliente laModa = gestionCliente.buscarPorDocumento("20555666777");
        Cliente colegio = gestionCliente.buscarPorDocumento("20123456789");
        Cliente constructora = gestionCliente.buscarPorDocumento("20987654321");

        ModeloPrenda poloBasico = gestionModelo.buscarPorCodigo("P001");
        ModeloPrenda poloPique = gestionModelo.buscarPorCodigo("P002");
        ModeloPrenda jeanClasico = gestionModelo.buscarPorCodigo("J001");
        ModeloPrenda casacaPolar = gestionModelo.buscarPorCodigo("C002");

        Tela jerseyNegro = gestionTela.buscarPorCodigo("T001");
        Tela jerseyBlanco = gestionTela.buscarPorCodigo("T002");
        Tela piqueBlanco = gestionTela.buscarPorCodigo("T004");
        Tela piqueCeleste = gestionTela.buscarPorCodigo("T005");
        Tela denimAzul = gestionTela.buscarPorCodigo("T006");
        Tela denimNegro = gestionTela.buscarPorCodigo("T007");
        Tela polarAzul = gestionTela.buscarPorCodigo("T008");

        ServicioAcabado estampado = gestionServicio.buscarPorCodigo("S001");
        ServicioAcabado bordado = gestionServicio.buscarPorCodigo("S002");
        ServicioAcabado empaque = gestionServicio.buscarPorCodigo("S003");
        PaqueteProm uniforme = gestionPaquete.buscarPorCodigo("K001");
        PaqueteProm kit = gestionPaquete.buscarPorCodigo("K002");

        LocalDate hoy = LocalDate.now();

        Pedido p1 = nuevoPedidoPrueba(1, hoy.minusDays(40), hoy.minusDays(20), norte, luis);
        p1.agregarDetalle(new DetallePedido(poloBasico, jerseyNegro, "M", 120));
        p1.agregarDetalle(new DetallePedido(poloBasico, jerseyNegro, "L", 100));
        p1.agregarServicio(empaque);
        avanzarHasta(p1, "LISTO_DESPACHO", luis, jorge, hoy.minusDays(40));
        entregarPrueba(p1, new Factura(1, hoy.minusDays(22), p1, norte.getDocumento(), norte.getNombre()), luis);

        Pedido p2 = nuevoPedidoPrueba(2, hoy.minusDays(35), hoy.minusDays(15), colegio, carla);
        p2.agregarDetalle(new DetallePedido(poloPique, piqueBlanco, "S", 40));
        p2.agregarServicio(bordado);
        p2.agregarPaquete(new ItemPaquete(uniforme, 60, "M"));
        p2.getDetalles()[0].registrarDefectuosas(5);
        p2.getDetalles()[0].aprobarReproceso();
        avanzarHasta(p2, "LISTO_DESPACHO", carla, ana, hoy.minusDays(35));
        entregarPrueba(p2, new Factura(2, hoy.minusDays(13), p2, colegio.getDocumento(), colegio.getNombre()), carla);

        Pedido p3 = nuevoPedidoPrueba(3, hoy.minusDays(25), hoy.minusDays(8), maria, luis);
        p3.agregarDetalle(new DetallePedido(jeanClasico, denimAzul, "M", 30));
        p3.agregarDetalle(new DetallePedido(jeanClasico, denimAzul, "L", 30));
        avanzarHasta(p3, "LISTO_DESPACHO", luis, jorge, hoy.minusDays(25));
        entregarPrueba(p3, new Boleta(1, hoy.minusDays(9), p3), luis);

        Pedido p4 = nuevoPedidoPrueba(4, hoy.minusDays(18), hoy.plusDays(3), laModa, carla);
        p4.agregarDetalle(new DetallePedido(jeanClasico, denimNegro, "M", 80));
        p4.agregarDetalle(new DetallePedido(jeanClasico, denimNegro, "L", 70));
        avanzarHasta(p4, "LISTO_DESPACHO", carla, jorge, hoy.minusDays(18));

        Pedido p5 = nuevoPedidoPrueba(5, hoy.minusDays(14), hoy.plusDays(6), constructora, luis);
        p5.agregarPaquete(new ItemPaquete(kit, 50, "L"));
        avanzarHasta(p5, "CONTROL_CALIDAD", luis, ana, hoy.minusDays(14));

        Pedido p6 = nuevoPedidoPrueba(6, hoy.minusDays(10), hoy.plusDays(10), boutique, carla);
        p6.agregarDetalle(new DetallePedido(poloBasico, jerseyNegro, "S", 30));
        p6.agregarDetalle(new DetallePedido(poloBasico, jerseyNegro, "M", 30));
        p6.agregarServicio(estampado);
        avanzarHasta(p6, "EN_CONFECCION", carla, jorge, hoy.minusDays(10));

        Pedido p7 = nuevoPedidoPrueba(7, hoy.minusDays(6), hoy.plusDays(14), norte, luis);
        p7.agregarDetalle(new DetallePedido(casacaPolar, polarAzul, "M", 100));
        p7.agregarDetalle(new DetallePedido(casacaPolar, polarAzul, "L", 100));
        avanzarHasta(p7, "EN_CORTE", luis, ana, hoy.minusDays(6));

        Pedido p8 = nuevoPedidoPrueba(8, hoy.minusDays(3), hoy.plusDays(18), colegio, carla);
        p8.agregarDetalle(new DetallePedido(poloPique, piqueCeleste, "M", 120));
        p8.agregarServicio(bordado);
        avanzarHasta(p8, "CONFIRMADO", carla, null, hoy.minusDays(3));

        Pedido p9 = nuevoPedidoPrueba(9, hoy.minusDays(1), hoy.plusDays(20), laModa, luis);
        p9.agregarDetalle(new DetallePedido(jeanClasico, denimAzul, "S", 60));
        p9.agregarDetalle(new DetallePedido(jeanClasico, denimAzul, "XL", 40));
        agregarPedido(p9);

        Pedido p10 = nuevoPedidoPrueba(10, hoy.minusDays(12), hoy.plusDays(5), maria, carla);
        p10.agregarDetalle(new DetallePedido(poloBasico, jerseyBlanco, "M", 50));
        avanzarHasta(p10, "CONFIRMADO", carla, null, hoy.minusDays(12));
        p10.setAdelantoDevuelto(true);
        p10.cambiarEstado(EstadoPedido.CANCELADO, carla.getNombreCompleto(),
                "Cancelado antes del corte: se devuelve el adelanto. Motivo: el cliente cambio de diseño",
                hoy.minusDays(10));
    }

    // ---------- Metodos para los datos de prueba ----------
    private Pedido nuevoPedidoPrueba(int numero, LocalDate fecha, LocalDate entrega,
            Cliente cliente, EjecutivoVentas ejecutivo) {
        Pedido p = new Pedido(numero, fecha, entrega, cliente, ejecutivo);
        p.iniciarHistorial(ejecutivo.getNombreCompleto(), fecha);
        return p;
    }

    // Avanza un pedido de prueba por las etapas, con fechas en el pasado
    private void avanzarHasta(Pedido p, String destino, EjecutivoVentas ejecutivo,
            JefeProduccion jefe, LocalDate inicio) {
        agregarPedido(p);
        String[] etapas = {"CONFIRMADO", "EN_CORTE", "EN_CONFECCION",
            "EN_ACABADO", "CONTROL_CALIDAD", "LISTO_DESPACHO"};
        for (int i = 0; i < etapas.length; i++) {
            String etapa = etapas[i];
            if (!etapa.equalsIgnoreCase("EN_ACABADO") || p.incluyeAcabado()) {
                LocalDate dia = inicio.plusDays(i + 1);
                if (etapa.equalsIgnoreCase("CONFIRMADO")) {
                    p.setAdelanto(Math.round(p.adelantoRequerido() * 100) / 100.0);
                    p.cambiarEstado(EstadoPedido.valueOf(etapa), ejecutivo.getNombreCompleto(), "Adelanto pagado", dia);
                } else {
                    if (etapa.equalsIgnoreCase("EN_CORTE")) {
                        p.setJefeProduccion(jefe);
                        p.setMaterialDescontado(true);
                    }
                    p.cambiarEstado(EstadoPedido.valueOf(etapa), jefe.getNombreCompleto(), "Avance de produccion", dia);
                }
                if (etapa.equalsIgnoreCase(destino)) {
                    return;
                }
            }
        }
    }

    private void entregarPrueba(Pedido p, Comprobante c, EjecutivoVentas ejecutivo) {
        agregarComprobante(c);
        p.setComprobante(c);
        p.setFechaDespacho(c.getFecha());
        p.cambiarEstado(EstadoPedido.ENTREGADO, ejecutivo.getNombreCompleto(),
                c.getTipo() + " " + c.getNumeroCompleto(), c.getFecha());
    }

    // ---------- Arreglos ----------
    private boolean agregarPedido(Pedido p) {
        if (totalPedidos == pedidos.length) {
            return false;
        }
        pedidos[totalPedidos] = p;
        totalPedidos++;
        return true;
    }

    private void agregarComprobante(Comprobante c) {
        if (totalComprobantes < comprobantes.length) {
            comprobantes[totalComprobantes] = c;
            totalComprobantes++;
        }
    }

    // ---------- Numeros correlativos ----------
    public int siguienteNumero() {
        int mayor = 0;
        for (int i = 0; i < totalPedidos; i++) {
            if (pedidos[i].getNumero() > mayor) {
                mayor = pedidos[i].getNumero();
            }
        }
        return mayor + 1;
    }

    public int siguienteNumeroComprobante(String tipo) {
        int mayor = 0;
        for (int i = 0; i < totalComprobantes; i++) {
            if (comprobantes[i].getTipo().equalsIgnoreCase(tipo) && comprobantes[i].getNumero() > mayor) {
                mayor = comprobantes[i].getNumero();
            }
        }
        return mayor + 1;
    }

    // ==================================================================
    // RF05 - Validacion y registro del pedido
    // ==================================================================
    // Devuelve true si el pedido se puede fabricar. Si no, guarda en
    // "mensaje" la causa exacta del rechazo.
    public boolean validar(Pedido p) {
        LocalDate hoy = LocalDate.now();

        // Modelos descontinuados no pueden incluirse en nuevos pedidos (RF02)
        for (int i = 0; i < p.getTotalDetalles(); i++) {
            if (!p.getDetalles()[i].getModelo().estaActivo()) {
                mensaje = "El modelo " + p.getDetalles()[i].getModelo().getNombre()
                        + " esta Descontinuado y no puede incluirse en nuevos pedidos.";
                return false;
            }
        }
        for (int i = 0; i < p.getTotalPaquetes(); i++) {
            if (!p.getPaquetes()[i].getPaquete().estaDisponible()) {
                mensaje = "El paquete " + p.getPaquetes()[i].getPaquete().getNombre()
                        + " incluye un modelo Descontinuado.";
                return false;
            }
        }

        // (d) minimo de 50 prendas y entrega de al menos 7 dias
        if (p.totalPrendas() < 50) {
            mensaje = "El pedido tiene " + p.totalPrendas() + " prendas. El minimo es 50 prendas por pedido (faltan "
                    + (50 - p.totalPrendas()) + ").";
            return false;
        }
        if ((int) (p.getFechaEntrega().toEpochDay() - hoy.toEpochDay()) < 7) {
            mensaje = "La fecha de entrega debe ser al menos 7 dias despues de hoy (minimo "
                    + hoy.plusDays(7) + ").";
            return false;
        }

        // (a) tela suficiente: consumo por talla x cantidad + 5% de merma
        String faltantes = "";
        for (int i = 0; i < gestionTela.obtenerTotalTelas(); i++) {
            Tela t = gestionTela.obtenerTelas()[i];
            double requerido = p.metrosRequeridos(t);
            if (requerido > 0) {
                double disponible = t.getMetrosStock() - metrosComprometidos(t, p);
                if (requerido > disponible + 0.0001) {
                    if (disponible < 0) {
                        disponible = 0;
                    }
                    faltantes += "Faltan " + Math.round((requerido - disponible) * 100) / 100.0 + " m de "
                            + t.getDescripcion() + " (requiere " + Math.round(requerido * 100) / 100.0
                            + " m con 5% de merma; disponible " + Math.round(disponible * 100) / 100.0 + " m).\n";
                }
            }
        }

        // (b) stock de insumos
        for (int i = 0; i < gestionInsumo.obtenerTotalInsumos(); i++) {
            Insumo ins = gestionInsumo.obtenerInsumos()[i];
            int requerido = p.unidadesRequeridas(ins);
            if (requerido > 0) {
                int disponible = ins.getStock() - unidadesComprometidas(ins, p);
                if (requerido > disponible) {
                    if (disponible < 0) {
                        disponible = 0;
                    }
                    faltantes += "Faltan " + (requerido - disponible) + " unidades de "
                            + ins.getNombre() + " (requiere " + requerido + "; disponible "
                            + disponible + ").\n";
                }
            }
        }
        if (!faltantes.equalsIgnoreCase("")) {
            mensaje = faltantes.trim();
            return false;
        }

        // (c) capacidad de la planta: 150 prendas por dia habil
        int diasHabiles = diasHabiles(hoy, p.getFechaEntrega());
        int capacidad = 150 * diasHabiles;
        int comprometidas = prendasComprometidas(p.getFechaEntrega(), p);
        int libre = capacidad - comprometidas;
        if (p.totalPrendas() > libre) {
            if (libre < 0) {
                libre = 0;
            }
            mensaje = "La planta no puede cumplir la fecha " + p.getFechaEntrega()
                    + ": capacidad 150 prendas/dia x " + diasHabiles + " dias habiles = "
                    + capacidad + " prendas, menos " + comprometidas + " ya comprometidas = "
                    + libre + " disponibles. El pedido requiere " + p.totalPrendas() + " prendas.";
            return false;
        }
        mensaje = "";
        return true;
    }

    // Metros de una tela reservados por pedidos que aun no pasan por corte
    public double metrosComprometidos(Tela tela, Pedido excluir) {
        double metros = 0;
        for (int i = 0; i < totalPedidos; i++) {
            if (pedidos[i] != excluir && pedidos[i].antesDelCorte()) {
                metros += pedidos[i].metrosRequeridos(tela);
            }
        }
        return metros;
    }

    public int unidadesComprometidas(Insumo insumo, Pedido excluir) {
        int unidades = 0;
        for (int i = 0; i < totalPedidos; i++) {
            if (pedidos[i] != excluir && pedidos[i].antesDelCorte()) {
                unidades += pedidos[i].unidadesRequeridas(insumo);
            }
        }
        return unidades;
    }

    // Prendas de pedidos en produccion que se entregan hasta la fecha indicada
    public int prendasComprometidas(LocalDate hasta, Pedido excluir) {
        int prendas = 0;
        for (int i = 0; i < totalPedidos; i++) {
            Pedido p = pedidos[i];
            if (p != excluir && !p.estaCerrado() && !p.getEstado().equals(EstadoPedido.LISTO_DESPACHO)
                    && !p.getFechaEntrega().isAfter(hasta)) {
                prendas += p.totalPrendas();
            }
        }
        return prendas;
    }

    public boolean registrar(Pedido p, Empleado usuario) {
        //Verificar si esta lleno el arreglo
        if (totalPedidos == pedidos.length) {
            mensaje = "Ya no hay espacio para mas pedidos.";
            return false;
        }

        //Validar tela, insumos, capacidad, minimo y plazo
        if (!validar(p)) {
            return false;
        }

        //registrar
        p.iniciarHistorial(usuario.getNombreCompleto(), LocalDate.now());
        pedidos[totalPedidos] = p;
        totalPedidos++;
        return true;
    }

    // ==================================================================
    // RF06 - Cambios de estado (la ventana revisa antes el estado actual)
    // ==================================================================
    // Confirmacion: el Ejecutivo registra el adelanto del 50%
    public void confirmar(Pedido p, double monto, Empleado usuario) {
        p.setAdelanto(monto);
        p.cambiarEstado(EstadoPedido.CONFIRMADO, usuario.getNombreCompleto(),
                "Adelanto pagado: " + "S/ " + Math.round(monto * 100) / 100.0);
    }

    // Corte: se descuentan la tela y los insumos del inventario
    public boolean iniciarCorte(Pedido p, JefeProduccion jefe) {
        // Se vuelve a verificar el stock real antes de descontar
        for (int i = 0; i < gestionTela.obtenerTotalTelas(); i++) {
            Tela t = gestionTela.obtenerTelas()[i];
            double req = p.metrosRequeridos(t);
            if (req > 0 && !t.hayStock(req)) {
                mensaje = "Faltan " + Math.round((req - t.getMetrosStock()) * 100) / 100.0
                        + " m de " + t.getDescripcion() + " para iniciar el corte.";
                return false;
            }
        }
        for (int i = 0; i < gestionInsumo.obtenerTotalInsumos(); i++) {
            Insumo ins = gestionInsumo.obtenerInsumos()[i];
            int req = p.unidadesRequeridas(ins);
            if (req > 0 && !ins.hayStock(req)) {
                mensaje = "Faltan " + (req - ins.getStock()) + " unidades de "
                        + ins.getNombre() + " para iniciar el corte.";
                return false;
            }
        }

        //Descontamos
        for (int i = 0; i < gestionTela.obtenerTotalTelas(); i++) {
            Tela t = gestionTela.obtenerTelas()[i];
            double req = p.metrosRequeridos(t);
            if (req > 0) {
                t.descontar(req);
            }
        }
        for (int i = 0; i < gestionInsumo.obtenerTotalInsumos(); i++) {
            Insumo ins = gestionInsumo.obtenerInsumos()[i];
            int req = p.unidadesRequeridas(ins);
            if (req > 0) {
                ins.descontar(req);
            }
        }
        p.setMaterialDescontado(true);
        p.setJefeProduccion(jefe);
        p.cambiarEstado(EstadoPedido.EN_CORTE, jefe.getNombreCompleto(),
                "Tela e insumos descontados del inventario");
        return true;
    }

    public void iniciarConfeccion(Pedido p, JefeProduccion jefe) {
        p.cambiarEstado(EstadoPedido.EN_CONFECCION, jefe.getNombreCompleto(), "Inicio de confeccion");
    }

    // Si el pedido tiene estampado o bordado pasa a acabado, si no a control de calidad
    public void terminarConfeccion(Pedido p, JefeProduccion jefe) {
        if (p.incluyeAcabado()) {
            p.cambiarEstado(EstadoPedido.EN_ACABADO, jefe.getNombreCompleto(), "Pasa a estampado / bordado");
        } else {
            p.cambiarEstado(EstadoPedido.CONTROL_CALIDAD, jefe.getNombreCompleto(), "Confeccion terminada");
        }
    }

    public void terminarAcabado(Pedido p, JefeProduccion jefe) {
        p.cambiarEstado(EstadoPedido.CONTROL_CALIDAD, jefe.getNombreCompleto(), "Acabado terminado");
    }

    // Control de calidad: recibe las defectuosas de cada linea (primero los
    // detalles y luego los paquetes). Si hay defectuosas el pedido vuelve a
    // confeccion; si todas estan bien pasa a Listo para Despacho.
    public void registrarControlCalidad(Pedido p, int[] defectuosas, JefeProduccion jefe) {
        int totalDefectuosas = 0;
        String resumen = "";
        for (int i = 0; i < defectuosas.length; i++) {
            if (i < p.getTotalDetalles()) {
                DetallePedido d = p.getDetalles()[i];
                d.registrarDefectuosas(defectuosas[i]);
                if (defectuosas[i] > 0) {
                    resumen += " " + d.getTalla() + ":" + defectuosas[i];
                }
            } else {
                ItemPaquete item = p.getPaquetes()[i - p.getTotalDetalles()];
                item.registrarDefectuosas(defectuosas[i]);
                if (defectuosas[i] > 0) {
                    resumen += " " + item.getTalla() + "(paq):" + defectuosas[i];
                }
            }
            totalDefectuosas += defectuosas[i];
        }
        if (totalDefectuosas == 0) {
            p.cambiarEstado(EstadoPedido.LISTO_DESPACHO, jefe.getNombreCompleto(),
                    "Control de calidad aprobado: todas las prendas conformes");
        } else {
            for (int i = 0; i < p.getTotalDetalles(); i++) {
                p.getDetalles()[i].aprobarReproceso();
            }
            for (int i = 0; i < p.getTotalPaquetes(); i++) {
                p.getPaquetes()[i].aprobarReproceso();
            }
            p.cambiarEstado(EstadoPedido.EN_CONFECCION, jefe.getNombreCompleto(),
                    totalDefectuosas + " prendas defectuosas vuelven a confeccion (por talla:" + resumen + ")");
        }
    }

    // ==================================================================
    // RF06 / RF07 - Despacho y cancelacion
    // ==================================================================
    // Emite la boleta o factura y entrega el pedido
    public Comprobante despachar(Pedido p, String tipo, String ruc, String razonSocial, Empleado usuario) {
        LocalDate hoy = LocalDate.now();
        Comprobante c;
        if (tipo.equalsIgnoreCase("Factura")) {
            c = new Factura(siguienteNumeroComprobante("Factura"), hoy, p, ruc, razonSocial);
        } else {
            c = new Boleta(siguienteNumeroComprobante("Boleta"), hoy, p);
        }
        agregarComprobante(c);
        p.setComprobante(c);
        p.setFechaDespacho(hoy);
        p.cambiarEstado(EstadoPedido.ENTREGADO, usuario.getNombreCompleto(),
                c.getTipo() + " " + c.getNumeroCompleto() + " - saldo cobrado " + "S/ " + Math.round(c.getSaldo() * 100) / 100.0);
        return c;
    }

    // Cancela el pedido y devuelve el texto de lo que paso con el adelanto.
    // Si aun no hubo corte se devuelve el adelanto; si ya hubo corte, se retiene.
    public String cancelar(Pedido p, Empleado usuario, String motivo) {
        String resultado;
        if (p.antesDelCorte()) {
            if (p.getAdelanto() > 0) {
                p.setAdelantoDevuelto(true);
                resultado = "Cancelado antes del corte: se devuelve el adelanto de " + "S/ " + Math.round(p.getAdelanto() * 100) / 100.0 + ".";
            } else {
                resultado = "Cancelado antes del corte: no habia adelanto pagado.";
            }
        } else {
            resultado = "Cancelado despues del corte: el adelanto de " + "S/ " + Math.round(p.getAdelanto() * 100) / 100.0
                    + " queda retenido.";
        }
        if (!motivo.trim().equalsIgnoreCase("")) {
            resultado = resultado + " Motivo: " + motivo.trim();
        }
        p.cambiarEstado(EstadoPedido.CANCELADO, usuario.getNombreCompleto(), resultado);
        return resultado;
    }

    // ==================================================================
    // Consultas
    // ==================================================================
    public Pedido buscarPorNumero(int numero) {
        for (int i = 0; i < totalPedidos; i++) {
            if (pedidos[i].getNumero() == numero) {
                return pedidos[i];
            }
        }
        return null;
    }

    // Pedidos que estan en alguno de los estados indicados
    public Pedido[] pedidosEnEstados(String[] estados) {
        int cantidad = 0;
        for (int i = 0; i < totalPedidos; i++) {
            for (int j = 0; j < estados.length; j++) {
                if (pedidos[i].getEstado().name().equalsIgnoreCase(estados[j])) {
                    cantidad++;
                }
            }
        }
        Pedido[] resultado = new Pedido[cantidad];
        int contador = 0;
        for (int i = 0; i < totalPedidos; i++) {
            for (int j = 0; j < estados.length; j++) {
                if (pedidos[i].getEstado().name().equalsIgnoreCase(estados[j])) {
                    resultado[contador] = pedidos[i];
                    contador++;
                }
            }
        }
        return resultado;
    }

    public boolean tienePedidos(Cliente cliente) {
        for (int i = 0; i < totalPedidos; i++) {
            if (pedidos[i].getCliente() == cliente) {
                return true;
            }
        }
        return false;
    }

    public boolean usaModelo(ModeloPrenda modelo) {
        for (int i = 0; i < totalPedidos; i++) {
            for (int j = 0; j < pedidos[i].getTotalDetalles(); j++) {
                if (pedidos[i].getDetalles()[j].getModelo() == modelo) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean usaTela(Tela tela) {
        for (int i = 0; i < totalPedidos; i++) {
            for (int j = 0; j < pedidos[i].getTotalDetalles(); j++) {
                if (pedidos[i].getDetalles()[j].getTela() == tela) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean usaServicio(ServicioAcabado servicio) {
        for (int i = 0; i < totalPedidos; i++) {
            for (int j = 0; j < pedidos[i].getTotalServicios(); j++) {
                if (pedidos[i].getServicios()[j] == servicio) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean usaPaquete(PaqueteProm paquete) {
        for (int i = 0; i < totalPedidos; i++) {
            for (int j = 0; j < pedidos[i].getTotalPaquetes(); j++) {
                if (pedidos[i].getPaquetes()[j].getPaquete() == paquete) {
                    return true;
                }
            }
        }
        return false;
    }

    public String getMensaje() {
        return mensaje;
    }

    public Pedido[] obtenerPedidos() {
        return pedidos;
    }

    public int obtenerTotalPedidos() {
        return totalPedidos;
    }

    public Comprobante[] obtenerComprobantes() {
        return comprobantes;
    }

    public int obtenerTotalComprobantes() {
        return totalComprobantes;
    }

    //cuenta los dias de lunes a sabado (domingo no se trabaja)
    public int diasHabiles(LocalDate desde, LocalDate hasta) {
        int dias = 0;
        LocalDate dia = desde.plusDays(1);
        while (!dia.isAfter(hasta)) {
            if (dia.getDayOfWeek().getValue() != 7) {
                dias++;
            }
            dia = dia.plusDays(1);
        }
        return dias;
    }
}
