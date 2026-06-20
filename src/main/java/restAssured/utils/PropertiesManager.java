package restAssured.utils;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class PropertiesManager {

    private static Properties properties;

    static {
        try{
            FileInputStream fileInputStream = new FileInputStream("src/main/resources/application-api.properties");
                properties = new Properties();
                properties.load(fileInputStream);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
    public static String getProperty(String propName){
        return properties.getProperty(propName);
    }
}
