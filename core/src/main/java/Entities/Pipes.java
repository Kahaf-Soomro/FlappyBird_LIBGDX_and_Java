package Entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;

public class Pipes {

    float x;

    float pipeWidth = 80;

    float gap = 220;

    float bottomY;
    float topY;
    float pipeHeight;

    Texture bottomPipeTexture;
    Texture topPipeTexture;
    
    Rectangle bottomPipeRect;
    Rectangle topPipeRect;

    public Pipes(float startX, float gapY){

        x = startX;

        // Load both pipe textures
        bottomPipeTexture = new Texture("bottompipe.png");
        topPipeTexture = new Texture("toppipe.png");

        // Calculate the gap boundaries
        float gapCenter = gapY;
        float gapTop = gapCenter - gap / 2;      // Top of the gap (bottom of bottom pipe)
        float gapBottom = gapCenter + gap / 2;   // Bottom of the gap (top of top pipe)

        // Bottom pipe - starts from y=0, extends up to gapTop
        bottomY = 0;
        pipeHeight = gapTop;

        // Top pipe - starts from gapBottom and extends downward
        // We draw it from gapBottom going up (negative height to flip it)
        topY = gapBottom;
        
        // Create collision rectangles
        bottomPipeRect = new Rectangle(x, bottomY, pipeWidth, pipeHeight);
        topPipeRect = new Rectangle(x, topY, pipeWidth, -pipeHeight);
    }

    public void update(float delta){
        x -= 200 * delta;
        
        // Update collision rectangles
        bottomPipeRect.setX(x);
        topPipeRect.setX(x);
    }

    public void draw(SpriteBatch batch){

        // bottom pipe - starts from y=0, extends up to the gap
        batch.draw(bottomPipeTexture, x, bottomY, pipeWidth, pipeHeight);

        // top pipe - starts at gapBottom and extends upward (flipped vertically)
        // Using negative height to flip the texture
        batch.draw(
            topPipeTexture,
            x,
            topY,
            pipeWidth,
            -pipeHeight
        );
    }

    public boolean isOffScreen(){
        return x + pipeWidth < 0;
    }
    
    public Rectangle getBottomPipeRect() {
        return bottomPipeRect;
    }
    
    public Rectangle getTopPipeRect() {
        return topPipeRect;
    }
}

