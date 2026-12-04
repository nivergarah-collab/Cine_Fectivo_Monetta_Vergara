package com.examen.cine_fectivo.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import java.io.IOException;
import javafx.scene.control.Label;


public class Controller2 {


    @FXML Button BottonVolver;
    @FXML
    private void volverAVista1(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/examen/cine_fectivo/view.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }
}

