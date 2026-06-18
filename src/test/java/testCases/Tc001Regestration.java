package testCases;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObjects.AccountRegestrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class Tc001Regestration extends BaseClass {

	@Test(groups={"regression","master"} )
	public void resisterValidationTest() {
		try {

			logger.info("****** Starting the test Tc001Regestration *****");
			HomePage hp = new HomePage(driver);
			hp.clickRegister();
			logger.info("clicked on register");
			hp.clickLogin();

			AccountRegestrationPage ar = new AccountRegestrationPage(driver);
			ar.setUserName("kiran kumar");
			ar.setFirstName("kiran");
			ar.setLastName("kumar");
			ar.setEmail("kiran@gmail.com");
			ar.setpw("abc123");
			ar.selectDropdown("India");
			ar.clickRegister();

			String confirmationTxt = ar.getConfirmationMsg();
			AssertJUnit.assertEquals(confirmationTxt, "Your account has been created");
		} 
		catch (Exception e) 
		{
			logger.error("Test Failed...");
			logger.debug("Debug log...");
			AssertJUnit.fail();

		}

	}

}
