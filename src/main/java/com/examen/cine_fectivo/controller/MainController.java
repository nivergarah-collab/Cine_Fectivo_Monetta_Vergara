package com.examen.cine_fectivo.controller;

import com.examen.cine_fectivo.conexion.CampoError;
import com.examen.cine_fectivo.dao.FuncionDAO;
import com.examen.cine_fectivo.dao.FuncionDAOMySQL;
import com.examen.cine_fectivo.dao.PersistenciaException;
import com.examen.cine_fectivo.dao.SalaDAO;
import com.examen.cine_fectivo.dao.SalaDAOMySQL;
import com.examen.cine_fectivo.model.Funcion;
import com.examen.cine_fectivo.model.FuncionPopular;
import com.examen.cine_fectivo.model.FuncionRegular;
import com.examen.cine_fectivo.model.Proyectable;
import com.examen.cine_fectivo.model.Sala;
import com.examen.cine_fectivo.model.Validaciones; // nuevo
import com.examen.cine_fectivo.model.enums.EstadoFuncion;
import com.examen.cine_fectivo.model.enums.FormatoProyeccion;
import com.examen.cine_fectivo.model.enums.Idioma;
import com.examen.cine_fectivo.model.enums.TipoPantalla;
import com.examen.cine_fectivo.model.enums.TipoSala;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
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
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class MainController {

    public static final String FUNCION_POPULAR = "funcion popular";
    public static final String FUNCION_REGULAR = "funcion regular";

    // Constantes de texto que guardan estilo JavaFX para cambiar apariencia de las alertas
    private static final String ESTILO_ERROR = "-fx-text-fill: #FF4C4C; -fx-font-size: 14px; -fx-font-weight: bold;";
    private static final String ESTILO_EXITO = "-fx-text-fill: #4ADE80; -fx-font-size: 14px; -fx-font-weight: bold;";

    private static final SalaDAO SALA_DAO = new SalaDAOMySQL();
    private static final FuncionDAO FUNCION_DAO = new FuncionDAOMySQL();

    public static final ObservableList<Sala> SALAS = FXCollections.observableArrayList();
    public static final ObservableList<Funcion> FUNCIONES = FXCollections.observableArrayList();
    public static final ObservableList<Funcion> COTIZACION = FXCollections.observableArrayList();

    private static boolean datosCargados = false;

    // --------------------------------------------------------------------------------------------------

    private Funcion funcionEditando;

    // Implementacion de interfaz
    @FXML
    public Button siguienteButton;
    @FXML
    public Label alertaFuncionLabel;

    @FXML
    public VBox datosFuncionBox;
    @FXML
    public TextField nombrePeliculaText;
    @FXML
    public ChoiceBox<String> funcionChoice;
    @FXML
    public ComboBox<Sala> salaCombo;
    @FXML
    public ChoiceBox<Idioma> idiomaChoice;
    @FXML
    public TextField duracionText;
    @FXML
    public TextField entradasVendidasText;

    @FXML
    public VBox estadoBox;
    @FXML
    public Label estadoLabel;
    @FXML
    public Button avanzarEstadoButton;

    @FXML
    public VBox popularBox;
    @FXML
    public ChoiceBox<FormatoProyeccion> proyeccionChoice;
    @FXML
    public ChoiceBox<TipoPantalla> pantallaChoice;
    @FXML
    public TextField diasCarteleraText;

    @FXML
    public VBox regularBox;
    @FXML
    public CheckBox descuentoCheck;
    @FXML
    public CheckBox reembolsableCheck;
    @FXML
    public TextField entradasPromocionalesText;

    @FXML
    public HBox botonesFuncionBox;
    @FXML
    public Button guardarFuncionButton;
    @FXML
    public Button limpiarFuncionButton;
    @FXML
    public Button editarFuncionButton;
    @FXML
    public Button eliminarFuncionButton;

    @FXML
    public TableView<Funcion> funcionTable;
    @FXML
    public TableColumn<Funcion, String> tipoColumn;
    @FXML
    public TableColumn<Funcion, String> nombrePeliculaColumn;
    @FXML
    public TableColumn<Funcion, String> idiomaColumn;
    @FXML
    public TableColumn<Funcion, String> estadoColumn;
    @FXML
    public TableColumn<Funcion, String> precioColumn;

    @FXML
    public VBox cotizarBox;
    @FXML
    public Label cotizarTituloLabel;
    @FXML
    public TableView<Funcion> cotizarTable;
    @FXML
    public TableColumn<Funcion, Integer> idColumn;
    @FXML
    public TableColumn<Funcion, String> cotizarNombreColumn;
    @FXML
    public TableColumn<Funcion, String> cotizarTipoColumn;
    @FXML
    public TableColumn<Funcion, Integer> valorColumn;
    @FXML
    public Label brutoLabel;
    @FXML
    public Label descuentoLabel;
    @FXML
    public Label totalLabel;
    @FXML
    public Button cotizarButton;

    @FXML
    public Button borrarElementoButton;

    @FXML
    public Button borrarCotizacionButton;

    public static void cargarDatos() throws PersistenciaException {
        if (datosCargados) {
            return;
        }
        List<Sala> salas = SALA_DAO.obtenerTodos();
        SALAS.setAll(salas);
        FUNCIONES.setAll(FUNCION_DAO.obtenerTodos(salas));
        datosCargados = true;
    }

    // ---------------------------------------------------------------------------------------------------

    @FXML
    void initialize() {
        // Llenar controles con opciones y enums (usan toString())
        this.funcionChoice.getItems().setAll(FUNCION_POPULAR, FUNCION_REGULAR);
        this.idiomaChoice.getItems().setAll(Idioma.values());
        this.proyeccionChoice.getItems().setAll(FormatoProyeccion.values());
        this.pantallaChoice.getItems().setAll(TipoPantalla.values());
        this.salaCombo.setItems(SALAS);

        // Configurar alerta inicial oculta
        this.alertaFuncionLabel.setWrapText(true);
        limpiarAlerta();

        try {
            cargarDatos();
        } catch (PersistenciaException e) {
            setAlerta(e.getMessage(), true);
        }

        // Configurar tablas en memoria
        configurarTablas();

        // Actualizar controles de estado al seleccionar fila en funcionTable
        this.funcionTable.getSelectionModel().selectedItemProperty().addListener((obs, anterior, actual) -> {
            if (this.funcionEditando == null) {
                actualizarPanelEstado(actual);
            }
        });

        // Estado inicial del formulario y de la cotizacion
        this.seleccionarTipo(null);
        actualizarModoFormulario();
        actualizarPanelEstado(null);
        actualizarCotizacion();
    }

    private void configurarTablas() {
        this.tipoColumn.setCellValueFactory(data ->
                new SimpleStringProperty(obtenerTipoTexto(data.getValue())));
        this.nombrePeliculaColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getTituloPelicula()));
        this.idiomaColumn.setCellValueFactory(data ->
                new SimpleStringProperty(String.valueOf(data.getValue().getIdioma())));
        this.estadoColumn.setCellValueFactory(data ->
                new SimpleStringProperty(String.valueOf(data.getValue().getEstado())));
        this.precioColumn.setCellValueFactory(data ->
                new SimpleStringProperty("$" + data.getValue().calcularValor()));
        this.funcionTable.setItems(FUNCIONES);

        this.idColumn.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getId()).asObject());
        this.cotizarNombreColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getTituloPelicula()));
        this.cotizarTipoColumn.setCellValueFactory(data ->
                new SimpleStringProperty(obtenerTipoTexto(data.getValue())));
        this.valorColumn.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().calcularValor()).asObject());
        this.cotizarTable.setItems(COTIZACION);
    }

    private void setAlerta(String mensaje, boolean esError) {
        if (mensaje == null || mensaje.isBlank()) {
            limpiarAlerta();
            return;
        }
        this.alertaFuncionLabel.setText(mensaje);
        this.alertaFuncionLabel.setStyle(esError ? ESTILO_ERROR : ESTILO_EXITO);
        this.alertaFuncionLabel.setVisible(true);
        this.alertaFuncionLabel.setManaged(true);
    }

    private void limpiarAlerta() {
        this.alertaFuncionLabel.setText("");
        this.alertaFuncionLabel.setVisible(false);
        this.alertaFuncionLabel.setManaged(false);
    }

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

    private <T> T requerirSeleccion(T valor, String nombreCampo) {
        if (valor == null) {
            throw new IllegalArgumentException("Debe seleccionar una opcion para '" + nombreCampo + "'.");
        }
        return valor;
    }

    private <E extends Enum<E>> E resolverEnum(Object valor, Class<E> enumClass, String nombreCampo) {
        if (valor == null) {
            throw new IllegalArgumentException("El campo '" + nombreCampo + "' no tiene un valor valido.");
        }
        if (enumClass.isInstance(valor)) {
            return enumClass.cast(valor);
        }
        String limpio = String.valueOf(valor).trim();
        if (limpio.isEmpty()) {
            throw new IllegalArgumentException("El campo '" + nombreCampo + "' no tiene un valor valido.");
        }
        for (E constante : enumClass.getEnumConstants()) {
            if (constante.name().equalsIgnoreCase(limpio) || constante.toString().equalsIgnoreCase(limpio)) {
                return constante;
            }
        }
        throw new IllegalArgumentException("Valor no valido para '" + nombreCampo + "': " + limpio);
    }

    private String obtenerTipoTexto(Funcion funcion) {
        return (funcion instanceof FuncionPopular) ? "Popular" : "Regular";
    }

    private void actualizarModoFormulario() {
        boolean editando = this.funcionEditando != null;
        this.funcionChoice.setDisable(editando);
        this.guardarFuncionButton.setText(editando ? "Actualizar" : "Guardar");
        this.limpiarFuncionButton.setText(editando ? "Cancelar" : "Limpiar");
    }

    private void actualizarPanelEstado(Funcion funcion) {
        if (funcion == null) {
            this.estadoLabel.setText(EstadoFuncion.PROGRAMADA.toString());
            this.avanzarEstadoButton.setText("Iniciar funcion");
            this.avanzarEstadoButton.setDisable(true);
            return;
        }
        this.estadoLabel.setText(String.valueOf(funcion.getEstado()));
        if (funcion instanceof Proyectable p && p.paraProyectar()) {
            this.avanzarEstadoButton.setText("Iniciar funcion");
            this.avanzarEstadoButton.setDisable(false);
        } else if (funcion instanceof Proyectable p && p.paraFinalizar()) {
            this.avanzarEstadoButton.setText("Finalizar funcion");
            this.avanzarEstadoButton.setDisable(false);
        } else {
            this.avanzarEstadoButton.setText("Finalizada");
            this.avanzarEstadoButton.setDisable(true);
        }
    }

    private void actualizarCotizacion() {
        int bruto = 0;
        for (Funcion f : COTIZACION) {
            bruto += f.calcularValor();
        }
        int descuento = (COTIZACION.size() >= 3) ? (int) Math.round(bruto * 0.10) : 0;
        int total = bruto - descuento;

        this.brutoLabel.setText("$" + bruto);
        this.descuentoLabel.setText(descuento > 0 ? "-$" + descuento + " (10%)" : "$0");
        this.totalLabel.setText("$" + total);

        this.cotizarTable.refresh();

        boolean hayCotizacion = !COTIZACION.isEmpty();
        this.cotizarBox.setVisible(hayCotizacion);
        this.cotizarBox.setManaged(hayCotizacion);
        this.borrarCotizacionButton.setDisable(!hayCotizacion);
        this.borrarElementoButton.setDisable(!hayCotizacion);
    }



    @FXML
    private void irAVista2(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/com/examen/cine_fectivo/sala-view.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            setAlerta("No se pudo abrir la vista de salas.", true);
        }
    }

    @FXML
    private void onSeleccionarTipo() {
        this.seleccionarTipo(this.funcionChoice.getValue());
    }

    private void seleccionarTipo(String tipoFuncion) {
        this.popularBox.setDisable(!FUNCION_POPULAR.equals(tipoFuncion));
        this.regularBox.setDisable(!FUNCION_REGULAR.equals(tipoFuncion));
    }

    // por eliminar: vacio, quitar tambien su onAction del FXML
    @FXML
    private void onSeleccionarIdioma() {
        //candidato a elimirar
    }

    // por eliminar: vacio, quitar tambien su onAction del FXML
    @FXML
    private void onSeleccionarProyeccion() {
    }

    // por eliminar: vacio, quitar tambien su onAction del FXML
    @FXML
    private void onSeleccionarPantalla() {
    }

    @FXML
    private void onAvanzarEstado() {
        Funcion objetivo = this.funcionEditando != null
                ? this.funcionEditando
                : this.funcionTable.getSelectionModel().getSelectedItem();

        if (objetivo == null) {
            setAlerta("Seleccione una funcion para avanzar su estado.", true);
            return;
        }

        try {
            if (objetivo instanceof Proyectable p && (p.paraProyectar() || p.paraFinalizar())) {
                EstadoFuncion estadoAnterior = objetivo.getEstado();
                objetivo.avanzarEstado();
                try {
                    FUNCION_DAO.actualizar(objetivo);
                } catch (PersistenciaException e) {
                    objetivo.setEstado(estadoAnterior);
                    throw e;
                }
                this.funcionTable.refresh();
                actualizarPanelEstado(objetivo);
                setAlerta("Estado actualizado a: " + objetivo.getEstado(), false);
            } else {
                setAlerta("La funcion ya finalizo; no puede avanzar de estado.", true);
            }
        } catch (IllegalArgumentException | PersistenciaException e) {
            setAlerta(e.getMessage(), true);
        }
    }

    @FXML
    private void onGuardarFuncion() {
        try {
            String tipo = this.funcionChoice.getValue();
            String titulo = this.nombrePeliculaText.getText();
            Sala sala = this.salaCombo.getValue();
            Idioma idioma = this.idiomaChoice.getValue();
            boolean esPopular = FUNCION_POPULAR.equals(tipo);
            boolean esRegular = FUNCION_REGULAR.equals(tipo);
            boolean creando = this.funcionEditando == null;

            Map<CampoError, String> errores = new EnumMap<>(CampoError.class);

            if (!esPopular && !esRegular) {
                errores.put(CampoError.TIPO_FUNCION, "Debe seleccionar un tipo de funcion.");
            }
            agregar(errores, CampoError.SALA, Validaciones.errorSala(sala));
            agregar(errores, CampoError.IDIOMA, Validaciones.errorIdioma(idioma));
            Integer duracion = leerEntero(this.duracionText, "Duracion", CampoError.DURACION, errores);
            Integer vendidas = leerEntero(this.entradasVendidasText, "Entradas vendidas", CampoError.ENTRADAS_VENDIDAS, errores);

            Integer promocionales = null;
            TipoPantalla pantalla = null;
            Integer dias = null;
            if (esRegular) {
                promocionales = leerEntero(this.entradasPromocionalesText, "Entradas promocionales", CampoError.PROMOCIONALES, errores);
            }
            if (esPopular) {
                pantalla = this.pantallaChoice.getValue();
                agregar(errores, CampoError.FORMATO, Validaciones.errorFormato(this.proyeccionChoice.getValue()));
                agregar(errores, CampoError.TIPO_PANTALLA, Validaciones.errorTipoPantalla(pantalla));
                dias = leerEntero(this.diasCarteleraText, "Dias en cartelera", CampoError.DIAS_CARTELERA, errores);
            }

            agregar(errores, CampoError.TITULO, Validaciones.errorTitulo(titulo));
            if (duracion != null) {
                agregar(errores, CampoError.DURACION, Validaciones.errorDuracion(duracion));
            }
            if (vendidas != null && sala != null) {
                agregar(errores, CampoError.ENTRADAS_VENDIDAS, Validaciones.errorEntradasVendidas(vendidas, 0, sala));
            }
            if (esRegular && promocionales != null && vendidas != null && sala != null) {
                agregar(errores, CampoError.PROMOCIONALES, Validaciones.errorEntradasPromocionales(promocionales, vendidas, sala));
            }
            if (esPopular && pantalla != null && sala != null) {
                agregar(errores, CampoError.TIPO_PANTALLA, Validaciones.errorPantallaCompatible(pantalla, sala));
            }
            if (esPopular && dias != null) {
                agregar(errores, CampoError.DIAS_CARTELERA, Validaciones.errorDiasCartelera(dias));
            }
            if (sala != null && (creando || sala != this.funcionEditando.getSala())) {
                agregar(errores, CampoError.SALA, Validaciones.errorCupoSala(sala));
            }

            if (!errores.isEmpty()) {
                setAlerta(errores.values().iterator().next(), true);
                return;
            }

            if (this.funcionEditando == null) {
                Funcion nueva = crearFuncionDesdeFormulario(tipo, titulo, duracion, vendidas, sala, idioma);
                try {
                    FUNCION_DAO.insertar(nueva);
                } catch (PersistenciaException e) {
                    sala.quitarFuncion(nueva);
                    throw e;
                }
                FUNCIONES.add(nueva);
                limpiarFormularioSinBorrarAlerta();
                setAlerta("Funcion guardada correctamente.", false);
            } else {
                actualizarFuncionEditando(titulo, duracion, vendidas, sala, idioma);
                this.funcionTable.refresh();
                actualizarCotizacion();
                limpiarFormularioSinBorrarAlerta();
                setAlerta("Funcion actualizada correctamente.", false);
            }
        } catch (IllegalArgumentException | PersistenciaException e) {
            setAlerta(e.getMessage(), true);
        }
    }
