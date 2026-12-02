/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import esamdo.ObservacionProgreso;
import java.sql.*;
import java.util.ArrayList;
public class ObservacionProgresoDAO {
    public ArrayList<ObservacionProgreso> listar(){

        ArrayList<ObservacionProgreso> lista = new ArrayList<>();
        String sql = "SELECT * FROM observacionProgreso";
        try(
            Connection cn = ConexionBD.getConexion();
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ){
            while(rs.next()){
                ObservacionProgreso o = new ObservacionProgreso();
                o.setIdObservacion(
                    rs.getInt("idObservacion")
                );
                o.setFecha(
                    rs.getString("fecha")
                );
                o.setDescripcion(
                    rs.getString("descripcion")
                );
                o.setNivel(
                    rs.getString("nivel")
                );
                o.setIdEstudiante(
                    rs.getInt("IdEstudiante")
                );
                o.setIdInstructor(
                    rs.getInt("idInstructor")
                );
                lista.add(o);
            }
        }catch(Exception e){

            e.printStackTrace();
        }
        return lista;
    }
    public boolean registrar(ObservacionProgreso o){
        String sql =
        "INSERT INTO observacionProgreso(fecha,descripcion,nivel,IdEstudiante,idInstructor) VALUES(?,?,?,?,?)";
        try(
            Connection cn = ConexionBD.getConexion();
            PreparedStatement ps = cn.prepareStatement(sql)
        ){
            ps.setDate(1,
                java.sql.Date.valueOf(o.getFecha())
            );
            ps.setString(2,
                o.getDescripcion()
            );
            ps.setString(3,
                o.getNivel()
            );
            ps.setInt(4,
                o.getIdEstudiante()
            );
            ps.setInt(5,
                o.getIdInstructor()
            );
            return ps.executeUpdate()>0;
        }catch(Exception e){
            e.printStackTrace();
        }
        return false;
    }
    public boolean eliminar(int id){
        String sql =
        "DELETE FROM observacionProgreso WHERE idObservacion=?";
        try(
            Connection cn = ConexionBD.getConexion();
            PreparedStatement ps = cn.prepareStatement(sql)
        ){
            ps.setInt(1,id);
            return ps.executeUpdate()>0;
        }catch(Exception e){
            e.printStackTrace();
        }
        return false;
    }
}

