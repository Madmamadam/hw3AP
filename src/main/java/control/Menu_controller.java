package control;


import model.SwitchButton;
import org.example.MessyTetris;

public class Menu_controller {
    static public void setting_button_clicked(){
        Game_main.mainmenu.openSettings();
    }
    static public void newGameButton_button_clicked(){
        MessyTetris messyTetris = new MessyTetris();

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
