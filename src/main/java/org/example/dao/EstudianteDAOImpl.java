package org.example.dao;

import org.example.model.Estudiante;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EstudianteDAOImpl implements EstudianteDAO {
    private final Connection connection;

    public EstudianteDAOImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public void crear(Estudiante estudiantes) {
        String sql = "INSERT INTO estudiantes (id, nombre, apellido, correo, programa, promedio) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setInt(1, estudiantes.getId());
            statement.setString(2, estudiantes.getNombre());
            statement.setString(3, estudiantes.getApellido());
            statement.setString(4, estudiantes.getCorreo());
            statement.setString(5, estudiantes.getPrograma());
            statement.setDouble(6, estudiantes.getPromedio());
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Estudiante leer(String id) {
        String sql = "SELECT * FROM estudiantes WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setString(1, id);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()){
                return new Estudiante(
                        resultSet.getInt("id"),
                        resultSet.getString("nombre"),
                        resultSet.getString("apellido"),
                        resultSet.getString("correo"),
                        resultSet.getString("programa"),
                        resultSet.getDouble("promedio")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void actualizar(Estudiante estudiantes) {
        String sql = "UPDATE estudiantes SET nombre = ?, apellido = ?, correo = ?, programa = ?, promedio = ? WHERE id = ? ";
        try (PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setString(1, estudiantes.getNombre());
            statement.setString(2, estudiantes.getApellido());
            statement.setString(3, estudiantes.getCorreo());
            statement.setString(4, estudiantes.getPrograma());
            statement.setDouble(5, estudiantes.getPromedio());
            statement.setInt(6, estudiantes.getId());
            statement.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    @Override
    public void eliminar(String id) {
        String sql = "DELETE FROM estudiantes WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setString(1, id);
            statement.executeUpdate();
        } catch (SQLException e){
            e.printStackTrace();
        }
    }

    @Override
    public List<Estudiante> listar() {
        List<Estudiante> estudiantes = new ArrayList<>();
        String sql = "SELECT * FROM estudiantes";
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)){
            while(resultSet.next()) {
                estudiantes.add(new Estudiante(
                        resultSet.getInt("id"),
                        resultSet.getString("nombre"),
                        resultSet.getString("apellido"),
                        resultSet.getString("correo"),
                        resultSet.getString("programa"),
                        resultSet.getDouble("promedio")
                ));
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return estudiantes;
    }
}
