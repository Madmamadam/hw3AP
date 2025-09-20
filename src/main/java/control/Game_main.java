package control;

import model.Configs;
import view.MainMenu_view;
import model.MessyTetris_model;
import com.fasterxml.jackson.databind.ObjectMapper;


import java.io.IOException;
import java.io.InputStream;

import static model.MessyTetris_model.logger;


public class Game_main {
    public static MainMenu_view mainmenu = new MainMenu_view();
    public static MessyTetris_model tetris_connectedToKeyboard;

    public static void main(String[] args) {
        start_the_game();

    }

    private static void start_the_game() {
        mainmenu.setVisible(true);
//        loadConfig();
//        Configs configs=Configs.getInstance();
//        configs.runHardCode();


        ObjectMapper mapper = new ObjectMapper();
// Corrected Code
        try (InputStream inputStream = Configs.class.getClassLoader().getResourceAsStream("config.json")) {
            if (inputStream == null) {
                System.err.println("Cannot find resource '" + "config.json" + "'");
                return;
            }
            // Read the stream ONCE and store the result in the 'configs' object
            Configs configs = mapper.readValue(inputStream, Configs.class);

            // Use the created 'configs' object for logging
            logger.info("config: {}", configs);
            Configs.setInstance(configs);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

