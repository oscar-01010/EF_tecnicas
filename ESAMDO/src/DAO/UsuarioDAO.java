/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import esamdo.Usuario;
import esamdo.Administrador;
import esamdo.Recepcionista;
import esamdo.Instructor;
import java.sql.*;
import java.util.ArrayList;
 
/**
 * DAO de Usuario - Autenticacion y CRUD contra SQL Server.
 */
public class UsuarioDAO {
 
    /**
     * Inicia sesion validando contra la BD.
     * Retorna el Usuario tipado segun su rol, o null si falla.
     */
    public Usuario iniciarSesion(String nombre, String contrasena) {
        String sql = "{CALL sp_IniciarSesion(?,?)}";
 
        try (Connection cn = ConexionBD.conectar();
             CallableStatement cs = cn.prepareCall(sql)) {
 
            cs.setString(1, nombre);
            cs.setString(2, contrasena);
            ResultSet rs = cs.executeQuery();
 
            if (rs.next()) {
                int    id  = rs.getInt("idUsuario");
                String nom = rs.getString("nombre");
                String cor = rs.getString("correo");
                String est = rs.getString("estado");
                String rol = rs.getString("rol");
                String esp = rs.getString("especialidad");
 
                // Crear subclase segun rol (polimorfismo)
                switch (rol) {
                    case "Administrador":
                        Administrador admin = new Administrador(id, nom, cor, contrasena, est);
                        return admin;
 
                    case "Recepcionista":
                        Recepcionista rec = new Recepcionista(id, nom, cor, contrasena, est);
                        return rec;
 
                    case "Instructor":
                        Instructor inst = new Instructor();
                        inst.setIdUsuario(id);
                        inst.setNombre(nom);
                        inst.setCorreo(cor);
                        inst.setContraseña(contrasena);
                        inst.setEstado(est);
                        inst.setEspecialidad(esp != null ? esp : "");
                        return inst;
 
                    default:
                        return null;
                }
            }
 
        } catch (SQLException ex) {
            System.err.println("Error iniciar sesion: " + ex.getMessage());
        }
        return null;
    }
 
    /**
     * Registra un nuevo usuario en BD.
     */
    public boolean registrar(Usuario u, String rol, String especialidad) {
        String sql = "{CALL sp_RegistrarUsuario(?,?,?,?,?,?,?)}";
 
        try (Connection cn = ConexionBD.conectar();
             CallableStatement cs = cn.prepareCall(sql)) {
 
            cs.setString(1, u.getNombre());
            cs.setString(2, u.getCorreo());
            cs.setString(3, u.getContraseña());
            cs.setString(4, u.getEstado());
            cs.setString(5, u.getTelefono());
            cs.setString(6, rol);
            if (especialidad != null && !especialidad.isEmpty())
                cs.setString(7, especialidad);
            else
                cs.setNull(7, Types.VARCHAR);
 
            ResultSet rs = cs.executeQuery();
            if (rs.next()) {
                u.setIdUsuario(rs.getInt("idUsuario"));
            }
            return true;
 
        } catch (SQLException ex) {
            System.err.println("Error registrar usuario: " + ex.getMessage());
            return false;
        }
    }
 
    /**
     * Lista instructores (para asignar a grupos).
     */
    public ArrayList<Usuario> listarInstructores() {
        ArrayList<Usuario> lista = new ArrayList<>();
        String sql = "{CALL sp_ListarUsuarios('Instructor')}";
 
        try (Connection cn = ConexionBD.conectar();
             CallableStatement cs = cn.prepareCall(sql);
             ResultSet rs = cs.executeQuery()) {
 
            while (rs.next()) {
                Instructor inst = new Instructor();
                inst.setIdUsuario   (rs.getInt("idUsuario"));
                inst.setNombre      (rs.getString("nombre"));
                inst.setCorreo      (rs.getString("correo"));
                inst.setEstado      (rs.getString("estado"));
                inst.setEspecialidad(rs.getString("especialidad"));
                lista.add(inst);
            }
        } catch (SQLException ex) {
            System.err.println("Error listar instructores: " + ex.getMessage());
        }
        return lista;
    }
}


