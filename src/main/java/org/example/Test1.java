package org.example;

import org.example.drivermanager.DriverObject;
import org.example.hooks.Base;
import org.example.pages.HomePage;
import org.example.pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Test1 {
    private  WebDriver driver;

    @Test
     public void test1(){
        driver=new ChromeDriver();

        driver = DriverObject.getDriver();
        driver.manage().window().fullscreen();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        LoginPage loginPage = new LoginPage(driver);
        HomePage page = new HomePage(driver);
        loginPage.login("Admin","admin123");
        Assert.assertTrue(page.homePageVisible());
    }
}
