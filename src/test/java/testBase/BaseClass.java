package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.apache.logging.log4j.LogManager;//log4j
import org.apache.logging.log4j.Logger;//log4j


public class BaseClass {

	public WebDriver driver;
	public Logger logger;
	public Properties p;
	
	@BeforeClass(groups= {"sanity","regression","master"})
	@Parameters({"os","browser"})
	public void setUp(String os, String br) throws IOException 
	{
		//Loading config.properties file and create the object to access the data from the file
		FileReader file = new FileReader("./src/test/resources/config.properties");//load the file
		p=new Properties();//create object to property file to read the data 
		p.load(file);//inbuilt method used to loads the file 
		
		
		
		//Before initializing the browser we need to do log4j configuration  
		logger=LogManager.getLogger(this.getClass());//this will automatically get the xmlfile
		
		switch(br.toLowerCase()) 
		{
		case "chrome" : driver = new ChromeDriver(); break;
		case "Exge" : driver = new EdgeDriver(); break;
		case "firefox" : driver = new FirefoxDriver(); break;
		default  : System.out.println("Invalid Browser ");return;//return will completely terminate or exit from the program, below lines will not execute
		}
		
//		driver = new ChromeDriver();
		driver.manage().deleteAllCookies();//it will delete all the cookies which is exist or set before
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(p.getProperty("appURL2"));//reading the URL from the property file
		driver.manage().window().maximize();
	}
	@AfterClass(groups= {"sanity","regression","master"})
	public void tearDown()
	{
//		driver.quit();
	}
	
	/*
	this random methods coming from commons-lang3 dependency
	*/
	
	public String randomString()
	{
		String generatedString = RandomStringUtils.randomAlphabetic(5);
		return generatedString;
	}
	
	public String randomNumber()
	{
		String generatedNumber = RandomStringUtils.randomNumeric(3);
		return generatedNumber;
	}
	
	public String randomAlphaNumbric()
	{
		String GeneratedString = RandomStringUtils.randomAlphabetic(5);
		String GeneratedNumber = RandomStringUtils.randomNumeric(3);
		return (GeneratedString+GeneratedNumber);
	}
	
	/*
	 * Method to capture the screenshot and returns path of the file
	 */
	public String captureScreen(String tname) throws IOException {

		String timeStamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());

		TakesScreenshot ts = (TakesScreenshot) driver;
		File sourceFile = ts.getScreenshotAs(OutputType.FILE);

		String targetFilePath = System.getProperty("user.dir") + "\\screenshots\\" + tname + "_" + timeStamp + ".png";

		File targetFile = new File(targetFilePath);

		sourceFile.renameTo(targetFile);

		return targetFilePath;
	}
	
}














