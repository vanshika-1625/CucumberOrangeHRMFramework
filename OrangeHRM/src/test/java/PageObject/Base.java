package PageObject;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



public class Base {
	 WebDriver ldriver;
	 WebDriverWait wait;

	    public Base(WebDriver rdriver) {
	        ldriver = rdriver;
	        PageFactory.initElements(rdriver, this);
	        wait = new WebDriverWait(rdriver, Duration.ofSeconds(20));
	    }

	    @FindBy(name = "username")
	    WebElement email;

	    @FindBy(name = "password")
	    WebElement password;

	    @FindBy(xpath = "//button[@type='submit']")
	    WebElement loginbtn;

	    @FindBy(xpath = "//h6[text()='Dashboard']")
	    WebElement dashboard;

	    @FindBy(xpath = "//span[@class='oxd-userdropdown-tab']")
	    WebElement profileMenu;

	    @FindBy(xpath = "//a[text()='Logout']")
	    WebElement logoutbtn;

	    //FIXED locator
	    @FindBy(xpath = "//p[contains(@class,'oxd-alert-content-text')]")
	    WebElement errorMsg;
	    
	   @FindBy(xpath="//span[text()='PIM']")
	   WebElement pimMenu;
	   
	   @FindBy(xpath="//button[text()=' Add ']")
	   WebElement addEmployeeBtn;
	   
	   @FindBy (name="firstName")
	   WebElement firstName;
	   
	   @FindBy (name="lastName")
	   WebElement lastName;

	   @FindBy(xpath = "//button[@type='submit']")
	   WebElement saveBtn;

	   @FindBy(xpath = "//h6[text()='Personal Details']")
	   WebElement personalDetailsHeader;
	   
	   @FindBy(xpath = "//input[@placeholder='Type for hints...']")
	   WebElement searchBox;

	   @FindBy(xpath = "//button[text()=' Search ']")
	   WebElement searchBtn;

	   @FindBy(xpath = "//div[@class='oxd-table-body']")
	   WebElement searchResult;
	   
	   @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[2]/div/div[2]/input")
	   WebElement searchBoxid;
	   
	   @FindBy(xpath = "//i[@class='oxd-icon bi-pencil-fill']")
	   WebElement editBtn;
	   
	   @FindBy(name="lastName")
	   WebElement lastNameEdit;
	   
	   @FindBy(xpath="//i[@class='oxd-icon bi-trash']")
	   WebElement deleteBtn;
	   
	   @FindBy(xpath = "//button[text()=' Yes, Delete ']")
	   WebElement confirmDelete;


	    public void enterUsername(String uname) {
	        wait.until(ExpectedConditions.visibilityOf(email)).sendKeys(uname);
	    }

	    public void enterPassword(String pwd) {
	        wait.until(ExpectedConditions.visibilityOf(password)).sendKeys(pwd);
	    }

	    public void clickOnLoginButton() {
	        wait.until(ExpectedConditions.elementToBeClickable(loginbtn)).click();
	    }

	    public boolean isDashboardDisplayed() {
	        try {
	            wait.until(ExpectedConditions.visibilityOf(dashboard));
	            return true;
	        } catch (Exception e) {
	            return false;
	        }
	    }

	    public boolean isErrorDisplayed() {
	        try {
	            wait.until(ExpectedConditions.visibilityOf(errorMsg));
	            return true;
	        } catch (Exception e) {
	            return false;
	        }
	    }

	    public void clickOnLogoutButton() {
	        wait.until(ExpectedConditions.elementToBeClickable(profileMenu)).click();
	        wait.until(ExpectedConditions.elementToBeClickable(logoutbtn)).click();
	    }
	    
	    public void clickPIM(){
	    wait.until(ExpectedConditions.elementToBeClickable(pimMenu)).click();	
	    }
	    
	    public void clickAddEmployee() {
	    wait.until(ExpectedConditions.elementToBeClickable(addEmployeeBtn))	.click();
	   
	    }
	    
	    public void addEmployeeDetails(String fname, String lname) {
	    	wait.until(ExpectedConditions.visibilityOf(firstName)).sendKeys(fname);
	    	lastName.sendKeys(lname);
	    	saveBtn.click();

	    }
	    
	    public boolean isEmployeeAdded() {
			try {
	    	return wait.until(ExpectedConditions.visibilityOf(personalDetailsHeader)).isDisplayed();
	    	}catch(Exception e){
	    		return false;
	    	}	
			
		
	    }
	    
	    public void searchEmployee(String name) {
	    	wait.until(ExpectedConditions.visibilityOf(searchBox)).sendKeys(name);
	    	searchBtn.click();
	    }
	    
	    
	    public boolean isSearchResultDisplayed() {
	        try {
	            return wait.until(ExpectedConditions.visibilityOf(searchResult)).isDisplayed();
	        } catch (Exception e) {
	            return false;
	        }
	    }

	    public void searchEmployeeid(String id) {
	    	wait.until(ExpectedConditions.visibilityOf(searchBoxid)).sendKeys(id);
	    	searchBtn.click();
	    }
	    
       public void clickEdit() throws InterruptedException {
    	  wait.until(ExpectedConditions.elementToBeClickable(editBtn)).click(); 
    	  Thread.sleep(2000);
       }
       
       public void updateLastName(String lname) throws InterruptedException {
    	   wait.until(ExpectedConditions.elementToBeClickable(lastNameEdit));
    	   lastNameEdit.click();
    	   lastNameEdit.sendKeys(Keys.CONTROL + "a");
    	   lastNameEdit.sendKeys(Keys.DELETE);
    	   Thread.sleep(2000);
    	   lastNameEdit.sendKeys(lname);
    	   saveBtn.click();
       }
       
       public String getupdatedLastName() {
    	   return lastNameEdit.getAttribute("value");
       }

       public void DeleteEmployee() {
    	   wait.until(ExpectedConditions.elementToBeClickable(deleteBtn)).click();
    	   wait.until(ExpectedConditions.elementToBeClickable(confirmDelete)).click();
       }
       
}












