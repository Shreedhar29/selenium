package org.example.stepDefinations;

import io.cucumber.java.en.*;
import org.example.drivermanager.DriverObject;
import org.example.factoryclass.BeanFactory;
import org.example.hooks.Base;
import org.example.pages.LoginPage;
import org.testng.Assert;

public class LoginSteps  {
    private LoginPage loginPage;
    private String msg;


    @Given("user is Login Page")
    public void user_is_login_page() {
          //user lands on login page by default
        System.out.println("Driver = " + DriverObject.getDriver());
        loginPage =BeanFactory.getLoginPageBean();

    }
    @When("user enters the {string} and {string}")
    public void user_enters_the_admin_and_admin123(String username,String password) {
        msg =   loginPage.login(username,password);
    }
    @Then("it should navigate to homepage or {string} should appear")
    public void it_should_navigate_to_homepage_or_success_should_appear(String message) {
        Assert.assertEquals(msg,message);
    }

}
