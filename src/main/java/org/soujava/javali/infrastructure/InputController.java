package org.soujava.javali.infrastructure;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import org.soujava.javali.application.InputState;

public class InputController {
    public InputState readInput() {
        return new InputState(
            Gdx.input.isKeyPressed(Input.Keys.LEFT),
            Gdx.input.isKeyPressed(Input.Keys.RIGHT),
            Gdx.input.isKeyJustPressed(Input.Keys.SPACE),
            Gdx.input.isKeyJustPressed(Input.Keys.R),
            Gdx.input.isKeyJustPressed(Input.Keys.E)
        );
    }
}
