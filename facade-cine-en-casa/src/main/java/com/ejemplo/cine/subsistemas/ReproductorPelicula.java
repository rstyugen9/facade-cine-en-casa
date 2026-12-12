package com.ejemplo.cine.subsistemas;

import java.util.Set;

/** Subsistema reproductor: encendido, carga y reproducción de películas. */
public class ReproductorPelicula {

    private static final Set<String> CATALOGO = Set.of("Interestelar", "El Padrino", "Coco");

    private boolean encendido = false;
    private String peliculaCargada = null;
    private boolean reproduciendo = false;

    public void encender() {
        if (!encendido) {
            encendido = true;
            System.out.println("   [Reproductor] Encendido");
        }
    }

    public void cargar(String titulo) {
        if (!encendido) {
            throw new IllegalStateException("No se puede cargar la película: el reproductor está apagado.");
        }
        if (!CATALOGO.contains(titulo)) {
            throw new IllegalArgumentException("La película «" + titulo + "» no está en el catálogo.");
        }
        peliculaCargada = titulo;
        System.out.println("   [Reproductor] Película cargada: «" + titulo + "»");
    }

    public void reproducir() {
        if (peliculaCargada == null) {
            throw new IllegalStateException("No hay una película cargada para reproducir.");
        }
        reproduciendo = true;
        System.out.println("   [Reproductor] Reproduciendo «" + peliculaCargada + "»");
    }

    public void detener() {
        if (reproduciendo) {
            reproduciendo = false;
            System.out.println("   [Reproductor] Reproducción detenida");
        }
    }

    public void apagar() {
        if (encendido) {
            reproduciendo = false;
            peliculaCargada = null;
            encendido = false;
            System.out.println("   [Reproductor] Apagado");
        }
    }

    public boolean estaEncendido() { return encendido; }
    public boolean estaReproduciendo() { return reproduciendo; }
}
