package utilities;


import java.text.SimpleDateFormat;//to create the date format as required
import java.util.Date;
import java.util.List;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
/*
 add deoenency to generate the report using ExtentReport using listener class
ExtentSparkReporter
ExtentReports
ExtentTest
 */

public class ExtentReportManager implements ITestListener {

	public ExtentSparkReporter sparkReporter; // UI of the report public ExtentReports extent (look and feel of the
												// report, color of the report)
	public ExtentReports extent; // populate common info on the report (ex: Tester Name, browser name,OS name,
									// Project name, module name )
	public ExtentTest test; // creating test case entries in the report and update status of the test
							// methods (updating all the test cases, updating the status passed failed &
							// skipped, taking the screenshot of the failed test case)

	public void onStart(ITestContext context) //Inbuilt method of testing listener class
	{
		
		//Create the date format 
		/*
		SimpleDateFormat df=new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
		Date dt=new Date();
		String CurrentDateTimeSTamp=df.format(dt);
		*/
		//written the above statement in single line (Creating the date format )
		String timeStamp=new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		String repName ="Test-report-"+timeStamp+".html";//give name for the report with date and time stamp in the HTML format
		
		
		//generate the report
		sparkReporter=new ExtentSparkReporter(".\\reports\\"+repName); //location of the folder to generate the report 
		
		sparkReporter.config().setDocumentTitle("Automastion report");// Title of the report
		sparkReporter.config().setReportName("Functional testing");// Name of the report
		sparkReporter.config().setTheme(Theme.DARK);//set the theme of the report
		
		
		
		extent=new ExtentReports();
		
		extent.attachReporter(sparkReporter);//attaching the report
		
		// these are the keep and value pair kind of data which is a common data
		// currently we are hardcoded these details in test run the details will update dynamically in the runtime
		extent.setSystemInfo("ComputerName", "localhost");
		extent.setSystemInfo("Environment", "QE");
		extent.setSystemInfo("TesterName","Kiran");
		extent.setSystemInfo("os","macOS");
		extent.setSystemInfo("Browser name","Chrome");
		
		String os = context.getCurrentXmlTest().getParameter("os");
		extent.setSystemInfo("Operating System", os);

		String browser = context.getCurrentXmlTest().getParameter("browser");
		extent.setSystemInfo("Browser", browser);

		List<String> includedGroups = context.getCurrentXmlTest().getIncludedGroups();

		if (!includedGroups.isEmpty()) {
		    extent.setSystemInfo("Groups", includedGroups.toString());
		}
	}

	public void onTestSuccess(ITestResult result)
	{
		test = extent.createTest(result.getTestClass().getName()); // create a new entry in the report
		test.assignCategory(result.getMethod().getGroups());//to display the groups in 	reports
		test.log(Status.PASS, result.getName()+"got successfully executed");// update the status passed,failed, skipped
	}

	public void onTestFailure(ITestResult result)
	{
		test = extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.FAIL, "Test case FAILED is:" + result.getName());
		test.log(Status.FAIL, result.getThrowable()+"got failed");
	}

	public void onTestSkipped(ITestResult result)
	{
		test = extent.createTest(result.getName());
		test.log(Status.SKIP, "Test case SKIPPED is:" + result.getName());
	}

	public void onFinish(ITestContext context) 
	{
		extent.flush();
	}

}
