package com.examen.cine_fectivo.controller;

import com.examen.cine_fectivo.conexion.CampoError;
import com.examen.cine_fectivo.dao.PersistenciaException;
import com.examen.cine_fectivo.dao.SalaDAO;
import com.examen.cine_fectivo.dao.SalaDAOMySQL;
import com.examen.cine_fectivo.model.Sala;
import com.examen.cine_fectivo.model.Validaciones; // nuevo
import com.examen.cine_fectivo.model.enums.TipoPantalla;
import com.examen.cine_fectivo.model.enums.TipoSala;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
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
import java.util.EnumMap;
import java.util.Map;

public class SalaController {

    private static final String ESTILO_ERROR = "-fx-text-fill: #FF4C4C; -fx-font-size: 14px; -fx-font-weight: bold;";
    private static final String ESTILO_EXITO = "-fx-text-fill: #4ADE80; -fx-font-size: 14px; -fx-font-weight: bold;";

    private static final SalaDAO SALA_DAO = new SalaDAOMySQL();

    private Sala salaEditando;

    @FXML public Button volverButton;
    @FXML public Label alertaSalaLabel;
    @FXML public Label funcionLabel;

    @FXML public TextField nombreSalaText;
    @FXML public TextField capacidadText;
    @FXML public ChoiceBox<TipoPantalla> tipoPantallaChoice;
    @FXML public ChoiceBox<TipoSala> tipoSalaChoice;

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
        // Llenar listas con los enums (usan toString())
        this.tipoPantallaChoice.getItems().setAll(TipoPantalla.values());
        this.tipoSalaChoice.getItems().setAll(TipoSala.values());

        // Configurar alerta inicial oculta
        this.alertaSalaLabel.setWrapText(true);
        limpiarAlerta();

        try {
            MainController.cargarDatos();
        } catch (PersistenciaException e) {
            setAlerta(e.getMessage(), true);
        }

        // Configurar salaTable con la lista compartida en memoria
        this.nombreSalaColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getNombre()));
        this.capacidadColumn.setCellValueFactory(data ->
                new SimpleStringProperty(String.valueOf(data.getValue().getCapacidad())));
        this.tipoPantallaColumn.setCellValueFactory(data ->
                new SimpleStringProperty(String.valueOf(data.getValue().getPantalla())));
        this.tipoSalaColumn.setCellValueFactory(data ->
                new SimpleStringProperty(String.valueOf(data.getValue().getTipoSala())));
        this.funcionesColumn.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getFunciones().size()).asObject());
        this.salaTable.setItems(MainController.SALAS);

        this.salaTable.getSelectionModel().selectedItemProperty().addListener((obs, anterior, actual) ->
                actualizarResumenFunciones(actual));

        actualizarModoFormulario();
        actualizarResumenFunciones(null);
    }

    private void setAlerta(String mensaje, boolean esError) {
        if (mensaje == null || mensaje.isBlank()) {
            limpiarAlerta();
            return;
        }
        this.alertaSalaLabel.setText(mensaje);
        this.alertaSalaLabel.setStyle(esError ? ESTILO_ERROR : ESTILO_EXITO);
        this.alertaSalaLabel.setVisible(true);
        this.alertaSalaLabel.setManaged(true);
    }

    private void limpiarAlerta() {
        this.alertaSalaLabel.setText("");
        this.alertaSalaLabel.setVisible(false);
        this.alertaSalaLabel.setManaged(false);
    }

    // por elimina
    private int leerEntero(TextField campo, String nombreCampo) {
        String texto = campo.getText() == null ? "" : campo.getText().trim();
        if (texto.isEmpty()) {
            throw new IllegalArgumentException("El campo '" + nombreCampo + "' es obligatorio y debe ser un numero entero.");
        }
        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("El campo '" + nombreCampo + "' debe contener un numero entero valido.");
        }
    }

    private Integer leerEntero(TextField campo, String nombreCampo, CampoError clave, Map<CampoError, String> errores) {
        String texto = campo.getText() == null ? "" : campo.getText().trim();
        if (texto.isEmpty()) {
            errores.put(clave, "El campo '" + nombreCampo + "' es obligatorio y debe ser un numero entero.");
            return null;
        }
        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            errores.put(clave, "El campo '" + nombreCampo + "' debe contener un numero entero valido.");
            return null;
        }
    }

    private void agregar(Map<CampoError, String> errores, CampoError clave, String error) {
        if (error != null) {
            errores.putIfAbsent(clave, error);
        }
    }
