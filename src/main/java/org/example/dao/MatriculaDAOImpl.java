package org.example.dao;



import org.example.model.Matricula;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MatriculaDAOImpl implements MatriculaDAO {
    private final Connection connection;

    public MatriculaDAOImpl(Connection connection) {
        this.connection = connection;
    }


    @Override
    public void crear(Matricula matriculas) {
        String sql = "INSERT INTO matriculas (estudiante_id, curso_id, notaFinal) VALUES (?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setInt(1, matriculas.getEstudianteID());
            statement.setInt(2, matriculas.getCursoID());
            statement.setDouble(3, matriculas.getNotaFinal());
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Matricula leer(String idMatricula) {
        String sql = "SELECT * FROM matriculas WHERE idMatricula = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setString(1, idMatricula);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()){
                return new Matricula(
                        resultSet.getInt("idMatricula"),
                        resultSet.getInt("estudiante_id"),
                        resultSet.getInt("curso_id"),
                        resultSet.getDouble("notaFinal")

                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void actualizar(Matricula matriculas) {
        String sql = "UPDATE matriculas SET estudiante_id = ?, curso_id = ?, notaFinal = ? WHERE idMatricula = ? ";
        try (PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setInt(1, matriculas.getEstudianteID());
            statement.setInt(2, matriculas.getCursoID());
            statement.setDouble(3, matriculas.getNotaFinal());
            statement.setInt(4, matriculas.getMatriculaID());
            statement.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    @Override
    public void eliminar(String idMatricula) {
        String sql = "DELETE FROM matriculas WHERE idMatricula = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setString(1, idMatricula);
            statement.executeUpdate();
        } catch (SQLException e){
            e.printStackTrace();
        }
    }

    @Override
    public List<Matricula> listar() {
        List<Matricula> matriculas = new ArrayList<>();
        String sql = "SELECT * FROM matriculas";
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)){
            while(resultSet.next()) {
                matriculas.add(new Matricula(
                        resultSet.getInt("idMatricula"),
                        resultSet.getInt("estudiante_id"),
                        resultSet.getInt("curso_id"),
                        resultSet.getDouble("notaFinal")
                ));
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return matriculas;
    }
}
