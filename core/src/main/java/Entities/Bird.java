package Entities;

import birdMovement.BirdMovement;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;

public class Bird {
    BirdMovement bm;
    Sprite birdSprite;
    Texture birdTexture;
    SpriteBatch birdBatch;
    Rectangle hitbox;
    float angle;

    public Bird(){
        birdTexture = new Texture("flappybird.png");
        birdBatch = new SpriteBatch();
        birdSprite = new Sprite(birdTexture);
        birdSprite.setOriginCenter(); // rotation try kayun
        birdSprite.setSize(36,32);
        birdSprite.setPosition( 64, Gdx.graphics.getHeight()-(Gdx.graphics.getHeight()/3));
        hitbox = new Rectangle(
            birdSprite.getX(),birdSprite.getY() ,
            birdSprite.getWidth(), birdSprite.getHeight());
        bm = new BirdMovement(this);
        angle = 0;

    }

    public void draw(SpriteBatch batch){
        birdBatch = batch;

        birdSprite.setSize(36,32);
//        birdSprite.draw(birdBatch);
//        birdBatch.draw(birdTexture,  birdSprite.getX(),bm.update(Gdx.graphics.getDeltaTime()), 36,32 );
birdBatch.draw(
    birdTexture,
    birdSprite.getX(), birdSprite.getY(),
    birdSprite.getWidth()/2f,birdSprite.getHeight()/2f,
    birdSprite.getWidth(), birdSprite.getHeight(),
    1f,1f,
    angle,
    0,0,
    birdTexture.getWidth() , birdTexture.getHeight(),
    false,false
);

    }
    public void update(){
        float newY = bm.update(Gdx.graphics.getDeltaTime());
        birdSprite.setY(newY);
        float v = bm.getVelocity();
       float newAngle = v*.06f;
       newAngle = Math.max(-60, Math.min(newAngle,30));

       angle+=(newAngle -angle)* 0.15f;
       
       // Update hitbox position
       hitbox.setPosition(birdSprite.getX(), birdSprite.getY());
    }
    public void jump(){
        bm.jump();
    }


    public Sprite getBirdSprite() {
        return birdSprite;
    }
}
