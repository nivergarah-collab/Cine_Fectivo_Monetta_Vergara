package com.examen.cine_fectivo;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class App extends Application {
    private static final String VISTA = "/com/examen/cine_fectivo/main-view.fxml";
    @Override
    public void start(Stage stage) throws IOException {
        URL vista =App.class.getResource(VISTA);
        if (vista == null) {
            throw new IllegalStateException("No se encontro vista.");
        }
        Parent root = FXMLLoader.load(vista);
        stage.setTitle("Cartelera de Cine Fectivo");
        stage.setScene(new Scene(root));
        stage.show();
    }
}
