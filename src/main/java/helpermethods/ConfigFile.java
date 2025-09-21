package helpermethods;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import model.Configs;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.net.URL;

import static model.MessyTetris_model.logger;

public class ConfigFile {
    private static final String CONFIG_FILE_NAME = "config.json";

    public static void load() {
        ObjectMapper mapper = new ObjectMapper();
        File externalConfigFile = new File(CONFIG_FILE_NAME);
        InputStream inputStream = null;

        try {
            // a. Prioritize loading from the external file
            if (externalConfigFile.exists() && externalConfigFile.isFile()) {
                logger.info("Loading configuration from external file: {}", externalConfigFile.getAbsolutePath());
                inputStream = new FileInputStream(externalConfigFile);
            }
            // b. Fallback to the internal resource file
            else {
                logger.info("External config not found. Loading default configuration from resources.");
                inputStream = Configs.class.getClassLoader().getResourceAsStream(CONFIG_FILE_NAME);
                if (inputStream == null) {
                    logger.error("Default configuration file '{}' not found in resources.", CONFIG_FILE_NAME);
                    return;
                }
            }

            // c. Deserialize the JSON from the selected stream
            Configs configs = mapper.readValue(inputStream, Configs.class);
            logger.info("Config successfully loaded: {}", configs);
            Configs.setInstance(configs);

        } catch (IOException e) {
            logger.error("Failed to read or parse configuration file.", e);
            e.printStackTrace();
        } finally {
            // d. Ensure the input stream is closed
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void save() {
        Configs configsToSave = Configs.getInstance();
        if (configsToSave == null) {
            logger.error("Configs instance is null. Cannot save.");
            return;
        }

        ObjectMapper mapper = new ObjectMapper();
        mapper.enable(SerializationFeature.INDENT_OUTPUT);
        File externalConfigFile = new File(CONFIG_FILE_NAME);

        try {
            // a. Always save to the external file
            mapper.writeValue(externalConfigFile, configsToSave);
            logger.info("Configuration saved to external file: {}", externalConfigFile.getAbsolutePath());
        } catch (IOException e) {
            logger.error("Failed to save configuration to external file.", e);
            e.printStackTrace();
        }
    }
}
