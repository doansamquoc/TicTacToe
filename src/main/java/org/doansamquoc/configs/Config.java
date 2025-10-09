package org.doansamquoc.configs;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Properties;

public class Config {
    private static final Properties props = new Properties();
    private static final String CONFIG_FILE_NAME = "config.properties";

    static {
        try (InputStream input = new FileInputStream(CONFIG_FILE_NAME)) {
            props.load(input);
        } catch (Exception exception) {
            exception.addSuppressed(exception);
        }
    }

    public static String get(String key) {
        return props.getProperty(key);
    }

    public static int getInt(String key) {
        return Integer.parseInt(props.getProperty(key));
    }

    public static void set(String key, String values) {
        props.setProperty(key, values);
    }

    public static void save() {
        try (OutputStream output = new FileOutputStream(CONFIG_FILE_NAME)) {
            props.store(output, "Config file.");
        } catch (IOException iOException) {
            iOException.addSuppressed(iOException);
        }
    }
}
