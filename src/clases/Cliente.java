/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author Asus
 */

// Clase abstracta de cliente.
public abstract class Cliente {

    private String documento;
    private String nombre;
    private String telefono;
    private String correo;
    private String direccion;

    public Cliente(String documento, String nombre, String telefono, String correo, String direccion) {
        this.documento = documento;
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
    }

    public abstract String getTipo();

    // Calcula el descuento sobre el subtotal de prendas.
    // parametros subtotal de las prendas del pedido, cantidad total de prendas y conLogo true si el pedido lleva estampado o bordado de logo.
    public abstract double calcularDescuento(double subtotal, int cantidad, boolean conLogo);

    // String que explica la regla de descuento del tipo de cliente.
    public abstract String describirDescuento();

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    @Override
    public String toString() {
        return documento + " - " + nombre;
    }
}
