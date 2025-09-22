package model;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import view.Observerr;

import javax.swing.*;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Random;

import static helpermethods.ArrayMethods.getMax;
import static helpermethods.ArrayMethods.getMin;


public class MessyTetris_model {
    public MainObjectMovement mainObject_Controller = new MainObjectMovement();
    public static final Logger logger = LogManager.getLogger(MessyTetris_model.class);

    //y=20 x=10
    int verticalCells;
    int horizontalCells;
    public boolean[][] boardCells ;
    public int[] shapePosition = {4, 0};
    String shapeKey;
    public int angle;
    boolean shapeReachedBottom = false;
    public boolean newShapeGenerated = false;
    public boolean paused = false;
    public boolean started = false;
    public int panelScore = 0;
//    public Timer timer;
public ArrayList<Observerr> observerrs = new ArrayList<>();
    Timer timer = new Timer(500, e -> {
        mainObject_Controller.dropShape();
        if(isGameOver()){
            gameOver();
        }
        repaint_needed();
    });





    public MessyTetris_model() {
        Configs configs = Configs.getInstance();
        verticalCells   =configs.getGameDimensionPairs().get(configs.getGameDimensionIndex()).first;
        horizontalCells =configs.getGameDimensionPairs().get(configs.getGameDimensionIndex()).second;

        boardCells = new boolean[horizontalCells][verticalCells];
        startGame();
    }


    public void startGame() {
        started = true;
        for (int i = 0; i < horizontalCells; i++) {
            for (int j = 0; j < verticalCells; j++) {
                boardCells[i][j] = false;
            }
        }
        generateNewShape();
        started = true;
        paused = false;
        timer.start();
    }

    public void resetGame() {
        started = false;
        for (int i = 0; i < horizontalCells; i++) {
            for (int j = 0; j < verticalCells; j++) {
                boardCells[i][j] = false;
            }
        }
        generateNewShape();
        panelScore = 0;
        timer.stop();
    }
    
    public void generateNewShape() {
        shapeReachedBottom = false;
        shapePosition[0] = (verticalCells-4)/2;
        shapePosition[1] = 0;
        angle = new Random().nextInt(4);
        String[] shapes = {"L", "S", "Z", "RL", "T", "SQ", "I"};
        shapeKey = shapes[new Random().nextInt(shapes.length)];
        newShapeGenerated = true;
    }

    public boolean isGameOver() {
        for (int j = 0; j < verticalCells; j++) {
            if (boardCells[0][j])
                return true;
        }
        return false;
    }

    public void clearFullLines() {
        int linesCleared = 0;
        for (int i =  horizontalCells - 1; i >= 0; i--) {
            boolean full = true;
            for (int j = 0; j < verticalCells; j++) {
                if (!boardCells[i][j]) {
                    full = false;
                    break;
                }
            }
            if (full) {
                linesCleared++;
                for (int k = i; k > 0; k--) {
                    boardCells[k] = boardCells[k - 1].clone();
                }
                boardCells[0] = new boolean[verticalCells];
                i++;
            }
        }
        switch (linesCleared) {
            case 1:
                panelScore += 1;
                break;
            case 2:
                panelScore += 3;
                break;
            case 3:
                panelScore += 5;
                break;
            case 4:
                panelScore += 10;
                break;
        }
    }

    public int[] getXCoordinates() {
        Configs config = Configs.getInstance();
        for (Sshape shape : config.getShapes()){
            if (Objects.equals(shape.key, shapeKey)) {
                return shape.CoordinationX[angle];
            }
        }
        logger.error("Shape not found   key:"+shapeKey);

        return new int[0];
    }

    public int[] getYCoordinates() {
        Configs config = Configs.getInstance();
        for (Sshape shape:config.getShapes()) {
            if (Objects.equals(shape.key, shapeKey)) {
                return shape.CoordinationY[angle];
            }
        }
        logger.error("Shape not found   key:"+shapeKey);
        return new int[0];
    }

    public void goToPause() {
        timer.stop();
        paused = true;
    }

    public void goToContinue() {
        timer.start();
        paused = false;
    }
    public void repaint_needed(){
        for(Observerr observerr: observerrs){
            observerr.model_edited_notification_received();
        }
    }

    public void gameOver() {
        timer.stop();
    }

    public class MainObjectMovement {
        public void moveRight() {
            if(!isAValidTimeToMove()){return;}
            int maxX = getMax(getXCoordinates());
            int right = shapePosition[0] + maxX;
            boolean collision = false;
            int[] xs = getXCoordinates();
            int[] ys = getYCoordinates();
            for (int i = 0; i < 4; i++) {
                int x = shapePosition[0] + xs[i];
                int y = shapePosition[1] + ys[i];
                if (x + 1 < verticalCells && boardCells[y][x + 1]) {
                    collision = true;
                    break;
                }
            }
            if (!collision && right <verticalCells - 1) {
                shapePosition[0]++;
            }
            repaint_needed();
        }

        public void moveLeft() {
            if(!isAValidTimeToMove()){return;}
            int minX = getMin(getXCoordinates());
            int left = shapePosition[0] + minX;
            boolean collision = false;
            int[] xs = getXCoordinates();
            int[] ys = getYCoordinates();
            for (int i = 0; i < 4; i++) {
                int x = shapePosition[0] + xs[i];
                int y = shapePosition[1] + ys[i];
                if (x - 1 >= 0 && boardCells[y][x - 1]) {
                    collision = true;
                    break;
                }
            }
            if (!collision && left > 0) {
                shapePosition[0]--;
            }
            repaint_needed();
        }

        public void rotate() {
            if(!isAValidTimeToMove()){return;}
            logger.info("rotate");
            int oldAngle = angle;
            angle = (angle == 0 ? 3 : angle - 1);
            int[] xs = getXCoordinates();
            int[] ys = getYCoordinates();
            for (int i = 0; i < 4; i++) {
                int x = shapePosition[0] + xs[i];
                int y = shapePosition[1] + ys[i];
                if (x < 0 || x >= verticalCells || (y <  horizontalCells && boardCells[y][x]) || y > horizontalCells-1 ) {
                    logger.info("cant rotate {} {}", x, y);
                    angle = oldAngle;
                    break;
                }
            }
            repaint_needed();
        }

        public void dropShape() {
            if(!isAValidTimeToMove()){return;}
            logger.info("drop shape");
            int maxY = getMax(getYCoordinates());
            int bottom = shapePosition[1] + maxY;
            boolean collision = false;
            int[] xs = getXCoordinates();
            int[] ys = getYCoordinates();
            for (int i = 0; i < 4; i++) {
                int x = shapePosition[0] + xs[i];
                int y = shapePosition[1] + ys[i];
                if (y + 1 <  horizontalCells && boardCells[y + 1][x]) {
                    collision = true;
                    break;
                }
            }
            if (bottom <  horizontalCells - 1 && !collision) {
                shapePosition[1]++;
            } else {
                for (int i = 0; i < 4; i++) {
                    boardCells[shapePosition[1] + ys[i]][shapePosition[0] + xs[i]] = true;
                }
                clearFullLines();
                newShapeGenerated = false;
                if (!isGameOver()) {
                    generateNewShape();
                } else {
                    timer.stop();
                }
            }
            repaint_needed();
        }
    }
    private boolean isAValidTimeToMove() {
        if (paused==false && started==true){
            return true;
        }
        return false;
    }


}