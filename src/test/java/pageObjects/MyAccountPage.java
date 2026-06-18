package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends Basepage {

	public MyAccountPage(WebDriver driver) {
		super(driver);
		
	}
	
	@FindBy (xpath="//h2[text()='My Account']")
	WebElement Msg_Heading;

	@FindBy (xpath="(//a[text()='Logout'])[2]")
	WebElement btn_logout;

	@FindBy (xpath="//a[text()='Continue']")
	WebElement btn_continue;
	
	public boolean isMyaccountPageisExist() 
	{
		try {
			return Msg_Heading.isDisplayed();	
		}
		catch(Exception e) {
			return false;
		}
		
	}
	
	public void logOut() 
	{
		btn_logout.click();
	}
	
	public void clickOnContinue() 
	{
		btn_continue.click();
	}
}
