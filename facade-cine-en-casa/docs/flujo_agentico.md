# Flujo agéntico de trabajo

## Objetivo
Implementar en Java el patrón Facade para un cine en casa (audio, video, luces y reproductor), con una
operación simple (`iniciarPelicula`) que coordine los subsistemas en el orden correcto, y documentarlo
con README, UML en SVG e infografía.

## Entradas
- Enunciado del caso de uso, criterios de aceptación Facade y entregables obligatorios.
- Infografía Facade de referencia (adjunta a la actividad).
- Restricciones: Java sin dependencias externas; nombres, variables y mensajes en español;
  UML solo en SVG dentro de `docs/uml/`.

## Pasos
1. Se entregó el enunciado al asistente (Claude) y se le pidió generar el repositorio completo.
2. El asistente definió los roles: fachada, cuatro subsistemas con responsabilidad única, cliente y
   un resultado con los pasos ejecutados.
3. Escribió el código. Los subsistemas validan su propio estado (por ejemplo, volumen con el amplificador apagado);
   la fachada solo secuencia y restablece la sala si algo falla.
4. Compiló y ejecutó el programa (JDK 21): las 5 verificaciones fueron correctas.
5. Generó README, este documento y los diagramas UML en SVG (validados como XML).
6. Generó la infografía `docs/infografia_patron.png` con Python y Pillow y la revisó visualmente.
7. El equipo revisa, ajusta y hace suyos los entregables antes de entregar.

## Agentes y herramientas
- Claude (asistente de IA): código, documentación, SVG e infografía.
- JDK 21: compilación y ejecución.
- Python + Pillow: dibujo de la infografía.
- Git: control de versiones y entrega por URL.

## Archivos generados
- `src/main/java/com/ejemplo/cine/**` (9 clases Java)
- `README.md`, `.gitignore`
- `docs/flujo_agentico.md`
- `docs/uml/diagrama_clases.svg`, `docs/uml/diagrama_secuencia.svg`
- `docs/infografia_patron.png` (generada con IA; a revisar por el equipo)

## Validación humana
Completar con nombre y fecha de quien valida cada punto:

- [ ] Se compiló y ejecutó el programa en un equipo del equipo y la salida coincide con el README.
- [ ] `ClienteCine` solo importa la fachada y su resultado (no los subsistemas).
- [ ] La fachada no contiene lógica propia de audio, video o luces, solo la secuencia de llamadas.
- [ ] El orden de los 10 pasos tiene sentido con las dependencias de los subsistemas.
- [ ] Se entiende por qué la fachada no elimina la complejidad y por qué no debe volverse una clase dios.
- [ ] Los diagramas UML coinciden con el código y los SVG se ven bien en un navegador.
- [ ] La infografía coincide con lo implementado y se diferencia de la de referencia.
- [ ] Todos los integrantes pueden explicar el patrón y el código.

Correcciones hechas por el equipo tras la revisión: _(anotar aquí, o "ninguna")_.
