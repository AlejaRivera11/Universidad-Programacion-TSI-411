package com.uniajc.mvc.modelo;

import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.sql.Connection;
import javafx.scene.control.Alert;
import java.sql.PreparedStatement;
import com.uniajc.mvc.services.ConexionBDD;

public class Curso {
    private int id;
    private String nombre;
    private int idProfesor;
    private String nombreProfesor;
    final private static Alert confirmationAlert = new Alert(Alert.AlertType.INFORMATION);
    final private static Alert errorAlert = new Alert(Alert.AlertType.ERROR);

    public Curso(int id, String nombre, int idProfesor, String nombreProfesor) {
        this.id = id;
        this.nombre = nombre;
        this.idProfesor = idProfesor;
        this.nombreProfesor = nombreProfesor;
    }

    public Curso() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getIdProfesor() {
        return idProfesor;
    }
    public void setIdProfesor(int idProfesor) {
        this.idProfesor = idProfesor;
    }

    public String getNombreProfesor () {return nombreProfesor;}

    public void registrarCurso(String nombre, int idProfesor) {
        String sql = "INSERT INTO curso (nombre_curso, id_profesor) VALUES (?, ?)";

        try {
            Connection connection = ConexionBDD.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql);

            preparedStatement.setString(1, nombre);
            preparedStatement.setInt(2, idProfesor);
            preparedStatement.executeUpdate();

            confirmationAlert.setTitle("Éxito");
            confirmationAlert.setContentText("Registro exitoso.");
            confirmationAlert.show();
        } catch (Exception ex) {
            errorAlert.setTitle("Error");
            errorAlert.setContentText("No fue posible registrar el Curso.");
            errorAlert.show();
        }
    }


    public ArrayList<Curso> obtenerCursos() {
        String sql = """
        SELECT c.id_curso, c.nombre_curso, c.id_profesor, p.nombre AS nombre
        FROM Curso c
        JOIN Profesor p ON c.id_profesor = p.id_profesor
    """;
        ArrayList<Curso> cursos = new ArrayList<>();

        try (Connection connection = ConexionBDD.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                Curso curso = new Curso(
                        resultSet.getInt("id_curso"),
                        resultSet.getString("nombre_curso"),
                        resultSet.getInt("id_profesor"),
                        resultSet.getString("nombre")
                );
                cursos.add(curso);
            }

        } catch (Exception e) {
            errorAlert.setTitle("Error");
            errorAlert.setContentText("No fue posible obtener los Cursos.");
            errorAlert.show();
        }

        return cursos;
    }

    public void actualizarCurso(int id, String nombre, int idProfesor) {
        String sql = "UPDATE curso SET nombre_curso = ?, idProfesor = ? WHERE id_curso = ?";

        try {
            Connection connection = ConexionBDD.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql);

            preparedStatement.setString(1, nombre);
            preparedStatement.setInt(2, idProfesor);
            preparedStatement.setInt(3, id);
            preparedStatement.executeUpdate();

            confirmationAlert.setTitle("Éxito");
            confirmationAlert.setContentText("Actualización exitosa.");
            confirmationAlert.show();
        } catch (Exception ex) {
            errorAlert.setTitle("Error");
            errorAlert.setContentText("No fue posible actualizar la información el curso.");
            errorAlert.show();
        }
    }

    public void eliminarCurso(int id){
        String sql = "DELETE FROM curso WHERE id_curso = ?";

        try (Connection connection = ConexionBDD.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();

            confirmationAlert.setTitle("Éxito");
            confirmationAlert.setContentText("Eliminación exitosa.");
            confirmationAlert.show();
        } catch (Exception ex) {
            errorAlert.setTitle("Error");
            errorAlert.setContentText("No fue posible eliminar el curso.");
            errorAlert.show();
        }
    }

    


}
