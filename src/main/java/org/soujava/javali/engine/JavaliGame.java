package org.soujava.javali.engine;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.Rectangle;
import org.soujava.javali.application.CollisionSystem;
import org.soujava.javali.application.EnemyAISystem;
import org.soujava.javali.application.InputState;
import org.soujava.javali.application.MovementSystem;
import org.soujava.javali.application.ViewportState;
import org.soujava.javali.domain.Enemy;
import org.soujava.javali.domain.EnemyType;
import org.soujava.javali.domain.GameState;
import org.soujava.javali.domain.Player;
import org.soujava.javali.infrastructure.GameRenderer;
import org.soujava.javali.infrastructure.GdxSoundController;
import org.soujava.javali.infrastructure.InputController;

public class JavaliGame extends ApplicationAdapter {
    private OrthographicCamera camera;
    private GameState state;
    private float stateTime = 0;
    
    private MovementSystem movementSystem;
    private EnemyAISystem enemyAISystem;
    private CollisionSystem collisionSystem;
    private GameRenderer gameRenderer;
    private InputController inputController;
    private GdxSoundController soundController;
    private Music backgroundMusic;

    @Override
    public void create() {
        camera = new OrthographicCamera();
        camera.setToOrtho(false, 800, 480);

        soundController = new GdxSoundController();
        movementSystem = new MovementSystem(soundController);
        enemyAISystem = new EnemyAISystem();
        collisionSystem = new CollisionSystem(soundController);
        gameRenderer = new GameRenderer();
        inputController = new InputController();

        backgroundMusic = Gdx.audio.newMusic(Gdx.files.internal("assets/music.wav"));
        backgroundMusic.setLooping(true);
        backgroundMusic.setVolume(0.5f);
        backgroundMusic.play();

        resetGame();
    }

    private void resetGame() {
        var playerBounds = new Rectangle(50, 150, 64, 64);
        var player = new Player(playerBounds, 0, 0, true, true);
        state = new GameState(player);
        stateTime = 0;
        enemyAISystem.reset();
        
        // Initial Enemy
        state.getEnemies().add(new Enemy(new Rectangle(600, 64, 48, 48), EnemyType.BUG, -100f, false));
    }

    @Override
    public void render() {
        var dt = Gdx.graphics.getDeltaTime();
        var input = inputController.readInput();
        var viewport = new ViewportState(camera.position.x, camera.viewportWidth);

        if (!state.isGameOver()) {
            update(dt, input, viewport);
        } else {
            if (input.restart()) {
                resetGame();
            }
            if (input.exit()) {
                Gdx.app.exit();
            }
        }
        
        gameRenderer.render(state, camera, stateTime);
    }

    private void update(float dt, InputState input, ViewportState viewport) {
        stateTime += dt;
        
        movementSystem.update(state, input, viewport, dt);
        
        // Update camera position AFTER player moves
        camera.position.x = Math.max(camera.viewportWidth / 2, state.getPlayer().bounds().x + camera.viewportWidth / 4);
        camera.update();
        
        // Update viewport with new camera position for other systems
        viewport = new ViewportState(camera.position.x, camera.viewportWidth);

        enemyAISystem.update(state, viewport, dt);
        collisionSystem.update(state, viewport);
    }

    @Override
    public void dispose() {
        gameRenderer.dispose();
        soundController.dispose();
        backgroundMusic.dispose();
    }
}
