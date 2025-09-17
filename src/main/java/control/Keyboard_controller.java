package control;

import view.MessyTetris;

public class Keyboard_controller {
    MainObject_controller mainObject_controller;
    Keyboard_controller(MessyTetris connected_messy_tetris) {
        this.mainObject_controller = new MainObject_controller(connected_messy_tetris);
    }

    public void Vk_UPClicked() {
        mainObject_controller.rotate();

    }
}
