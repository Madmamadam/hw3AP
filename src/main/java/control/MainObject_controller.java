package control;


//import static control.ArrayMethods.getMax;

import view.MessyTetris;

import static control.ArrayMethods.getMax;
import static control.ArrayMethods.getMin;
import static view.MessyTetris.logger;

public class MainObject_controller {
    MessyTetris messyTetris;
    public MainObject_controller(MessyTetris messyTetris) {
        this.messyTetris = messyTetris;
    }
    public void moveRight() {
        int maxX = getMax(messyTetris.getXCoordinates());
        int right = messyTetris.shapePosition[0] + maxX;
        boolean collision = false;
        int[] xs = messyTetris.getXCoordinates();
        int[] ys = messyTetris.getYCoordinates();
        for (int i = 0; i < 4; i++) {
            int x = messyTetris.shapePosition[0] + xs[i];
            int y = messyTetris.shapePosition[1] + ys[i];
            if (x + 1 < 10 && messyTetris.boardCells[y][x + 1]) {
                collision = true;
                break;
            }
        }
        if (!collision && right < 10 - 1) {
            messyTetris.shapePosition[0]++;
        }
        messyTetris.repaint();
    }

    public void moveLeft() {
        int minX = getMin(messyTetris.getXCoordinates());
        int left = messyTetris.shapePosition[0] + minX;
        boolean collision = false;
        int[] xs = messyTetris.getXCoordinates();
        int[] ys = messyTetris.getYCoordinates();
        for (int i = 0; i < 4; i++) {
            int x = messyTetris.shapePosition[0] + xs[i];
            int y = messyTetris.shapePosition[1] + ys[i];
            if (x - 1 >= 0 && messyTetris.boardCells[y][x - 1]) {
                collision = true;
                break;
            }
        }
        if (!collision && left > 0) {
            messyTetris.shapePosition[0]--;
        }
        messyTetris.repaint();
    }

    public void rotate() {
        //for abbreviation
        int angle=messyTetris.angle;

        int oldAngle = angle;
        messyTetris.angle = (angle == 0 ? 3 : angle - 1);
        int[] xs = messyTetris.getXCoordinates();
        int[] ys = messyTetris.getYCoordinates();
        for (int i = 0; i < 4; i++) {
            int x = messyTetris.shapePosition[0] + xs[i];
            int y = messyTetris.shapePosition[1] + ys[i];
            if (x < 0 || x >= 10 || (y <  20 && messyTetris.boardCells[y][x]) || y > 20-1 ) {
                logger.info("cant rotate {} {}", x, y);
                messyTetris.angle = oldAngle;
                break;
            }
        }
        messyTetris.repaint();
    }

    public void dropShape() {
        int maxY = getMax(messyTetris.getYCoordinates());
        int bottom = messyTetris.shapePosition[1] + maxY;
        boolean collision = false;
        int[] xs = messyTetris.getXCoordinates();
        int[] ys = messyTetris.getYCoordinates();
        for (int i = 0; i < 4; i++) {
            int x = messyTetris.shapePosition[0] + xs[i];
            int y = messyTetris.shapePosition[1] + ys[i];
            if (y + 1 <  20 && messyTetris.boardCells[y + 1][x]) {
                collision = true;
                break;
            }
        }
        if (bottom <  20 - 1 && !collision) {
            messyTetris.shapePosition[1]++;
        } else {
            for (int i = 0; i < 4; i++) {
                messyTetris.boardCells[messyTetris.shapePosition[1] + ys[i]][messyTetris.shapePosition[0] + xs[i]] = true;
            }
            messyTetris.clearFullLines();
            messyTetris.newShapeGenerated = false;
            if (!messyTetris.gameOver()) {
                messyTetris.generateNewShape();
            } else {
                messyTetris.timer.stop();
            }
        }
        messyTetris.repaint();
    }

    public void repaint(){
        messyTetris.repaint();
    }

}
