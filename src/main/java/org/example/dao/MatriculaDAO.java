package org.example.dao;

import org.example.model.Matricula;

import java.util.List;

public interface MatriculaDAO {
    void crear(Matricula matriculas);
    Matricula leer(String idMatricula);
    void actualizar(Matricula matriculas);
    void eliminar(String idMatricula);
    List<Matricula> listar();
}
