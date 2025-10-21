package com.uniajc.mvc.controlador;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import com.uniajc.mvc.modelo.Curso;
import com.uniajc.mvc.config.AppServices;
import javafx.scene.control.cell.PropertyValueFactory;

import static com.uniajc.mvc.config.AppServices.getCurso;
import static com.uniajc.mvc.config.AppServices.getCurso;


public class CRUDCursosController {

    @FXML private TableColumn<?, ?> colId;
    @FXML private TableColumn<?, ?> colNombre;
    @FXML private TableColumn<?, ?> colProfesor;
    @FXML private TableView<Curso> tblCursos;
    @FXML private TextField txtId;
    @FXML private TextField txtNombre;
    @FXML private TextField txtProfesor;

    final Alert warningAlert = new Alert(Alert.AlertType.WARNING);

    @FXML void registrarCurso(ActionEvent event) {
        if (txtId.getText().isEmpty() && !txtNombre.getText().isEmpty() && !txtProfesor.getText().isEmpty()) {
            getCurso().registrarCurso(txtNombre.getText(), Integer.parseInt(txtProfesor.getText()));
            actualizarTabla();
        } else if (txtNombre.getText().isEmpty() || txtProfesor.getText().isEmpty()) {
            warningAlert.setContentText("Complete la información necesaria para registrar el curso.");
            warningAlert.show();
        } else {
            warningAlert.setContentText("Limpie los campos para registrar el Curso.");
            warningAlert.show();
        }
    }



    @FXML void actualizarCurso(ActionEvent event) {
        if (!txtId.getText().isEmpty()) {
            getCurso().actualizarCurso(Integer.parseInt(txtId.getText()), txtNombre.getText(), Integer.parseInt(txtProfesor.getText()));
            actualizarTabla();
        } else {
            warningAlert.setContentText("Seleccione un Curso para actualizar.");
            warningAlert.show();
        }
    }

    @FXML void eliminarCurso(ActionEvent event) {
        if (!txtId.getText().isEmpty()) {
            getCurso().eliminarCurso(Integer.parseInt(txtId.getText()));
            actualizarTabla();
        } else {
            warningAlert.setContentText("Seleccione un Curso para eliminar.");
            warningAlert.show();
        }
    }

    @FXML void limpiarCampos(ActionEvent event) {
        txtId.clear();
        txtNombre.clear();
        txtProfesor.clear();
        tblCursos.getSelectionModel().clearSelection();
    }

    @FXML void refrescarTabla(ActionEvent event) {
        actualizarTabla();
    }

    @FXML private void actualizarTabla() {
        var cursos = AppServices.getCurso().obtenerCursos();
        if (cursos != null) {
            tblCursos.setItems(FXCollections.observableArrayList(cursos));
        }
    }

    public void initialize() {
        warningAlert.setTitle("Advertencia");

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colProfesor.setCellValueFactory(new PropertyValueFactory<>("nombreProfesor"));

        tblCursos.getItems().addAll(AppServices.getCurso().obtenerCursos());
        tblCursos.getSelectionModel().selectedItemProperty().addListener((ignoredObservableValue, oldValue, newValue) -> {
            if (newValue != null) {
                txtId.setText(String.valueOf(tblCursos.getSelectionModel().getSelectedItem().getId()));
                txtNombre.setText(tblCursos.getSelectionModel().getSelectedItem().getNombre());
                txtProfesor.setText(String.valueOf(tblCursos.getSelectionModel().getSelectedItem().getIdProfesor()));
            }
        });
    }


}

