package utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static final Logger log = LogManager.getLogger(ConfigReader.class);
    private static final Properties properties = new Properties();

    static
    {
        try
        {
            //reads it as a stream of bytes
            FileInputStream fis = new FileInputStream(
                    "src/test/resources/config/config.properties");

            //loads every key=value line into properties object
            properties.load(fis);
            log.info("config.properties loaded successfully");
        } catch (IOException e)
        {

            log.error("Failed to load config.properties: " + e.getMessage());
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    public static String getProperty(String key)
    {
        String value = properties.getProperty(key);
        log.debug("Config key: " + key + " = " + value);
        return value;
    }
}