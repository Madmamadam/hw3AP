//package control;
//
//
////import static control.ArrayMethods.getMax;
//
//public class MainObject_controller {
////    void moveRight() {
////        int maxX = getMax(getXCoordinates());
////        int right = shapePosition[0] + maxX;
////        boolean collision = false;
////        int[] xs = getXCoordinates();
////        int[] ys = getYCoordinates();
////        for (int i = 0; i < 4; i++) {
////            int x = mshapePosition[0] + xs[i];
////            int y = shapePosition[1] + ys[i];
////            if (x + 1 < 10 && boardCells[y][x + 1]) {
////                collision = true;
////                break;
////            }
////        }
//void moveRight() {
//    int maxX = getMax(getXCoordinates());
//    int right = shapePosition[0] + maxX;
//    boolean collision = false;
//    int[] xs = getXCoordinates();
//    int[] ys = getYCoordinates();
//    for (int i = 0; i < 4; i++) {
//        int x = shapePosition[0] + xs[i];
//        int y = shapePosition[1] + ys[i];
//        if (x + 1 < 10 && boardCells[y][x + 1]) {
//            collision = true;
//            break;
//        }
//    }
//    if (!collision && right < 10 - 1) {
//        shapePosition[0]++;
//    }
//}
//
//}
