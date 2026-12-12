package com.ejemplo.cine.subsistemas;

/** Subsistema de audio: amplificador, modo de sonido y volumen. */
public class SistemaAudio {

    private boolean amplificadorEncendido = false;
    private String modo = "estéreo";
    private int volumen = 0;

    public void encenderAmplificador() {
        if (!amplificadorEncendido) {
            amplificadorEncendido = true;
            System.out.println("   [Audio] Amplificador encendido");
        }
    }

    public void seleccionarModo(String nuevoModo) {
        exigirEncendido("seleccionar el modo de sonido");
        modo = nuevoModo;
        System.out.println("   [Audio] Modo de sonido: " + nuevoModo);
    }

    public void ajustarVolumen(int nuevoVolumen) {
        exigirEncendido("ajustar el volumen");
        if (nuevoVolumen < 0 || nuevoVolumen > 100) {
            throw new IllegalArgumentException("El volumen debe estar entre 0 y 100.");
        }
        volumen = nuevoVolumen;
        System.out.println("   [Audio] Volumen ajustado a " + nuevoVolumen);
    }

    public void apagarAmplificador() {
        if (amplificadorEncendido) {
            amplificadorEncendido = false;
            volumen = 0;
            System.out.println("   [Audio] Amplificador apagado");
        }
    }

    private void exigirEncendido(String accion) {
        if (!amplificadorEncendido) {
            throw new IllegalStateException("No se puede " + accion + ": el amplificador está apagado.");
        }
    }

    public boolean amplificadorEstaEncendido() { return amplificadorEncendido; }
    public String getModo() { return modo; }
    public int getVolumen() { return volumen; }
}
