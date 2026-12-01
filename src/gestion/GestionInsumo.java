/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;

import clases.Insumo;

/**
 *
 * @author Fernanda Quenaya
 */
// Inventario de insumos y avios (RF04): botones, cierres, etiquetas, hilo, etc.
public class GestionInsumo {

    private Insumo[] insumos;
    private int totalInsumos;

    public GestionInsumo() {
        insumos = new Insumo[50];
        totalInsumos = 0;

        //Datos de prueba
        registrar(new Insumo("I001", "Botones 2 cm", 3000, 500, 0.15));
        registrar(new Insumo("I002", "Cierres metalicos", 400, 100, 1.20));
        registrar(new Insumo("I003", "Etiquetas tejidas", 2500, 500, 0.10));
        registrar(new Insumo("I004", "Hilo (cono 50 m)", 2500, 300, 0.40));
        registrar(new Insumo("I005", "Broches de presion", 800, 200, 0.25));
        registrar(new Insumo("I006", "Remaches de cobre", 1000, 1200, 0.12));
    }

    public Insumo buscarPorCodigo(String codigo) {
        for (int i = 0; i < totalInsumos; i++) {
            if (insumos[i].getCodigo().equalsIgnoreCase(codigo)) {
                return insumos[i];
            }
        }
        return null;
    }

    public boolean registrar(Insumo insumo) {
        //Verificar si esta lleno el arreglo
        if (totalInsumos == insumos.length) {
            return false;
        }

        //Evitar duplicados
        if (buscarPorCodigo(insumo.getCodigo()) != null) {
            return false;
        }

        //registrar
        insumos[totalInsumos] = insumo;
        totalInsumos++;
        return true;
    }

    public boolean actualizar(Insumo insumo) {
        for (int i = 0; i < totalInsumos; i++) {
            if (insumos[i].getCodigo().equalsIgnoreCase(insumo.getCodigo())) {
                insumos[i].setNombre(insumo.getNombre());
                insumos[i].setStock(insumo.getStock());
                insumos[i].setStockMinimo(insumo.getStockMinimo());
                insumos[i].setCostoUnitario(insumo.getCostoUnitario());
                return true;
            }
        }
        return false;
    }

    public boolean eliminar(String codigo) {
        for (int i = 0; i < totalInsumos; i++) {
            if (insumos[i].getCodigo().equalsIgnoreCase(codigo)) {

                //correr los demas elementos una posicion a la izquierda
                for (int j = i; j < totalInsumos - 1; j++) {
                    insumos[j] = insumos[j + 1];
                }

                //Limpiamos el ultimo casillero
                insumos[totalInsumos - 1] = null;
                totalInsumos--;
                return true;
            }
        }
        return false;
    }

    public Insumo[] obtenerInsumos() {
        return insumos;
    }

    public int obtenerTotalInsumos() {
        return totalInsumos;
    }
}
