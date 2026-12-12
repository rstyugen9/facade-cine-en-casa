package com.ejemplo.cine.fachada;

import com.ejemplo.cine.subsistemas.ReproductorPelicula;
import com.ejemplo.cine.subsistemas.SistemaAudio;
import com.ejemplo.cine.subsistemas.SistemaLuces;
import com.ejemplo.cine.subsistemas.SistemaVideo;

import java.util.ArrayList;
import java.util.List;

/**
 * Facade: ofrece operaciones simples y coordina los subsistemas en el orden correcto.
 * Solo SECUENCIA las llamadas; cada subsistema conserva sus reglas y validaciones
 * (por ejemplo, el audio valida que el amplificador esté encendido).
 */
public class CineEnCasaFachada {

    // Valores de la "escena de película"
    private static final int NIVEL_LUCES_PELICULA = 10;
    private static final String ENTRADA_VIDEO = "HDMI 1";
    private static final String MODO_AUDIO = "Envolvente 5.1";
    private static final int VOLUMEN_PELICULA = 35;

    private final SistemaAudio audio;
    private final SistemaVideo video;
    private final SistemaLuces luces;
    private final ReproductorPelicula reproductor;
    private boolean peliculaEnCurso = false;

    public CineEnCasaFachada(SistemaAudio audio, SistemaVideo video,
                             SistemaLuces luces, ReproductorPelicula reproductor) {
        this.audio = audio;
        this.video = video;
        this.luces = luces;
        this.reproductor = reproductor;
    }

    /** Prepara la sala y empieza la película, en el orden que exigen los subsistemas. */
    public ResultadoOperacion iniciarPelicula(String titulo) {
        if (peliculaEnCurso) {
            return new ResultadoOperacion(false,
                    "Ya hay una película en reproducción. Termínela antes de iniciar otra.", List.of());
        }
        List<String> pasos = new ArrayList<>();
        try {
            ejecutar(pasos, "Atenuar las luces al " + NIVEL_LUCES_PELICULA + " %",
                    () -> luces.atenuar(NIVEL_LUCES_PELICULA));
            ejecutar(pasos, "Encender el proyector", video::encenderProyector);
            ejecutar(pasos, "Bajar la pantalla", video::bajarPantalla);
            ejecutar(pasos, "Seleccionar la entrada " + ENTRADA_VIDEO,
                    () -> video.seleccionarEntrada(ENTRADA_VIDEO));
            ejecutar(pasos, "Encender el amplificador", audio::encenderAmplificador);
            ejecutar(pasos, "Seleccionar el modo " + MODO_AUDIO, () -> audio.seleccionarModo(MODO_AUDIO));
            ejecutar(pasos, "Ajustar el volumen a " + VOLUMEN_PELICULA,
                    () -> audio.ajustarVolumen(VOLUMEN_PELICULA));
            ejecutar(pasos, "Encender el reproductor", reproductor::encender);
            ejecutar(pasos, "Cargar la película «" + titulo + "»", () -> reproductor.cargar(titulo));
            ejecutar(pasos, "Reproducir", reproductor::reproducir);
            peliculaEnCurso = true;
            return new ResultadoOperacion(true, "Todo listo. Disfrute de «" + titulo + "».", pasos);
        } catch (RuntimeException e) {
            apagarTodo(); // deja el cine en un estado seguro si algo falla a mitad
            return new ResultadoOperacion(false,
                    "No se pudo iniciar la película: " + e.getMessage() + " Se restableció la sala.", pasos);
        }
    }

    /** Termina la película y deja la sala como estaba, en orden inverso al inicio. */
    public ResultadoOperacion terminarPelicula() {
        List<String> pasos = new ArrayList<>();
        ejecutar(pasos, "Detener la reproducción", reproductor::detener);
        ejecutar(pasos, "Apagar el reproductor", reproductor::apagar);
        ejecutar(pasos, "Apagar el amplificador", audio::apagarAmplificador);
        ejecutar(pasos, "Subir la pantalla", video::subirPantalla);
        ejecutar(pasos, "Apagar el proyector", video::apagarProyector);
        ejecutar(pasos, "Restaurar las luces", luces::restaurar);
        peliculaEnCurso = false;
        return new ResultadoOperacion(true, "Sala restablecida.", pasos);
    }

    private void ejecutar(List<String> pasos, String descripcion, Runnable accion) {
        accion.run();
        pasos.add(descripcion); // solo se anota si el paso se ejecutó sin error
    }

    private void apagarTodo() {
        reproductor.detener();
        reproductor.apagar();
        audio.apagarAmplificador();
        video.subirPantalla();
        video.apagarProyector();
        luces.restaurar();
        peliculaEnCurso = false;
    }
}
