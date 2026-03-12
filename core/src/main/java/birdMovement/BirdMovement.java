package birdMovement;

import Entities.Bird;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g3d.shaders.DefaultShader;
import com.badlogic.gdx.math.MathUtils;

public class BirdMovement {

    Bird b;
        float y;
        float velocity;

    float jumpForce = 350;
        float gravity = -900;


    public BirdMovement(Bird b) {
        this.b = b;
        velocity = 0;
        y = b.getBirdSprite().getY();
        try{
            Thread.sleep(300);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
    public float update(float delta){

        velocity += gravity * delta;
        b.getBirdSprite();

        y += velocity * delta;
        if(y<=0 ){
            ;y = 0;
        }
        if(y>=640){
            y=640;
        }
        y = MathUtils.clamp(y, 0, 640);
        return y;
    }


    public void jump(){

    velocity = jumpForce;



    }

    //getters


    public float getVelocity() {
        return velocity;
    }
    public void setParams(float V, float j, float g){
        velocity = V;
        jumpForce = j;
        gravity = g;
    }
}
