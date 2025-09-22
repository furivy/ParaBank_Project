package parabank_pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class LoginPage {

	WebDriver driver;
	
	//Locators
	
	@FindBy(name="username")
	WebElement UserName;
	
	@FindBy(name="password")
	WebElement Password;
	
	@FindBy(xpath="//input[@value='Log In']")
	WebElement LoginBtn;
	
	@FindBy(xpath="1")
	WebElement errorMsg;
	
	
	
	//Functions

	public LoginPage(WebDriver p1) {
		
		driver = p1;
		PageFactory.initElements(driver, this);  
	}

	public void LoginFunction(String uname, String password) {

		// Enter User Name
		UserName.sendKeys(uname);
		// Enter Password
		Password.sendKeys(password);
		// Click on Login Btn
		LoginBtn.click();

	}

	public void ValidateErrorMessage(String ErrorMessage) {
		
		Assert.assertEquals(errorMsg.getText(),ErrorMessage); // validates if it is																				// visible
		Assert.assertTrue(errorMsg.isDisplayed()); // another way of doing validation

	}

}
