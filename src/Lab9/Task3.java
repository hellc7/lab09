package Lab9;

import edu.princeton.cs.algs4.StdDraw;
import tileengine.TERenderer;
import tileengine.TETile;
import tileengine.Tileset;
import utils.RandomUtils;
import java.util.Random;

/**
 * Draws a world initially full of trees.
 */
public class Task3 {
    private static final int WORLD_WIDTH=30;
    private static final int WORLD_HEIGHT=20;
    private static final int WIDTH=30;
    private static final int HEIGHT=15;

    private static final long SEED = 2132083;
    private static final Random RANDOM = new Random(SEED);

    /**
     * Fills the entire 2D world with the Tileset.TREE tile.
     */
    private static void fillWithTrees(TETile[][] world) {
        for(int i=0;i<world.length;i++)
            for(int j=0;j<world[0].length;j++)
                world[i][j]=Tileset.TREE;
        return;
    }

    private static void drawSquare(TETile[][] world, int startX, int startY, int size, TETile tile){
        if(startX<0||startY>=HEIGHT)
            return;
        int endX=Math.min(startX+size,WIDTH);
        int endY=Math.max(startY-size,-1);
        for(int i=startX;i<endX;i++)
            for(int j=startY;j>endY;j--)
                world[i][j]=tile;
        return;
    }

    private static TETile randomTile(Random rand){
        int tileNum=rand.nextInt(3);
        return switch(tileNum) {
            case 0->Tileset.WALL;
            case 1->Tileset.FLOWER;
            default->Tileset.WATER;
        };
    }

    private static void addRandomSquare(TETile[][] world, Random rand){
        drawSquare(world,rand.nextInt(WIDTH),rand.nextInt(HEIGHT),RandomUtils.uniform(rand,3,8),randomTile(rand));
    }

    public static void main(String[] args) {
        TERenderer ter=new TERenderer();
        ter.initialize(WORLD_WIDTH,WORLD_HEIGHT);
        TETile[][] world=new TETile[WIDTH][HEIGHT];
        fillWithTrees(world);
        char c='a';
        int cnt=0;
        while(true){
            while(StdDraw.hasNextKeyTyped()){
                c=StdDraw.nextKeyTyped();
                c=Character.toLowerCase(c);
                switch(c){
                    case 'n':
                        addRandomSquare(world,RANDOM);
                        cnt++;
                        break;
                    case 'q':
                        break;
                }
            }
            ter.renderFrame(world);
            StdDraw.textLeft(1,17,"Number of squares: "+Integer.toString(cnt));
            StdDraw.show();
            StdDraw.pause(2);
            if(c=='q')
                break;
        }
    }
}