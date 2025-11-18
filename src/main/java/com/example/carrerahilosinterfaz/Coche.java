package com.example.carrerahilosinterfaz;

import javafx.application.Platform;
import javafx.scene.image.ImageView;

public class Coche extends Thread {

    String nombre;
    double distanciaRecorrida;
    int velocidadMax;
    double distanciaMeta;

    private HelloController controller;
    private ImageView cocheIcono;

    Coche(String nombre, int velocidadMax, double distanciaMeta,
          HelloController controller, ImageView cocheIcono) {

        this.nombre = nombre;
        this.distanciaRecorrida = 0;
        this.velocidadMax = velocidadMax;
        this.distanciaMeta = distanciaMeta;
        this.controller = controller;
        this.cocheIcono = cocheIcono;
    }

    public double calcularVelocidad() {
        return Math.floor(Math.random() * velocidadMax);
    }

    @Override
    public void run() {
        try {
            Thread.sleep(300);
        } catch (Exception ignored) {

        }

        while (distanciaRecorrida < distanciaMeta) {

            double vel = calcularVelocidad();
            distanciaRecorrida += vel;

            Platform.runLater(() ->
                    controller.actualizarCoche(cocheIcono, distanciaRecorrida)
            );

            try {
                Thread.sleep(200);
            } catch (Exception ignored) {

            }

            if (distanciaRecorrida >= distanciaMeta) {

                int posicion = Carrera.addPodio(this);

                Platform.runLater(() ->
                        controller.PosicionPodio(nombre, posicion)
                );
            }
        }
    }
}
