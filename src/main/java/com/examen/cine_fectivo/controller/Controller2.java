package com.examen.cine_fectivo.controller;

import com.examen.cine_fectivo.model.Sala;
import javafx.fxml.FXML;
import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import java.io.IOException;


public class Controller2 {

    @FXML public TextField nombreSalaText;
    @FXML public TextField capacidadText;
    @FXML public ChoiceBox<String> tipoPantallaChoice;
    @FXML public ChoiceBox<String> tipoSalaChoice;

    @FXML public TableView <Sala> tableViewSala;
    @FXML public TableColumn <Sala,String> nombreColum;
    @FXML public TableColumn <Sala,String> capacidadColum;
    @FXML public TableColumn <Sala,String> tipoSalaColum;
    @FXML public TableColumn <Sala,Integer> numeroColum;

    @FXML public Label funcionLabel;
    @FXML public Label AlertaLabel2;



    @FXML
    private void volverAVista1(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/examen/cine_fectivo/view.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }
}

