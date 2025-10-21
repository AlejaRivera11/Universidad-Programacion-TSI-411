package com.uniajc.mvc.modelo;


import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.sql.Connection;
import javafx.scene.control.Alert;
import java.sql.PreparedStatement;
import com.uniajc.mvc.services.ConexionBDD;

public class Profesor {
    private int id; 
    private String nombre;
    private String especialidad;
    final private static Alert confirmationAlert = new Alert(Alert.AlertType.INFORMATION);
    final private static Alert errorAlert = new Alert(Alert.AlertType.ERROR);

    public Profesor(int id, String nombre, String especialidad) {
        this.id = id;
        this.nombre = nombre;
        this.especialidad = especialidad;
    }

    public Profesor() {

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecialidad() {
        return this.especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
    
    public void registrarProfesor(String nombre, String especialidad) {
        String sql = "INSERT INTO profesor (nombre, especialidad) VALUES (?, ?)";

        try {
            Connection connection = ConexionBDD.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql);

            preparedStatement.setString(1, nombre);
            preparedStatement.setString(2, especialidad);
            preparedStatement.executeUpdate();

            confirmationAlert.setTitle("Éxito");
            confirmationAlert.setContentText("Registro exitoso.");
            confirmationAlert.show();
        } catch (Exception ex) {
            errorAlert.setTitle("Error");
            errorAlert.setContentText("No fue posible registrar el profesor.");
            errorAlert.show();
        }
    }

    public ArrayList<Profesor> obtenerProfesor() {
        String sql = "SELECT id_profesor, nombre, especialidad FROM profesor";
        ArrayList<Profesor> profesores = new ArrayList<>();

        try {
            Connection connection = ConexionBDD.getConnection();
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);

            while (resultSet.next()) {
                Profesor profesor = new Profesor(resultSet.getInt("id_profesor"), resultSet.getString("nombre"), resultSet.getString("especialidad"));
                profesores.add(profesor);

            }
        } catch (Exception e) {
            errorAlert.setTitle("Error");
            errorAlert.setContentText("No fue posible obtener los Profesores.");
            errorAlert.show();
        }

        return profesores;
    }

    public void actualizarProfesor(int id, String nombre, String especialidad) {
        String sql = "UPDATE Profesor SET nombre = ?, especialidad = ? WHERE id_profesor = ?";

        try {
            Connection connection = ConexionBDD.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql);

            preparedStatement.setString(1, nombre);
            preparedStatement.setString(2, especialidad);
            preparedStatement.setInt(3, id);
            preparedStatement.executeUpdate();

            confirmationAlert.setTitle("Éxito");
            confirmationAlert.setContentText("Actualización exitosa.");
            confirmationAlert.show();
        } catch (Exception ex) {
            errorAlert.setTitle("Error");
            errorAlert.setContentText("No fue posible actualizar la información el Profesor.");
            errorAlert.show();
        }
    }

    public void eliminarProfesor(int id){
        String sql = "DELETE FROM Profesor WHERE id_profesor = ?";

        try (Connection connection = ConexionBDD.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();

            confirmationAlert.setTitle("Éxito");
            confirmationAlert.setContentText("Eliminación exitosa.");
            confirmationAlert.show();
        } catch (Exception ex) {
            errorAlert.setTitle("Error");
            errorAlert.setContentText("No fue posible eliminar el profesor.");
            errorAlert.show();
        }
    }

    
}

