package utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static final Properties properties = new Properties();

    static {
        try (InputStream inputStream = ConfigReader.class
                .getClassLoader()
                .getResourceAsStream("config.properties")) {

            if (inputStream == null) {
                throw new RuntimeException("Fisierul config.properties nu a fost gasit!");
            }

            properties.load(inputStream);

        } catch (IOException e) {
            throw new RuntimeException("Eroare la citirea fisierului config.properties", e);
        }
    }

    public static String get(String key) {

        String systemValue = System.getProperty(key);

        if (systemValue != null && !systemValue.isBlank()) {
            return systemValue;
        }

        String value = properties.getProperty(key);

        if (value == null) {
            throw new RuntimeException("Cheia nu exista in config.properties: " + key);
        }

        return value;
    }

    public static int getInt(String key) {
        return Integer.parseInt(get(key));
    }
}