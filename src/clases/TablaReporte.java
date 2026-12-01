/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author Lenovo
 */
// Resultado de un reporte: nombres de columnas y filas, listo para un JTable.
public class TablaReporte {

    private String[] columnas;
    private Object[][] filas;
    private int totalFilas;

    public TablaReporte(String[] columnas, int capacidad) {
        this.columnas = columnas;
        this.filas = new Object[capacidad + 1][];
        this.totalFilas = 0;
    }

    public void agregarFila(Object[] fila) {
        if (totalFilas == filas.length) {
            Object[][] nuevo = new Object[filas.length * 2][];
            for (int i = 0; i < filas.length; i++) {
                nuevo[i] = filas[i];
            }
            filas = nuevo;
        }
        filas[totalFilas] = fila;
        totalFilas++;
    }

    public String[] getColumnas() {
        return columnas;
    }

    // Devuelve las filas usadas
    public Object[][] getFilas() {
        Object[][] resultado = new Object[totalFilas][];
        for (int i = 0; i < totalFilas; i++) {
            resultado[i] = filas[i];
        }
        return resultado;
    }

    public int getTotalFilas() {
        return totalFilas;
    }
}
