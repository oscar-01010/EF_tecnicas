/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package esamdo;

import java.util.ArrayList;

/**
 *
 * @author USUARIO
 */
public class Membresia {

    private int idMembresia;
    private String tipo;
    private String fechaInicio;
    private String fechaFin;
    private String estado;
    private double costo;

    // Composición UML
    private ArrayList<Pago> listaPagos;

    // Constructor vacío
    public Membresia() {
        listaPagos = new ArrayList<>();
    }

    // Constructor con parámetros
    public Membresia(int idMembresia,
            String tipo,
            String fechaInicio,
            String fechaFin,
            String estado,
            double costo) {

        this.idMembresia = idMembresia;
        this.tipo = tipo;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.estado = estado;
        this.costo = costo;

        listaPagos = new ArrayList<>();
    }

    // Getters y Setters
    public int getIdMembresia() {
        return idMembresia;
    }

    public void setIdMembresia(int idMembresia) {
        this.idMembresia = idMembresia;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {

        if (tipo.length() > 0) {
            this.tipo = tipo;
        } else {
            System.out.println("Tipo invalido");
        }
    }

    public String getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(String fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public String getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(String fechaFin) {
        this.fechaFin = fechaFin;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {

        if (costo > 0) {
            this.costo = costo;
        } else {
            System.out.println("Costo invalido");
        }
    }

    public ArrayList<Pago> getListaPagos() {
        return listaPagos;
    }

    public void setListaPagos(ArrayList<Pago> listaPagos) {
        this.listaPagos = listaPagos;
    }

    // Métodos UML
    public void activar() {
        estado = "Activa";
        System.out.println("Membresia activada");
    }

    public void renovar() {
        System.out.println("Membresia renovada");
    }

    public void vencer() {
        estado = "Vencida";
        System.out.println("Membresia vencida");
    }

    // Composición
    public void agregarPago(Pago p) {
        listaPagos.add(p);
    }

    // Mostrar datos
    public void verMembresia() {

        System.out.println("ID Membresia: " + idMembresia);
        System.out.println("Tipo: " + tipo);
        System.out.println("Inicio: " + fechaInicio);
        System.out.println("Fin: " + fechaFin);
        System.out.println("Estado: " + estado);
        System.out.println("Costo: " + costo);
        System.out.println("Pagos registrados: "
                + listaPagos.size());
    }
}