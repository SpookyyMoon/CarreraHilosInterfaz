package com.example.carrerahilosinterfaz;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.ArrayList;
import java.util.Objects;

public class HelloController {
    final int DISTANCIA_TOTAL = 500;

    @FXML private ImageView cocheUnoCarrera, cocheDosCarrera, cocheTresCarrera, cocheCuatroCarrera;
    @FXML private Label posicionPodioCocheUno, posicionPodioCocheDos, posicionPodioCocheTres, posicionPodioCocheCuatro;

    @FXML
    public void initialize() {
        Image imagenCoche = new Image(Objects.requireNonNull(getClass().getResource("/com/example/carrerahilosinterfaz/raw/coche.png")).toExternalForm());

        cocheUnoCarrera.setImage(imagenCoche);
        cocheDosCarrera.setImage(imagenCoche);
        cocheTresCarrera.setImage(imagenCoche);
        cocheCuatroCarrera.setImage(imagenCoche);
    }

    @FXML
    protected void botonInicioCarrera() {
        Coche cocheUno = new Coche("Coche 1", 200, DISTANCIA_TOTAL, this, cocheUnoCarrera);
        Coche cocheDos = new Coche("Coche 2", 220, DISTANCIA_TOTAL, this, cocheDosCarrera);
        Coche cocheTres = new Coche("Coche 3", 190, DISTANCIA_TOTAL, this, cocheTresCarrera);
        Coche cocheCuatro = new Coche("Coche 4", 210, DISTANCIA_TOTAL, this, cocheCuatroCarrera);

        posicionPodioCocheUno.setText("");
        posicionPodioCocheDos.setText("");
        posicionPodioCocheTres.setText("");
        posicionPodioCocheCuatro.setText("");
        Carrera.podioPosicion.clear();

        cocheUno.start();
        cocheDos.start();
        cocheTres.start();
        cocheCuatro.start();
    }


    public void actualizarCoche(ImageView cocheImg, double distanciaRecorrida) {
        double progresoCoche = distanciaRecorrida / DISTANCIA_TOTAL;
        double distanciaCarretera = 1600;

        double nuevoProgresoCoche = progresoCoche * distanciaCarretera;

        if (nuevoProgresoCoche <= distanciaCarretera) {
            cocheImg.setTranslateX(progresoCoche * distanciaCarretera);
        }
        else{
            cocheImg.setTranslateX(distanciaCarretera);
        }
    }

    public void PosicionPodio(String nombreCoche, int posicion) {

        switch (nombreCoche) {
            case "Coche 1" -> posicionPodioCocheUno.setText(String.valueOf(posicion));
            case "Coche 2" -> posicionPodioCocheDos.setText(String.valueOf(posicion));
            case "Coche 3" -> posicionPodioCocheTres.setText(String.valueOf(posicion));
            case "Coche 4" -> posicionPodioCocheCuatro.setText(String.valueOf(posicion));
        }
    }
}
