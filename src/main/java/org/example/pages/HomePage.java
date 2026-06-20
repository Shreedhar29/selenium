package org.example.pages;

import org.example.utils.WaitUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

public class HomePage extends WaitUtils {

    WebDriver driver;

    @FindBy(id = "app")
    WebElement homePage;

    @FindBy(css = ".oxd-grid-item.oxd-grid-item--gutters.orangehrm-dashboard-widget" )
    List<WebElement> dashBoardWedgets;

    @FindBy(xpath = "//a[contains(@class,'oxd-main-menu-item')]//span[text()='PIM']")
    WebElement pimModuleField;

    @FindBy(xpath = "//li[normalize-space()='Add Employee']")
    WebElement addEmployee;

    @FindBy(xpath = "//input[@name='firstName']")
    WebElement lastNameField;

    @FindBy(xpath = "//input[@name='lastName']")
    WebElement firstNameField;

    @FindBy(xpath = "//label[contains(text(),'Employee Id')]//parent::div//following-sibling::div//input")
    WebElement employeeIdField;

    @FindBy(css = "button[type='submit']")
    WebElement saveButton;

    @FindBy(id = "oxd-toaster_1")
    WebElement successMsg;


    @FindBy(xpath = "//div[contains(@class,'oxd-input-group oxd-input-field-bottom-space')]//label[contains(text(),'Employee Name')]//parent::div//following-sibling::div//input")
    WebElement userName;

    public HomePage(WebDriver driver){
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    public boolean homePageVisible(){
        waitForElementToBePresent(homePage);
       return homePage.isDisplayed();
    }

    public long homeWedgetCount(){
        return dashBoardWedgets.stream().count();
    }
    public void clickOnPIM(){
        waitForElementToBeClickable(pimModuleField);
        pimModuleField.click();
    }

    public void clickOnAddEmployee(){
        waitForElementToBeClickable(addEmployee);
        addEmployee.click();
    }

    public boolean enterEmployeeDetailsAndSave(){
//        String []arr ={"Employee Name","Employee Id","Supervisor Name"};
//        String arr1[] ={"Job Title","Sub Unit","Employment Status","Include"};
        waitForElementToBePresent(firstNameField);
        firstNameField.sendKeys("shreedhar");
        waitForElementToBePresent(lastNameField);
        lastNameField.sendKeys("lastName");
        waitForElementToBePresent(employeeIdField);
        employeeIdField.sendKeys("126234");
        waitForElementToBeClickable(saveButton);
        waitForElementToBePresent(successMsg);
        return successMsg.getText().toLowerCase().contains("success");

    }

    public String locatorResolver(String name){
        return "//div[contains(@class,'oxd-input-group oxd-input-field-bottom-space')]//label[contains(text(),"+name+")]//parent::div//following-sibling::div//input";
    }
}
