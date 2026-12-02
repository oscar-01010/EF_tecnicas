/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package esamdo;

/**
 *
 * @author USUARIO
 */
public class Grupo {

    private int idGrupo;
    private String nombre;
    private String nivel;
    private int capacidad;

    // Asociaciones UML
    private Instructor instructor;
    private Disciplina disciplina;
    private Horario horario;

    // Constructor vacío
    public Grupo() {
    }

    // Constructor con parámetros
    public Grupo(int idGrupo, String nombre,
            String nivel, int capacidad,
            Instructor instructor,
            Disciplina disciplina,
            Horario horario) {

        this.idGrupo = idGrupo;
        this.nombre = nombre;
        this.nivel = nivel;
        this.capacidad = capacidad;
        this.instructor = instructor;
        this.disciplina = disciplina;
        this.horario = horario;
    }

    // Getters y Setters
    public int getIdGrupo() {
        return idGrupo;
    }

    public void setIdGrupo(int idGrupo) {
        this.idGrupo = idGrupo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {

        if (nombre.length() > 0) {
            this.nombre = nombre;
        } else {
            System.out.println("Nombre invalido");
        }
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {

        if (capacidad > 0) {
            this.capacidad = capacidad;
        } else {
            System.out.println("Capacidad invalida");
        }
    }

    public Instructor getInstructor() {
        return instructor;
    }

    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
    }

    public Disciplina getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(Disciplina disciplina) {
        this.disciplina = disciplina;
    }

    public Horario getHorario() {
        return horario;
    }

    public void setHorario(Horario horario) {
        this.horario = horario;
    }

    // Método UML
    public void asignarEstudiante() {
        System.out.println("Estudiante asignado al grupo.");
    }

    // Mostrar datos
    public void verGrupo() {

        System.out.println("ID Grupo: " + idGrupo);
        System.out.println("Nombre: " + nombre);
        System.out.println("Nivel: " + nivel);
        System.out.println("Capacidad: " + capacidad);

        if (instructor != null) {
            System.out.println("Instructor: " +
                    instructor.getNombre());
        }

        if (disciplina != null) {
            System.out.println("Disciplina: " +
                    disciplina.getNombre());
        }

        if (horario != null) {
            System.out.println("Horario: " +
                    horario.getDia() + " "
                    + horario.getHoraInicio());
        }
    }
    @Override
    public String toString() {
        return nombre + " - " + nivel;
    }
}

