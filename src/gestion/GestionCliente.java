/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;

import clases.Cliente;
import clases.Institucional;
import clases.Mayorista;
import clases.Minorista;

/**
 *
 * @author Marcelo Milla
 */
// Gestion de clientes (RF03). El arreglo es de tipo Cliente pero guarda
// objetos Minorista, Mayorista e Institucional (polimorfismo).
public class GestionCliente {

    private Cliente[] clientes;
    private int totalClientes;

    public GestionCliente() {
        clientes = new Cliente[50];
        totalClientes = 0;

        //Datos de prueba
        registrar(new Minorista("45678912", "Maria Fernandez Paz", "987654321",
                "maria.fernandez@gmail.com", "Av. Aviacion 1234, San Borja"));
        registrar(new Minorista("10456789123", "Boutique Moda Joven", "945112233",
                "ventas@modajoven.pe", "Jr. Antonio Bazo 850, La Victoria"));
        registrar(new Mayorista("20601234567", "Distribuidora Textil Norte S.A.C.", "014567890",
                "compras@textilnorte.pe", "Av. Industrial 455, Trujillo"));
        registrar(new Mayorista("20555666777", "Tiendas La Moda E.I.R.L.", "016789012",
                "logistica@lamoda.pe", "Av. Grau 1020, Cercado de Lima"));
        registrar(new Institucional("20123456789", "I.E.P. San Agustin de Lima", "014445566",
                "administracion@sanagustin.edu.pe", "Av. Javier Prado Este 980, San Isidro"));
        registrar(new Institucional("20987654321", "Constructora Andina S.A.", "012223344",
                "rrhh@constructoraandina.pe", "Av. Republica de Panama 3055, San Isidro"));
    }

    public Cliente buscarPorDocumento(String documento) {
        for (int i = 0; i < totalClientes; i++) {
            if (clientes[i].getDocumento().equalsIgnoreCase(documento)) {
                return clientes[i];
            }
        }
        return null;
    }

    public boolean registrar(Cliente cliente) {
        //Verificar si esta lleno el arreglo
        if (totalClientes == clientes.length) {
            return false;
        }

        //Evitar duplicados
        if (buscarPorDocumento(cliente.getDocumento()) != null) {
            return false;
        }

        //registrar
        clientes[totalClientes] = cliente;
        totalClientes++;
        return true;
    }

    public boolean actualizar(String documentoOriginal, Cliente cliente) {
        for (int i = 0; i < totalClientes; i++) {
            if (clientes[i].getDocumento().equalsIgnoreCase(documentoOriginal)) {
                if (clientes[i].getTipo().equalsIgnoreCase(cliente.getTipo())) {
                    // mismo tipo: se cambian los datos del mismo objeto
                    clientes[i].setDocumento(cliente.getDocumento());
                    clientes[i].setNombre(cliente.getNombre());
                    clientes[i].setTelefono(cliente.getTelefono());
                    clientes[i].setCorreo(cliente.getCorreo());
                    clientes[i].setDireccion(cliente.getDireccion());
                } else {
                    // cambio de tipo: se guarda el objeto de la otra subclase
                    clientes[i] = cliente;
                }
                return true;
            }
        }
        return false;
    }

    public boolean eliminar(String documento) {
        for (int i = 0; i < totalClientes; i++) {
            if (clientes[i].getDocumento().equalsIgnoreCase(documento)) {

                //correr los demas elementos una posicion a la izquierda
                for (int j = i; j < totalClientes - 1; j++) {
                    clientes[j] = clientes[j + 1];
                }

                //Limpiamos el ultimo casillero
                clientes[totalClientes - 1] = null;
                totalClientes--;
                return true;
            }
        }
        return false;
    }

    public Cliente[] obtenerClientes() {
        return clientes;
    }

    public int obtenerTotalClientes() {
        return totalClientes;
    }
}
