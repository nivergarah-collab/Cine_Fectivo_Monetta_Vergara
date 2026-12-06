package com.examen.cine_fectivo.controller;

import com.examen.cine_fectivo.model.Funcion;
import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.io.IOException;


public class Controller {

    public final static String FUNCION_POPULAR = "funcion popular";
    public final static String FUNCION_REGULAR = "funcion regular";
            ;


    @FXML public Label alertaLabel;
    //funcion Simple
    @FXML public TextField nombreText;
    @FXML public ChoiceBox<String> funcionChoice;
    @FXML public ComboBox<String> salaComboBox;
    @FXML public ChoiceBox<String> idiomaChoice;
    @FXML public ChoiceBox<String> estadoChoice;
    //funcion popular
    @FXML public VBox popularVbox;
    @FXML public ChoiceBox<String> proyeccionChoice;
    @FXML public ChoiceBox<String> pantallaChoice;
    //funcion regular
    @FXML public VBox regularVbox;
    @FXML public CheckBox descuentoCheckBox;
    @FXML public CheckBox reembolsableCheckBox;

    //tabla funcion
    @FXML public TableView <Funcion> tableViewFuncion;
    @FXML public TableColumn <Funcion, String> tipoColum;
    @FXML public TableColumn <Funcion, String> nombreColum;
    @FXML public TableColumn <Funcion, String> idiomaColum;
    @FXML public TableColumn <Funcion, String> estadoColum;
    @FXML public TableColumn <Funcion, String> precioColum;

    //tabla de cotizacion
    @FXML public TableView <Funcion> tableViewCotizar;
    @FXML public TableColumn <Funcion, Integer> idFuncionColum;
    @FXML public TableColumn <Funcion, String> nombreColumCotizacion;
    @FXML public TableColumn <Funcion, String> tipoColumFuncion;
    @FXML public TableColumn <Funcion, Integer> valorColum;

    //GridPanel final
    @FXML public Label BrutoPanel;
    @FXML public Label descuentoPanel;
    @FXML public Label totalPanel;


    @FXML
    private void irAVista2(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/examen/cine_fectivo/view2.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }

    @FXML void initialize(){
        this.funcionChoice.getItems().addAll(FUNCION_POPULAR, FUNCION_REGULAR);
        this.seleccionarTipo(null);

    }


    @FXML
    private void onSeleccionarTipo(){
        this.seleccionarTipo(this.funcionChoice.getValue());
    }


    private void seleccionarTipo(String tipoFuncion){
        this.popularVbox.setDisable(!FUNCION_POPULAR.equals(tipoFuncion));
        this.regularVbox.setDisable(!FUNCION_REGULAR.equals(tipoFuncion));
    }

    @FXML
    private void onSeleccionarIdioma(){}

    @FXML
    private void onSeleccionarEstado(){}

    @FXML
    private void onSeleccionarProyeccion(){}

    @FXML
    private void onSeleccionarPantalla(){}


    @FXML
    private void onGuardar(){}

    @FXML
    private void onLimpiar(){}

    @FXML
    private void onEditar(){}

    @FXML
    private void onEliminar(){}

    @FXML
    private void onCotizar(){}

    @FXML
    private void onBorrarCotizacion(){}


}