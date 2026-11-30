package hansa.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigReader {

    private static final String STAGING_FILE = "staging.properties";

    private ConfigReader() {
    }

    public static Properties loadStagingProperties() {
        Properties props = new Properties();
        try (InputStream in = ConfigReader.class.getClassLoader().getResourceAsStream(STAGING_FILE)) {
            if (in == null) {
                throw new IllegalStateException(STAGING_FILE + " not found on the test classpath");
            }
            props.load(in);
            return props;
        } catch (IOException e) {
            throw new IllegalStateException("Could not read " + STAGING_FILE, e);
        }
    }
}
