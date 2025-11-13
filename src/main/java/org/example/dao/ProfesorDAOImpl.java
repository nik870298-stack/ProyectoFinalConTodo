package org.example.dao;

import org.example.model.Estudiante;
import org.example.model.Profesor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProfesorDAOImpl implements ProfesorDAO{
    private final Connection connection;

    public ProfesorDAOImpl(Connection connection) {
        this.connection = connection;
    }


    @Override
    public void crear(Profesor profesores) {
        String sql = "INSERT INTO profesores (id, nombre, apellido, correo, departamento, salario) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setInt(1, profesores.getId());
            statement.setString(2, profesores.getNombre());
            statement.setString(3, profesores.getApellido());
            statement.setString(4, profesores.getCorreo());
            statement.setString(5, profesores.getDepartamento());
            statement.setDouble(6, profesores.getSalario());
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Profesor leer(String id) {
        String sql = "SELECT * FROM profesores WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setString(1, id);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()){
                return new Profesor(
                        resultSet.getInt("id"),
                        resultSet.getString("nombre"),
                        resultSet.getString("apellido"),
                        resultSet.getString("correo"),
                        resultSet.getString("departamento"),
                        resultSet.getDouble("salario")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void actualizar(Profesor profesores) {
        String sql = "UPDATE profesores SET nombre = ?, apellido = ?, correo = ?, departamento = ?, salario = ? WHERE id = ? ";
        try (PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setString(1, profesores.getNombre());
            statement.setString(2, profesores.getApellido());
            statement.setString(3, profesores.getCorreo());
            statement.setString(4, profesores.getDepartamento());
            statement.setDouble(5, profesores.getSalario());
            statement.setInt(6, profesores.getId());
            statement.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    @Override
    public void eliminar(String id) {
        String sql = "DELETE FROM profesores WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setString(1, id);
            statement.executeUpdate();
        } catch (SQLException e){
            e.printStackTrace();
        }
    }

    @Override
    public List<Profesor> listar() {
        List<Profesor> profesores = new ArrayList<>();
        String sql = "SELECT * FROM profesores";
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)){
            while(resultSet.next()) {
                profesores.add(new Profesor(
                        resultSet.getInt("id"),
                        resultSet.getString("nombre"),
                        resultSet.getString("apellido"),
                        resultSet.getString("correo"),
                        resultSet.getString("departamento"),
                        resultSet.getDouble("salario")
                ));
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return profesores;
    }
}
