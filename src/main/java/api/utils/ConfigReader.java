package api.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private static Properties properties;

    static {
        try {
            FileInputStream fileInputStream = new FileInputStream("src/test/resources/config.properties");
            properties = new Properties();
            properties.load(fileInputStream);
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Cannot read from config.properties!");
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    public static String getPropertyOrEnv(String key, String envName) {
        String env = System.getenv(envName);
        if (env != null && !env.isBlank()) return env;
        return properties.getProperty(key);
    }

}