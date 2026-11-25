# Tractor Escape

Videojuego de escritorio desarrollado en Java con Swing. El jugador controla un tractor que debe saltar sobre vacas, evitar perder sus vidas y acumular puntos.

## Requisitos

- JDK instalado y configurado en IntelliJ IDEA.
- IntelliJ IDEA u otro IDE compatible con proyectos Java.

## Abrir y ejecutar en IntelliJ IDEA

1. Descomprime el proyecto.
2. En IntelliJ, selecciona **File > Open** y abre la carpeta `ProyectoTecnicas` que contiene el archivo `ProyectoTecnicas.iml`.
3. Espera a que IntelliJ cargue el proyecto y configure el JDK.
4. Abre `src/Controlador/Principal.java`.
5. Ejecuta el método `main` de la clase `Principal`.

Los recursos de imágenes y sonido están en `src/Multimedia`. Deben permanecer en esa ruta para que el juego los encuentre.

## Controles

- **Barra espaciadora:** hacer saltar el tractor.

## Cómo se juega

- La partida comienza con 3 vidas.
- Cada vaca que el jugador supera suma un punto.
- Una colisión con una vaca resta una vida, excepto durante la invencibilidad.
- Al llegar a 10, 20, 30 o 40 puntos, aumenta el nivel y se activa invencibilidad temporal.
- Al perder las 3 vidas, se muestra el puntaje, el tiempo y el top de jugadores.
- Al terminar, se puede volver a la portada o empezar otra partida.
- La portada incluye acceso al top de jugadores.

## Estructura del proyecto

El código está organizado siguiendo el patrón Modelo-Vista-Controlador (MVC):

```text
src/
├── Controlador/
│   ├── ControladorBienvenida.java
│   ├── ControladorJuego.java
│   ├── ControladorReglas.java
│   ├── ControladorSonido.java
│   ├── Principal.java
│   └── Teclado.java
├── Modelo/
│   ├── Auto.java
│   ├── Fondo.java
│   ├── Juego.java
│   └── Obstaculo.java
├── Multimedia/
│   ├── imágenes del juego
│   └── archivos de sonido
└── Vista/
    ├── PanelJuego.java
    ├── VentanaBienvenida.java
    ├── VentanaJuego.java
    └── VentanaReglas.java
```

- **Modelo:** guarda el estado de la partida y el comportamiento de sus elementos.
- **Vista:** construye las ventanas y dibuja el juego.
- **Controlador:** conecta las acciones del jugador con el modelo y la vista, gestiona el ciclo del juego y reproduce sonidos.

## Ranking

El ranking ordena las partidas por puntaje y muestra los tres primeros lugares. Se conserva en memoria mientras la aplicación permanece abierta; al cerrar el programa, los datos del ranking se pierden.

## Recursos multimedia

El directorio `src/Multimedia` contiene el fondo, el logo, las imágenes del tractor y las vacas, y los sonidos de inicio, salto, colisión, música de juego y fin de partida.
