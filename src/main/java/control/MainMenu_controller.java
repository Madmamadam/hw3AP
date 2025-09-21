package control;


import helpermethods.ConfigFile;
import model.Configs;
import model.SwitchButton;

import static control.Game_main.mainmenu;
import static model.MessyTetris_model.logger;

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
        Configs config = Configs.getInstance();
        if (isRightButton) {
            switchButton.safeSetOptionIndex(switchButton.getOptionIndex() + 1);
        }
        else {
            switchButton.safeSetOptionIndex(switchButton.getOptionIndex() - 1);
        }
        config.setGameDimensionIndex(switchButton.getOptionIndex());
    }

    public static void setting_closbeutton_clicked() {
        logger.info("Setting closebutton clicked catch");
        ConfigFile.save();

    }
}
