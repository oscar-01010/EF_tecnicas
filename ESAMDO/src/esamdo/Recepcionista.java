/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package esamdo;

/**
 *
 * @author USUARIO
 */
public class Recepcionista extends Usuario {

    public Recepcionista() {
    }

    public Recepcionista(int idUsuario,
            String nombre,
            String correo,
            String contraseña,
            String estado) {

        super(idUsuario,
              nombre,
              correo,
              contraseña,
              estado);
    }

    @Override
    public void mostrarInformacion() {

        System.out.println("Recepcionista: " + nombre);
    }
}