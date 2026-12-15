package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import model.Gato;
import model.Mascota;
import model.Perro;

public class MascotaDAO {

    public boolean insertar(Mascota mascota) {
        String sql = "INSERT INTO mascota (nombre, edad, tipo, tamano, es_interior, id_dueno) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = Conexion.conectar();
                PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setString(1, mascota.getNombre());
            pstmt.setInt(2, mascota.getEdad());
            pstmt.setString(3, mascota.getTipo());

            if (mascota.getTipo().equals("Perro")) {
                Perro perro = (Perro) mascota;
                pstmt.setString(4, perro.getTamano());
                pstmt.setNull(5, java.sql.Types.BOOLEAN);
            } else {
                Gato gato = (Gato) mascota;
                pstmt.setNull(4, java.sql.Types.VARCHAR);
                pstmt.setBoolean(5, gato.isEsInterior());
            }

            pstmt.setInt(6, mascota.getIdDueno());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al insertar mascota: " + e.getMessage());
            return false;
        }
    }

    public Mascota buscarPorId(int idMascota) {
        String sql = "SELECT id_mascota, nombre, edad, tipo, tamano, es_interior, id_dueno FROM mascota WHERE id_mascota = ?";

        try (Connection con = Conexion.conectar();
                PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setInt(1, idMascota);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                int id = rs.getInt("id_mascota");
                String nombre = rs.getString("nombre");
                int edad = rs.getInt("edad");
                String tipo = rs.getString("tipo");
                int idDueno = rs.getInt("id_dueno");

                if (tipo.equals("Perro")) {
                    String tamano = rs.getString("tamano");
                    return new Perro(id, nombre, edad, idDueno, tamano);
                }

                boolean esInterior = rs.getBoolean("es_interior");
                return new Gato(id, nombre, edad, idDueno, esInterior);
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar mascota: " + e.getMessage());
        }

        return null;
    }

    public ArrayList<Mascota> listar() {
        ArrayList<Mascota> mascotas = new ArrayList<>();
        String sql = "SELECT id_mascota, nombre, edad, tipo, tamano, es_interior, id_dueno FROM mascota";

        try (Connection con = Conexion.conectar();
                PreparedStatement pstmt = con.prepareStatement(sql);
                ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt("id_mascota");
                String nombre = rs.getString("nombre");
                int edad = rs.getInt("edad");
                String tipo = rs.getString("tipo");
                int idDueno = rs.getInt("id_dueno");

                if (tipo.equals("Perro")) {
                    String tamano = rs.getString("tamano");
                    mascotas.add(new Perro(id, nombre, edad, idDueno, tamano));
                } else {
                    boolean esInterior = rs.getBoolean("es_interior");
                    mascotas.add(new Gato(id, nombre, edad, idDueno, esInterior));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al listar mascotas: " + e.getMessage());
        }

        return mascotas;
    }

    public ArrayList<Mascota> listarPorDueno(int idDueno) {
        ArrayList<Mascota> mascotas = new ArrayList<>();
        String sql = "SELECT id_mascota, nombre, edad, tipo, tamano, es_interior, id_dueno FROM mascota WHERE id_dueno = ?";

        try (Connection con = Conexion.conectar();
                PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setInt(1, idDueno);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id_mascota");
                String nombre = rs.getString("nombre");
                int edad = rs.getInt("edad");
                String tipo = rs.getString("tipo");

                if (tipo.equals("Perro")) {
                    String tamano = rs.getString("tamano");
                    mascotas.add(new Perro(id, nombre, edad, idDueno, tamano));
                } else {
                    boolean esInterior = rs.getBoolean("es_interior");
                    mascotas.add(new Gato(id, nombre, edad, idDueno, esInterior));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al listar mascotas por dueño: " + e.getMessage());
        }

        return mascotas;
    }

    public boolean actualizar(Mascota mascota) {
        String sql = "UPDATE mascota SET nombre = ?, edad = ?, tipo = ?, tamano = ?, es_interior = ?, id_dueno = ? WHERE id_mascota = ?";

        try (Connection con = Conexion.conectar();
                PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setString(1, mascota.getNombre());
            pstmt.setInt(2, mascota.getEdad());
            pstmt.setString(3, mascota.getTipo());

            if (mascota.getTipo().equals("Perro")) {
                Perro perro = (Perro) mascota;
                pstmt.setString(4, perro.getTamano());
                pstmt.setNull(5, java.sql.Types.BOOLEAN);
            } else {
                Gato gato = (Gato) mascota;
                pstmt.setNull(4, java.sql.Types.VARCHAR);
                pstmt.setBoolean(5, gato.isEsInterior());
            }

            pstmt.setInt(6, mascota.getIdDueno());
            pstmt.setInt(7, mascota.getIdMascota());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar mascota: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int idMascota) {
        String sql = "DELETE FROM mascota WHERE id_mascota = ?";

        try (Connection con = Conexion.conectar();
                PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setInt(1, idMascota);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar mascota: " + e.getMessage());
            return false;
        }
    }
}
