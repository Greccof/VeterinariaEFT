package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import model.Dueno;

public class DuenoDAO {

    public boolean insertar(Dueno dueno) {
        String sql = "INSERT INTO dueno (nombre, telefono, email) VALUES (?, ?, ?)";

        try (Connection con = Conexion.conectar();
                PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setString(1, dueno.getNombre());
            pstmt.setString(2, dueno.getTelefono());
            pstmt.setString(3, dueno.getEmail());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al insertar dueño: " + e.getMessage());
            return false;
        }
    }

    public Dueno buscarPorId(int idDueno) {
        String sql = "SELECT id_dueno, nombre, telefono, email FROM dueno WHERE id_dueno = ?";

        try (Connection con = Conexion.conectar();
                PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setInt(1, idDueno);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                int id = rs.getInt("id_dueno");
                String nombre = rs.getString("nombre");
                String telefono = rs.getString("telefono");
                String email = rs.getString("email");
                return new Dueno(id, nombre, telefono, email);
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar dueño: " + e.getMessage());
        }

        return null;
    }

    public ArrayList<Dueno> listar() {
        ArrayList<Dueno> duenos = new ArrayList<>();
        String sql = "SELECT id_dueno, nombre, telefono, email FROM dueno";

        try (Connection con = Conexion.conectar();
                PreparedStatement pstmt = con.prepareStatement(sql);
                ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt("id_dueno");
                String nombre = rs.getString("nombre");
                String telefono = rs.getString("telefono");
                String email = rs.getString("email");
                duenos.add(new Dueno(id, nombre, telefono, email));
            }
        } catch (SQLException e) {
            System.err.println("Error al listar dueños: " + e.getMessage());
        }

        return duenos;
    }

    public boolean actualizar(Dueno dueno) {
        String sql = "UPDATE dueno SET nombre = ?, telefono = ?, email = ? WHERE id_dueno = ?";

        try (Connection con = Conexion.conectar();
                PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setString(1, dueno.getNombre());
            pstmt.setString(2, dueno.getTelefono());
            pstmt.setString(3, dueno.getEmail());
            pstmt.setInt(4, dueno.getIdDueno());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar dueño: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int idDueno) {
        String sql = "DELETE FROM dueno WHERE id_dueno = ?";

        try (Connection con = Conexion.conectar();
                PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setInt(1, idDueno);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar dueño: " + e.getMessage());
            return false;
        }
    }
}
