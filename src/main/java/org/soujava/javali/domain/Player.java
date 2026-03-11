package org.soujava.javali.domain;

import com.badlogic.gdx.math.Rectangle;

public record Player(Rectangle bounds, float xVelocity, float yVelocity, boolean isGrounded, boolean facingRight) {
    public Player updatePosition(float x, float y, float xVel, float yVel, boolean grounded, boolean facingRight) {
        bounds.setPosition(x, y);
        return new Player(bounds, xVel, yVel, grounded, facingRight);
    }
}
