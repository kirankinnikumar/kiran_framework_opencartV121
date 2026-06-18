package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

/*
Data is valid - login success - test pass - logout
	 			login failed - test fail
Data is invalid - login success - test fail - logout
				  login failed - test pass

file is saved in testData folder and the name is "Opencart_LoginData"
*/

public class Tc003_DDT_datadriventest extends BaseClass {
	
	@Test(dataProvider="LoginData", dataProviderClass =DataProviders.class, groups="datadriven")//dataProviderClass =DataProviders.class this we are specifying because we have written the dataProvider in different package and different class (if DP is created in same class then this statement is not required)
	public void verify_loginDDT(String email , String pwd, String exp) 
	{
		logger.info("**** Starting Tc003_DDT_datadriventest *****");
		
	try {
		//Home Page
		HomePage hpobj=new HomePage(driver);
		hpobj.clickMyAccount();
		hpobj.clickLogin();
				
				
		//Login Page
		LoginPage lpobj=new LoginPage(driver);
		lpobj.setemail(email);
		lpobj.setPassword(pwd);
		lpobj.clickLogin();
				
				
		//My account page
		MyAccountPage maobj= new MyAccountPage(driver);
		boolean targetPage=maobj.isMyaccountPageisExist();
		
		/*
		Data is valid - login success - test pass - logout
			 			login failed - test fail
		Data is invalid - login success - test fail - logout
						  login failed - test pass
		*/
		if(exp.equalsIgnoreCase("Valid")) 
		{
			if(targetPage==true	) 
			{
				Assert.assertTrue(true);
				maobj.logOut();
				maobj.clickOnContinue();
				
				
			}
			else 
			{
				Assert.assertTrue(false);
				
			}
			
		}
		if(exp.equalsIgnoreCase("Invalid")) 
		{
			if(targetPage==true) 
			{
				Assert.assertTrue(false);
				maobj.logOut();
				maobj.clickOnContinue();
			}
			else
			{
				Assert.assertTrue(true);
			}
		}
	   }
		catch(Exception e)
		{
			Assert.fail();
			
		}
		logger.info("***** Finished Tc003_DDT_datadriventest ******");
		
		
				
	}

}
