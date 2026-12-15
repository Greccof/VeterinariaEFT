package controller;

import java.util.ArrayList;
import model.Dueno;
import repository.DuenoRepository;

public class DuenoController {

    private final DuenoRepository duenoRepository = new DuenoRepository();

    public boolean insertar(Dueno dueno) {
        return duenoRepository.insertar(dueno);
    }

    public Dueno buscarPorId(int idDueno) {
        return duenoRepository.buscarPorId(idDueno);
    }

    public ArrayList<Dueno> listar() {
        return duenoRepository.listar();
    }

    public boolean actualizar(Dueno dueno) {
        return duenoRepository.actualizar(dueno);
    }

    public boolean eliminar(int idDueno) {
        return duenoRepository.eliminar(idDueno);
    }
}
