package org.example.drivermanager;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.exceptions.InvalidBrowserException;
import org.example.utils.PropertiesManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverObject {

    private static final ThreadLocal<WebDriver> tDriver = new ThreadLocal<>();
    private static final Logger log = LogManager.getLogger(DriverObject.class);

    public static void initializeDriver() throws InvalidBrowserException {
        if(tDriver.get()==null){
            switch (PropertiesManager.getProperty("browser")){
                case "chrome"-> {
                    log.info("INFO Chrome Browser Initialized");
                    ChromeOptions chromeOptions = new ChromeOptions();
                    if(PropertiesManager.getProperty("headless").equals("true")){
                        chromeOptions.addArguments("--headless");
                    }
                    chromeOptions.addArguments("--disable-notifications");
                    chromeOptions.addArguments("--ignore-certificate-errors");
                    chromeOptions.addArguments("--start-maximized");
                    tDriver.set(new ChromeDriver(chromeOptions));
                    log.info("INFO Chrome Browser Initialized");


                }
                case "firefox"->{
                    tDriver.set(new FirefoxDriver());
                    log.info("INFO FireFox Browser Initialized");
                }
                default -> {
                    log.warn("INFO BROWSER NOT SUPPORTED");
                    throw new InvalidBrowserException("Browser is Not supported");
                }
            }

        }
    }

    public static WebDriver getDriver(){

        return tDriver.get();
    }

    public static void quitDriver(){
        if(tDriver.get()!=null){
            tDriver.get().quit();
            tDriver.remove();
        }
        log.info("INFO quiting driver... ");
    }
}
