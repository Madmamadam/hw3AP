package control;

import model.Configs;
import view.MainMenu;
import view.MessyTetris;
import com.fasterxml.jackson.databind.ObjectMapper;


import java.io.File;
import java.io.IOException;


public class Game_main {
    public static MainMenu mainmenu = new MainMenu();
    public static MessyTetris tetris_connectedToKeyboard;

    public static void main(String[] args) {
        start_the_game();

    }

    private static void start_the_game() {
        mainmenu.setVisible(true);
//        loadConfig();
        Configs configs=Configs.getInstance();
//        configs.runHardCode();


        ObjectMapper mapper = new ObjectMapper();
        try {
            // Write object to a file, with human-readable formatting
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File("config.json"), configs);
            System.out.println("JSON data saved to settings.json");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
