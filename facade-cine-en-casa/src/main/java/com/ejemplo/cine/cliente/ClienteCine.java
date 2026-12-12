package com.ejemplo.cine.cliente;

import com.ejemplo.cine.fachada.CineEnCasaFachada;
import com.ejemplo.cine.fachada.ResultadoOperacion;

/**
 * Cliente: usa SOLO la fachada. No conoce los subsistemas ni el orden en que deben llamarse.
 */
public class ClienteCine {

    private final CineEnCasaFachada cine;

    public ClienteCine(CineEnCasaFachada cine) {
        this.cine = cine;
    }

    public ResultadoOperacion verPelicula(String titulo) {
        System.out.println("[Cliente] Llamo UNA sola operación: iniciarPelicula(\"" + titulo + "\")");
        ResultadoOperacion resultado = cine.iniciarPelicula(titulo);
        mostrar(resultado);
        return resultado;
    }

    public ResultadoOperacion terminarSesion() {
        System.out.println("[Cliente] Llamo UNA sola operación: terminarPelicula()");
        ResultadoOperacion resultado = cine.terminarPelicula();
        mostrar(resultado);
        return resultado;
    }

    private void mostrar(ResultadoOperacion resultado) {
        System.out.println("[Cliente] Resultado: " + (resultado.exitoso() ? "ÉXITO" : "FALLO")
                + " - " + resultado.mensaje());
        for (int i = 0; i < resultado.pasosEjecutados().size(); i++) {
            System.out.println("          " + (i + 1) + ". " + resultado.pasosEjecutados().get(i));
        }
    }
}
