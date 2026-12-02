package DAO;

import esamdo.Grupo;
import java.sql.*;
import java.util.ArrayList;

public class GrupoDAO {

    public ArrayList<Grupo> listar() {

        ArrayList<Grupo> lista = new ArrayList<>();

        String sql = "SELECT * FROM Grupo";

        try (
            Connection cn = ConexionBD.getConexion();
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                Grupo g = new Grupo();

                g.setIdGrupo(rs.getInt("idGrupo"));
                g.setNombre(rs.getString("nombre"));
                g.setNivel(rs.getString("nivel"));
                g.setCapacidad(rs.getInt("capacidad"));

                lista.add(g);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    public boolean registrar(Grupo g) {

        String sql =
            "INSERT INTO Grupo(nombre,nivel,capacidad) VALUES(?,?,?)";

        try (
            Connection cn = ConexionBD.getConexion();
            PreparedStatement ps = cn.prepareStatement(sql)
        ) {

            ps.setString(1, g.getNombre());
            ps.setString(2, g.getNivel());
            ps.setInt(3, g.getCapacidad());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean actualizar(Grupo g) {

        String sql =
            "UPDATE Grupo SET nombre=?, nivel=?, capacidad=? WHERE idGrupo=?";

        try (
            Connection cn = ConexionBD.getConexion();
            PreparedStatement ps = cn.prepareStatement(sql)
        ) {

            ps.setString(1, g.getNombre());
            ps.setString(2, g.getNivel());
            ps.setInt(3, g.getCapacidad());
            ps.setInt(4, g.getIdGrupo());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean eliminar(int idGrupo) {

        String sql = "DELETE FROM Grupo WHERE idGrupo=?";

        try (
            Connection cn = ConexionBD.getConexion();
            PreparedStatement ps = cn.prepareStatement(sql)
        ) {

            ps.setInt(1, idGrupo);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}

