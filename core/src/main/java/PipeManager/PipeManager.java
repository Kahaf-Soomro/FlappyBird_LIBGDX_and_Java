package PipeManager;

import Entities.Pipes;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Array;

import java.nio.channels.Pipe;
import java.util.ArrayList;
import java.util.Random;

public class PipeManager {
    ArrayList<Pipes> pipeList;
    Random rand;
    float spawnTimer = 0;
    float spawnDelay = 2f;




    public PipeManager(){
pipeList = new ArrayList<Pipes>();
rand = new Random();
    }
    public  void update(float deltaTime)
    {
        spawnTimer+=deltaTime;
        if(spawnTimer>spawnDelay){
            spawnPipes();
            spawnTimer = 0;
        }
        for (Pipes p : pipeList)
        {
             p.update(Gdx.graphics.getDeltaTime());

        }
        pipeList.removeIf(Pipes::isOffScreen);

    }
    public void spawnPipes(){
        float screenHeight = Gdx.graphics.getHeight();
        // Calculate gap position - keep it in the middle area of the screen (between 20% and 80% of screen height)
        float gapY = (screenHeight * 0.2f) + rand.nextFloat() * (screenHeight * 0.6f);
        pipeList.add(new Pipes(Gdx.graphics.getWidth(), gapY));
    }

    public void draw(SpriteBatch b){
        for (Pipes p : pipeList)
        {
            p.draw(b);
        }
    }
    
    public ArrayList<Pipes> getPipeList() {
        return pipeList;
    }

}
