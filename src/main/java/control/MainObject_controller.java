package control;


//import static control.ArrayMethods.getMax;

import org.example.MessyTetris;

import static org.example.MessyTetris.logger;

public class MainObject_controller {
    MessyTetris messyTetris;
    public MainObject_controller(MessyTetris messyTetris) {
        this.messyTetris = messyTetris;
    }
    void moveRight() {
        int maxX = getMax(getXCoordinates());
        int right = messyTetris.shapePosition[0] + maxX;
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
    }

    void moveLeft() {
        int minX = getMin(getXCoordinates());
        int left = messyTetris.shapePosition[0] + minX;
        boolean collision = false;
        int[] xs = getXCoordinates();
        int[] ys = getYCoordinates();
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
    }

    void rotate() {
        //for abbreviation
        int angle=messyTetris.angle;

        int oldAngle = angle;
        messyTetris.angle = (angle == 0 ? 3 : angle - 1);
        int[] xs = getXCoordinates();
        int[] ys = getYCoordinates();
        for (int i = 0; i < 4; i++) {
            int x = messyTetris.shapePosition[0] + xs[i];
            int y = messyTetris.shapePosition[1] + ys[i];
            if (x < 0 || x >= 10 || (y <  20 && messyTetris.boardCells[y][x]) || y > 20-1 ) {
                logger.info("cant rotate {} {}", x, y);
                messyTetris.angle = oldAngle;
                break;
            }
        }
    }
}
