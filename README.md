# Guild Quest: creación de personajes y equipamiento

Aplicación de consola que permite crear un personaje de fantasía, elegir su equipo y simular un ataque. El proyecto es una demostración de patrones de creación y composición de objetos en Java.

## Problema y objetivo

El ejercicio busca evitar que la lógica de creación de cada clase de personaje y de cada familia de equipo quede mezclada en el flujo principal. Las fábricas encapsulan esas decisiones y permiten ampliar las variantes.

## Funcionalidades

- Selección de guerrero, mago o arquero con validación de entrada.
- Asignación de nombre al personaje.
- Selección de equipo vikingo, élfico o demoníaco.
- Aplicación de bonificaciones cuando la clase y el conjunto son compatibles.
- Presentación de atributos y simulación de daño contra un goblin.

## Diseño y tecnologías

Java estándar, entrada por `Scanner` y salida por consola. El código usa interfaces y clases de fábrica; no incluye interfaz gráfica, almacenamiento persistente, dependencias externas ni servicio web.

```mermaid
flowchart LR
    M[MenuJugador] --> FP[Fábrica de personajes]
    FP --> P[Personaje]
    M --> FE[Fábrica de equipamiento]
    FE --> E[Arma y armadura]
    P --> EP[EquipadorPersonaje]
    E --> EP
    EP --> D[Combate de demostración]
```

| Directorio | Responsabilidad |
| --- | --- |
| `src/personajes/` | Interfaz y clases de personaje. |
| `src/equipamiento/` | Armas y armaduras concretas. |
| `src/fabricas/` | Fábricas de personajes y familias de equipo. |
| `src/juego/` | Menú y lógica de equipamiento. |
| `src/demo/` | Punto de entrada y combate de prueba. |

Consulta [JuegoDemo](src/demo/JuegoDemo.java), [MenuJugador](src/juego/MenuJugador.java) y [EquipadorPersonaje](src/juego/EquipadorPersonaje.java).

## Requisitos e instalación

Se requiere un JDK. El repositorio no incluye Maven o Gradle; no hay dependencias adicionales que instalar.

## Ejecución

En IntelliJ IDEA, importa la carpeta como proyecto Java y ejecuta `demo.JuegoDemo`. La aplicación solicita opciones por consola; elige números dentro del rango mostrado.

## Pruebas y estado

No se encontraron pruebas automatizadas. El combate es una demostración breve con un enemigo y no constituye un juego completo.

## Autoría y licencia

Repositorio personal de `Dierik28`, según propietario e historial. No se identificó archivo de licencia.

