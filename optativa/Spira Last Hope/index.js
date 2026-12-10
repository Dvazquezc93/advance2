import { congratulations } from './escenas/Congratulations.js';
import { Gameover } from './escenas/Gameover.js';
import { Inicio } from './escenas/Inicio.js';
import { LoadingBoss } from './escenas/LoadingBoss.js';
import { PhaseOne } from './escenas/phaseone.js';
import { PhaseTwo } from './escenas/Phasetwo.js';
import { PhaseThree } from './escenas/Phasethree.js';
import { PhaseFour } from './escenas/Phasefour.js';

const config  = {
    type : Phaser.AUTO,
    width: 800,
    height: 500,
    scale: {
        mode: Phaser.Scale.FIT,
        autoCenter: Phaser.Scale.CENTER_BOTH
    },
    scene: [Inicio, LoadingBoss, PhaseOne, PhaseTwo, PhaseThree, PhaseFour, congratulations, Gameover],
    physics: {
        default :'arcade',
        arcade: {
           // gravity: {y: 40},
            debug: false
        }
    }

}
var game = new Phaser.Game(config);
window.game = game;

function toggleFullscreen() {
    if (document.fullscreenElement) {
        document.exitFullscreen();
    } else {
        game.scale.startFullscreen();
    }
}

window.addEventListener('keydown', (event) => {
    if (event.key.toLowerCase() === 'f') {
        toggleFullscreen();
    }
});