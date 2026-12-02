/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package esamdo;

import java.util.ArrayList;

public class Estudiante extends Usuario {
    private int idEstudiante;
    private String DNI;
    private String apellidos;
    private int edad;
    private String direccion;
    private String foto;
    private String categoria;
    // Asociaciones
    private Membresia membresia;
    private Grupo grupo;
    // Composiciones
    private ArrayList<Asistencia> listaAsistencias;
    private ArrayList<ObservacionProgreso> listaObservaciones;
    // Constructor vacío
    public Estudiante() {
        listaAsistencias = new ArrayList<>();
        listaObservaciones = new ArrayList<>();
    }
    // Constructor
    public Estudiante(int idEstudiante,
            String DNI,
            String nombre,
            String apellidos,
            int edad,
            String telefono,
            String direccion,
            String foto,
            String categoria,
            String estado,
            Membresia membresia,
            Grupo grupo) {
        this.idEstudiante = idEstudiante;
        this.DNI = DNI;
        this.nombre = nombre;
        this.telefono = telefono;
        this.estado = estado;
        this.apellidos = apellidos;
        this.edad = edad;
        this.direccion = direccion;
        this.foto = foto;
        this.categoria = categoria;
        this.membresia = membresia;
        this.grupo = grupo;
        listaAsistencias = new ArrayList<>();
        listaObservaciones = new ArrayList<>();
    }
    public int getIdEstudiante() {
        return idEstudiante;
    }
    public void setIdEstudiante(int idEstudiante) {
        this.idEstudiante = idEstudiante;
    }
    public String getDNI() {
        return DNI;
    }
    public void setDNI(String DNI) {
        if (DNI.length() == 8) {
            this.DNI = DNI;
        } else {
            System.out.println("DNI invalido");
        }
    }
    public String getApellidos() {
        return apellidos;
    }
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }
    public int getEdad() {
        return edad;
    }
    public void setEdad(int edad) {
        if (edad > 0) {
            this.edad = edad;
        } else {
            System.out.println("Edad invalida");
        }
    }
    public String getDireccion() {
        return direccion;
    }
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    public String getFoto() {
        return foto;
    }
    public void setFoto(String foto) {
        this.foto = foto;
    }
    public String getCategoria() {
        return categoria;
    }
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
    public Membresia getMembresia() {
        return membresia;
    }
    public void setMembresia(Membresia membresia) {
        this.membresia = membresia;
    }
    public Grupo getGrupo() {
        return grupo;
    }
    public void setGrupo(Grupo grupo) {
        this.grupo = grupo;
    }
    public ArrayList<Asistencia> getListaAsistencias() {
        return listaAsistencias;
    }
    public ArrayList<ObservacionProgreso> getListaObservaciones() {
        return listaObservaciones;
    }
    // Métodos UML
    public void registrar() {
        System.out.println("Estudiante registrado");
    }
    public void actualizar() {
        System.out.println("Estudiante actualizado");
    }
    public void eliminar() {
        System.out.println("Estudiante eliminado");
    }
    public void buscar() {
        System.out.println("Busqueda realizada");
    }
    // Composición
    public void agregarAsistencia(Asistencia a) {
        listaAsistencias.add(a);
    }
    public void agregarObservacion(ObservacionProgreso o) {
        listaObservaciones.add(o);
    }
    @Override
    public void mostrarInformacion() {
        System.out.println("Estudiante: " + nombre);
    }
    public void verEstudiante() {
        System.out.println("ID: " + idEstudiante);
        System.out.println("DNI: " + DNI);
        System.out.println("Nombre: " + nombre);
        System.out.println("Apellidos: " + apellidos);
        System.out.println("Edad: " + edad);
        System.out.println("Telefono: " + telefono);
        System.out.println("Categoria: " + categoria);
        System.out.println("Estado: " + estado);
        if (grupo != null) {
            System.out.println("Grupo: "
                    + grupo.getNombre());
        }
        if (membresia != null) {
            System.out.println("Membresia: "
                    + membresia.getTipo());
        }
        System.out.println("Asistencias: "
                + listaAsistencias.size());

        System.out.println("Observaciones: "
                + listaObservaciones.size());
    }
    @Override
    public String toString() {
        return DNI + " - " + getNombre() + " " + getApellidos();
    }
}
