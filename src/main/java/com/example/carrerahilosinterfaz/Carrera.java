package com.example.carrerahilosinterfaz;

import java.util.ArrayList;

public class Carrera {
    static ArrayList<String> podioPosicion = new ArrayList<>();

    public static synchronized int addPodio(Coche coche) {
        podioPosicion.add(coche.nombre);
        return podioPosicion.size();
    }

    public static synchronized ArrayList<String> podioPosicion() {
        return new ArrayList<>(podioPosicion);
    }
}