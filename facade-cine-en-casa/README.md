# Patrón Facade: cine en casa

## 1. Problema y caso de uso

Un cine en casa tiene cuatro subsistemas independientes: **luces**, **video** (proyector y pantalla),
**audio** (amplificador) y **reproductor**. Para ver una película hay que hacer unas 10 llamadas, en un
orden concreto y con dependencias entre ellas: no se puede ajustar el volumen con el amplificador apagado,
ni elegir la entrada de video con el proyector apagado, ni reproducir sin haber cargado una película.
Si el cliente orquestara todo, tendría que conocer cada subsistema y repetir esa secuencia cada vez.

**Caso de uso:** el cliente llama a **una sola operación** (`iniciarPelicula`) y la fachada prepara la
sala en el orden correcto. Otra operación (`terminarPelicula`) la deja como estaba.

## 2. Patrón aplicado: Facade

Una **Facade** ofrece una interfaz simple a un conjunto de clases de un subsistema y delega en ellas,
sin reemplazarlas.

| Rol del patrón | Clase |
|---|---|
| Facade | `fachada/CineEnCasaFachada` |
| Subsistemas (responsabilidad propia) | `subsistemas/SistemaLuces`, `SistemaVideo`, `SistemaAudio`, `ReproductorPelicula` |
| Cliente | `cliente/ClienteCine` (solo usa la fachada) |
| Resultado para el cliente | `fachada/ResultadoOperacion` (éxito, mensaje y pasos ejecutados en orden) |

### Orden de `iniciarPelicula(titulo)`

1. Atenuar luces al 10 % · 2. Encender proyector · 3. Bajar pantalla · 4. Seleccionar entrada HDMI 1 ·
5. Encender amplificador · 6. Modo Envolvente 5.1 · 7. Volumen a 35 · 8. Encender reproductor ·
9. Cargar la película · 10. Reproducir.

`terminarPelicula()` hace lo contrario en orden inverso. Si un paso falla (por ejemplo, película que no
existe), la fachada restablece la sala y devuelve un resultado de fallo con los pasos que sí se ejecutaron.

## 3. Qué complejidad oculta la fachada

- **El orden correcto** de 10 llamadas y de su inverso.
- **Las dependencias entre pasos** (amplificador antes del volumen, proyector antes de la entrada, carga antes de reproducir).
- **Los valores de la escena** (nivel de luces, entrada, modo y volumen).
- **La recuperación ante fallos**: si algo falla a mitad, la sala vuelve a un estado seguro.
- **Cuatro APIs distintas**: el cliente conoce una sola.

## 4. Por qué no elimina la complejidad interna

- La complejidad **sigue existiendo**, solo se encapsula: los subsistemas conservan sus reglas, estados y validaciones.
  El escenario 1 lo demuestra: llamar a un subsistema directamente fuera de orden produce un error.
- La fachada **acopla** su código a los cuatro subsistemas: si uno cambia su API u orden, hay que modificar la fachada.
- Los subsistemas siguen siendo accesibles directamente. La fachada simplifica el uso habitual, pero no impide
  usos avanzados (por ejemplo, solo subir el volumen).
- No cubre todos los casos: cada operación nueva con otra secuencia requiere código nuevo.

## 5. Por qué no debe concentrar todas las responsabilidades

- La fachada **solo coordina**: decide *qué llamar y en qué orden*, no *cómo* se hace cada cosa.
  La validación del volumen está en `SistemaAudio`; la del catálogo, en `ReproductorPelicula`.
- Si absorbiera lógica de audio, video o luces se convertiría en una **clase dios**: difícil de probar y de mantener,
  y violaría el principio de responsabilidad única.
- Cada subsistema mantiene **una responsabilidad concreta** y puede probarse y evolucionar por separado.
- Si la fachada crece demasiado, conviene **dividirla** (por ejemplo, una fachada de música y otra de películas)
  en lugar de añadir todo en una sola.

## 6. Estructura de carpetas

```
facade-cine-en-casa/
├── README.md
├── .gitignore
├── src/main/java/com/ejemplo/cine/
│   ├── Principal.java
│   ├── cliente/ClienteCine.java
│   ├── fachada/CineEnCasaFachada.java, ResultadoOperacion.java
│   └── subsistemas/SistemaLuces.java, SistemaVideo.java, SistemaAudio.java, ReproductorPelicula.java
└── docs/
    ├── flujo_agentico.md
    ├── infografia_patron.png
    └── uml/diagrama_clases.svg, diagrama_secuencia.svg
```

## 7. Requisitos

- JDK 17 o superior (probado con JDK 21). Sin dependencias externas.
- Git (para clonar).

## 8. Cómo ejecutar

Desde la raíz del repositorio:

**Linux / macOS**
```bash
mkdir -p out
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -Dstdout.encoding=UTF-8 -cp out com.ejemplo.cine.Principal
```

**Windows (PowerShell)**
```powershell
mkdir out -Force
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -Dstdout.encoding=UTF-8 -cp out com.ejemplo.cine.Principal
```

Cada escenario imprime `[Verificación] ... CORRECTO`; si alguna falla, el programa termina con código 1.

### Salida esperada (resumen)

```
[Cliente] Llamo UNA sola operación: iniciarPelicula("Interestelar")
   [Luces] Atenuadas al 10 %
   [Video] Proyector encendido
   ...
   [Reproductor] Reproduciendo «Interestelar»
[Cliente] Resultado: ÉXITO - Todo listo. Disfrute de «Interestelar».
          1. Atenuar las luces al 10 %
          ...
          10. Reproducir
RESULTADO: todas las verificaciones fueron correctas.
```

## 9. UML y documentación

- `docs/uml/diagrama_clases.svg`: roles del patrón.
- `docs/uml/diagrama_secuencia.svg`: `iniciarPelicula`.
- `docs/flujo_agentico.md`: flujo de trabajo asistido por IA.
- `docs/infografia_patron.png`: infografía del patrón.
