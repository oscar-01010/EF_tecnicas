/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import esamdo.Asistencia;
import java.sql.*;
import java.util.ArrayList;

public class AsistenciaDAO {
    public ArrayList<Asistencia> listar() {
        ArrayList<Asistencia> lista = new ArrayList<>();
        String sql = "SELECT * FROM Asistencia";
        try (
            Connection cn = ConexionBD.getConexion();
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {
            while(rs.next()) {
                Asistencia a = new Asistencia();
                a.setIdAsistencia(
                    rs.getInt("idAsistencia")
                );
                a.setFecha(
                    rs.getString("fecha")
                );
                a.setEstado(
                    rs.getString("estado")
                );
                a.setIdEstudiante(
                    rs.getInt("IdEstudiante")
                );
                a.setIdGrupo(
                    rs.getInt("IDgrupo")
                );
                lista.add(a);
            }
        } catch(Exception e){
           e.printStackTrace();
        }
        return lista;
    }
    public boolean registrar(Asistencia a) {
        String sql =
        "INSERT INTO Asistencia(fecha,estado,IdEstudiante,IDgrupo) VALUES(?,?,?,?)";
        try(
            Connection cn = ConexionBD.getConexion();
            PreparedStatement ps = cn.prepareStatement(sql)
        ){
            ps.setDate(1,
                java.sql.Date.valueOf(a.getFecha())
            );
            ps.setString(2,
                a.getEstado()
            );
            ps.setInt(3,
                a.getIdEstudiante()
            );
            ps.setInt(4,
                a.getIdGrupo()
            );
            return ps.executeUpdate() > 0;
        }catch(Exception e){
            e.printStackTrace();
        }
        return false;
    }
    public boolean actualizar(Asistencia a){
        String sql =
        "UPDATE Asistencia SET fecha=?, estado=?, IdEstudiante=?, IDgrupo=? WHERE idAsistencia=?";
        try(
            Connection cn = ConexionBD.getConexion();
            PreparedStatement ps = cn.prepareStatement(sql)
        ){
            ps.setDate(1,
                java.sql.Date.valueOf(a.getFecha())
            );
            ps.setString(2,
                a.getEstado()
            );
            ps.setInt(3,
                a.getIdEstudiante()
            );
            ps.setInt(4,
                a.getIdGrupo()
            );
            ps.setInt(5,
                a.getIdAsistencia()
            );
            return ps.executeUpdate() > 0;
        }catch(Exception e){
            e.printStackTrace();
        }
        return false;
    }
    public boolean eliminar(int id){
        String sql =
        "DELETE FROM Asistencia WHERE idAsistencia=?";
        try(
            Connection cn = ConexionBD.getConexion();
            PreparedStatement ps = cn.prepareStatement(sql)
        ){
            ps.setInt(1,id);
            return ps.executeUpdate() > 0;
        }catch(Exception e){
            e.printStackTrace();
        }
        return false;

    }
}
