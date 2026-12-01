/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;

import clases.ServicioAcabado;

/**
 *
 * @author Fernanda Quenaya
 */
// Servicios de acabado (RF04): estampado, bordado, empaque, etc.
public class GestionServicio {

    private ServicioAcabado[] servicios;
    private int totalServicios;

    public GestionServicio() {
        servicios = new ServicioAcabado[50];
        totalServicios = 0;

        //Datos de prueba
        registrar(new ServicioAcabado("S001", "Estampado serigrafia 1 color", 3.50, 1.40, true));
        registrar(new ServicioAcabado("S002", "Bordado de logo", 5.00, 2.10, true));
        registrar(new ServicioAcabado("S003", "Empaque personalizado", 1.20, 0.50, false));
    }

    public ServicioAcabado buscarPorCodigo(String codigo) {
        for (int i = 0; i < totalServicios; i++) {
            if (servicios[i].getCodigo().equalsIgnoreCase(codigo)) {
                return servicios[i];
            }
        }
        return null;
    }

    public boolean registrar(ServicioAcabado servicio) {
        //Verificar si esta lleno el arreglo
        if (totalServicios == servicios.length) {
            return false;
        }

        //Evitar duplicados
        if (buscarPorCodigo(servicio.getCodigo()) != null) {
            return false;
        }

        //registrar
        servicios[totalServicios] = servicio;
        totalServicios++;
        return true;
    }

    public boolean actualizar(ServicioAcabado servicio) {
        for (int i = 0; i < totalServicios; i++) {
            if (servicios[i].getCodigo().equalsIgnoreCase(servicio.getCodigo())) {
                servicios[i].setNombre(servicio.getNombre());
                servicios[i].setPrecioPorPrenda(servicio.getPrecioPorPrenda());
                servicios[i].setCostoPorPrenda(servicio.getCostoPorPrenda());
                servicios[i].setRequiereAcabado(servicio.isRequiereAcabado());
                return true;
            }
        }
        return false;
    }

    public boolean eliminar(String codigo) {
        for (int i = 0; i < totalServicios; i++) {
            if (servicios[i].getCodigo().equalsIgnoreCase(codigo)) {

                //correr los demas elementos una posicion a la izquierda
                for (int j = i; j < totalServicios - 1; j++) {
                    servicios[j] = servicios[j + 1];
                }

                //Limpiamos el ultimo casillero
                servicios[totalServicios - 1] = null;
                totalServicios--;
                return true;
            }
        }
        return false;
    }

    public ServicioAcabado[] obtenerServicios() {
        return servicios;
    }

    public int obtenerTotalServicios() {
        return totalServicios;
    }
}