// ----------------------

    // por eliminar: sin uso
    private <T> T requerirSeleccion(T valor, String nombreCampo) {
        if (valor == null) {
            throw new IllegalArgumentException("Debe seleccionar una opcion para '" + nombreCampo + "'.");
        }
        return valor;
    }

    private void actualizarModoFormulario() {
        boolean editando = this.salaEditando != null;
        this.guardarSalaButton.setText(editando ? "Actualizar" : "Guardar");
        this.limpiarSalaButton.setText(editando ? "Cancelar" : "Limpiar");
    }

    private void actualizarResumenFunciones(Sala sala) {
        if (this.funcionLabel == null) {
            return;
        }
        if (sala == null) {
            this.funcionLabel.setText("");
        } else {
            this.funcionLabel.setText("Funciones en " + sala.getNombre() + ": " + sala.resumenFunciones());
        }
        this.funcionLabel.setVisible(true);
    }

    @FXML
    private void volverAVista1(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/com/examen/cine_fectivo/main-view.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            setAlerta("No se pudo volver a la vista de funciones.", true);
        }
    }

    @FXML
    private void onGuardarSala() {
        try {
            String nombre = this.nombreSalaText.getText();
            TipoPantalla pantalla = this.tipoPantallaChoice.getValue();
            TipoSala tipoSala = this.tipoSalaChoice.getValue();

            Map<CampoError, String> errores = new EnumMap<>(CampoError.class);

            Integer capacidad = leerEntero(this.capacidadText, "Capacidad", CampoError.CAPACIDAD, errores);
            agregar(errores, CampoError.PANTALLA_SALA, Validaciones.errorTipoPantalla(pantalla));
            agregar(errores, CampoError.TIPO_SALA, Validaciones.errorTipoSala(tipoSala));
            agregar(errores, CampoError.NOMBRE_SALA, Validaciones.errorNombreSala(nombre));
            if (capacidad != null) {
                agregar(errores, CampoError.CAPACIDAD, Validaciones.errorCapacidad(capacidad, this.salaEditando));
            }
            if (pantalla != null) {
                agregar(errores, CampoError.PANTALLA_SALA, Validaciones.errorPantallaConFunciones(pantalla, this.salaEditando));
            }

            if (!errores.isEmpty()) {
                setAlerta(errores.values().iterator().next(), true);
                return;
            }

            if (this.salaEditando == null) {
                Sala nueva = new Sala(nombre, capacidad, pantalla, tipoSala);
                SALA_DAO.insertar(nueva);
                MainController.SALAS.add(nueva);
                limpiarFormularioSinBorrarAlerta();
                setAlerta("Sala creada correctamente.", false);
            } else {
                String nombreAnt = this.salaEditando.getNombre();
                int capacidadAnt = this.salaEditando.getCapacidad();
                TipoPantalla pantallaAnt = this.salaEditando.getPantalla();
                TipoSala tipoSalaAnt = this.salaEditando.getTipoSala();

                try {
                    this.salaEditando.setNombre(nombre);
                    this.salaEditando.setCapacidad(capacidad);
                    this.salaEditando.setPantalla(pantalla);
                    this.salaEditando.setTipoSala(tipoSala);
                    SALA_DAO.actualizar(this.salaEditando);
                } catch (IllegalArgumentException | PersistenciaException e) {
                    this.salaEditando.setNombre(nombreAnt);
                    this.salaEditando.setCapacidad(capacidadAnt);
                    this.salaEditando.setPantalla(pantallaAnt);
                    this.salaEditando.setTipoSala(tipoSalaAnt);
                    throw e;
                }

                this.salaTable.refresh();
                limpiarFormularioSinBorrarAlerta();
                setAlerta("Sala actualizada correctamente.", false);
            }
        } catch (IllegalArgumentException | PersistenciaException e) {
            setAlerta(e.getMessage(), true);
        }
    }
// ----------------------

    @FXML
    private void onLimpiarSala() {
        limpiarFormularioSinBorrarAlerta();
        limpiarAlerta();
    }

    private void limpiarFormularioSinBorrarAlerta() {
        this.salaEditando = null;
        this.nombreSalaText.clear();
        this.capacidadText.clear();
        this.tipoPantallaChoice.setValue(null);
        this.tipoSalaChoice.setValue(null);
        this.salaTable.getSelectionModel().clearSelection();
        actualizarModoFormulario();
        actualizarResumenFunciones(null);
    }

    @FXML
    private void onEditarSala() {
        Sala seleccionada = this.salaTable.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            setAlerta("Seleccione una sala de la tabla para editar.", true);
            return;
        }

        this.salaEditando = seleccionada;
        this.nombreSalaText.setText(seleccionada.getNombre());
        this.capacidadText.setText(String.valueOf(seleccionada.getCapacidad()));
        this.tipoPantallaChoice.setValue(seleccionada.getPantalla());
        this.tipoSalaChoice.setValue(seleccionada.getTipoSala());

        actualizarModoFormulario();
        actualizarResumenFunciones(seleccionada);
        setAlerta("Editando sala: " + seleccionada.getNombre(), false);
    }

    @FXML
    private void onEliminarSala() {
        Sala seleccionada = this.salaTable.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            setAlerta("Seleccione una sala de la tabla para eliminar.", true);
            return;
        }
        if (!seleccionada.getFunciones().isEmpty()) {
            setAlerta("No se puede eliminar la sala porque tiene " + seleccionada.getFunciones().size() + " funcion(es) asociada(s).", true);
            return;
        }

        try {
            SALA_DAO.eliminar(seleccionada.getId());
        } catch (PersistenciaException e) {
            setAlerta(e.getMessage(), true);
            return;
        }

        MainController.SALAS.remove(seleccionada);
        if (this.salaEditando == seleccionada) {
            limpiarFormularioSinBorrarAlerta();
        } else {
            actualizarResumenFunciones(this.salaTable.getSelectionModel().getSelectedItem());
        }
        setAlerta("Sala eliminada correctamente.", false);
    }
}