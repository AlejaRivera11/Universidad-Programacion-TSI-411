package com.uniajc.mvc.controlador;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MenuController {

    @FXML void abrirEstudiantes(ActionEvent event) throws IOException {
        FXMLLoader loaderEst = new FXMLLoader(getClass().getResource("/views/CRUDEstudiantes.fxml"));
        Stage stageEst = new Stage();
        stageEst.setScene(new Scene(loaderEst.load()));
        stageEst.setTitle("Estudiantes");
        stageEst.show();
    }

    @FXML void abrirProfesores(ActionEvent event) throws IOException {
        FXMLLoader loaderProf = new FXMLLoader(getClass().getResource("/views/CRUDProfesores.fxml"));
        Stage stageProf = new Stage();
        stageProf.setScene(new Scene(loaderProf.load()));
        stageProf.setTitle("Profesores");
        stageProf.show();
    }

    @FXML void abrirCursos(ActionEvent event) throws IOException {
        FXMLLoader loaderProf = new FXMLLoader(getClass().getResource("/views/CRUDCurso.fxml"));
        Stage stageProf = new Stage();
        stageProf.setScene(new Scene(loaderProf.load()));
        stageProf.setTitle("Cursos");
        stageProf.show();
    }

    @FXML
    void abrirNotas(ActionEvent event) {

    }

}
