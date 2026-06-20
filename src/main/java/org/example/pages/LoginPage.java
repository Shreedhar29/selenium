package org.example.pages;


import org.example.utils.WaitUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends WaitUtils {

    @FindBy(xpath = "//input[@name='username']")

    WebElement usernameField;

    @FindBy(xpath = "//input[@name='password']")
    WebElement passwordField;

    @FindBy(css = ".orangehrm-login-button")
    WebElement loginButton;

    @FindBy(css = ".oxd-alert-content.oxd-alert-content--error")
    WebElement errorMsg;

    WebDriver driver;



    public LoginPage(WebDriver driver){
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    public String login(String username,String password){
        waitForElementToBePresent(usernameField);
        usernameField.sendKeys(username);
        waitForElementToBePresent(passwordField);
        passwordField.sendKeys(password);
        waitForElementToBeClickable(loginButton);
        loginButton.click();

        try{
            waitForElementToBePresent(errorMsg);
            if(errorMsg.isDisplayed()){

                return errorMsg.getText();
            }

        }
        catch(Exception e){

        }

            return "success";


    }

}
