package Lab9;

import edu.princeton.cs.algs4.StdDraw;
import tileengine.TERenderer;
import tileengine.TETile;
import tileengine.Tileset;
import utils.RandomUtils;

import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.Out;
import java.io.File;

/**
 * Draws a world initially full of trees.
 */
public class Task5{
    private static final int WORLD_WIDTH=30;
    private static final int WORLD_HEIGHT=20;
    private static final int WIDTH=30;
    private static final int HEIGHT=15;

    private static final long SEED=2132083;
    private static Random RANDOM;

    private static final String FILE_NAME="data_tast5.txt";

    private static int squareCnt;
    private static String keySeq;

    private static List<TETile[][]> history;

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

    private static void save(){
        Out out=new Out(FILE_NAME);
        out.println(keySeq);
        out.close();
    }

    private static TETile[][] load(TETile[][] world){
        File file=new File(FILE_NAME);
        if(file.exists()){
            In in=new In(file);
            if(in.hasNextLine()){
                keySeq=in.readLine();
                return operate(world);
            }
        }
        return world;
    }

    private static TETile[][] operate(TETile[][] world){
        fillWithTrees(world);
        history=new LinkedList<>();
        history.add(TETile.copyOf(world));
        RANDOM=new Random(SEED);
        squareCnt=0;
        for(int i=0;i<keySeq.length();i++){
            if(keySeq.charAt(i)=='n'){
                addRandomSquare(world,RANDOM);
                history.add(TETile.copyOf(world));
                squareCnt++;
            }
            else{
                if(history.size()>1){
                    history.removeLast();
                    world=TETile.copyOf(history.getLast());
                    squareCnt--;
                }
            }
        }
        return world;
    }

    public static void main(String[] args) {
        TERenderer ter=new TERenderer();
        ter.initialize(WORLD_WIDTH,WORLD_HEIGHT);
        TETile[][] world=new TETile[WIDTH][HEIGHT];
        fillWithTrees(world);
        boolean quit=false;
        char c='a';
        keySeq="";
        history=new LinkedList<>();
        history.add(TETile.copyOf(world));
        RANDOM=new Random(SEED);
        squareCnt=0;
        while(true){
            while(StdDraw.hasNextKeyTyped()){
                c=StdDraw.nextKeyTyped();
                c=Character.toLowerCase(c);
                switch(c){
                    case 'n':
                        keySeq+=c;
                        addRandomSquare(world,RANDOM);
                        history.add(TETile.copyOf(world));
                        squareCnt++;
                        break;
                    case 'q':
                        quit=true;
                        break;
                    case 's':
                        save();
                        break;
                    case 'l':
                        world=load(world);
                        break;
                    case 'd':
                        keySeq+=c;
                        if(history.size()>1){
                            history.removeLast();
                            world=TETile.copyOf(history.getLast());
                            squareCnt--;
                        }
                        break;
                }
            }
            ter.renderFrame(world);
            StdDraw.textLeft(1,17,"Number of squares: "+Integer.toString(squareCnt));
            StdDraw.show();
            StdDraw.pause(2);
            if(quit)
                break;
        }
    }
}