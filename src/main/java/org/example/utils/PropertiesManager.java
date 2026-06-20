package org.example.utils;

import java.io.FileInputStream;
import java.util.Properties;

public class PropertiesManager {

    public static Properties properties;

    static{
        try{
            FileInputStream fis = new FileInputStream("src/main/resources/application.properties");
            properties = new Properties();
            properties.load(fis);
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
    public static String getProperty(String property){

        return properties.getProperty(property);
    }
}
