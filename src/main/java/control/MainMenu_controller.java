package control;


import model.SwitchButton;

import static control.Game_main.mainmenu;

public class MainMenu_controller {
    static public void setting_button_clicked(){
        Game_main.mainmenu.openSettings();
    }
    static public void newGameButton_button_clicked(){

        mainmenu.setVisible(false);
        manageMVC.loadGameMVC();

    }

//    public static void switchleftButton_clicked() {
//
//    }

    public static void switchButtonClicked(SwitchButton switchButton, boolean isRightButton) {
        if (isRightButton) {
            switchButton.safeSetOptionIndex(switchButton.getOptionIndex() + 1);
        }
        else {
            switchButton.safeSetOptionIndex(switchButton.getOptionIndex() - 1);
        }
    }

    public static void setting_closbeutton_clicked() {

    }
}
