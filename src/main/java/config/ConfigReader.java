package config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties = new Properties();

    static {
        loadProperties();
    }

    private static void loadProperties() {
        try {
            String env = System.getProperty("env", "qa");
            String path = "src/test/resources/" + env + ".properties";

            FileInputStream fis = new FileInputStream(path);
            properties.load(fis);

        } catch (IOException e) {
            throw new RuntimeException("Failed to load configuration file");
        }
    }

    public static String get(String key) {
        return properties.getProperty(key);
    }
}
