package model;

import control.MainObjectMovement;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.swing.*;
import java.util.Objects;
import java.util.Random;



public class MessyTetris_model extends JFrame {
    MainObjectMovement mainObject_Controller = new MainObjectMovement(this);
    public static final Logger logger = LogManager.getLogger(MessyTetris_model.class);

    public boolean[][] boardCells = new boolean[20][10];
    public int[] shapePosition = {4, 0};
    String shapeKey;
    public int angle;
    boolean shapeReachedBottom = false;
    public boolean newShapeGenerated = false;
    boolean paused = false;
    boolean started = false;
    int panelScore = 0;
    public Timer timer;







    void startGame() {
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 10; j++) {
                boardCells[i][j] = false;
            }
        }
        generateNewShape();
        started = true;
        paused = false;
        timer.start();
    }

    void resetGame() {
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 10; j++) {
                boardCells[i][j] = false;
            }
        }
        generateNewShape();
        panelScore = 0;
        timer.stop();
    }
    
    public void generateNewShape() {
        shapeReachedBottom = false;
        shapePosition[0] = 4;
        shapePosition[1] = 0;
        angle = new Random().nextInt(4);
        String[] shapes = {"L", "S", "Z", "RL", "T", "SQ", "I"};
        shapeKey = shapes[new Random().nextInt(shapes.length)];
        newShapeGenerated = true;
    }

    public boolean gameOver() {
        for (int j = 0; j < 10; j++) {
            if (boardCells[0][j])
                return true;
        }
        return false;
    }

    public void clearFullLines() {
        int linesCleared = 0;
        for (int i =  20 - 1; i >= 0; i--) {
            boolean full = true;
            for (int j = 0; j < 10; j++) {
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
                boardCells[0] = new boolean[10];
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

}