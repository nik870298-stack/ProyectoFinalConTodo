package org.example.dao;

import org.example.model.Curso;
import org.example.model.Profesor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CursoDAOImpl implements CursoDAO {
    private final Connection connection;

    public CursoDAOImpl(Connection connection) {
        this.connection = connection;
    }


    @Override
    public void crear(Curso cursos) {
        String sql = "INSERT INTO cursos (idCurso, nombre, creditos, profesor_id) VALUES (?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setInt(1, cursos.getIdCurso());
            statement.setString(2, cursos.getNombre());
            statement.setInt(3, cursos.getCreditos());
            statement.setInt(4, cursos.getProfesorId());
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Curso leer(String idCursos) {
        String sql = "SELECT * FROM cursos WHERE idCurso = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setString(1, idCursos);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()){
                return new Curso(
                        resultSet.getInt("idCurso"),
                        resultSet.getString("nombre"),
                        resultSet.getInt("creditos"),
                        resultSet.getInt("profesor_id")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void actualizar(Curso cursos) {
        String sql = "UPDATE cursos SET nombre = ?, creditos = ?, profesor_id = ? WHERE idCurso = ? ";
        try (PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setString(1, cursos.getNombre());
            statement.setInt(2, cursos.getCreditos());
            statement.setInt(3, cursos.getProfesorId());
            statement.setInt(4, cursos.getIdCurso());
            statement.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    @Override
    public void eliminar(String idCursos) {
        String sql = "DELETE FROM cursos WHERE idCurso = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setString(1, idCursos);
            statement.executeUpdate();
        } catch (SQLException e){
            e.printStackTrace();
        }
    }

    @Override
    public List<Curso> listar() {
        List<Curso> cursos = new ArrayList<>();
        String sql = "SELECT * FROM cursos";
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)){
            while(resultSet.next()) {
                cursos.add(new Curso(
                        resultSet.getInt("idCurso"),
                        resultSet.getString("nombre"),
                        resultSet.getInt("creditos"),
                        resultSet.getInt("profesor_id")
                ));
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return cursos;
    }
}
