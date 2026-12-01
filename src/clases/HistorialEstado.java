/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

import java.time.LocalDate;


/**
 *
 * @author Asus
 */

public class HistorialEstado {


    private EstadoPedido estado;
    private LocalDate fecha;
    private String usuario;
    private String observacion;

    public HistorialEstado(EstadoPedido estado, LocalDate fecha, String usuario, String observacion) {
        this.estado = estado;
        this.fecha = fecha;
        this.usuario = usuario;
        this.observacion = observacion;
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public String getFechaTexto() {
        return "" + fecha;
    }

    public String getUsuario() {
        return usuario;
    }

    public String getObservacion() {
        return observacion;
    }

}
