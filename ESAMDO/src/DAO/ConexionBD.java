/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import java.sql.Connection;
import java.sql.DriverManager;
 
/**
 * Clase de conexion a SQL Server.
 * Base de datos: ESAMDO | Puerto: 1433
 */
public class ConexionBD {
    private static final String URL =
            "jdbc:sqlserver://localhost:1433;"
            + "databaseName=ESAMDO;"
            + "encrypt=true;"
            + "trustServerCertificate=true;";
 
    private static final String USER     = "esamdo";
    private static final String PASSWORD = "Q7!mZ4#vLp9@";
 
    public static Connection conectar() {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            Connection cn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("CONEXION EXITOSA");
            return cn;
        } catch (Exception e) {
            System.err.println("Error de conexion: " + e.getMessage());
            return null;
        }
    }
 
    /** Cierra la conexion de forma segura */
    public static void cerrar(Connection cn) {
        if (cn != null) {
            try {
                cn.close();
            } catch (Exception e) {
                System.err.println("Error al cerrar conexion: " + e.getMessage());
            }
        }
    }
    public static Connection getConexion() {
        return conectar();
    }
}
 