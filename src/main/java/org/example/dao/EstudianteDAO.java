package org.example.dao;

import org.example.model.Estudiante;

import java.util.List;

public interface EstudianteDAO {
    void crear(Estudiante estudiantes);
    Estudiante leer(String id);
    void actualizar(Estudiante estudiantes);
    void eliminar(String id);
    List<Estudiante> listar();
}