// ----------------------

    private Funcion crearFuncionDesdeFormulario(String tipo, String titulo, int duracion, int vendidas, Sala sala, Idioma idioma) {
        if (FUNCION_POPULAR.equals(tipo)) {
            FormatoProyeccion formato = requerirSeleccion(this.proyeccionChoice.getValue(), "Formato Proyeccion");
            TipoPantalla pantalla = requerirSeleccion(this.pantallaChoice.getValue(), "Tipo de Pantalla");
            int dias = leerEntero(this.diasCarteleraText, "Dias en cartelera");
            return new FuncionPopular(titulo, duracion, vendidas, sala, idioma, formato, pantalla, dias);
        }
        if (FUNCION_REGULAR.equals(tipo)) {
            boolean aplicaDescuento = this.descuentoCheck.isSelected();
            boolean puedeReembolsarse = this.reembolsableCheck.isSelected();
            int promocionales = leerEntero(this.entradasPromocionalesText, "Entradas promocionales");
            return new FuncionRegular(titulo, duracion, vendidas, sala, idioma, aplicaDescuento, puedeReembolsarse, promocionales);
        }
        throw new IllegalArgumentException("Tipo de funcion no valido.");
    }

    private void actualizarFuncionEditando(String titulo, int duracion, int vendidas, Sala salaNueva, Idioma idioma) throws PersistenciaException {
        Sala salaAnterior = this.funcionEditando.getSala();

        // Si cambia de sala, validamos creando una nueva instancia para evitar bloqueos cruzados de pantalla/capacidad
        if (salaNueva != salaAnterior) {
            String tipo = (this.funcionEditando instanceof FuncionPopular) ? FUNCION_POPULAR : FUNCION_REGULAR;
            Funcion reemplazo = crearFuncionDesdeFormulario(tipo, titulo, duracion, vendidas, salaNueva, idioma);
            reemplazo.setId(this.funcionEditando.getId());
            reemplazo.setEstado(this.funcionEditando.getEstado());

            try {
                FUNCION_DAO.actualizar(reemplazo);
            } catch (PersistenciaException e) {
                salaNueva.quitarFuncion(reemplazo);
                throw e;
            }

            salaAnterior.quitarFuncion(this.funcionEditando);

            int idxFunc = FUNCIONES.indexOf(this.funcionEditando);
            if (idxFunc >= 0) {
                FUNCIONES.set(idxFunc, reemplazo);
            }
            int idxCot = COTIZACION.indexOf(this.funcionEditando);
            if (idxCot >= 0) {
                COTIZACION.set(idxCot, reemplazo);
            }
            return;
        }
        // Misma sala: actualizacion in-place con respaldo ante cualquier IllegalArgumentException
        if (this.funcionEditando instanceof FuncionPopular fp) {
            String tituloAnt = fp.getTituloPelicula();
            int duracionAnt = fp.getDuracion();
            int vendidasAnt = fp.getNumeroEntradasVendidas();
            Idioma idiomaAnt = resolverEnum(fp.getIdioma(), Idioma.class, "Idioma");
            FormatoProyeccion formatoAnt = resolverEnum(fp.getFormato(), FormatoProyeccion.class, "Formato Proyeccion");
            TipoPantalla pantallaAnt = resolverEnum(fp.getTipoPantalla(), TipoPantalla.class, "Tipo de Pantalla");
            int diasAnt = fp.getDiasEnCartelera();

            try {
                FormatoProyeccion formato = requerirSeleccion(this.proyeccionChoice.getValue(), "Formato Proyeccion");
                TipoPantalla pantalla = requerirSeleccion(this.pantallaChoice.getValue(), "Tipo de Pantalla");
                int dias = leerEntero(this.diasCarteleraText, "Dias en cartelera");

                fp.setTituloPelicula(titulo);
                fp.setDuracion(duracion);
                fp.setNumeroEntradasVendidas(vendidas);
                fp.setIdioma(idioma);
                fp.setFormato(formato);
                fp.setTipoPantalla(pantalla);
                fp.setDiasEnCartelera(dias);
                FUNCION_DAO.actualizar(fp);
            } catch (IllegalArgumentException | PersistenciaException e) {
                fp.setTituloPelicula(tituloAnt);
                fp.setDuracion(duracionAnt);
                fp.setNumeroEntradasVendidas(vendidasAnt);
                fp.setIdioma(idiomaAnt);
                fp.setFormato(formatoAnt);
                fp.setTipoPantalla(pantallaAnt);
                fp.setDiasEnCartelera(diasAnt);
                throw e;
            }
        } else if (this.funcionEditando instanceof FuncionRegular fr) {
            String tituloAnt = fr.getTituloPelicula();
            int duracionAnt = fr.getDuracion();
            int vendidasAnt = fr.getNumeroEntradasVendidas();
            Idioma idiomaAnt = resolverEnum(fr.getIdioma(), Idioma.class, "Idioma");
            boolean descuentoAnt = fr.isAplicaDescuento();
            boolean reembolsoAnt = fr.isPuedeReembolsarse();
            int promoAnt = fr.getEntradasPromocionales();

            try {
                boolean aplicaDescuento = this.descuentoCheck.isSelected();
                boolean puedeReembolsarse = this.reembolsableCheck.isSelected();
                int promocionales = leerEntero(this.entradasPromocionalesText, "Entradas promocionales");

                fr.setTituloPelicula(titulo);
                fr.setDuracion(duracion);
                fr.setIdioma(idioma);
                fr.setAplicaDescuento(aplicaDescuento);
                fr.setPuedeReembolsarse(puedeReembolsarse);

                // Se resetean promocionales a 0 temporalmente para evitar falsos choques al cambiar ambos numeros a la vez
                fr.setEntradasPromocionales(0);
                fr.setNumeroEntradasVendidas(vendidas);
                fr.setEntradasPromocionales(promocionales);
                FUNCION_DAO.actualizar(fr);
            } catch (IllegalArgumentException | PersistenciaException e) {
                fr.setTituloPelicula(tituloAnt);
                fr.setDuracion(duracionAnt);
                fr.setIdioma(idiomaAnt);
                fr.setAplicaDescuento(descuentoAnt);
                fr.setPuedeReembolsarse(reembolsoAnt);
                fr.setEntradasPromocionales(0);
                fr.setNumeroEntradasVendidas(vendidasAnt);
                fr.setEntradasPromocionales(promoAnt);
                throw e;
            }
        }
    }

    @FXML
    private void onLimpiarFuncion() {
        limpiarFormularioSinBorrarAlerta();
        limpiarAlerta();
    }

    private void limpiarFormularioSinBorrarAlerta() {
        this.funcionEditando = null;
        this.nombrePeliculaText.clear();
        this.funcionChoice.setValue(null);
        this.salaCombo.setValue(null);
        this.idiomaChoice.setValue(null);
        this.duracionText.clear();
        this.entradasVendidasText.clear();

        this.proyeccionChoice.setValue(null);
        this.pantallaChoice.setValue(null);
        this.diasCarteleraText.clear();

        this.descuentoCheck.setSelected(false);
        this.reembolsableCheck.setSelected(false);
        this.entradasPromocionalesText.clear();

        this.funcionTable.getSelectionModel().clearSelection();
        this.seleccionarTipo(null);
        actualizarModoFormulario();
        actualizarPanelEstado(null);
    }

    @FXML
    private void onEditarFuncion() {
        Funcion seleccionada = this.funcionTable.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            setAlerta("Seleccione una funcion de la tabla para editar.", true);
            return;
        }

        if (seleccionada.getEstado() == EstadoFuncion.FINALIZADA) {
            setAlerta("No se puede editar una funcion que ya esta finalizada.", true);
            return;
        }

        this.funcionEditando = seleccionada;
        this.nombrePeliculaText.setText(seleccionada.getTituloPelicula());
        this.salaCombo.setValue(seleccionada.getSala());
        this.idiomaChoice.setValue(resolverEnum(seleccionada.getIdioma(), Idioma.class, "Idioma"));
        this.duracionText.setText(String.valueOf(seleccionada.getDuracion()));
        this.entradasVendidasText.setText(String.valueOf(seleccionada.getNumeroEntradasVendidas()));

        if (seleccionada instanceof FuncionPopular fp) {
            this.funcionChoice.setValue(FUNCION_POPULAR);
            this.seleccionarTipo(FUNCION_POPULAR);
            this.proyeccionChoice.setValue(resolverEnum(fp.getFormato(), FormatoProyeccion.class, "Formato Proyeccion"));
            this.pantallaChoice.setValue(resolverEnum(fp.getTipoPantalla(), TipoPantalla.class, "Tipo de Pantalla"));
            this.diasCarteleraText.setText(String.valueOf(fp.getDiasEnCartelera()));

            this.descuentoCheck.setSelected(false);
            this.reembolsableCheck.setSelected(false);
            this.entradasPromocionalesText.clear();
        } else if (seleccionada instanceof FuncionRegular fr) {
            this.funcionChoice.setValue(FUNCION_REGULAR);
            this.seleccionarTipo(FUNCION_REGULAR);
            this.descuentoCheck.setSelected(fr.isAplicaDescuento());
            this.reembolsableCheck.setSelected(fr.isPuedeReembolsarse());
            this.entradasPromocionalesText.setText(String.valueOf(fr.getEntradasPromocionales()));

            this.proyeccionChoice.setValue(null);
            this.pantallaChoice.setValue(null);
            this.diasCarteleraText.clear();
        }

        actualizarModoFormulario();
        actualizarPanelEstado(seleccionada);
        setAlerta("Editando funcion: " + seleccionada.getTituloPelicula(), false);
    }
    @FXML
    private void onEliminarFuncion() {
        Funcion seleccionada = this.funcionTable.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            setAlerta("Seleccione una funcion de la tabla para eliminar.", true);
            return;
        }

        try {
            FUNCION_DAO.eliminar(seleccionada.getId());
        } catch (PersistenciaException e) {
            setAlerta(e.getMessage(), true);
            return;
        }

        seleccionada.getSala().quitarFuncion(seleccionada);
        FUNCIONES.remove(seleccionada);
        COTIZACION.remove(seleccionada);

        if (this.funcionEditando == seleccionada) {
            limpiarFormularioSinBorrarAlerta();
        } else {
            actualizarPanelEstado(this.funcionTable.getSelectionModel().getSelectedItem());
        }

        actualizarCotizacion();
        setAlerta("Funcion eliminada correctamente.", false);
    }

    @FXML
    private void onCotizar() {
        Funcion seleccionada = this.funcionTable.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            setAlerta("Seleccione una funcion de la tabla para agregar a la cotizacion.", true);
            return;
        }
        if (COTIZACION.contains(seleccionada)) {
            setAlerta("La funcion seleccionada ya esta en la cotizacion.", true);
            return;
        }

        COTIZACION.add(seleccionada);
        actualizarCotizacion();
        setAlerta("Funcion agregada a la cotizacion.", false);
    }

    @FXML
    private void onBorrarCotizacion() {
        if (COTIZACION.isEmpty()) {
            setAlerta("No hay funciones en la cotizacion para borrar.", true);
            return;
        }
        COTIZACION.clear();
        actualizarCotizacion();
        setAlerta("Cotizacion limpiada.", false);
    }

    @FXML
    private void onBorrarElementoCotizacion() {
        Funcion seleccionada = this.cotizarTable.getSelectionModel().getSelectedItem();
        if(seleccionada == null) {
            setAlerta("Seleccione una funcion de la tabla para eliminar.", true);
            return;
        }
        COTIZACION.remove(seleccionada);
        actualizarCotizacion();
        setAlerta("Funcion quitada de la cotizacion.", false);
    }
}