package control;


import model.SwitchButton;
import view.KeyBoardListener;
import view.MessyTetris;

public class Menu_controller {
    static public void setting_button_clicked(){
        Game_main.mainmenu.openSettings();
    }
    static public void newGameButton_button_clicked(){
        MessyTetris messyTetris = new MessyTetris();
//        listener = new KeyBoardListener();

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
