package model;

import control.MainObjectMovement;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.swing.*;
import java.util.Objects;
import java.util.Random;

import static control.ArrayMethods.getMax;
import static control.ArrayMethods.getMin;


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

    public class MainObjectMovement {
        public void moveRight() {
            int maxX = getMax(getXCoordinates());
            int right = shapePosition[0] + maxX;
            boolean collision = false;
            int[] xs = getXCoordinates();
            int[] ys = getYCoordinates();
            for (int i = 0; i < 4; i++) {
                int x = shapePosition[0] + xs[i];
                int y = shapePosition[1] + ys[i];
                if (x + 1 < 10 && boardCells[y][x + 1]) {
                    collision = true;
                    break;
                }
            }
            if (!collision && right < 10 - 1) {
                shapePosition[0]++;
            }
            messyTetrisModel.repaint();
        }

        public void moveLeft() {
            int minX = getMin(messyTetrisModel.getXCoordinates());
            int left = messyTetrisModel.shapePosition[0] + minX;
            boolean collision = false;
            int[] xs = messyTetrisModel.getXCoordinates();
            int[] ys = messyTetrisModel.getYCoordinates();
            for (int i = 0; i < 4; i++) {
                int x = messyTetrisModel.shapePosition[0] + xs[i];
                int y = messyTetrisModel.shapePosition[1] + ys[i];
                if (x - 1 >= 0 && messyTetrisModel.boardCells[y][x - 1]) {
                    collision = true;
                    break;
                }
            }
            if (!collision && left > 0) {
                messyTetrisModel.shapePosition[0]--;
            }
            messyTetrisModel.repaint();
        }

        public void rotate() {
            //for abbreviation
            int angle= messyTetrisModel.angle;

            int oldAngle = angle;
            messyTetrisModel.angle = (angle == 0 ? 3 : angle - 1);
            int[] xs = messyTetrisModel.getXCoordinates();
            int[] ys = messyTetrisModel.getYCoordinates();
            for (int i = 0; i < 4; i++) {
                int x = messyTetrisModel.shapePosition[0] + xs[i];
                int y = messyTetrisModel.shapePosition[1] + ys[i];
                if (x < 0 || x >= 10 || (y <  20 && messyTetrisModel.boardCells[y][x]) || y > 20-1 ) {
                    logger.info("cant rotate {} {}", x, y);
                    messyTetrisModel.angle = oldAngle;
                    break;
                }
            }
            messyTetrisModel.repaint();
        }

        public void dropShape() {
            int maxY = getMax(messyTetrisModel.getYCoordinates());
            int bottom = messyTetrisModel.shapePosition[1] + maxY;
            boolean collision = false;
            int[] xs = messyTetrisModel.getXCoordinates();
            int[] ys = messyTetrisModel.getYCoordinates();
            for (int i = 0; i < 4; i++) {
                int x = messyTetrisModel.shapePosition[0] + xs[i];
                int y = messyTetrisModel.shapePosition[1] + ys[i];
                if (y + 1 <  20 && messyTetrisModel.boardCells[y + 1][x]) {
                    collision = true;
                    break;
                }
            }
            if (bottom <  20 - 1 && !collision) {
                messyTetrisModel.shapePosition[1]++;
            } else {
                for (int i = 0; i < 4; i++) {
                    messyTetrisModel.boardCells[messyTetrisModel.shapePosition[1] + ys[i]][messyTetrisModel.shapePosition[0] + xs[i]] = true;
                }
                messyTetrisModel.clearFullLines();
                messyTetrisModel.newShapeGenerated = false;
                if (!messyTetrisModel.gameOver()) {
                    messyTetrisModel.generateNewShape();
                } else {
                    messyTetrisModel.timer.stop();
                }
            }
            messyTetrisModel.repaint();
        }

        public void repaint(){
            messyTetrisModel.repaint();
        }

    }


}