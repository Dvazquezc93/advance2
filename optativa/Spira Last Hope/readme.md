# Spira Last Hope

Videojuego arcade de disparos lateral (*shoot 'em up*) desarrollado con JavaScript (ES6 Modules), HTML5 y **Phaser 3**, ambientado en el universo de *Final Fantasy X*.

Proyecto realizado por **Daniel Vázquez Chinchilla** para la asignatura Optativa (NodeJS y Express) de **2.º DAM**.

---

## Requisitos previos

Debido al uso de **ES6 Modules** (`type="module"`) y a la carga de recursos gráficos y sonoros locales, los navegadores bloquean la ejecución si se abre `alpha.html` directamente desde el sistema de archivos (`file://`). Es necesario servir el proyecto mediante un servidor HTTP local.

Puedes utilizar cualquiera de las siguientes opciones:
- **Visual Studio Code** con la extensión **Live Server** (recomendado).
- **Node.js** con el paquete `http-server` o `serve`.
- **Python 3** con su servidor HTTP integrado.

---

## Instalación y puesta en marcha

1. Descarga o extrae el contenido de la carpeta del proyecto (`Spira Last Hope/`).
2. Abre la carpeta en **Visual Studio Code** (o sitúate en ella desde la terminal).
3. Inicia el servidor local:
   - **Con VS Code (Live Server):** Haz clic derecho sobre el archivo `alpha.html` y selecciona **Open with Live Server**.
   - **Con Node.js (npx):**
     ```bash
     npx http-server -p 8080
     ```
     Después abre `http://localhost:8080/alpha.html` en tu navegador.
   - **Con Python 3:**
     ```bash
     python -m http.server 8080
     ```
     Después abre `http://localhost:8080/alpha.html` en tu navegador.

---

## Controles y mecánica de juego

- **Flechas de dirección (Arriba, Abajo, Izquierda, Derecha):** Desplazamiento de la aeronave por toda el área de juego (`800x500 px`).
- **Disparo:** Automático y continuo mientras dura el combate.
- **Ratón:** Interacción con el botón **INICIAR** en la pantalla de título y de victoria, y con el botón **RESTART** en la pantalla de derrota.

### Objetivo y progresión
El jugador dispone de **3 vidas** para superar una campaña de **4 fases consecutivas**, enfrentándose a un jefe final en cada una (40 puntos de vida por jefe):
1. **Fase 1:** Ánima
2. **Fase 2:** Seymour
3. **Fase 3:** Sinh
4. **Fase 4:** Jecht

Durante el combate aparecen esferas **Zanarkand Abes** que, al ser recogidas, otorgan una mejora temporal de **8 segundos** que acelera la cadencia de disparo y duplica el daño infligido.

---

## Estructura del proyecto

```text
Spira Last Hope/
├── alpha.html                 # Punto de entrada HTML5
├── index.js                   # Configuración global de Phaser.Game y registro de escenas
├── README.md                  # Instrucciones de instalación y uso
├── Componentes/
│   ├── PlayerShip.js          # Lógica de la nave, movimiento, disparo, vidas y mejoras
│   ├── RestartButton.js       # Botón interactivo de reinicio en pantalla de derrota
│   ├── SceneMusic.js          # Gestión y limpieza de pistas musicales entre escenas
│   ├── Scoreboard.js          # Marcador de puntuación persistente mediante registry
│   └── StartButton.js         # Botón de inicio de partida
├── escenas/
│   ├── Inicio.js              # Pantalla principal de título
│   ├── phaseone.js            # Combate Fase 1 (Ánima)
│   ├── Phasetwo.js            # Combate Fase 2 (Seymour)
│   ├── Phasethree.js          # Combate Fase 3 (Sinh)
│   ├── Phasefour.js           # Combate Fase 4 (Jecht)
│   ├── Congratulations.js     # Pantalla de victoria
│   └── Gameover.js            # Pantalla de derrota y reinicio
├── images/                    # Sprites, proyectiles, fondos e interfaz
├── Js/
│   └── phaser.min.js          # Biblioteca Phaser 3
└── sounds/                    # Pistas de audio de inicio y de las 4 fases
```

---

## Créditos y recursos

- **Motor de juego:** Phaser 3 (`phaser.min.js`).
- **Material gráfico y sonoro:** Recursos adaptados de *Final Fantasy X* (Square Enix) empleados exclusivamente con fines educativos.