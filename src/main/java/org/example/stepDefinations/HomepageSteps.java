package org.example.stepDefinations;

import io.cucumber.java.en.*;
import org.example.factoryclass.BeanFactory;
import org.example.pages.HomePage;
import org.example.pages.LoginPage;
import org.testng.Assert;

public class HomepageSteps {

    private LoginPage loginPage = BeanFactory.getLoginPageBean();
    private HomePage homePage = BeanFactory.getHomePageBean();

    @When("User successfully logins with valid credentials")
    public void user_successfully_logins_with_valid_credentials() {
           loginPage.login("Admin","admin123");
    }
    @Given("user is on the homepage")
    public void user_is_on_the_homepage() {
             homePage.homePageVisible();
    }
    @Then("the all the {long} widgets of dashboard should visible")
    public void the_all_the_widgets_of_dashboard_should_visible(long count) {
        Assert.assertEquals(homePage.homeWedgetCount(),count);
    }


    @Given("user is on the dashboard")
    public void user_is_on_the_dashboard() {

    }
    @When("user navigates to pim module")
    public void user_navigates_to_pim_module() {
              homePage.clickOnPIM();
    }
    @When("user click on add employee")
    public void user_click_on_add_employee() {
            homePage.clickOnAddEmployee();
    }
    @When("user enter employee details and saves the record")
    public void user_enter_employee_details_and_saves_the_record() {
           Assert.assertTrue(homePage.enterEmployeeDetailsAndSave());
    }
    @Then("employee added successfully message should display")
    public void employee_added_successfully_message_should_display() {

    }


    @Given("User is in dashboard")
    public void user_is_in_dashboard() {

    }

    @When("user enters the employee details")
    public void user_enters_the_employee_details() {

    }
    @When("user click on search button")
    public void user_click_on_search_button() {

    }
    @Then("matching employee details should be visible")
    public void matching_employee_details_should_be_visible() {

    }



    @When("user navigate to pim module")
    public void user_navigate_to_pim_module() {

    }


    @When("User clicks the Delete button for the employee")
    public void user_clicks_the_delete_button_for_the_employee() {

    }
    @Then("a delete confirmation popup should be displayed")
    public void a_delete_confirmation_popup_should_be_displayed() {

    }
    @When("User confirms the deletion")
    public void user_confirms_the_deletion() {

    }
    @Then("the employee record should be deleted successfully")
    public void the_employee_record_should_be_deleted_successfully() {

    }


}
