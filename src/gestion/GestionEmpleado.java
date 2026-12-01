/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;

import clases.Administrador;
import clases.EjecutivoVentas;
import clases.Empleado;
import clases.JefeProduccion;

/**
 *
 * @author Fernanda Quenaya
 */
// Gestion de empleados (RF01) y validacion del login (RF09).
// El arreglo es de tipo Empleado pero guarda Administrador,
// EjecutivoVentas y JefeProduccion (polimorfismo).
public class GestionEmpleado {

    private Empleado[] empleados;
    private int totalEmpleados;

    public GestionEmpleado() {
        empleados = new Empleado[50];
        totalEmpleados = 0;

        //Datos de prueba
        registrar(new Administrador("70123456", "Rosa", "Quispe Huaman", "admin", "admin123"));
        registrar(new EjecutivoVentas("71234567", "Luis", "Ramos Torres", "ventas", "ventas123"));
        registrar(new EjecutivoVentas("72345678", "Carla", "Mendoza Rojas", "ventas2", "ventas123"));
        registrar(new JefeProduccion("73456789", "Jorge", "Paredes Salas", "produccion", "prod123"));
        registrar(new JefeProduccion("74567890", "Ana", "Torres Lima", "produccion2", "prod123"));
    }

    // Devuelve el empleado si el usuario y la clave son correctos, si no devuelve null
    public Empleado validarLogin(String usuario, String clave) {
        for (int i = 0; i < totalEmpleados; i++) {
            if (empleados[i].login(usuario, clave)) {
                return empleados[i];
            }
        }
        return null;
    }

    public Empleado buscarPorDni(String dni) {
        for (int i = 0; i < totalEmpleados; i++) {
            if (empleados[i].getDni().equalsIgnoreCase(dni)) {
                return empleados[i];
            }
        }
        return null;
    }

    public Empleado buscarPorUsuario(String usuario) {
        for (int i = 0; i < totalEmpleados; i++) {
            if (empleados[i].getUsuario().equalsIgnoreCase(usuario)) {
                return empleados[i];
            }
        }
        return null;
    }

    public boolean registrar(Empleado empleado) {
        //Verificar si esta lleno el arreglo
        if (totalEmpleados == empleados.length) {
            return false;
        }

        //Evitar duplicados
        if (buscarPorDni(empleado.getDni()) != null) {
            return false;
        }
        if (buscarPorUsuario(empleado.getUsuario()) != null) {
            return false;
        }

        //registrar
        empleados[totalEmpleados] = empleado;
        totalEmpleados++;
        return true;
    }

    // Se cambia el objeto completo porque el rol (la subclase) puede cambiar
    public boolean actualizar(String dniOriginal, Empleado empleado) {
        for (int i = 0; i < totalEmpleados; i++) {
            if (empleados[i].getDni().equalsIgnoreCase(dniOriginal)) {
                empleados[i] = empleado;
                return true;
            }
        }
        return false;
    }

    public boolean eliminar(String dni) {
        for (int i = 0; i < totalEmpleados; i++) {
            if (empleados[i].getDni().equalsIgnoreCase(dni)) {

                //correr los demas elementos una posicion a la izquierda
                for (int j = i; j < totalEmpleados - 1; j++) {
                    empleados[j] = empleados[j + 1];
                }

                //Limpiamos el ultimo casillero
                empleados[totalEmpleados - 1] = null;
                totalEmpleados--;
                return true;
            }
        }
        return false;
    }

    public int contarAdministradores() {
        int cantidad = 0;
        for (int i = 0; i < totalEmpleados; i++) {
            if (empleados[i].getRol().equalsIgnoreCase("Administrador")) {
                cantidad++;
            }
        }
        return cantidad;
    }

    public Empleado[] obtenerEmpleados() {
        return empleados;
    }

    public int obtenerTotalEmpleados() {
        return totalEmpleados;
    }
}
