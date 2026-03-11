package org.soujava.javali.domain;

import com.badlogic.gdx.math.Rectangle;

public record Enemy(Rectangle bounds, EnemyType type, float xVelocity, boolean facingRight) {}

