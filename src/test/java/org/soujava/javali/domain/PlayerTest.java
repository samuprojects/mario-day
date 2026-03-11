package org.soujava.javali.domain;

import com.badlogic.gdx.math.Rectangle;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PlayerTest {

    @Test
    void testPlayerUpdatePosition() {
        var bounds = new Rectangle(0, 0, 32, 32);
        var player = new Player(bounds, 0, 0, true, true);
        
        var updatedPlayer = player.updatePosition(10, 20, 5, 5, false, true);
        
        assertEquals(10, updatedPlayer.bounds().x);
        assertEquals(20, updatedPlayer.bounds().y);
        assertEquals(5, updatedPlayer.xVelocity());
        assertFalse(updatedPlayer.isGrounded());
        assertTrue(updatedPlayer.facingRight());
    }
}
