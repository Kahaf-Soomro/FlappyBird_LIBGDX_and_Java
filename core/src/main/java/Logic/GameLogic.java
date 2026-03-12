package Logic;

import Entities.Background;
import Entities.Bird;
import Entities.Pipes;
import PipeManager.PipeManager;
import birdMovement.BirdMovement;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;

import java.util.ArrayList;

public class GameLogic {
    private BirdMovement BM;
    private PipeManager PM;
    private Background bg;
    private Bird bird;
    private int score;
    private boolean gameOver;
    private BitmapFont font;
    private ArrayList<Pipes> pipes;
    private boolean[] scoredPipes; // Track which pipes have been scored

    public GameLogic(Bird b) {
        BM = new BirdMovement(b);
        PM = new PipeManager();
        bg = new Background();
        bird = b;
        score = 0;
        gameOver = false;
        font = new BitmapFont();
        font.setColor(Color.WHITE);
        font.getData().setScale(2);
    }

    public void update(float delta) {
        if (gameOver) return;

        // Update bird and pipes
        PM.update(delta);

        // Check collisions
        checkCollisions();

        // Check for score
        checkScore();

        // Check if bird hit ground or ceiling
        if (bird.getBirdSprite().getY() <= 0 || bird.getBirdSprite().getY() >= Gdx.graphics.getHeight() - 32) {
            gameOver = true;
        }
    }

    private void checkCollisions() {
        // Get bird hitbox
        Rectangle birdRect = new Rectangle(
            bird.getBirdSprite().getX(),
            bird.getBirdSprite().getY(),
            bird.getBirdSprite().getWidth(),
            bird.getBirdSprite().getHeight()
        );


      }

    private void checkScore() {
    }

    public void draw(SpriteBatch batch) {
        font.draw(batch, "Score: " + score, 20, Gdx.graphics.getHeight() - 20);

        if (gameOver) {
            font.draw(batch, "GAME OVER!", Gdx.graphics.getWidth() / 2 - 100, Gdx.graphics.getHeight() / 2);
            font.draw(batch, "Press R to Restart", Gdx.graphics.getWidth() / 2 - 120, Gdx.graphics.getHeight() / 2 - 50);
        }
    }

    public void GameOver(SpriteBatch batch) {
        gameOver = true;
        BM.setParams(0, 0, 0);
        bg.stopBg();
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public void setGameOver(boolean gameOver) {
        this.gameOver = gameOver;
    }

    public int getScore() {
        return score;
    }

    public void incrementScore() {
        score++;
    }

    public void reset() {
        score = 0;
        gameOver = false;
        bg = new Background(); // Reset background speed
    }
}
