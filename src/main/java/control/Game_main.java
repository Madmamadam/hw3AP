package control;

import view.MainMenu;
import view.MessyTetris;


public class Game_main {
    public static MainMenu mainmenu = new MainMenu();
    public static MessyTetris tetris_connectedToKeyboard;

    public static void main(String[] args) {
        start_the_game();

    }

    private static void start_the_game() {
        mainmenu.setVisible(true);
    }
}
