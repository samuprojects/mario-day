package org.soujava.javali.infrastructure;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;
import org.soujava.javali.application.SoundController;

public class GdxSoundController implements SoundController {
    private final Sound jumpSound;
    private final Sound dieEnemySound;

    public GdxSoundController() {
        jumpSound = Gdx.audio.newSound(Gdx.files.internal("assets/jump.wav"));
        dieEnemySound = Gdx.audio.newSound(Gdx.files.internal("assets/die_enemy.wav"));
    }

    @Override
    public void playJump() {
        jumpSound.play();
    }

    @Override
    public void playEnemyDie() {
        dieEnemySound.play();
    }

    public void dispose() {
        jumpSound.dispose();
        dieEnemySound.dispose();
    }
}
