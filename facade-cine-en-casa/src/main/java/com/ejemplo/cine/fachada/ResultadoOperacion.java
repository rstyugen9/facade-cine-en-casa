package com.ejemplo.cine.fachada;

import java.util.List;

/** Resultado comprensible para el cliente: éxito, mensaje y pasos ejecutados en orden. */
public record ResultadoOperacion(boolean exitoso, String mensaje, List<String> pasosEjecutados) {
}
