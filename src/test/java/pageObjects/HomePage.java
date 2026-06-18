package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/*
 when ever we create the Page object it will have 3 parts they are
 1. Constructor
 2. Locator
 3. Action methods
 */
public class HomePage extends Basepage 
{
	
	//Constructor
	
	public HomePage(WebDriver driver) 
	{
		super(driver);
		
	}
	
	//Locator
	
	@FindBy(xpath="(//a[text()='Register'])[2]")
	WebElement lnkMyaccount;
	
	@FindBy(xpath="//ul[contains(@class,'dropdown-menu')]//a[text()='Login']")
	WebElement lnkLogin;
	
	@FindBy(xpath="//span[normalize-space()='My Account']/following-sibling::span")
	WebElement Myaccount;
	//Action methods
	
	public void clickRegister() 
	{
		lnkMyaccount.click();
		System.out.println("clicked on My accounts");
	}
	
	public void clickLogin() 
	{
		lnkLogin.click();
		System.out.println("clicked on Login");
	}
	
	public void clickMyAccount()
	{
		Myaccount.click();
		System.out.println("clicked on myaccount");
		
	}
	
}
	