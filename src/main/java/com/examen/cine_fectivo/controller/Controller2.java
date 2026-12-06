package com.examen.cine_fectivo.controller;

import com.examen.cine_fectivo.model.Sala;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class Controller2 {

    @FXML public Button volverButton;
    @FXML public Label alertaSalaLabel;
    @FXML public Label funcionLabel;

    @FXML public TextField nombreSalaText;
    @FXML public TextField capacidadText;
    @FXML public ChoiceBox<String> tipoPantallaChoice;
    @FXML public ChoiceBox<String> tipoSalaChoice;

    @FXML public Button guardarSalaButton;
    @FXML public Button limpiarSalaButton;
    @FXML public Button editarSalaButton;
    @FXML public Button eliminarSalaButton;

    @FXML public TableView<Sala> salaTable;
    @FXML public TableColumn<Sala, String> nombreSalaColumn;
    @FXML public TableColumn<Sala, String> capacidadColumn;
    @FXML public TableColumn<Sala, String> tipoPantallaColumn;
    @FXML public TableColumn<Sala, String> tipoSalaColumn;
    @FXML public TableColumn<Sala, Integer> funcionesColumn;

    @FXML
    void initialize() {
    }

    @FXML
    private void volverAVista1(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/examen/cine_fectivo/view.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }

    @FXML
    private void onGuardarSala() {
    }

    @FXML
    private void onLimpiarSala() {
    }

    @FXML
    private void onEditarSala() {
    }

    @FXML
    private void onEliminarSala() {
    }
}