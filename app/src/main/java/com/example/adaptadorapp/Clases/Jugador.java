package com.example.adaptadorapp.Clases;

public class Jugador {

    private String imagen;
    private String nombre;
    private String equipo;

    public Jugador(String imagen, String nombre, String equipo) {
        this.imagen = imagen;
        this.nombre = nombre;
        this.equipo = equipo;
    }

    public String getImagen() {
        return imagen;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEquipo() {
        return equipo;
    }
}