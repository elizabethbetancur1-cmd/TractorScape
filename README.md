# TractorScape

Videojuego desarrollado en Java con IntelliJ IDEA. El jugador controla un tractor que debe esquivar vacas, acumular puntos y sobrevivir el mayor tiempo posible.

## Requisitos

- JDK instalado y configurado en IntelliJ IDEA.
- IntelliJ IDEA u otro entorno compatible con proyectos Java.

## Abrir y ejecutar el proyecto

1. Descarga o clona el repositorio desde GitHub.
2. En IntelliJ IDEA, selecciona **File > Open** y abre la carpeta principal `TractorScape`.
3. Espera a que IntelliJ cargue el módulo `Tractor` y configure el JDK.
4. Abre `Tractor/src/Vista/Main.java`.
5. Ejecuta el método `main`.

## Controles

- **Barra espaciadora:** hacer saltar el tractor.

## Reglas del juego

- El jugador comienza con 3 vidas y puede acumular hasta un máximo de 5.
- Cada vaca normal que el tractor esquiva suma 1 punto.
- Si una vaca normal toca el tractor, se pierde 1 vida.
- Al llegar a 10, 20, 30 o 40 puntos, se sube de nivel y comienza una invencibilidad de 10 segundos.
- Durante la invencibilidad aparece un corazón que avanza hacia el tractor. Al tocarlo, el jugador obtiene 1 vida. Si ya tiene 5 vidas, no recibe otra.
- El corazón desaparece al tocarlo o al salir de la pantalla. No aparecen vacas durante la invencibilidad.
- Cuando termina la invencibilidad, la vaca normal reaparece desde la derecha.
- Al quedarse sin vidas, termina la partida. Se muestra el puntaje, el tiempo y el top de jugadores.

## Estructura del proyecto

```text
TractorScape/
├── .idea/
│   ├── runConfigurations/
│   ├── shelf/
│   ├── .gitignore
│   ├── misc.xml
│   ├── modules.xml
│   ├── uiDesigner.xml
│   ├── vcs.xml
│   └── workspace.xml
├── out/
├── Tractor/
│   ├── src/
│   │   ├── Controlador/
│   │   ├── Modelo/
│   │   ├── Multimedia/
│   │   └── Vista/
│   │       ├── Main.java
│   │       └── Ventana.java
│   └── Tractor.iml
└── TractorScape.iml
```

> `out/` contiene archivos generados al compilar el proyecto. **External Libraries** es una sección de IntelliJ IDEA, no una carpeta del proyecto.

## Organización MVC

- **Modelo:** contiene los datos y la lógica de los elementos del juego.
- **Vista:** contiene las ventanas y los componentes gráficos.
- **Controlador:** responde a las acciones del jugador y coordina el modelo con la vista.
- **Multimedia:** contiene las imágenes y los sonidos del juego.

## Recursos multimedia

Las imágenes y los sonidos se encuentran en `Tractor/src/Multimedia`. Mantén esa carpeta en su ubicación para que el juego pueda cargar los recursos.

## Ranking

El juego muestra el top 3 de jugadores ordenado por puntaje. El ranking se conserva mientras la aplicación está abierta; al cerrar el programa, los datos se pierden.
