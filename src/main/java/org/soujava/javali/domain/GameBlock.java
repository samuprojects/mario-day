package org.soujava.javali.domain;

import com.badlogic.gdx.math.Rectangle;

public record GameBlock(Rectangle bounds, BlockType type) {}

enum BlockType {
    COFFEE, PLATFORM, FLAG
}
