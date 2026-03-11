package org.soujava.javali.application;

import com.badlogic.gdx.math.Rectangle;
import org.junit.jupiter.api.Test;
import org.soujava.javali.domain.GameState;
import org.soujava.javali.domain.Player;

import static org.junit.jupiter.api.Assertions.*;

public class MovementSystemTest {

    @Test
    public void testPlayerMovesRight() {
        SoundController dummySound = new SoundController() {
            public void playJump() {}
            public void playEnemyDie() {}
        };
        MovementSystem system = new MovementSystem(dummySound);
        
        Player player = new Player(new Rectangle(50, 64, 64, 64), 0, 0, true, true);
        GameState state = new GameState(player);
        
        InputState input = new InputState(false, true, false, false, false);
        ViewportState viewport = new ViewportState(400, 800);
        
        system.update(state, input, viewport, 1.0f);
        
        Player updatedPlayer = state.getPlayer();
        assertTrue(updatedPlayer.bounds().x > 50, "Player should have moved right");
        assertTrue(updatedPlayer.facingRight(), "Player should be facing right");
        assertEquals(300f, updatedPlayer.xVelocity(), "X velocity should be equal to SPEED");
    }

    @Test
    public void testPlayerJumps() {
        SoundController dummySound = new SoundController() {
            public void playJump() {}
            public void playEnemyDie() {}
        };
        MovementSystem system = new MovementSystem(dummySound);
        
        Player player = new Player(new Rectangle(50, 64, 64, 64), 0, 0, true, true);
        GameState state = new GameState(player);
        
        InputState input = new InputState(false, false, true, false, false);
        ViewportState viewport = new ViewportState(400, 800);
        
        system.update(state, input, viewport, 0.1f);
        
        Player updatedPlayer = state.getPlayer();
        assertTrue(updatedPlayer.bounds().y > 64, "Player should have moved up (jumped)");
        assertFalse(updatedPlayer.isGrounded(), "Player should not be grounded after jumping");
    }
}
