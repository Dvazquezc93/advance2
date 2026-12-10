# Spira Last Hope

Videojuego arcade de acción lateral (*shoot 'em up*) ambientado en el universo de *Final Fantasy X*, desarrollado en JavaScript mediante módulos ES6 y el motor Phaser 3.

---

## Descripción del Proyecto

En **Spira Last Hope**, el jugador pilota una aeronave con la misión de defender el mundo de Spira enfrentándose a una campaña lineal de cuatro jefes emblemáticos, cada uno precedido por una pantalla dinámica de presentación narrativa:

1. **Fase 1 — Ánima:** Cuenta con 40 puntos de vida (PS) y dispara proyectiles teledirigidos hacia la posición actual de la aeronave.
2. **Fase 2 — Seymour:** Cuenta con 40 PS y alterna fases de carga telegráfica con el lanzamiento de un haz de energía horizontal de gran alcance acompañado de sacudida de cámara (*camera shake*).
3. **Fase 3 — Sinh:** Cuenta con 40 PS y efectúa ráfagas rápidas de ondas de energía en trayectoria directa.
4. **Fase 4 — Jecht (Jefe Supremo Final):** Cuenta con 40 PS y combina el lanzamiento de espadas giratorias dirigidas con ráfagas dobles de espadas emitidas en abanico (`-15°` y `15°`).

---

## Mecánicas Principales

* **Disparo Automático Continuo:** La aeronave dispara automáticamente cada `350 ms` con proyectiles a `450 px/s`, permitiendo al jugador centrarse en la evasión y el posicionamiento.
* **Potenciador *Zanarkand Abes*:** Esfera recolectable con movimiento ondulatorio que potencia la aeronave durante **8 segundos** (con contador regresivo visible en pantalla `★ ABES: Xs ★` y tinte dorado en la nave):
  * Acelera la cadencia de disparo a `180 ms`.
  * Aumenta la velocidad y el tamaño de los proyectiles (`750 px/s`).
  * Duplica el daño infligido (2 puntos de daño por impacto frente a 1 punto del disparo base).
* **Pantallas de Carga Dinámicas (`LoadingBoss`):** Transiciones narrativas previas a cada combate con barra de progreso animada, retrato del jefe y posibilidad de omitir la espera mediante clic o teclado tras `500 ms`.
* **Sistema de Vidas y Puntuación:** El jugador dispone de **3 vidas** iniciales con invulnerabilidad temporal tras recibir daño. Se obtienen **10 puntos** por cada impacto acertado y **100 puntos** adicionales al derrotar a cada jefe.

---

## Controles

* **Flechas de dirección (`↑`, `↓`, `←`, `→`):** Desplazamiento omnidireccional de la aeronave dentro del área de juego (`800×500 px`).
* **Tecla `F`:** Alterna el modo pantalla completa (*Fullscreen*).
* **Disparo:** Automático y continuo.
* **Ratón / Puntero:** Interacción con el botón `INICIAR` en la pantalla de título, el botón `RESTART` en las pantallas de victoria y derrota, y salto rápido en las pantallas de carga (`LoadingBoss`).

---

## Estructura del Proyecto

```text
Spira Last Hope/
├── alpha.html                     # Documento HTML5 principal y carga de Phaser 3
├── index.js                       # Configuración de Phaser.Game (800×500, FIT, Arcade) y pantalla completa
├── Memoria Técnica - Spira Last Hope.pdf
├── readme.md                      # Documentación del proyecto
├── Componentes/
│   ├── PlayerShip.js              # Lógica de la nave, movimiento, disparo automático, vidas y HUD de mejoras
│   ├── RestartButton.js           # Botón interactivo de reinicio (usado en Gameover y Congratulations)
│   ├── SceneMusic.js              # Gestión del ciclo de vida y desbloqueo de música por escena
│   ├── Scoreboard.js              # Sistema de puntuación persistente entre escenas
│   └── StartButton.js             # Botón de inicio en la pantalla principal
├── escenas/
│   ├── Inicio.js                  # Pantalla de título con música ambiental
│   ├── LoadingBoss.js             # Escena dinámica de presentación previa a cada jefe
│   ├── phaseone.js                # Combate Fase 1: Ánima
│   ├── Phasetwo.js                # Combate Fase 2: Seymour
│   ├── Phasethree.js              # Combate Fase 3: Sinh
│   ├── Phasefour.js               # Combate Fase 4: Jecht
│   ├── Congratulations.js         # Pantalla de victoria con opción de reinicio
│   └── Gameover.js                # Pantalla de derrota con opción de reinicio
├── images/                        # Sprites de personajes, proyectiles, fondos e interfaz
├── Js/
│   └── phaser.min.js              # Librería Phaser 3 (v3.55.2)
└── sounds/                        # Pistas de audio ambientales por escena (inicio y fases 1 a 4)
```

---

## Instalación y Ejecución

Debido al uso de **ES6 Modules** (`type="module"`), el proyecto debe ejecutarse a través de un servidor web local (no abriendo directamente el archivo `.html` mediante el protocolo `file://`):

1. Clona o descarga el repositorio en tu equipo.
2. Abre la carpeta `Spira Last Hope` en **Visual Studio Code** (con la extensión *Live Server*) o levanta un servidor estático con Node.js / Python:
   ```bash
   npx serve .
   ```
3. Accede desde tu navegador a `http://localhost:3000/alpha.html` (o el puerto asignado por tu servidor local).

---

## Autoría y Créditos

* **Autor:** Daniel Vázquez Chinchilla (2.º DAM — Desarrollo de Aplicaciones Multiplataforma)
* **Tecnologías:** JavaScript ES6, HTML5, Phaser 3 (v3.55.2)
* **Recursos:** Sprites y pistas sonoras inspiradas en *Final Fantasy X* (Square Enix), empleadas con fines exclusivamente educativos.