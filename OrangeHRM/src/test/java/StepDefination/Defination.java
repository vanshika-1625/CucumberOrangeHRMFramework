package StepDefination;

import java.time.Duration;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import PageObject.Base;
import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Defination {
	public WebDriver driver;
    public Base basepg;

    @Given("User Launch Chrome browser")
    public void user_launch_chrome_browser() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        basepg = new Base(driver);
    }

    @When("User opens URL {string}")
    public void user_opens_url(String url) {
        driver.get(url);
    }

    @When("User enters Email as {string} and Password as {string}")
    public void user_enters_email_as_and_password_as(String username, String password) {
        basepg.enterUsername(username);
        basepg.enterPassword(password);
    }

    @When("Click on Login")
    public void click_on_login() {
        basepg.clickOnLoginButton();
    }

    @Then("Validate Login")
    public void validate_login() {

        boolean dashboard = basepg.isDashboardDisplayed();
        boolean error = basepg.isErrorDisplayed();

        if (dashboard) {
            System.out.println("Login Successful");
            Assert.assertTrue(true);

        } else if (error) {
            System.out.println("Invalid Login Verified");
            Assert.assertTrue(true);

        } else {
            Assert.fail("Neither Dashboard nor Error message displayed");
        }
    }

    @When("User click on Log out link")
    public void user_click_on_log_out_link() {
        if (basepg.isDashboardDisplayed()) {
            basepg.clickOnLogoutButton();
        }
    }

    @Then("close browser")
    public void close_browser() {
        driver.quit();
        //driver.close();
    }
    
    //---------Add Employee
    

    @When("User navigate to PIM module")
    public void user_navigate_to_pim_module() throws InterruptedException {
    	basepg.clickPIM();
    	Thread.sleep(3000);
    }

    @When("User click on Add Employee")
    public void user_click_on_add_employee() throws Exception {
      basepg.clickAddEmployee();
      Thread.sleep(3000);
    }

    @When("User enters employee details {string} {string}")
    public void user_enters_employee_details(String fname, String lname) {
    	basepg.addEmployeeDetails(fname, lname);
    }

    @Then("Employee should be added succesfully")
    public void employee_should_be_added_succesfully() {
       Assert.assertTrue(basepg.isEmployeeAdded());
    }

//---------Search Employee
    
    @When("User searches employee {string}")
    public void user_searches_employee(String name) {
        basepg.searchEmployee(name);
    }

    @Then("Employee name should be displayed")
    public void employee_name_should_be_displayed() {
        Assert.assertTrue(basepg.isSearchResultDisplayed());
    }
    
    //---------Edit Employee
    
    @When("User searches employee id {string}")
    public void user_searches_employee_id(String id) {
        basepg.searchEmployeeid(id);
    }
    
    @When("User clicks on Edit Employee")
    public void user_clicks_on_edit_employee() throws InterruptedException {
       basepg.clickEdit();
    }

    @When("User updates last name to {string}")
    public void user_updates_last_name_to(String lname) throws InterruptedException {
        basepg.updateLastName(lname);
    }

    @Then("Employee details should be updated")
    public void employee_details_should_be_updated() {
       Assert.assertTrue(basepg.getupdatedLastName().equals("Smith"));
    }
 
    //--------Delete Employee
    
    @When("User deletes employee")
    public void user_deletes_employee() {
       basepg.DeleteEmployee();
    }

  
}

