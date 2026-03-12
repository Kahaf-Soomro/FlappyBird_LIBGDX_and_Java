package Entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Background {

    Texture bgTexture;
    float x1,x2,speed;
    //x1 x2 r two copies
    public  Background(){
        bgTexture = new Texture("flappybirdbg.png");
        speed = 130f;
        x1 = 0;
        x2 = bgTexture.getWidth();
    }
    public void update(float delta){
        x1 -= speed * delta;
        x2 -= speed * delta;
          if(x1 + bgTexture.getWidth() <= 0) {
        x1 = x2 + bgTexture.getWidth();
    }
        if(x2 + bgTexture.getWidth() <= 0) {
        x2 = x1 + bgTexture.getWidth();
    }

}
public void draw(SpriteBatch batch){
    batch.draw(bgTexture , x1,0, Gdx.graphics.getWidth() , Gdx.graphics.getHeight());
    batch.draw(bgTexture , x2,0, Gdx.graphics.getWidth() , Gdx.graphics.getHeight());

}

public  void dispose(){

        bgTexture.dispose();
}

    public  void stopBg(){
        speed = 0;
    }
}

