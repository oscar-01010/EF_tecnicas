/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import esamdo.Membresia;
import java.sql.*;
import java.util.ArrayList;

public class MembresiaDAO {
    public ArrayList<Membresia> listar() {
        ArrayList<Membresia> lista = new ArrayList<>();
        String sql = "SELECT * FROM Membresia";
        try (
            Connection cn = ConexionBD.getConexion();
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {
            while (rs.next()) {
                Membresia m = new Membresia();
                m.setIdMembresia(rs.getInt("idMembresia"));
                m.setTipo(rs.getString("tipo"));
                m.setFechaInicio(rs.getString("fechaInicio"));
                m.setFechaFin(rs.getString("fechaFin"));
                m.setEstado(rs.getString("estado"));
                m.setCosto(rs.getDouble("costo"));
                lista.add(m);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }
    public boolean registrar(Membresia m) {
        String sql =
        "INSERT INTO Membresia(tipo,fechaInicio,fechaFin,estado,costo) VALUES(?,?,?,?,?)";
        try (
            Connection cn = ConexionBD.getConexion();
            PreparedStatement ps = cn.prepareStatement(sql)
        ) {
            ps.setString(1, m.getTipo());
            ps.setString(2, m.getFechaInicio());
            ps.setString(3, m.getFechaFin());
            ps.setString(4, m.getEstado());
            ps.setDouble(5, m.getCosto());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public int registrarYRetornarId(Membresia m) {
        String sql = "INSERT INTO Membresia(tipo,fechaInicio,fechaFin,estado,costo) "
                + "VALUES(?,?,?,?,?)";
        try (
                Connection cn = ConexionBD.getConexion();
                PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
                ) {
            ps.setString(1, m.getTipo());
            ps.setString(2, m.getFechaInicio());
            ps.setString(3, m.getFechaFin());
            ps.setString(4, m.getEstado());
            ps.setDouble(5, m.getCosto());
            int filas = ps.executeUpdate();
            if (filas > 0) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }
    public boolean actualizar(Membresia m) {
        String sql =
        "UPDATE Membresia SET tipo=?,fechaInicio=?,fechaFin=?,estado=?,costo=? WHERE idMembresia=?";
        try (
            Connection cn = ConexionBD.getConexion();
            PreparedStatement ps = cn.prepareStatement(sql)
        ) {
            ps.setString(1, m.getTipo());
            ps.setString(2, m.getFechaInicio());
            ps.setString(3, m.getFechaFin());
            ps.setString(4, m.getEstado());
            ps.setDouble(5, m.getCosto());
            ps.setInt(6, m.getIdMembresia());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public boolean eliminar(int id) {
        String sql =
        "DELETE FROM Membresia WHERE idMembresia=?";
        try (
            Connection cn = ConexionBD.getConexion();
            PreparedStatement ps = cn.prepareStatement(sql)
        ) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public Membresia buscarPorId(int id) {
        String sql = "SELECT * FROM Membresia WHERE idMembresia=?";
        try (
                Connection cn = ConexionBD.getConexion();
                PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Membresia m = new Membresia();
                m.setIdMembresia(rs.getInt("idMembresia"));
                m.setTipo(rs.getString("tipo"));
                m.setCosto(rs.getDouble("costo"));
                m.setFechaInicio(rs.getString("fechaInicio"));
                m.setFechaFin(rs.getString("fechaFin"));
                m.setEstado(rs.getString("estado"));
                return m;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
}