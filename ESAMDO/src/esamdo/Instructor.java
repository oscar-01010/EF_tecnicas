/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package esamdo;

/**
 *
 * @author USUARIO
 */
public class Instructor extends Usuario {

    private int idInstructor;
    private String especialidad;

    // Constructor vacío
    public Instructor() {
    }

    // Constructor
    public Instructor(int idInstructor,
            String nombre,
            String especialidad,
            String telefono) {

        this.idInstructor = idInstructor;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.telefono = telefono;
    }

    public int getIdInstructor() {
        return idInstructor;
    }

    public void setIdInstructor(int idInstructor) {
        this.idInstructor = idInstructor;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    @Override
    public void mostrarInformacion() {

        System.out.println("Instructor: " + nombre);
    }

    public void registrarEvaluacion() {
        System.out.println("Evaluacion registrada.");
    }

    public void verInstructor() {

        System.out.println("ID Instructor: " + idInstructor);
        System.out.println("Nombre: " + nombre);
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Telefono: " + telefono);
    }
}
