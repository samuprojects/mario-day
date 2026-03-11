package org.soujava.javali.application;

import com.badlogic.gdx.math.Rectangle;
import org.junit.jupiter.api.Test;
import org.soujava.javali.domain.Enemy;
import org.soujava.javali.domain.EnemyType;
import org.soujava.javali.domain.GameState;
import org.soujava.javali.domain.Player;

import static org.junit.jupiter.api.Assertions.*;

public class CollisionSystemTest {

    @Test
    public void testPlayerStompsEnemy() {
        SoundController dummySound = new SoundController() {
            public void playJump() {}
            public void playEnemyDie() {}
        };
        CollisionSystem system = new CollisionSystem(dummySound);
        
        // Player moving down (yVelocity < 0) and slightly above enemy
        Player player = new Player(new Rectangle(100, 100, 64, 64), 0, -50f, false, true);
        GameState state = new GameState(player);
        
        // Enemy directly below player
        Enemy enemy = new Enemy(new Rectangle(100, 64, 48, 48), EnemyType.BUG, -100f, false);
        state.getEnemies().add(enemy);
        
        ViewportState viewport = new ViewportState(400, 800);
        
        system.update(state, viewport);
        
        assertTrue(state.getEnemies().isEmpty(), "Enemy should be stomped and removed");
        assertEquals(3, state.getLives(), "Player should not lose life when stomping");
    }

    @Test
    public void testPlayerGetsHitByEnemy() {
        SoundController dummySound = new SoundController() {
            public void playJump() {}
            public void playEnemyDie() {}
        };
        CollisionSystem system = new CollisionSystem(dummySound);
        
        // Player grounded, same Y as enemy
        Player player = new Player(new Rectangle(100, 64, 64, 64), 0, 0, true, true);
        GameState state = new GameState(player);
        
        // Enemy overlaps player
        Enemy enemy = new Enemy(new Rectangle(110, 64, 48, 48), EnemyType.BUG, -100f, false);
        state.getEnemies().add(enemy);
        
        ViewportState viewport = new ViewportState(400, 800);
        
        system.update(state, viewport);
        
        assertEquals(2, state.getLives(), "Player should lose a life");
        assertFalse(state.getEnemies().isEmpty(), "Enemy should remain");
    }
}
