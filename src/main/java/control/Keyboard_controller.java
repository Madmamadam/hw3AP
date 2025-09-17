package control;

import static control.Game_main.tetris_connectedToKeyboard;
import static view.MessyTetris.logger;

public class Keyboard_controller {
//    MainObject_controller mainObject_controller;
//    Keyboard_controller(MessyTetris connected_messy_tetris) {
//        this.mainObject_controller = new MainObject_controller(connected_messy_tetris);
//    }

    public static void Vk_UPClicked() {
        //manage what happen
        logger.trace("Vk_UPClicked");
        MainObject_controller mainObject_controller =new MainObject_controller(tetris_connectedToKeyboard);
        mainObject_controller.rotate();

    }

    public static void VK_DOWNClicked() {
        MainObject_controller mainObject_controller =new MainObject_controller(tetris_connectedToKeyboard);
        mainObject_controller.dropShape();
    }

    public static void VK_RIGHTClicked() {
        MainObject_controller mainObject_controller =new MainObject_controller(tetris_connectedToKeyboard);
        mainObject_controller.moveRight();
    }

    public static void VK_LEFTClicked() {
        MainObject_controller mainObject_controller =new MainObject_controller(tetris_connectedToKeyboard);
        mainObject_controller.moveLeft();
    }
}
