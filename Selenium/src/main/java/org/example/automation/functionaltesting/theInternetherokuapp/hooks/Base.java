package org.example.automation.functionaltesting.theInternetherokuapp.hooks;

import org.example.automation.functionaltesting.theInternetherokuapp.Drivermanager.DriverManager;
import org.example.automation.functionaltesting.theInternetherokuapp.robot.Config;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class Base {

    public WebDriver driver;

    @BeforeTest
    public void beforeTest(){
        driver = DriverManager.getDriver();
        driver.get(Config.readProperty("baseurl"));
    }
//
//    @AfterTest
//    public void closeDriver(){
//        DriverManager.quitDriver();
//    }
}
