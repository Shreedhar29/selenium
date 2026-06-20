package org.example.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils {

   private WebDriver driver;
   WebDriverWait wait;


    public WaitUtils(WebDriver driver){
        this.driver=driver;
    }

    public WebDriverWait waitObject(){
        return new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    public void waitForElementToBePresent(WebElement element){
        waitObject().until(ExpectedConditions.visibilityOf(element));
    }
    public void waitForElementToBeClickable(WebElement element){
        waitObject().until(ExpectedConditions.elementToBeClickable(element));
    }

}
