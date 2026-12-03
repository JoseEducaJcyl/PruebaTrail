package trail.dao;

import org.hibernate.Session;
import trail.modelo.Carrera;
import trail.modelo.Organizador;

import java.util.List;

public class CarrerasDAO implements ICarrerasDAO{
    private final Session session;

    public CarrerasDAO(Session session) {
        this.session = session;
    }

    @Override
    public void insertarCarrera(Carrera carrera) {

    }

    @Override
    public void modificarCarrera(Carrera carrera) {

    }

    @Override
    public void eliminarCarrera(Carrera carrera) {

    }

    @Override
    public List<Carrera> listarCarreras() {
       return session.createQuery("SELECT c FROM Carrera c JOIN FETCH c.organizador", Carrera.class).getResultList();
    }
}
