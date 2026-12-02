/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package esamdo;

/**
 *
 * @author USUARIO
 */
public abstract class Usuario {

    protected int idUsuario;
    protected String nombre;
    protected String correo;
    protected String contraseña;
    protected String estado;
    protected String telefono;
    public String getTelefono() {
        return telefono;
    }
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    public Usuario() {
    }
    public Usuario(int idUsuario,
                   String nombre,
                   String correo,
                   String contraseña,
                   String estado) {

        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.correo = correo;
        this.contraseña = contraseña;
        this.estado = estado;
    }
    public int getIdUsuario() {
        return idUsuario;
    }
    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getCorreo() {
        return correo;
    }
    public void setCorreo(String correo) {
        this.correo = correo;
    }
    public String getContraseña() {
        return contraseña;
    }
    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }
    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }
    public void iniciarSesion() {
        System.out.println("Sesion iniciada");
    }
    public void cerrarSesion() {
        System.out.println("Sesion cerrada");
    }
    public void cambiarPassword() {
        System.out.println("Password cambiado");
    }
    public abstract void mostrarInformacion();
}