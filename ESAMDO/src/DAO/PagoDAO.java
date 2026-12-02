/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import esamdo.Pago;
import java.sql.*;
import java.util.ArrayList;

public class PagoDAO {

    public ArrayList<Pago> listar() {

        ArrayList<Pago> lista = new ArrayList<>();

        String sql = "SELECT * FROM Pago";

        try (
            Connection cn = ConexionBD.getConexion();
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                Pago p = new Pago();

                p.setIdPago(rs.getInt("idPago"));
                p.setFecha(rs.getString("fecha"));
                p.setMonto(rs.getDouble("monto"));
                p.setMetodoPago(rs.getString("metodoPago"));
                p.setEstado(rs.getString("estado"));
                p.setIdMembresia(rs.getInt("idMembresia"));
                p.setIdEstudiante(rs.getInt("idEstudiante"));

                lista.add(p);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    public boolean registrar(Pago p) {

        String sql =
        "INSERT INTO Pago(fecha,monto,metodoPago,estado,idMembresia,idEstudiante) VALUES(?,?,?,?,?,?)";

        try (
            Connection cn = ConexionBD.getConexion();
            PreparedStatement ps = cn.prepareStatement(sql)
        ) {

            ps.setDate(1, java.sql.Date.valueOf(p.getFecha()));
            ps.setDouble(2, p.getMonto());
            ps.setString(3, p.getMetodoPago());
            ps.setString(4, p.getEstado());
            ps.setInt(5, p.getIdMembresia());
            ps.setInt(6, p.getIdEstudiante());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
    public boolean yaPago(int idMembresia) {String sql = "SELECT COUNT(*) FROM Pago WHERE idMembresia=? AND estado='Pagado'";
    try (
            Connection cn = ConexionBD.getConexion();
            PreparedStatement ps = cn.prepareStatement(sql)
            ) {ps.setInt(1, idMembresia);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return false;
    }    
}
