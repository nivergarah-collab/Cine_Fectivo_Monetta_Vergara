module com.examen.cine_fectivo {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    // JavaFX necesita acceso por reflexión a estos paquetes
    opens com.examen.cine_fectivo to javafx.fxml;
    opens com.examen.cine_fectivo.controller to javafx.fxml;
    // opens com.examen.cine_fectivo.model to javafx.base;   // descomentar al crear la primera clase del modelo

    exports com.examen.cine_fectivo;
}