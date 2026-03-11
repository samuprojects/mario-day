package org.soujava.javali.infrastructure;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import org.soujava.javali.domain.GameState;

public class GameRenderer {
    private final SpriteBatch batch;
    private final Texture imgJavaliStop;
    private final Texture imgJavaliRun;
    private final Texture imgJavaliJump;
    private final Texture imgBloco;
    private final Texture imgNuvem;
    private final Texture imgArvore;
    private final Texture imgBugRight;
    private final Texture imgBugLeft;
    private final BitmapFont font;
    
    public GameRenderer() {
        batch = new SpriteBatch();
        imgJavaliStop = new Texture("assets/javali_stop.png");
        imgJavaliRun = new Texture("assets/javali_mascote.png");
        imgJavaliJump = new Texture("assets/javali_jump.png");
        imgBloco = new Texture("assets/bloco_cafe.png");
        imgNuvem = new Texture("assets/nuvem.png");
        imgArvore = new Texture("assets/arvore.png");
        imgBugRight = new Texture("assets/joaninha.png");
        imgBugLeft = new Texture("assets/joaninha_left.png");
        font = new BitmapFont();
        font.getData().setScale(2);
    }

    public void render(GameState state, OrthographicCamera camera, float stateTime) {
        Gdx.gl.glClearColor(0.2f, 0.6f, 1, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        batch.setProjectionMatrix(camera.combined);
        Gdx.gl.glEnable(GL20.GL_BLEND);
        batch.begin();
        batch.enableBlending();
        
        float camLeft = camera.position.x - camera.viewportWidth / 2;
        float camRight = camera.position.x + camera.viewportWidth / 2;

        // Draw Background Elements
        for (int i = -1; i < 3; i++) {
            float startX = (float) (Math.floor(camLeft / 500) * 500) + (i * 500);
            batch.draw(imgNuvem, startX + 100, 350, 128, 80);
            batch.draw(imgNuvem, startX + 400, 400, 128, 80);
            batch.draw(imgArvore, startX + 150, 64, 64, 64);
            batch.draw(imgArvore, startX + 450, 64, 64, 64);
        }

        var player = state.getPlayer();
        
        Texture currentFrame;
        if (!player.isGrounded()) {
            currentFrame = imgJavaliJump;
        } else if (player.xVelocity() != 0) {
            currentFrame = ((int)(stateTime * 10) % 2 == 0) ? imgJavaliStop : imgJavaliRun;
        } else {
            currentFrame = imgJavaliStop;
        }

        batch.draw(currentFrame, 
            player.facingRight() ? player.bounds().x : player.bounds().x + 64, 
            player.bounds().y, 
            player.facingRight() ? 64 : -64, 
            64);

        // Draw enemies
        for (var enemy : state.getEnemies()) {
            Texture bugTexture = enemy.facingRight() ? imgBugRight : imgBugLeft;
            batch.draw(bugTexture, enemy.bounds().x, enemy.bounds().y, enemy.bounds().width, enemy.bounds().height);
        }

        // Draw ground
        float groundStart = (float) Math.floor(camLeft / 64) * 64;
        for (float x = groundStart; x < camRight + 64; x += 64) {
            batch.draw(imgBloco, x, 0, 64, 64);
        }
        batch.end();

        // Draw HUD
        batch.getProjectionMatrix().setToOrtho2D(0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        batch.begin();
        font.draw(batch, "LIVES: " + state.getLives(), 20, Gdx.graphics.getHeight() - 20);
        font.draw(batch, "TIME: " + (int)state.getWorldTimer(), Gdx.graphics.getWidth() - 150, Gdx.graphics.getHeight() - 20);

        if (state.isGameOver()) {
            font.draw(batch, "GAME OVER", Gdx.graphics.getWidth() / 2f - 100, Gdx.graphics.getHeight() / 2f + 50);
            font.draw(batch, "PRESS R TO RESTART", Gdx.graphics.getWidth() / 2f - 180, Gdx.graphics.getHeight() / 2f - 10);
            font.draw(batch, "PRESS E TO EXIT", Gdx.graphics.getWidth() / 2f - 150, Gdx.graphics.getHeight() / 2f - 60);
        }
        batch.end();
    }

    public void dispose() {
        batch.dispose();
        imgJavaliStop.dispose();
        imgJavaliRun.dispose();
        imgJavaliJump.dispose();
        imgBloco.dispose();
        imgNuvem.dispose();
        imgArvore.dispose();
        imgBugRight.dispose();
        imgBugLeft.dispose();
        font.dispose();
    }
}
