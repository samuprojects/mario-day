package org.soujava.javali;

import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import org.soujava.javali.engine.JavaliGame;

public class DesktopLauncher {
    public static void main(String[] args) {
        var config = new Lwjgl3ApplicationConfiguration();
        config.setForegroundFPS(60);
        config.setTitle("Javali Mar10 Day - SouJava");
        config.setWindowedMode(800, 600);
        new Lwjgl3Application(new JavaliGame(), config);
    }
}
