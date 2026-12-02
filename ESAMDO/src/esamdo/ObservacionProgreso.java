/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package esamdo;

public class ObservacionProgreso {

    private int idObservacion;
    private String fecha;
    private String descripcion;
    private String nivel;
    
    private int idEstudiante;
    private int idInstructor;
    // Constructor vacío
    public ObservacionProgreso() {
    }

    // Constructor con parámetros
    public ObservacionProgreso(int idObservacion,
            String fecha,
            String descripcion,
            String nivel) {

        this.idObservacion = idObservacion;
        this.fecha = fecha;
        this.descripcion = descripcion;
        this.nivel = nivel;
    }

    // Getters y Setters

    public int getIdEstudiante() {
        return idEstudiante;
    }

    public void setIdEstudiante(int idEstudiante) {
        this.idEstudiante = idEstudiante;
    }

    public int getIdInstructor() {
        return idInstructor;
    }

    public void setIdInstructor(int idInstructor) {
        this.idInstructor = idInstructor;
    }
    
    
    
    
    
    
    
    public int getIdObservacion() {
        return idObservacion;
    }

    public void setIdObservacion(int idObservacion) {
        this.idObservacion = idObservacion;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {

        if (descripcion.length() > 0) {
            this.descripcion = descripcion;
        } else {
            System.out.println("Descripcion invalida");
        }
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    // Método UML
    public void registrarObservacion() {
        System.out.println("Observacion registrada.");
    }

    // Mostrar datos
    public void verObservacion() {

        System.out.println("ID Observacion: " + idObservacion);
        System.out.println("Fecha: " + fecha);
        System.out.println("Descripcion: " + descripcion);
        System.out.println("Nivel: " + nivel);
    }
}
