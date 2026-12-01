/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;

import clases.ModeloPrenda;
import clases.PaqueteProm;
import clases.ServicioAcabado;

/**
 *
 * @author Fernanda Quenaya
 */
// Paquetes promocionales (RF04): varias prendas + servicios a un precio menor.
public class GestionPaquete {

    private PaqueteProm[] paquetes;
    private int totalPaquetes;

    public GestionPaquete(GestionModelo gestionModelo, GestionServicio gestionServicio) {
        paquetes = new PaqueteProm[50];
        totalPaquetes = 0;

        //Datos de prueba
        ModeloPrenda poloBasico = gestionModelo.buscarPorCodigo("P001");
        ModeloPrenda poloPique = gestionModelo.buscarPorCodigo("P002");
        ModeloPrenda casacaDrill = gestionModelo.buscarPorCodigo("C001");
        ModeloPrenda casacaPolar = gestionModelo.buscarPorCodigo("C002");
        ServicioAcabado bordado = gestionServicio.buscarPorCodigo("S002");
        ServicioAcabado empaque = gestionServicio.buscarPorCodigo("S003");

        registrar(new PaqueteProm("K001", "Uniforme Escolar Completo",
                new ModeloPrenda[]{poloPique, casacaPolar}, new ServicioAcabado[]{bordado}, 129.90));
        registrar(new PaqueteProm("K002", "Kit Corporativo",
                new ModeloPrenda[]{poloBasico, casacaDrill}, new ServicioAcabado[]{bordado, empaque}, 169.90));
    }

    public PaqueteProm buscarPorCodigo(String codigo) {
        for (int i = 0; i < totalPaquetes; i++) {
            if (paquetes[i].getCodigo().equalsIgnoreCase(codigo)) {
                return paquetes[i];
            }
        }
        return null;
    }

    public boolean registrar(PaqueteProm paquete) {
        //Verificar si esta lleno el arreglo
        if (totalPaquetes == paquetes.length) {
            return false;
        }

        //Evitar duplicados
        if (buscarPorCodigo(paquete.getCodigo()) != null) {
            return false;
        }

        //registrar
        paquetes[totalPaquetes] = paquete;
        totalPaquetes++;
        return true;
    }

    public boolean actualizar(PaqueteProm paquete) {
        for (int i = 0; i < totalPaquetes; i++) {
            if (paquetes[i].getCodigo().equalsIgnoreCase(paquete.getCodigo())) {
                paquetes[i].setNombre(paquete.getNombre());
                paquetes[i].setPrendas(paquete.getPrendas());
                paquetes[i].setServicios(paquete.getServicios());
                paquetes[i].setPrecioPromocional(paquete.getPrecioPromocional());
                return true;
            }
        }
        return false;
    }

    public boolean eliminar(String codigo) {
        for (int i = 0; i < totalPaquetes; i++) {
            if (paquetes[i].getCodigo().equalsIgnoreCase(codigo)) {

                //correr los demas elementos una posicion a la izquierda
                for (int j = i; j < totalPaquetes - 1; j++) {
                    paquetes[j] = paquetes[j + 1];
                }

                //Limpiamos el ultimo casillero
                paquetes[totalPaquetes - 1] = null;
                totalPaquetes--;
                return true;
            }
        }
        return false;
    }

    public boolean usaModelo(ModeloPrenda modelo) {
        for (int i = 0; i < totalPaquetes; i++) {
            if (paquetes[i].contieneModelo(modelo)) {
                return true;
            }
        }
        return false;
    }

    public boolean usaServicio(ServicioAcabado servicio) {
        for (int i = 0; i < totalPaquetes; i++) {
            if (paquetes[i].contieneServicio(servicio)) {
                return true;
            }
        }
        return false;
    }

    // Cuando se modifica un modelo, los paquetes pasan a usar el objeto nuevo
    public void reemplazarModelo(ModeloPrenda anterior, ModeloPrenda nuevo) {
        for (int i = 0; i < totalPaquetes; i++) {
            ModeloPrenda[] prendas = paquetes[i].getPrendas();
            for (int j = 0; j < prendas.length; j++) {
                if (prendas[j] == anterior) {
                    prendas[j] = nuevo;
                }
            }
        }
    }

    public PaqueteProm[] obtenerPaquetes() {
        return paquetes;
    }

    public int obtenerTotalPaquetes() {
        return totalPaquetes;
    }
}
