package Utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigRead {

    static Properties prop;
    static FileInputStream fileInputStream;

    public ConfigRead() {
        prop = new Properties();
    }


    public static String configReader(String key) throws IOException {
        fileInputStream = new FileInputStream(new File("src/test/resources/Config/config.properties"));
        prop.load(fileInputStream);
        return prop.getProperty(key);
    }

    public static String  getConfig(String key) {
        try {
            return configReader(key);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    public static void main(String[] args) throws IOException {
        ConfigRead config = new ConfigRead();
        System.out.println(config.getConfig("url"));
    }
}
