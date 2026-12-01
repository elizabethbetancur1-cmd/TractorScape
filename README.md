# TractorScape

Videojuego de escritorio desarrollado en Java con Swing y organizado con el patrón Modelo-Vista-Controlador (MVC). El jugador conduce un tractor, salta sobre vacas, suma puntos y trata de conservar sus vidas.

## Equipo

- Elizabeth Betancur
- Maria Jose Parra
- Alejandro Castaño

Git registra quién hizo cada aporte mediante los commits. Para que las contribuciones aparezcan con el nombre correcto en GitHub, cada integrante debe realizar sus commits con su propia cuenta.

## Requisitos

- JDK configurado en IntelliJ IDEA.
- IntelliJ IDEA u otro IDE compatible con proyectos Java.
- JInput 2.0.10, incluido en `lib/`, para la entrada del joystick o gamepad.
- Para Windows de 64 bits, las bibliotecas nativas de JInput incluidas en `lib/natives/`.

## Abrir y ejecutar

1. Clona el repositorio o descarga el proyecto.
2. En IntelliJ IDEA, selecciona **File → Open** y abre la carpeta raíz `TractorScape`.
3. Espera a que IntelliJ cargue el módulo `Tractor` y configure el JDK.
4. Abre `Tractor/src/Controlador/Principal.java`.
5. Ejecuta el método `main` de `Principal`.

Mantén la carpeta `Tractor/src/Resource` en su ubicación para que el juego encuentre las imágenes y los sonidos.

## Controles

- **Barra espaciadora:** hace saltar el tractor.
- **Joystick o gamepad compatible:** al presionar un botón durante la partida, el tractor salta. Conecta el mando antes de iniciar el juego.

Si el juego no detecta el mando, muestra un aviso con información de diagnóstico y permite jugar con la barra espaciadora.

## Reglas del juego

- La partida comienza con 3 vidas. El máximo es 5.
- Cada vaca normal que el tractor esquiva suma 1 punto.
- Chocar con una vaca normal resta 1 vida.
- Al llegar a 10, 20, 30 o 40 puntos, se sube de nivel y comienza una invencibilidad de 5 segundos.
- Durante la invencibilidad aparece un corazón. Al tocarlo, se obtiene 1 vida, siempre que no se haya alcanzado el máximo de 5. Después de tocarlo, desaparece.
- Durante ese periodo no aparece la vaca normal. Cuando termina, la vaca normal reaparece desde el lado derecho.
- Al quedarse sin vidas, se muestra el puntaje, el tiempo y el top de jugadores. Desde allí se puede volver a la portada o iniciar otra partida.

## Estructura del proyecto

```text
TractorScape/
├── .idea/                         Configuración del proyecto en IntelliJ
├── docs/
│   └── javadoc/                   Documentación HTML generada con JavaDoc
│       └── index.html
├── lib/
│   ├── jinput-2.0.10.jar
│   ├── jinput-2.0.10-natives-all.jar
│   └── natives/                   Bibliotecas nativas de Windows
├── Tractor/
│   ├── src/
│   │   ├── Controlador/           Eventos, controles y coordinación MVC
│   │   ├── Modelo/                Estado y reglas de la partida
│   │   ├── Resource/            Imágenes y sonidos
│   │   └── Vista/                 Ventanas y paneles del juego
│   └── Tractor.iml
├── README.md
└── .gitignore
```

`out/` puede aparecer en IntelliJ después de compilar; contiene archivos generados y no forma parte del código fuente.

## JavaDoc

La documentación HTML está en `docs/javadoc/`. Abre [`docs/javadoc/index.html`](docs/javadoc/index.html) en un navegador para navegar por las clases y sus métodos.

## Organización MVC

- **Modelo:** mantiene el estado de la partida, los jugadores, las vidas, los puntos y los niveles.
- **Vista:** presenta la portada, las reglas, el juego y los resultados.
- **Controlador:** conecta los eventos del teclado y del mando con el modelo y la vista.
- **Resource:** almacena los recursos gráficos y de audio usados por el juego.

## Ranking

El ranking muestra los 3 mejores jugadores, ordenados según su puntaje. Los resultados se guardan en el archivo topo jugadores.txt, lo que permite conservar el historial de jugadores entre diferentes ejecuciones del programa. 

