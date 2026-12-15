package repository;

import dao.AtencionDAO;
import java.util.ArrayList;
import model.Atencion;

public class AtencionRepository {

    private final AtencionDAO atencionDAO = new AtencionDAO();

    public boolean insertar(Atencion atencion) {
        return atencionDAO.insertar(atencion);
    }

    public Atencion buscarPorId(int idAtencion) {
        return atencionDAO.buscarPorId(idAtencion);
    }

    public ArrayList<Atencion> listar() {
        return atencionDAO.listar();
    }

    public ArrayList<Atencion> historialMascota(int idMascota) {
        return atencionDAO.historialMascota(idMascota);
    }

    public boolean actualizar(Atencion atencion) {
        return atencionDAO.actualizar(atencion);
    }

    public boolean eliminar(int idAtencion) {
        return atencionDAO.eliminar(idAtencion);
    }
}
