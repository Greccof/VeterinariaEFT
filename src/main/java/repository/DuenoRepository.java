package repository;

import dao.DuenoDAO;
import java.util.ArrayList;
import model.Dueno;

public class DuenoRepository {

    private final DuenoDAO duenoDAO = new DuenoDAO();

    public boolean insertar(Dueno dueno) {
        return duenoDAO.insertar(dueno);
    }

    public Dueno buscarPorId(int idDueno) {
        return duenoDAO.buscarPorId(idDueno);
    }

    public ArrayList<Dueno> listar() {
        return duenoDAO.listar();
    }

    public boolean actualizar(Dueno dueno) {
        return duenoDAO.actualizar(dueno);
    }

    public boolean eliminar(int idDueno) {
        return duenoDAO.eliminar(idDueno);
    }
}
