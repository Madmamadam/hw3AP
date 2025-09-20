package control;


//import static control.ArrayMethods.getMax;

import model.MessyTetris_model;

import static control.ArrayMethods.getMax;
import static control.ArrayMethods.getMin;
import static model.MessyTetris_model.logger;

public class MainObject_controller {
    MessyTetris_model messyTetrisModel;
    public MainObject_controller(MessyTetris_model messyTetrisModel) {
        this.messyTetrisModel = messyTetrisModel;
    }
    public void moveRight() {
        int maxX = getMax(messyTetrisModel.getXCoordinates());
        int right = messyTetrisModel.shapePosition[0] + maxX;
        boolean collision = false;
        int[] xs = messyTetrisModel.getXCoordinates();
        int[] ys = messyTetrisModel.getYCoordinates();
        for (int i = 0; i < 4; i++) {
            int x = messyTetrisModel.shapePosition[0] + xs[i];
            int y = messyTetrisModel.shapePosition[1] + ys[i];
            if (x + 1 < 10 && messyTetrisModel.boardCells[y][x + 1]) {
                collision = true;
                break;
            }
        }
        if (!collision && right < 10 - 1) {
            messyTetrisModel.shapePosition[0]++;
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
