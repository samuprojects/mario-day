package org.soujava.javali.application;

import org.soujava.javali.domain.GameState;
import org.soujava.javali.domain.Player;

public class MovementSystem {
    private static final float GRAVITY = -1500f;
    private static final float JUMP_FORCE = 600f;
    private static final float SPEED = 300f;
    private final SoundController soundController;

    public MovementSystem(SoundController soundController) {
        this.soundController = soundController;
    }

    public void update(GameState state, InputState input, ViewportState viewport, float dt) {
        if (state.isGameOver()) return;

        state.updateTimer(dt);

        Player player = state.getPlayer();
        var bounds = player.bounds();
        
        float xVel = 0;
        boolean facingRight = player.facingRight();
        if (input.left()) {
            xVel = -SPEED;
            facingRight = false;
        }
        if (input.right()) {
            xVel = SPEED;
            facingRight = true;
        }

        float yVel = player.yVelocity();
        if (input.jump() && player.isGrounded()) {
            yVel = JUMP_FORCE;
            soundController.playJump();
        }

        yVel += GRAVITY * dt;
        
        float newX = bounds.x + xVel * dt;
        float newY = bounds.y + yVel * dt;

        boolean grounded = false;
        if (newY <= 64) {
            newY = 64;
            yVel = 0;
            grounded = true;
        }

        state.setPlayer(player.updatePosition(newX, newY, xVel, yVel, grounded, facingRight));

        if (state.getWorldTimer() <= 0) {
            state.decreaseLife();
            if (!state.isGameOver()) {
                // Reset Position/Timer
                float resetX = Math.max(50, viewport.cameraX() - viewport.cameraWidth() / 2 + 50);
                player.bounds().setPosition(resetX, 150);
                state.setPlayer(new Player(player.bounds(), 0, 0, false, true));
                state.setWorldTimer(300f);
            }
        }
    }
}
