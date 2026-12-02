/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package esamdo;

/**
 *
 * @author USUARIO
 */
public class Asistencia {

    private int idAsistencia;
    private String fecha;
    private String estado;
    
    private int idEstudiante;
    private int idGrupo;

    // Constructor vacío
    public Asistencia() {
    }

    // Constructor con parámetros
    public Asistencia(int idAsistencia,
            String fecha,
            String estado) {

        this.idAsistencia = idAsistencia;
        this.fecha = fecha;
        this.estado = estado;
    }

    // Getters y Setters

    public int getIdEstudiante() {
        return idEstudiante;
    }

    public void setIdEstudiante(int idEstudiante) {
        this.idEstudiante = idEstudiante;
    }

    public int getIdGrupo() {
        return idGrupo;
    }

    public void setIdGrupo(int idGrupo) {
        this.idGrupo = idGrupo;
    }
    

    public int getIdAsistencia() {
        return idAsistencia;
    }

    public void setIdAsistencia(int idAsistencia) {
        this.idAsistencia = idAsistencia;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {

        if (estado.equalsIgnoreCase("Presente")
                || estado.equalsIgnoreCase("Falta")) {

            this.estado = estado;

        } else {

            System.out.println("Estado invalido");
        }
    }

    // Métodos UML
    public void registrarAsistencia() {
        System.out.println("Asistencia registrada.");
    }

    public void consultar() {
        System.out.println("Consulta de asistencia.");
    }

    // Mostrar datos
    public void verAsistencia() {

        System.out.println("ID Asistencia: " + idAsistencia);
        System.out.println("Fecha: " + fecha);
        System.out.println("Estado: " + estado);
    }
}

