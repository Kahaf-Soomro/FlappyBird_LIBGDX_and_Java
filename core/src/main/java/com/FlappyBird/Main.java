package com.FlappyBird;

import Entities.Background;
import Entities.Bird;
import Entities.Pipes;
import Logic.GameLogic;
import PipeManager.PipeManager;
import birdMovement.BirdMovement;
import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.ScreenUtils;

import java.lang.reflect.Field;
import java.util.ArrayList;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {
    private SpriteBatch batch;
    private Texture backgroundImage;
    private BirdMovement bm;
    private Bird flappyBird;
    private Background background;
    private PipeManager PM;
    private GameLogic GLogic;

    @Override
    public void create() {
        batch = new SpriteBatch();
        backgroundImage = new Texture("flappybirdbg.png");
        flappyBird = new Bird();
        background = new Background();
        bm = new BirdMovement(flappyBird);
        PM = new PipeManager();
        GLogic = new GameLogic(flappyBird);
    }

    @Override
    public void render() {
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);

        // Handle input
        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {
            if (GLogic.isGameOver()) {
                // Restart game
                restartGame();
            } else {
                flappyBird.jump();
            }
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.R)) {
            restartGame();
        }

        if (!GLogic.isGameOver()) {
            // Update game elements
            PM.update(Gdx.graphics.getDeltaTime());
            flappyBird.update();
            background.update(Gdx.graphics.getDeltaTime());

            // Update game logic
            GLogic.update(Gdx.graphics.getDeltaTime());

            // Check collisions with pipes
            checkCollisions();

            // Check for score
            checkScore();
        }

        // Draw everything
        batch.begin();
        background.draw(batch);
        PM.draw(batch);
        flappyBird.draw(batch);
        GLogic.draw(batch);
        batch.end();
    }

    private void checkCollisions() {
        if (GLogic.isGameOver()) return;

        // Get bird hitbox - use the hitbox from Bird class
        Rectangle birdRect = new Rectangle(
            flappyBird.getBirdSprite().getX(),
            flappyBird.getBirdSprite().getY(),
            flappyBird.getBirdSprite().getWidth(),
            flappyBird.getBirdSprite().getHeight()
        );

        ArrayList<Pipes> pipeList = PM.getPipeList();

        for (Pipes pipe : pipeList) {
            if (birdRect.overlaps(pipe.getBottomPipeRect()) ||
                birdRect.overlaps(pipe.getTopPipeRect())) {
                GLogic.GameOver(batch);
                return;
            }
        }
    }

    private void checkScore() {
        if (GLogic.isGameOver()) return;

        float birdX = flappyBird.getBirdSprite().getX();

        ArrayList<Pipes> pipeList = PM.getPipeList();

        for (Pipes pipe : pipeList) {
            float pipeCenterX = pipe.getBottomPipeRect().x + pipe.getBottomPipeRect().width / 2;
            if (birdX > pipeCenterX && !pipe.isOffScreen()) {
                GLogic.incrementScore();
                break;
            }
        }
    }

    private void restartGame() {
            PM = new PipeManager();

        // Reset bird
        flappyBird = new Bird();
        bm = new BirdMovement(flappyBird);

        // Reset background
        background = new Background();

        // Reset game logic
        GLogic = new GameLogic(flappyBird);
    }

    @Override
    public void dispose() {
        batch.dispose();
        background.dispose();
        backgroundImage.dispose();
    }
}
