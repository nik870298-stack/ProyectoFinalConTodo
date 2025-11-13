package org.example.dao;

import org.example.model.Profesor;

import java.util.List;

public interface ProfesorDAO {
    void crear(Profesor profesores);
    Profesor leer(String id);
    void actualizar(Profesor profesores);
    void eliminar(String id);
    List<Profesor> listar();
}
