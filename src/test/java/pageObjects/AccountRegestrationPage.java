package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class AccountRegestrationPage extends Basepage
{
//	Constructor
	
	public AccountRegestrationPage(WebDriver driver) 
	{
		super(driver);
	}
	
//	Locator
	
	@FindBy(xpath="//input[@id='input-username']")
	WebElement txt_username;
	
	@FindBy(xpath="//input[@id='input-firstname']")
	WebElement txt_firstName;
	
	@FindBy(xpath="//input[@id='input-lastname']")
	WebElement txt_lastName;
	
	@FindBy(xpath="//input[@id='input-email']")
	WebElement txt_email;
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement txt_pwd;
	
	@FindBy(xpath="//select[@id='input-country']")
	WebElement drtdown_country;
	
	@FindBy(xpath="(//button[text()='Register'])[1]")
	WebElement btn_register;
	
	@FindBy(xpath="xyz")
	WebElement msgconfirmation;
	
	
//	Action Methods
	
	public void setUserName(String name) 
	{
		txt_username.sendKeys(name);
	}

	public void setFirstName(String fname)
	{
		txt_firstName.sendKeys(fname);
	}
	
	public void setLastName(String lname)
	{
		txt_lastName.sendKeys(lname);
	}
	
	public void setEmail(String email)
	{
		txt_email.sendKeys(email);
	}
	
	public void setpw(String pwd)
	{
		txt_pwd.sendKeys(pwd);
	}

	public void selectDropdown(String countryname)
	{
	
		WebElement selectElement=driver.findElement(By.xpath("//select[@id='input-country']"));
		Select sel=new Select(selectElement);
		sel.selectByVisibleText(countryname);
		
	}
	
	public void clickRegister() 
	{
		btn_register.click();	
	}
	
	public String getConfirmationMsg()
	{
		try 
		{
			return msgconfirmation.getText();
		}
		catch(Exception e)
		{
			return e.getMessage();
		}
	}
	
}












