package controller;

import java.util.ArrayList;
import model.Atencion;
import repository.AtencionRepository;

public class AtencionController {

    private final AtencionRepository atencionRepository = new AtencionRepository();

    public boolean insertar(Atencion atencion) {
        return atencionRepository.insertar(atencion);
    }

    public Atencion buscarPorId(int idAtencion) {
        return atencionRepository.buscarPorId(idAtencion);
    }

    public ArrayList<Atencion> listar() {
        return atencionRepository.listar();
    }

    public ArrayList<Atencion> historialMascota(int idMascota) {
        return atencionRepository.historialMascota(idMascota);
    }

    public boolean actualizar(Atencion atencion) {
        return atencionRepository.actualizar(atencion);
    }

    public boolean eliminar(int idAtencion) {
        return atencionRepository.eliminar(idAtencion);
    }
}
