export class LoadingBoss extends Phaser.Scene {
    constructor() {
        super({ key: 'loadingboss' });
    }

    init(data) {
        this.nextScene = data.target || 'phaseone';
        this.levelName = data.level || 'NIVEL';
        this.bossName = data.boss || 'JEFE';
        this.bossDescription = data.description || '';
        this.textureKey = data.texture || null;
        this.texturePath = data.path || null;
    }

    preload() {
        if (this.textureKey && this.texturePath) {
            this.load.image(this.textureKey, this.texturePath);
        }
    }

    create() {
        this.canSkip = false;
        this.started = false;
        this.time.delayedCall(500, () => {
            this.canSkip = true;
        });

        this.cameras.main.setBackgroundColor('#050a18');

        const gradient = this.add.rectangle(400, 250, 800, 500, 0x08142d);
        gradient.setAlpha(1);

        this.add.rectangle(400, 250, 720, 420, 0x020617, 0.82)
            .setStrokeStyle(3, 0x3978b8);

        this.add.text(400, 68, 'PANTALLA DE CARGA', {
            fontFamily: '"Trebuchet MS", "Optima", sans-serif',
            fontSize: '20px',
            fontStyle: 'bold',
            letterSpacing: 4,
            fill: '#92bde8'
        }).setOrigin(0.5);

        this.add.text(400, 112, this.levelName, {
            fontFamily: '"Trebuchet MS", "Optima", sans-serif',
            fontSize: '16px',
            fontStyle: 'bold',
            fill: '#ffe680',
            stroke: '#002255',
            strokeThickness: 3
        }).setOrigin(0.5);

        this.add.text(400, 150, `ENEMIGO: ${this.bossName}`, {
            fontFamily: '"Trebuchet MS", "Optima", sans-serif',
            fontSize: '34px',
            fontStyle: 'bold italic',
            fill: '#ffffff',
            stroke: '#003b77',
            strokeThickness: 6
        }).setOrigin(0.5);

        if (this.textureKey && this.textures.exists(this.textureKey)) {
            const bossImage = this.add.image(400, 278, this.textureKey);
            bossImage.setScale(0.26);
            bossImage.setAlpha(0);
            this.tweens.add({
                targets: bossImage,
                alpha: 1,
                y: 268,
                duration: 600,
                ease: 'Sine.easeOut'
            });
        }

        this.add.text(400, 354, this.bossDescription, {
            fontFamily: '"Trebuchet MS", "Optima", sans-serif',
            fontSize: '15px',
            fill: '#cbdcf2',
            align: 'center',
            wordWrap: { width: 620 }
        }).setOrigin(0.5);

        this.add.text(400, 405, 'Preparando el encuentro...', {
            fontFamily: '"Trebuchet MS", "Optima", sans-serif',
            fontSize: '14px',
            fontStyle: 'bold',
            fill: '#92bde8'
        }).setOrigin(0.5);

        this.add.rectangle(400, 438, 420, 12, 0x02040a, 0.95)
            .setStrokeStyle(1, 0x3978b8);

        const loadingBar = this.add.rectangle(195, 438, 4, 8, 0x63b7ff)
            .setOrigin(0, 0.5);

        this.tweens.add({
            targets: loadingBar,
            width: 410,
            duration: 2600,
            ease: 'Linear',
            onComplete: () => this.startNextScene()
        });

        this.input.on('pointerdown', () => {
            if (this.canSkip) {
                this.startNextScene();
            }
        });
        this.input.keyboard.on('keydown', () => {
            if (this.canSkip) {
                this.startNextScene();
            }
        });
    }

    startNextScene() {
        if (this.started || !this.scene.isActive()) return;
        this.started = true;
        this.scene.stop();
        this.scene.start(this.nextScene);
    }
}
