package org.example.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.example.drivermanager.DriverObject;
import org.example.exceptions.InvalidBrowserException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.sql.DriverManager;


public class Base {
    @Before
    public void  beforeEachTest() {
        if(DriverObject.getDriver()==null){
            try {
                DriverObject.initializeDriver();
                DriverObject.getDriver().get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

            } catch (InvalidBrowserException e) {
                throw new RuntimeException(e);
            }
        }
    }
    @After
    public void afterEachTest(Scenario scenario){
        if(scenario.isFailed()){
            byte[] screenshot = ((TakesScreenshot) DriverObject.getDriver()).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot,"imgae/png",scenario.getName());
        }
       if(DriverObject.getDriver()!=null){
           DriverObject.quitDriver();

       }
    }
}
