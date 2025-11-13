package org.example.dao;

import org.example.model.Curso;

import java.util.List;

public interface CursoDAO {
    void crear(Curso cursos);
    Curso leer(String idCursos);
    void actualizar(Curso cursos);
    void eliminar(String idCursos);
    List<Curso> listar();
}
