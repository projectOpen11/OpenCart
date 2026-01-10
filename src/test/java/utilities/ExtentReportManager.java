package utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.apache.commons.mail.DefaultAuthenticator;
import org.apache.commons.mail.ImageHtmlEmail;
import org.apache.commons.mail.resolver.DataSourceUrlResolver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import base.Baseclass;

public class ExtentReportManager implements ITestListener {

	public ExtentSparkReporter sparkReporter;
	public ExtentReports extent;
	public ExtentTest test;

	String repName;

	@Override
	public void onStart(ITestContext testContext) {
		
		
		/*
		SimpleDateFormat df=new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");//which format we have to generate the date (date and time)
		Date dt=new Date();//to create date in java we have Date class
        String currentdatetimestamp=df.format(dt);//we want to generate the date in this particular format(yyyy.MM.dd.HH.mm.ss)*/
        
        
        //instead of writing the above 3 steps we can write in single step
		String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());// time stamp
        
		repName = "Test-Report-" + timeStamp + ".html";// generate the report name .concat the report name along with time stamp
        sparkReporter = new ExtentSparkReporter(".\\reports\\" + repName);// specify location of the report

		sparkReporter.config().setDocumentTitle("opencart Automation Report"); // Title of report
        sparkReporter.config().setReportName("opencart Functional Testing"); // name of the report
        sparkReporter.config().setTheme (Theme.DARK);

        extent= new ExtentReports();
        extent.attachReporter (sparkReporter);
        extent.setSystemInfo("Application", "opencart");
        extent.setSystemInfo("Module", "Admin");
        extent.setSystemInfo("Sub Module", "Customers");
        extent.setSystemInfo("User Name", System.getProperty("user.name"));//get the user name dynamically whose executed the tc(whoever using the system)
        extent.setSystemInfo("Environemnt", "QA");

        
        
        //testContext--test method details will be stored in this variable 
        //capture the os ,browser name from the xml file dynamically

        String os =testContext.getCurrentXmlTest().getParameter("os");//from the xml file we are getting the parameter os 
        extent.setSystemInfo("Operating System", os);

        String browser =testContext.getCurrentXmlTest().getParameter("browser");//from the xml file we are getting the parameter browser 
        extent.setSystemInfo("Browser", browser);

        List<String> includedGroups = testContext.getCurrentXmlTest().getIncludedGroups();//it will capture all groups whatever we have 
                                                                                            //included in the xml file. store in the list
        
        if(!includedGroups.isEmpty()) //if xml file doesn't have any groups
       {

        extent.setSystemInfo("Groups", includedGroups.toString());

        }


	}

	@Override
	public void onTestSuccess(ITestResult result) {
		
		
		test= extent.createTest(result.getTestClass().getName()); // want to display the class name(getTestClass()) not method name
		test.assignCategory(result.getMethod().getGroups());//to display groups in report from the test method  we are getting the group name
		test.log(Status.PASS, result.getName()+ " got succesfully executed");

	}

	@Override
	public void onTestFailure(ITestResult result) {
		

		test= extent.createTest(result.getTestClass().getName()); 
		test.assignCategory(result.getMethod().getGroups());
		
		test.log(Status.FAIL, result.getName()+ " got failed");
		test.log(Status.INFO, "test case Failed cause is :"+result.getThrowable().getMessage());
		
		//whenever a test method got failed take screenshot
		// attach the screenshot of the failure. on the screen where ever failure happens capture the screenshot and attach it to the report
		//why try catch block if the screenshot is not properly taken or not available  we will get file not found exception
		try {
			
			Baseclass baseobj= new Baseclass();
			String imgPath=baseobj.captureScreen(result.getName());//create base class object and call capture screen method
			                                                       //pass the tname parameter. name of the method 
			test.addScreenCaptureFromPath(imgPath);//attach the screenshot to report
			
			
		}
		catch(Exception e) {
			
			e.printStackTrace();//print error message in the console
			
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		
		test= extent.createTest(result.getTestClass().getName()); 
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.SKIP, result.getName()+ "got skipped");
		test.log(Status.INFO, "test case skiiped cause is :"+result.getThrowable().getMessage());

	}

	@Override
	public void onFinish(ITestContext context) {
		
		extent.flush();
		
		//as soon as i executed my text case as soon as my report is got generated immediately it will automatically open
		//i don't want to open the report manually after the execution go to the report folder and open the report manually
		
		String pathOfExtentReport=System.getProperty("user.dir")+"\\reports\\"+repName;//path of the report
		File exetetReport= new File(pathOfExtentReport);
		
		
		//if the report is not available it will throw exception that is the reason i put inside try catch block
		try {
			
			Desktop.getDesktop().browse(exetetReport.toURI());//Desktop predefined class this particular method open the report on the browser automatically
			
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		
		
		/*try {

			URL url = new URL("file:///"+System.getProperty("user.dir")+"\\reports\\"+repName);//convert the path into url format

			// Create the email message
			//need to add commons-email dependency
			//this piece of code work for only gmail
			
			ImageHtmlEmail email = new ImageHtmlEmail();
           email.setDataSourceResolver(new DataSourceUrlResolver (url));
           email.setHostName("smtp.googlemail.com");// only for gmail
           email.setSmtpPort(465);//port number
           email.setAuthenticator(new DefaultAuthenticator("umalachu1112@gmail.com","JobGfa@2001"));//sender email id and password
           email.setSSLOnConnect(true);
           email.setFrom("umalachu1112@gmail.com"); //Sender

			email.setSubject("Test Results");//subject of the mail
            email.setMsg("Please find Attached Report....");//body of the mail
            email.addTo("lakshmithanikachalam11@gmail.com"); //Receiver 
           //we can add multiple email id we have to use distribution(in ur company need to send mail to 20 members in CC we don't mention all 20 we create one combined email id that email id contains everybody in the team)
           
            email.attach(url, "extent report", "please check report...");//attach the report
            email.send(); // send the email

			}

			catch(Exception e)

			{

			e.printStackTrace();

			}   */                                                                                                                                                                                      
		

	}
}
