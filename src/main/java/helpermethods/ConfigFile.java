package helpermethods;

import com.fasterxml.jackson.databind.ObjectMapper;
import model.Configs;

import java.io.IOException;
import java.io.InputStream;

import static model.MessyTetris_model.logger;

public class ConfigFile {
    public static void load(){
        ObjectMapper mapper = new ObjectMapper();
        try (InputStream inputStream = Configs.class.getClassLoader().getResourceAsStream("config.json")) {
            if (inputStream == null) {
                System.err.println("Cannot find resource '" + "config.json" + "'");
                return;
            }
            Configs configs = mapper.readValue(inputStream, Configs.class);

            logger.info("config: {}", configs);
            Configs.setInstance(configs);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
