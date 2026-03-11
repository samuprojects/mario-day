package org.soujava.javali.application;

import com.badlogic.gdx.math.Rectangle;
import org.soujava.javali.domain.Enemy;
import org.soujava.javali.domain.EnemyType;
import org.soujava.javali.domain.GameState;

import java.util.Random;

public class EnemyAISystem {
    private float lastBugSpawnX = 600;
    private final Random random = new Random();

    public void update(GameState state, ViewportState viewport, float dt) {
        if (state.isGameOver()) return;

        var player = state.getPlayer();
        var enemies = state.getEnemies();

        // Spawn enemies as player moves forward
        if (player.bounds().x + 800 > lastBugSpawnX) {
            lastBugSpawnX += 400 + random.nextInt(400);
            enemies.add(new Enemy(new Rectangle(lastBugSpawnX, 64, 48, 48), EnemyType.BUG, -100f, false));
        }

        // Update enemies
        for (int i = 0; i < enemies.size(); i++) {
            var enemy = enemies.get(i);
            var eBounds = enemy.bounds();
            
            // Chasing logic: Calculate velocity based on player position
            float nvel;
            boolean eFacingRight;
            if (player.bounds().x < eBounds.x) {
                nvel = -150f; 
                eFacingRight = false;
            } else {
                nvel = 150f;
                eFacingRight = true;
            }

            float neX = eBounds.x + nvel * dt;

            // Remove far behind enemies to save memory
            if (neX < viewport.cameraX() - viewport.cameraWidth() / 2 - 200) {
                 enemies.remove(i);
                 i--;
                 continue;
            }

            eBounds.setPosition(neX, eBounds.y);
            enemies.set(i, new Enemy(eBounds, enemy.type(), nvel, eFacingRight));
        }
    }

    public void reset() {
        lastBugSpawnX = 600;
    }
}
