package trail.dao;

import trail.modelo.Carrera;

import java.util.List;

public interface ICarrerasDAO {
    void insertarCarrera (Carrera carrera);

    void modificarCarrera (Carrera carrera);

    void eliminarCarrera (Carrera carrera);

    List<Carrera> listarCarreras();
}
