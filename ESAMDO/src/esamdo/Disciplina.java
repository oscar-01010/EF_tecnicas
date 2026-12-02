/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package esamdo;

/**
 *
 * @author USUARIO
 */
public class Disciplina {

    private int idDisciplina;
    private String nombre;
    private String descripcion;

    // Constructor vacío
    public Disciplina() {
    }

    // Constructor con parámetros
    public Disciplina(int idDisciplina, String nombre, String descripcion) {
        this.idDisciplina = idDisciplina;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    // Getters y Setters
    public int getIdDisciplina() {
        return idDisciplina;
    }

    public void setIdDisciplina(int idDisciplina) {
        this.idDisciplina = idDisciplina;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {

        if (nombre.length() > 0) {
            this.nombre = nombre;
        } else {
            System.out.println("Nombre de disciplina invalido");
        }
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    // Mostrar datos
    public void verDisciplina() {

        System.out.println("ID Disciplina: " + idDisciplina);
        System.out.println("Nombre: " + nombre);
        System.out.println("Descripcion: " + descripcion);
    }
}

