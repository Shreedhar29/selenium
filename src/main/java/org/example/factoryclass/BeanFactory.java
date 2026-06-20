package org.example.factoryclass;

import org.example.drivermanager.DriverObject;
import org.example.pages.HomePage;
import org.example.pages.LoginPage;
import org.openqa.selenium.support.PageFactory;

public class BeanFactory {

    private BeanFactory() {
    }

    public static LoginPage getLoginPageBean() {
        System.out.println("login bean created ");return new LoginPage(DriverObject.getDriver()
    );}
    public static HomePage getHomePageBean() {return new HomePage(DriverObject.getDriver());}
}




