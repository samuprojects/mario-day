package org.soujava.javali.application;

import org.soujava.javali.domain.GameState;
import org.soujava.javali.domain.Player;

public class CollisionSystem {
    private final SoundController soundController;

    public CollisionSystem(SoundController soundController) {
        this.soundController = soundController;
    }

    public void update(GameState state, ViewportState viewport) {
        if (state.isGameOver()) return;

        Player player = state.getPlayer();
        var enemies = state.getEnemies();

        for (int i = 0; i < enemies.size(); i++) {
            var enemy = enemies.get(i);
            var eBounds = enemy.bounds();

            // Collision with player
            if (player.bounds().overlaps(eBounds)) {
                // simple stomp check
                if (player.yVelocity() < 0 && player.bounds().y > eBounds.y + eBounds.height / 2) {
                    enemies.remove(i);
                    i--;
                    soundController.playEnemyDie();
                } else {
                    // Player hit - Lose Life
                    state.decreaseLife();
                    if (!state.isGameOver()) {
                        float resetX = Math.max(50, viewport.cameraX() - viewport.cameraWidth() / 2 + 50);
                        player.bounds().setPosition(resetX, 150);
                        state.setPlayer(new Player(player.bounds(), 0, 0, false, true));
                    }
                }
            }
        }
    }
}
