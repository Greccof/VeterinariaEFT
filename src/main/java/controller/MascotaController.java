package controller;

import java.util.ArrayList;
import model.Mascota;
import repository.MascotaRepository;

public class MascotaController {

    private final MascotaRepository mascotaRepository = new MascotaRepository();

    public boolean insertar(Mascota mascota) {
        return mascotaRepository.insertar(mascota);
    }

    public Mascota buscarPorId(int idMascota) {
        return mascotaRepository.buscarPorId(idMascota);
    }

    public ArrayList<Mascota> listar() {
        return mascotaRepository.listar();
    }

    public ArrayList<Mascota> listarPorDueno(int idDueno) {
        return mascotaRepository.listarPorDueno(idDueno);
    }

    public boolean actualizar(Mascota mascota) {
        return mascotaRepository.actualizar(mascota);
    }

    public boolean eliminar(int idMascota) {
        return mascotaRepository.eliminar(idMascota);
    }
}
