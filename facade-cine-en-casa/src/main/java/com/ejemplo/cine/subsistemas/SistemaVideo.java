package com.ejemplo.cine.subsistemas;

/** Subsistema de video: proyector y pantalla. Conoce sus propias dependencias internas. */
public class SistemaVideo {

    private boolean proyectorEncendido = false;
    private boolean pantallaBajada = false;
    private String entrada = "ninguna";

    public void encenderProyector() {
        if (!proyectorEncendido) {
            proyectorEncendido = true;
            System.out.println("   [Video] Proyector encendido");
        }
    }

    public void bajarPantalla() {
        if (!pantallaBajada) {
            pantallaBajada = true;
            System.out.println("   [Video] Pantalla bajada");
        }
    }

    public void seleccionarEntrada(String nuevaEntrada) {
        if (!proyectorEncendido) {
            throw new IllegalStateException("No se puede seleccionar la entrada: el proyector está apagado.");
        }
        entrada = nuevaEntrada;
        System.out.println("   [Video] Entrada seleccionada: " + nuevaEntrada);
    }

    public void subirPantalla() {
        if (pantallaBajada) {
            pantallaBajada = false;
            System.out.println("   [Video] Pantalla subida");
        }
    }

    public void apagarProyector() {
        if (proyectorEncendido) {
            proyectorEncendido = false;
            entrada = "ninguna";
            System.out.println("   [Video] Proyector apagado");
        }
    }

    public boolean proyectorEstaEncendido() { return proyectorEncendido; }
    public boolean pantallaEstaBajada() { return pantallaBajada; }
    public String getEntrada() { return entrada; }
}
