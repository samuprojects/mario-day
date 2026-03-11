package org.soujava.javali.domain;

import java.util.ArrayList;
import java.util.List;

public class GameState {
    private float worldTimer = 300f;
    private Player player;
    private int lives = 3;
    private boolean gameOver = false;
    private final List<Enemy> enemies = new ArrayList<>();
    private final List<GameBlock> blocks = new ArrayList<>();

    public GameState(Player player) {
        this.player = player;
    }

    public void updateTimer(float delta) {
        float multiplier = (this.worldTimer <= 100) ? 2.0f : 1.0f;
        this.worldTimer -= delta * multiplier;
        if (this.worldTimer < 0) this.worldTimer = 0;
    }

    public float getWorldTimer() {
        return worldTimer;
    }

    public void setWorldTimer(float worldTimer) {
        this.worldTimer = worldTimer;
    }

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public int getLives() {
        return lives;
    }

    public void setLives(int lives) {
        this.lives = lives;
    }

    public void decreaseLife() {
        this.lives--;
        if (this.lives <= 0) {
            this.lives = 0;
            this.gameOver = true;
        }
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public void setGameOver(boolean gameOver) {
        this.gameOver = gameOver;
    }

    public List<Enemy> getEnemies() {
        return enemies;
    }

    public List<GameBlock> getBlocks() {
        return blocks;
    }
}
