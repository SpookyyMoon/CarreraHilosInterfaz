module com.example.carrerahilosinterfaz {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.carrerahilosinterfaz to javafx.fxml;
    exports com.example.carrerahilosinterfaz;
}