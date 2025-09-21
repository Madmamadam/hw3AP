package control;

import static control.Game_main.tetris_connectedToKeyboard;
import static model.MessyTetris_model.logger;

public class Keyboard_controller {

    public static void Vk_UPClicked() {
        //manage what happen
        logger.trace("Vk_UPClicked");
        tetris_connectedToKeyboard.mainObject_Controller.rotate();

    }

    public static void VK_DOWNClicked() {
        tetris_connectedToKeyboard.mainObject_Controller.dropShape();
    }

    public static void VK_RIGHTClicked() {
        tetris_connectedToKeyboard.mainObject_Controller.moveRight();
    }

    public static void VK_LEFTClicked() {
        tetris_connectedToKeyboard.mainObject_Controller.moveLeft();
    }
}
