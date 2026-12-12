package com.ejemplo.cine;

import com.ejemplo.cine.cliente.ClienteCine;
import com.ejemplo.cine.fachada.CineEnCasaFachada;
import com.ejemplo.cine.fachada.ResultadoOperacion;
import com.ejemplo.cine.subsistemas.ReproductorPelicula;
import com.ejemplo.cine.subsistemas.SistemaAudio;
import com.ejemplo.cine.subsistemas.SistemaLuces;
import com.ejemplo.cine.subsistemas.SistemaVideo;

/** Ensambla el cine en casa y ejecuta la demostración con verificaciones. */
public class Principal {

    private static int fallos = 0;

    public static void main(String[] args) {
        SistemaAudio audio = new SistemaAudio();
        SistemaVideo video = new SistemaVideo();
        SistemaLuces luces = new SistemaLuces();
        ReproductorPelicula reproductor = new ReproductorPelicula();
        CineEnCasaFachada fachada = new CineEnCasaFachada(audio, video, luces, reproductor);
        ClienteCine cliente = new ClienteCine(fachada);

        // -------------------------------------------------------------
        titulo("Escenario 1: sin fachada, orquestar a mano exige conocer el orden de cada subsistema");
        SistemaAudio audioSuelto = new SistemaAudio();
        try {
            audioSuelto.ajustarVolumen(35); // olvidó encender el amplificador
            verificar("el orden incorrecto debería fallar", false);
        } catch (IllegalStateException e) {
            System.out.println("   Error al llamar al subsistema directamente: " + e.getMessage());
            verificar("llamar fuera de orden produce un error", true);
        }

        // -------------------------------------------------------------
        titulo("Escenario 2: iniciar la película con una sola operación de la fachada");
        ResultadoOperacion resultado = cliente.verPelicula("Interestelar");
        verificar("la operación tiene éxito con 10 pasos en orden",
                resultado.exitoso() && resultado.pasosEjecutados().size() == 10
                        && resultado.pasosEjecutados().get(0).startsWith("Atenuar")
                        && resultado.pasosEjecutados().get(9).equals("Reproducir"));
        verificar("la sala quedó configurada (luces 10 %, proyector y pantalla, audio 5.1 a 35, reproduciendo)",
                luces.getNivel() == 10 && video.proyectorEstaEncendido() && video.pantallaEstaBajada()
                        && "HDMI 1".equals(video.getEntrada()) && audio.amplificadorEstaEncendido()
                        && "Envolvente 5.1".equals(audio.getModo()) && audio.getVolumen() == 35
                        && reproductor.estaReproduciendo());

        // -------------------------------------------------------------
        titulo("Escenario 3: intentar iniciar otra película mientras hay una en curso");
        resultado = cliente.verPelicula("Coco");
        verificar("la fachada rechaza la segunda solicitud sin tocar los subsistemas",
                !resultado.exitoso() && reproductor.estaReproduciendo() && audio.getVolumen() == 35);

        // -------------------------------------------------------------
        titulo("Escenario 4: terminar la película (pasos en orden inverso)");
        resultado = cliente.terminarSesion();
        verificar("la sala queda apagada y las luces al 100 %",
                resultado.exitoso() && !reproductor.estaEncendido() && !audio.amplificadorEstaEncendido()
                        && !video.proyectorEstaEncendido() && !video.pantallaEstaBajada() && luces.getNivel() == 100);

        // -------------------------------------------------------------
        titulo("Escenario 5: fallo a mitad del proceso (película inexistente) y restablecimiento");
        resultado = cliente.verPelicula("Película inexistente");
        verificar("falla en el paso 9 y la sala se restablece sola",
                !resultado.exitoso() && resultado.pasosEjecutados().size() == 8
                        && !reproductor.estaEncendido() && !audio.amplificadorEstaEncendido()
                        && !video.proyectorEstaEncendido() && luces.getNivel() == 100);

        // -------------------------------------------------------------
        System.out.println();
        if (fallos == 0) {
            System.out.println("RESULTADO: todas las verificaciones fueron correctas.");
        } else {
            System.out.println("RESULTADO: fallaron " + fallos + " verificación(es).");
            System.exit(1);
        }
    }

    private static void titulo(String texto) {
        System.out.println();
        System.out.println("=== " + texto + " ===");
    }

    private static void verificar(String descripcion, boolean condicion) {
        System.out.println("   [Verificación] " + descripcion + ": " + (condicion ? "CORRECTO" : "FALLO"));
        if (!condicion) {
            fallos++;
        }
    }
}
