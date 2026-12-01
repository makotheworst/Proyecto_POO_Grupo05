/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;

import clases.Tela;

/**
 *
 * @author Fernanda Quenaya
 */
// Inventario de telas (RF04). El stock se controla en metros.
public class GestionTela {

    private Tela[] telas;
    private int totalTelas;

    public GestionTela() {
        telas = new Tela[50];
        totalTelas = 0;

        //Datos de prueba
        registrar(new Tela("T001", "Jersey Algodon Pima", "negro", 400, 100, 18.50));
        registrar(new Tela("T002", "Jersey Algodon Pima", "blanco", 650, 100, 18.50));
        registrar(new Tela("T003", "Jersey Algodon Pima", "azul marino", 80, 100, 18.50));
        registrar(new Tela("T004", "Pique Algodon", "blanco", 500, 120, 16.00));
        registrar(new Tela("T005", "Pique Algodon", "celeste", 300, 120, 16.00));
        registrar(new Tela("T006", "Denim 12 oz", "azul indigo", 700, 150, 22.00));
        registrar(new Tela("T007", "Denim 12 oz", "negro", 250, 150, 23.00));
        registrar(new Tela("T008", "Polar", "azul marino", 420, 100, 14.00));
        registrar(new Tela("T009", "Drill", "beige", 350, 100, 15.50));
    }

    public Tela buscarPorCodigo(String codigo) {
        for (int i = 0; i < totalTelas; i++) {
            if (telas[i].getCodigo().equalsIgnoreCase(codigo)) {
                return telas[i];
            }
        }
        return null;
    }

    public Tela buscarPorTipoYColor(String tipo, String color) {
        for (int i = 0; i < totalTelas; i++) {
            if (telas[i].getTipo().equalsIgnoreCase(tipo) && telas[i].getColor().equalsIgnoreCase(color)) {
                return telas[i];
            }
        }
        return null;
    }

    public boolean registrar(Tela tela) {
        //Verificar si esta lleno el arreglo
        if (totalTelas == telas.length) {
            return false;
        }

        //Evitar duplicados
        if (buscarPorCodigo(tela.getCodigo()) != null) {
            return false;
        }

        //registrar
        telas[totalTelas] = tela;
        totalTelas++;
        return true;
    }

    // Se cambian los datos del mismo objeto para no perder las referencias de modelos y pedidos
    public boolean actualizar(Tela tela) {
        for (int i = 0; i < totalTelas; i++) {
            if (telas[i].getCodigo().equalsIgnoreCase(tela.getCodigo())) {
                telas[i].setTipo(tela.getTipo());
                telas[i].setColor(tela.getColor());
                telas[i].setMetrosStock(tela.getMetrosStock());
                telas[i].setMetrosMinimo(tela.getMetrosMinimo());
                telas[i].setCostoPorMetro(tela.getCostoPorMetro());
                return true;
            }
        }
        return false;
    }

    public boolean eliminar(String codigo) {
        for (int i = 0; i < totalTelas; i++) {
            if (telas[i].getCodigo().equalsIgnoreCase(codigo)) {

                //correr los demas elementos una posicion a la izquierda
                for (int j = i; j < totalTelas - 1; j++) {
                    telas[j] = telas[j + 1];
                }

                //Limpiamos el ultimo casillero
                telas[totalTelas - 1] = null;
                totalTelas--;
                return true;
            }
        }
        return false;
    }

    // Telas del mismo tipo (son los colores disponibles para un modelo)
    public Tela[] telasDelTipo(String tipo) {
        int cantidad = 0;
        for (int i = 0; i < totalTelas; i++) {
            if (telas[i].getTipo().equalsIgnoreCase(tipo)) {
                cantidad++;
            }
        }
        Tela[] resultado = new Tela[cantidad];
        int contador = 0;
        for (int i = 0; i < totalTelas; i++) {
            if (telas[i].getTipo().equalsIgnoreCase(tipo)) {
                resultado[contador] = telas[i];
                contador++;
            }
        }
        return resultado;
    }

    // Lista de tipos de tela sin repetir (para la consulta de stock RF10)
    public String[] tiposDistintos() {
        String[] temp = new String[totalTelas];
        int cantidad = 0;
        for (int i = 0; i < totalTelas; i++) {
            boolean repetido = false;
            for (int j = 0; j < cantidad; j++) {
                if (temp[j].equalsIgnoreCase(telas[i].getTipo())) {
                    repetido = true;
                }
            }
            if (!repetido) {
                temp[cantidad] = telas[i].getTipo();
                cantidad++;
            }
        }
        String[] resultado = new String[cantidad];
        for (int i = 0; i < cantidad; i++) {
            resultado[i] = temp[i];
        }
        return resultado;
    }

    // Lista de colores sin repetir
    public String[] coloresDistintos() {
        String[] temp = new String[totalTelas];
        int cantidad = 0;
        for (int i = 0; i < totalTelas; i++) {
            boolean repetido = false;
            for (int j = 0; j < cantidad; j++) {
                if (temp[j].equalsIgnoreCase(telas[i].getColor())) {
                    repetido = true;
                }
            }
            if (!repetido) {
                temp[cantidad] = telas[i].getColor();
                cantidad++;
            }
        }
        String[] resultado = new String[cantidad];
        for (int i = 0; i < cantidad; i++) {
            resultado[i] = temp[i];
        }
        return resultado;
    }

    public Tela[] obtenerTelas() {
        return telas;
    }

    public int obtenerTotalTelas() {
        return totalTelas;
    }
}
