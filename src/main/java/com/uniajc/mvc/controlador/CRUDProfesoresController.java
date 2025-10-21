package com.uniajc.mvc.controlador;

import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import com.uniajc.mvc.modelo.Profesor;
import com.uniajc.mvc.config.AppServices;
import javafx.scene.control.cell.PropertyValueFactory;


public class CRUDProfesoresController {

    @FXML private TextField txtEspecialidad;
    @FXML private TextField txtId;
    @FXML private TextField txtNombre;
    @FXML private TableView<Profesor>tblProfesores;
    @FXML private TableColumn<Profesor, String> colEspecialidad;
    @FXML private TableColumn<Profesor, Integer> colId;
    @FXML private TableColumn<Profesor, String> colNombre;

    final Alert warningAlert = new Alert(Alert.AlertType.WARNING);

    public void registrarProfesor(ActionEvent actionEvent) {
        if (txtId.getText().isEmpty() && !txtNombre.getText().isEmpty() && !txtEspecialidad.getText().isEmpty()) {
            AppServices.getProfesor().registrarProfesor(txtNombre.getText(), txtEspecialidad.getText());
            actualizarTabla();
        } else if (txtNombre.getText().isEmpty() || txtEspecialidad.getText().isEmpty()) {
            warningAlert.setContentText("Complete la información necesaria para registrar el Profesor.");
            warningAlert.show();
        } else {
            warningAlert.setContentText("Limpie los campos para registrar el Profesor.");
            warningAlert.show();
        }
    }



    public void actualizarProfesor(ActionEvent actionEvent) {
        if (!txtId.getText().isEmpty()) {
            AppServices.getProfesor().actualizarProfesor(Integer.parseInt(txtId.getText()), txtNombre.getText(), txtEspecialidad.getText());
            actualizarTabla();
        } else {
            warningAlert.setContentText("Seleccione un Profesor para actualizar.");
            warningAlert.show();
        }
    }

    public void eliminarProfesor(ActionEvent actionEvent) {
        if (!txtId.getText().isEmpty()) {
            AppServices.getProfesor().eliminarProfesor(Integer.parseInt(txtId.getText()));
            actualizarTabla();
        } else {
            warningAlert.setContentText("Seleccione un Profesor para eliminar.");
            warningAlert.show();
        }

    }

    public void limpiarCampos(ActionEvent actionEvent) {
        txtId.clear();
        txtNombre.clear();
        txtEspecialidad.clear();
        tblProfesores.getSelectionModel().clearSelection();
    }

    public void refrescarTabla(ActionEvent actionEvent) {
        actualizarTabla();
    }

    private void actualizarTabla() {
        tblProfesores.getItems().clear();
        tblProfesores.getItems().addAll(AppServices.getProfesor().obtenerProfesor());
    }

    public void initialize() {
        warningAlert.setTitle("Advertencia");

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colEspecialidad.setCellValueFactory(new PropertyValueFactory<>("especialidad"));

        tblProfesores.getItems().addAll(AppServices.getProfesor().obtenerProfesor());
        tblProfesores.getSelectionModel().selectedItemProperty().addListener((ignoredObservableValue, oldValue, newValue) -> {
            if (newValue != null) {
                txtId.setText(String.valueOf(tblProfesores.getSelectionModel().getSelectedItem().getId()));
                txtNombre.setText(tblProfesores.getSelectionModel().getSelectedItem().getNombre());
                txtEspecialidad.setText(String.valueOf(tblProfesores.getSelectionModel().getSelectedItem().getEspecialidad()));
            }
        });
    }


}
