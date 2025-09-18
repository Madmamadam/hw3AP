package control;

import model.Configs;
import view.MainMenu;
import view.MessyTetris;
import com.fasterxml.jackson.databind.ObjectMapper;


import java.io.File;
import java.io.IOException;
import java.io.InputStream;


public class Game_main {
    public static MainMenu mainmenu = new MainMenu();
    public static MessyTetris tetris_connectedToKeyboard;

    public static void main(String[] args) {
        start_the_game();

    }

    private static void start_the_game() {
        mainmenu.setVisible(true);
//        loadConfig();
//        Configs configs=Configs.getInstance();
//        configs.runHardCode();


        ObjectMapper mapper = new ObjectMapper();
        try (InputStream inputStream = Configs.class.getClassLoader().getResourceAsStream("config.json")) {
            if (inputStream == null) {
                System.err.println("Cannot find resource '" + "config.json" + "'");
                return;
            }
            Configs configs = mapper.readValue(inputStream, Configs.class);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

