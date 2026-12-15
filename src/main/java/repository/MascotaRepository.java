package repository;

import dao.MascotaDAO;
import java.util.ArrayList;
import model.Mascota;

public class MascotaRepository {

    private final MascotaDAO mascotaDAO = new MascotaDAO();

    public boolean insertar(Mascota mascota) {
        return mascotaDAO.insertar(mascota);
    }

    public Mascota buscarPorId(int idMascota) {
        return mascotaDAO.buscarPorId(idMascota);
    }

    public ArrayList<Mascota> listar() {
        return mascotaDAO.listar();
    }

    public ArrayList<Mascota> listarPorDueno(int idDueno) {
        return mascotaDAO.listarPorDueno(idDueno);
    }

    public boolean actualizar(Mascota mascota) {
        return mascotaDAO.actualizar(mascota);
    }

    public boolean eliminar(int idMascota) {
        return mascotaDAO.eliminar(idMascota);
    }
}
