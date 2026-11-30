package clases;

import interfaces.Autenticable;

/**
 *
 * @author Asus
 */
public abstract class Empleado implements Autenticable {


    private String dni;
    private String nombres;
    private String apellidos;
    private String usuario;
    private String password;

    public Empleado(String dni, String nombres, String apellidos, String usuario, String password) {
        this.dni = dni;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.usuario = usuario;
        this.password = password;
    }

    @Override
    public boolean login(String usuario, String password) {
        return this.usuario.equals(usuario) && this.password.equals(password);
    }

    // Polimorfismo: cada tipo de empleado devuelve su rol.
    @Override
    public abstract String getRol();

    public String getNombreCompleto() {
        return nombres + " " + apellidos;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return getNombreCompleto();
    }
}
