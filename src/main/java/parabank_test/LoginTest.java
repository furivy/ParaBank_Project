package parabank_test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import swaglab_pages.LoginPage;

public class LoginTest extends BaseClass {

	@Test
	public void LoginSuccessTest() {

		LoginPage lp = new LoginPage(driver);
		String uname = "ivytest";
		String password = "ivytest";
		lp.LoginFunction(uname, password);

		WebElement Title = driver.findElement(By.cssSelector("p[class='smallText'] b"));
		Assert.assertTrue(Title.isDisplayed());
		Assert.assertEquals(Title.getText(), "Welcome");
	}

	@Test
	public void LoginFailureTest() {

		LoginPage lp = new LoginPage(driver);
		String uname = "ivytest";
		String password = "invalid";
		lp.LoginFunction(uname, password);
		lp.ValidateErrorMessage("The username and password could not be verified.");
		
	}
	
}