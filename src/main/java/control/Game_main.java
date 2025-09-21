package control;

import helpermethods.ConfigFile;
import view.MainMenu_view;
import model.MessyTetris_model;

public class Game_main {
    public static MainMenu_view mainmenu;
    public static MessyTetris_model tetris_connectedToKeyboard;

    public static void main(String[] args) {
        start_the_game();
    }

    private static void start_the_game() {
        ConfigFile.load();

        mainmenu = new MainMenu_view();
        mainmenu.setVisible(true);
    }
}