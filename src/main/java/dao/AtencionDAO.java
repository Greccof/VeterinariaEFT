package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import model.Atencion;

public class AtencionDAO {

    public boolean insertar(Atencion atencion) {
        String sql = "INSERT INTO atencion (fecha, motivo, costo, id_mascota) VALUES (?, ?, ?, ?)";

        try (Connection con = Conexion.conectar();
                PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setDate(1, Date.valueOf(atencion.getFecha()));
            pstmt.setString(2, atencion.getMotivo());
            pstmt.setInt(3, atencion.getCosto());
            pstmt.setInt(4, atencion.getIdMascota());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al insertar atención: " + e.getMessage());
            return false;
        }
    }

    public Atencion buscarPorId(int idAtencion) {
        String sql = "SELECT id_atencion, fecha, motivo, costo, id_mascota FROM atencion WHERE id_atencion = ?";

        try (Connection con = Conexion.conectar();
                PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setInt(1, idAtencion);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                int id = rs.getInt("id_atencion");
                Date fecha = rs.getDate("fecha");
                String motivo = rs.getString("motivo");
                int costo = rs.getInt("costo");
                int idMascota = rs.getInt("id_mascota");
                return new Atencion(id, fecha.toLocalDate(), motivo, costo, idMascota);
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar atención: " + e.getMessage());
        }

        return null;
    }

    public ArrayList<Atencion> listar() {
        ArrayList<Atencion> atenciones = new ArrayList<>();
        String sql = "SELECT id_atencion, fecha, motivo, costo, id_mascota FROM atencion";

        try (Connection con = Conexion.conectar();
                PreparedStatement pstmt = con.prepareStatement(sql);
                ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt("id_atencion");
                Date fecha = rs.getDate("fecha");
                String motivo = rs.getString("motivo");
                int costo = rs.getInt("costo");
                int idMascota = rs.getInt("id_mascota");
                atenciones.add(new Atencion(id, fecha.toLocalDate(), motivo, costo, idMascota));
            }
        } catch (SQLException e) {
            System.err.println("Error al listar atenciones: " + e.getMessage());
        }

        return atenciones;
    }

    public ArrayList<Atencion> historialMascota(int idMascotaBuscada) {
        ArrayList<Atencion> atenciones = new ArrayList<>();
        String sql = "SELECT id_atencion, fecha, motivo, costo, id_mascota FROM atencion WHERE id_mascota = ?";

        try (Connection con = Conexion.conectar();
                PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setInt(1, idMascotaBuscada);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id_atencion");
                Date fecha = rs.getDate("fecha");
                String motivo = rs.getString("motivo");
                int costo = rs.getInt("costo");
                int idMascota = rs.getInt("id_mascota");
                atenciones.add(new Atencion(id, fecha.toLocalDate(), motivo, costo, idMascota));
            }
        } catch (SQLException e) {
            System.err.println("Error al listar historial: " + e.getMessage());
        }

        return atenciones;
    }

    public boolean actualizar(Atencion atencion) {
        String sql = "UPDATE atencion SET fecha = ?, motivo = ?, costo = ?, id_mascota = ? WHERE id_atencion = ?";

        try (Connection con = Conexion.conectar();
                PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setDate(1, Date.valueOf(atencion.getFecha()));
            pstmt.setString(2, atencion.getMotivo());
            pstmt.setInt(3, atencion.getCosto());
            pstmt.setInt(4, atencion.getIdMascota());
            pstmt.setInt(5, atencion.getIdAtencion());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar atención: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int idAtencion) {
        String sql = "DELETE FROM atencion WHERE id_atencion = ?";

        try (Connection con = Conexion.conectar();
                PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setInt(1, idAtencion);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar atención: " + e.getMessage());
            return false;
        }
    }
}
