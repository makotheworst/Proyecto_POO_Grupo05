/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;

import clases.Casaca;
import clases.Insumo;
import clases.Jean;
import clases.ModeloPrenda;
import clases.Polo;
import clases.Tela;

/**
 *
 * @author Fernanda Quenaya
 */
// Gestion de modelos de prendas (RF02).
// El arreglo es de tipo ModeloPrenda pero guarda objetos Polo, Jean y Casaca.
public class GestionModelo {

    private ModeloPrenda[] modelos;
    private int totalModelos;

    // Recibe las telas e insumos porque cada modelo usa una tela y varios insumos
    public GestionModelo(GestionTela gestionTela, GestionInsumo gestionInsumo) {
        modelos = new ModeloPrenda[50];
        totalModelos = 0;

        //Datos de prueba
        Insumo botones = gestionInsumo.buscarPorCodigo("I001");
        Insumo cierres = gestionInsumo.buscarPorCodigo("I002");
        Insumo etiquetas = gestionInsumo.buscarPorCodigo("I003");
        Insumo hilo = gestionInsumo.buscarPorCodigo("I004");
        Insumo broches = gestionInsumo.buscarPorCodigo("I005");
        Insumo remaches = gestionInsumo.buscarPorCodigo("I006");

        Tela jerseyNegro = gestionTela.buscarPorCodigo("T001");
        Tela jerseyBlanco = gestionTela.buscarPorCodigo("T002");
        Tela piqueBlanco = gestionTela.buscarPorCodigo("T004");
        Tela denimAzul = gestionTela.buscarPorCodigo("T006");
        Tela polarAzul = gestionTela.buscarPorCodigo("T008");
        Tela drillBeige = gestionTela.buscarPorCodigo("T009");

        Polo poloBasico = new Polo("P001", "Polo Basico Cuello Redondo", jerseyNegro,
                new double[]{0.55, 0.60, 0.65, 0.72}, 18, 4.50, 29.90, "Activo");
        poloBasico.agregarInsumo(etiquetas, 1);
        poloBasico.agregarInsumo(hilo, 1);
        registrar(poloBasico);

        Polo poloPique = new Polo("P002", "Polo Pique Escolar", piqueBlanco,
                new double[]{0.60, 0.65, 0.70, 0.78}, 22, 5.50, 34.90, "Activo");
        poloPique.agregarInsumo(botones, 3);
        poloPique.agregarInsumo(etiquetas, 1);
        poloPique.agregarInsumo(hilo, 1);
        registrar(poloPique);

        Polo poloRetro = new Polo("P003", "Polo Manga Larga Retro", jerseyBlanco,
                new double[]{0.75, 0.80, 0.86, 0.92}, 24, 5.00, 39.90, "Descontinuado");
        poloRetro.agregarInsumo(etiquetas, 1);
        poloRetro.agregarInsumo(hilo, 1);
        registrar(poloRetro);

        Jean jeanClasico = new Jean("J001", "Jean Clasico 5 Bolsillos", denimAzul,
                new double[]{1.20, 1.30, 1.40, 1.50}, 35, 9.00, 89.90, "Activo", 6.50);
        jeanClasico.agregarInsumo(botones, 1);
        jeanClasico.agregarInsumo(cierres, 1);
        jeanClasico.agregarInsumo(remaches, 6);
        jeanClasico.agregarInsumo(etiquetas, 1);
        jeanClasico.agregarInsumo(hilo, 2);
        registrar(jeanClasico);

        Casaca casacaDrill = new Casaca("C001", "Casaca Corporativa Drill", drillBeige,
                new double[]{1.60, 1.70, 1.85, 2.00}, 50, 14.00, 149.90, "Activo", 12.00, 6.00);
        casacaDrill.agregarInsumo(cierres, 1);
        casacaDrill.agregarInsumo(broches, 4);
        casacaDrill.agregarInsumo(etiquetas, 1);
        casacaDrill.agregarInsumo(hilo, 2);
        registrar(casacaDrill);

        Casaca casacaPolar = new Casaca("C002", "Casaca Escolar Polar", polarAzul,
                new double[]{1.40, 1.50, 1.60, 1.75}, 40, 11.00, 99.90, "Activo", 8.00, 4.00);
        casacaPolar.agregarInsumo(cierres, 1);
        casacaPolar.agregarInsumo(etiquetas, 1);
        casacaPolar.agregarInsumo(hilo, 1);
        registrar(casacaPolar);
    }

    public ModeloPrenda buscarPorCodigo(String codigo) {
        for (int i = 0; i < totalModelos; i++) {
            if (modelos[i].getCodigo().equalsIgnoreCase(codigo)) {
                return modelos[i];
            }
        }
        return null;
    }

    public boolean registrar(ModeloPrenda modelo) {
        //Verificar si esta lleno el arreglo
        if (totalModelos == modelos.length) {
            return false;
        }

        //Evitar duplicados
        if (buscarPorCodigo(modelo.getCodigo()) != null) {
            return false;
        }

        //registrar
        modelos[totalModelos] = modelo;
        totalModelos++;
        return true;
    }

    // Se guarda el objeto nuevo. Los pedidos antiguos conservan el objeto
    // anterior (y su precio), por eso no se afectan los pedidos ya registrados.
    public boolean actualizar(String codigoOriginal, ModeloPrenda modelo) {
        for (int i = 0; i < totalModelos; i++) {
            if (modelos[i].getCodigo().equalsIgnoreCase(codigoOriginal)) {
                modelos[i] = modelo;
                return true;
            }
        }
        return false;
    }

    public boolean eliminar(String codigo) {
        for (int i = 0; i < totalModelos; i++) {
            if (modelos[i].getCodigo().equalsIgnoreCase(codigo)) {

                //correr los demas elementos una posicion a la izquierda
                for (int j = i; j < totalModelos - 1; j++) {
                    modelos[j] = modelos[j + 1];
                }

                //Limpiamos el ultimo casillero
                modelos[totalModelos - 1] = null;
                totalModelos--;
                return true;
            }
        }
        return false;
    }

    // Solo los modelos Activos pueden incluirse en nuevos pedidos
    public ModeloPrenda[] modelosActivos() {
        int cantidad = 0;
        for (int i = 0; i < totalModelos; i++) {
            if (modelos[i].estaActivo()) {
                cantidad++;
            }
        }
        ModeloPrenda[] activos = new ModeloPrenda[cantidad];
        int contador = 0;
        for (int i = 0; i < totalModelos; i++) {
            if (modelos[i].estaActivo()) {
                activos[contador] = modelos[i];
                contador++;
            }
        }
        return activos;
    }

    public boolean usaTela(Tela tela) {
        for (int i = 0; i < totalModelos; i++) {
            if (modelos[i].getTela() == tela) {
                return true;
            }
        }
        return false;
    }

    public boolean usaInsumo(Insumo insumo) {
        for (int i = 0; i < totalModelos; i++) {
            if (modelos[i].cantidadInsumo(insumo) > 0) {
                return true;
            }
        }
        return false;
    }

    public ModeloPrenda[] obtenerModelos() {
        return modelos;
    }

    public int obtenerTotalModelos() {
        return totalModelos;
    }
}
