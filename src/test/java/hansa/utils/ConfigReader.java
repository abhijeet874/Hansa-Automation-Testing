package hansa.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigReader {

    private static final String CONFIG_FILE = "config/staging.properties";
    private static final String TESTDATA_DIR = "testdata/";
    private static final String PROPERTIES_EXT = ".properties";

    private ConfigReader() {
    }

    public static Properties loadConfig() {
        return load(CONFIG_FILE);
    }

    public static Properties loadTestData(String moduleName) {
        return load(TESTDATA_DIR + moduleName + PROPERTIES_EXT);
    }

    private static Properties load(String resourcePath) {
        Properties props = new Properties();
        try (InputStream in = ConfigReader.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (in == null) {
                throw new IllegalStateException(resourcePath + " not found on the test classpath");
            }
            props.load(in);
        } catch (IOException e) {
            throw new IllegalStateException("Could not read " + resourcePath, e);
        }

        for (String key : props.stringPropertyNames()) {
            props.setProperty(key, System.getProperty(key, props.getProperty(key)));
        }
        return props;
    }
}
