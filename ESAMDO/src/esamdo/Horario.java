/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package esamdo;

/**
 *
 * @author USUARIO
 */
public class Horario {

    private int idHorario;
    private String dia;
    private String horaInicio;
    private String horaFin;

    // Constructor vacío
    public Horario() {
    }

    // Constructor con parámetros
    public Horario(int idHorario, String dia,
            String horaInicio, String horaFin) {

        this.idHorario = idHorario;
        this.dia = dia;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
    }

    // Getters y Setters
    public int getIdHorario() {
        return idHorario;
    }

    public void setIdHorario(int idHorario) {
        this.idHorario = idHorario;
    }

    public String getDia() {
        return dia;
    }

    public void setDia(String dia) {

        if (dia.length() > 0) {
            this.dia = dia;
        } else {
            System.out.println("Dia invalido");
        }
    }

    public String getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(String horaInicio) {
        this.horaInicio = horaInicio;
    }

    public String getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(String horaFin) {
        this.horaFin = horaFin;
    }

    // Método UML
    public void asignarHorario() {
        System.out.println("Horario asignado.");
    }

    // Mostrar datos
    public void verHorario() {

        System.out.println("ID Horario: " + idHorario);
        System.out.println("Dia: " + dia);
        System.out.println("Hora Inicio: " + horaInicio);
        System.out.println("Hora Fin: " + horaFin);
    }
}

