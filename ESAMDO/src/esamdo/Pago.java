/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package esamdo;

public class Pago {

    private int idPago;
    private String fecha;
    private double monto;
    private String metodoPago;
    private String estado;
    private int idMembresia;
    private int idEstudiante;

    // Constructor vacío
    public Pago() {
    }

    // Constructor con parámetros
    public Pago(int idPago,
            String fecha,
            double monto,
            String metodoPago,
            String estado) {

        this.idPago = idPago;
        this.fecha = fecha;
        this.monto = monto;
        this.metodoPago = metodoPago;
        this.estado = estado;
    }
    
    public int getIdMembresia() {
        return idMembresia;
    }

    public void setIdMembresia(int idMembresia) {
        this.idMembresia = idMembresia;
    }

    public int getIdEstudiante() {
        return idEstudiante;
    }

    // Getters y Setters
    public void setIdEstudiante(int idEstudiante) {    
        this.idEstudiante = idEstudiante;
    }

    public int getIdPago() {
        return idPago;
    }

    public void setIdPago(int idPago) {
        this.idPago = idPago;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {

        if (monto > 0) {
            this.monto = monto;
        } else {
            System.out.println("Monto invalido");
        }
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    // Métodos UML
    public void registrarPago() {
        System.out.println("Pago registrado.");
    }

    public void generarComprobante() {
        System.out.println("Comprobante generado.");
    }

    // Mostrar datos
    public void verPago() {

        System.out.println("ID Pago: " + idPago);
        System.out.println("Fecha: " + fecha);
        System.out.println("Monto: " + monto);
        System.out.println("Metodo Pago: " + metodoPago);
        System.out.println("Estado: " + estado);
    }
}
