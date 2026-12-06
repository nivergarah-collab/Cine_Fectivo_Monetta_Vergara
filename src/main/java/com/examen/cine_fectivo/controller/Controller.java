package com.examen.cine_fectivo.controller;

import com.examen.cine_fectivo.model.Funcion;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class Controller {

    public static final String FUNCION_POPULAR = "funcion popular";
    public static final String FUNCION_REGULAR = "funcion regular";

    @FXML public Button siguienteButton;
    @FXML public Label alertaFuncionLabel;

    @FXML public VBox datosFuncionBox;
    @FXML public TextField nombrePeliculaText;
    @FXML public ChoiceBox<String> funcionChoice;
    @FXML public ComboBox<String> salaCombo;
    @FXML public ChoiceBox<String> idiomaChoice;
    @FXML public TextField duracionText;
    @FXML public TextField entradasVendidasText;

    @FXML public VBox estadoBox;
    @FXML public Label estadoLabel;
    @FXML public Button avanzarEstadoButton;

    @FXML public VBox popularBox;
    @FXML public ChoiceBox<String> proyeccionChoice;
    @FXML public ChoiceBox<String> pantallaChoice;
    @FXML public TextField diasCarteleraText;

    @FXML public VBox regularBox;
    @FXML public CheckBox descuentoCheck;
    @FXML public CheckBox reembolsableCheck;
    @FXML public TextField entradasPromocionalesText;

    @FXML public HBox botonesFuncionBox;
    @FXML public Button guardarFuncionButton;
    @FXML public Button limpiarFuncionButton;
    @FXML public Button editarFuncionButton;
    @FXML public Button eliminarFuncionButton;

    @FXML public TableView<Funcion> funcionTable;
    @FXML public TableColumn<Funcion, String> tipoColumn;
    @FXML public TableColumn<Funcion, String> nombrePeliculaColumn;
    @FXML public TableColumn<Funcion, String> idiomaColumn;
    @FXML public TableColumn<Funcion, String> estadoColumn;
    @FXML public TableColumn<Funcion, String> precioColumn;

    @FXML public VBox cotizarBox;
    @FXML public Label cotizarTituloLabel;
    @FXML public TableView<Funcion> cotizarTable;
    @FXML public TableColumn<Funcion, Integer> idColumn;
    @FXML public TableColumn<Funcion, String> cotizarNombreColumn;
    @FXML public TableColumn<Funcion, String> cotizarTipoColumn;
    @FXML public TableColumn<Funcion, Integer> valorColumn;
    @FXML public Label brutoLabel;
    @FXML public Label descuentoLabel;
    @FXML public Label totalLabel;
    @FXML public Button cotizarButton;
    @FXML public Button borrarCotizacionButton;

    @FXML
    void initialize() {
        this.funcionChoice.getItems().addAll(FUNCION_POPULAR, FUNCION_REGULAR);
        this.seleccionarTipo(null);
    }

    @FXML
    private void irAVista2(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/examen/cine_fectivo/view2.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }

    @FXML
    private void onSeleccionarTipo() {
        this.seleccionarTipo(this.funcionChoice.getValue());
    }

    private void seleccionarTipo(String tipoFuncion) {
        this.popularBox.setDisable(!FUNCION_POPULAR.equals(tipoFuncion));
        this.regularBox.setDisable(!FUNCION_REGULAR.equals(tipoFuncion));
    }

    @FXML
    private void onSeleccionarIdioma() {
    }

    @FXML
    private void onSeleccionarProyeccion() {
    }

    @FXML
    private void onSeleccionarPantalla() {
    }

    @FXML
    private void onAvanzarEstado() {
    }

    @FXML
    private void onGuardarFuncion() {
    }

    @FXML
    private void onLimpiarFuncion() {
    }

    @FXML
    private void onEditarFuncion() {
    }

    @FXML
    private void onEliminarFuncion() {
    }

    @FXML
    private void onCotizar() {
    }

    @FXML
    private void onBorrarCotizacion() {
    }
}