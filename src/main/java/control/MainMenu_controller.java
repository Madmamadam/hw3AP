package control;


import model.SwitchButton;
import view.GlobalKeyboardActivator;
import model.MessyTetris_model;

import static control.Game_main.mainmenu;
import static control.Game_main.tetris_connectedToKeyboard;

public class MainMenu_controller {
    static public void setting_button_clicked(){
        Game_main.mainmenu.openSettings();
    }
    static public void newGameButton_button_clicked(){
        mainmenu.setVisible(false);
        MessyTetris_model messyTetrisModel = new MessyTetris_model();
        GlobalKeyboardActivator.activate();
        tetris_connectedToKeyboard= messyTetrisModel;

    }

    public static void switchleftButton_clicked() {

    }

    public static void switchButtonClicked(SwitchButton switchButton, boolean isRightButton) {
        if (isRightButton) {
            switchButton.safeSetOptionIndex(switchButton.getOptionIndex() + 1);
        }
        else {
            switchButton.safeSetOptionIndex(switchButton.getOptionIndex() - 1);
        }
    }
}
