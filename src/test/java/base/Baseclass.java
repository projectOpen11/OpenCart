package base;
import pages.*;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;
import java.util.logging.SimpleFormatter;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

//log4j

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Baseclass {
	
	
	//this base class contains reusable methods whatever is required for all the test cases those methods we will keep inside the base class
	
	public static WebDriver driver; 
	public Logger logger;//1)log4j create logger variable
	public Properties property;
	
	
	
	
	@BeforeClass(groups = {"Sanity","Regression","Master"})//before class method also we can add groups
	
	@Parameters({"os","browser"})//whichever name we have given in the xml file the same name we should give here a s well
	public void setup(String os, String br) throws IOException { //setup method is responsible for launching the browser 
		
		//setup method executes first before all methods the config properties file also we need to load in the beginning stage
		//loading config file
		
		
	    FileInputStream config_file = new FileInputStream(System.getProperty("user.dir")+"//src//test/resources//config.properties");// .//--represents current project location
	    property= new Properties();
	    property.load(config_file);
		
		
		
		
		
		//load the log4j2 xml file in the base class
		//2)log4j
		
		logger=LogManager.getLogger(this.getClass());//whichever class we are running dynamically get the class here
		
		
		
		//based on the value we launch the particular browser
		//whichever browser name we are passing in the xm file it will launch that particular browser
		switch(br.toLowerCase()) {
		
		case "chrome": driver= new ChromeDriver();break;//if browser equals to chrome it launches chrome
		case "edge": driver=new  EdgeDriver(); break;
		case "firefox":driver= new FirefoxDriver();break;
		//
		default: System.out.println("invalid browser name"); return;// return means it will totally exit from the method
		                                                            //if u don't put return even though it is invalid browser name 
		                                                             //it will execute rest of the statements
		
		
		}
		
		

		//driver = new ChromeDriver();
		driver.manage().deleteAllCookies(); // this method will delete all cookies
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		driver.get(property.getProperty("url"));//instead of hard coding the url get it from config file
		                                        //reading url from propery file
		
		driver.manage().window().maximize();

	}
	
	
	
	public String randomString() {

		// how to generate random string 
		// RandomStringUtils predefined class
		String generatedRandomString = RandomStringUtils.randomAlphabetic(5);// inside bracket specify how many
																				// characters in a string(count)
		                                                                        // this will return random string
		return generatedRandomString;
	}

	public String randomAlphaNmeric() {

		// how to generate random alpha numeric in java
		
		String generatedRandomString = RandomStringUtils.randomAlphanumeric(8);//there is no built in method for generating special char--@ #
		return generatedRandomString;
	}
	
	public String randomNumbers() {

		// how to generate random numbers
		String generatedRandomString = RandomStringUtils.randomNumeric(10);
		return generatedRandomString;
	}
	
	
	//capture the screenshot
	public String captureScreen(String tname) 
	{
		
		String timeSatamp=new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
		
		TakesScreenshot ts= (TakesScreenshot) driver;
		File sourcefile=ts.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\"+tname+ "_"+ timeSatamp;// screenshot name--test method name along with time stamp
		File targetFile= new File(targetFilePath);
		sourcefile.renameTo(targetFile);
		
	
		return targetFilePath;
		
		
	}
	
	
	
	
//we want to execute setup and teardown methods for all the test cases so need to add groups
	@AfterClass(groups = {"Sanity","Regression","Master"})
	public void tearDown() {

		// driver.quit();

	}


}
