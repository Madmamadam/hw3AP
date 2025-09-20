package control;

import static control.Game_main.tetris_connectedToKeyboard;
import static model.MessyTetris_model.logger;

public class Keyboard_controller {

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
