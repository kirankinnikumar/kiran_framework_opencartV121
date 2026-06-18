package testCases;

import org.testng.Assert;
import org.testng.annotations.*;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class Tc002_LoginTest extends BaseClass{

	@Test(groups={"sanity","master"})
	public void verifyLogin()
	{
		logger.info("****** Starting Tc002_LoginTest *******");
		//Home Page
		HomePage hpobj=new HomePage(driver);
		hpobj.clickMyAccount();
		hpobj.clickLogin();
		
		
		//Login Page
		LoginPage lpobj=new LoginPage(driver);
		lpobj.setemail(p.getProperty("email"));
		lpobj.setPassword(p.getProperty("password"));
		lpobj.clickLogin();
		
		
		//My account page
		MyAccountPage maobj= new MyAccountPage(driver);
		boolean targetPage=maobj.isMyaccountPageisExist();
//		Assert.assertEquals(targetPage,true,"Login failed");
		Assert.assertTrue(targetPage);
		
		logger.info("****** Finished Tc002_LoginTest ******");
	} 
}
