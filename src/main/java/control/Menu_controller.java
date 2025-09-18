package control;


import model.SwitchButton;
import view.GlobalKeyboardActivator;
import view.MessyTetris;

import static control.Game_main.mainmenu;
import static control.Game_main.tetris_connectedToKeyboard;

public class Menu_controller {
    static public void setting_button_clicked(){
        Game_main.mainmenu.openSettings();
    }
    static public void newGameButton_button_clicked(){
        mainmenu.setVisible(false);
        MessyTetris messyTetris = new MessyTetris();
        GlobalKeyboardActivator.activate();
        tetris_connectedToKeyboard=messyTetris;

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
