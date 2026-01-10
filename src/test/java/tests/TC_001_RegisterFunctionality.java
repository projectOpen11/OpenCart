package tests;

import static org.testng.Assert.fail;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.Baseclass;
import pages.HomePage;
import pages.RegisterPage;

public class TC_001_RegisterFunctionality extends Baseclass {
	

	

	@Test(groups = {"Regression","Master"})
	public void testRegister() {

		try {
		logger.info("****** starting TC_001_RegisterFunctionality  *****");//log4j2 this message will display in log file
		
		HomePage h = new HomePage(driver)
				.clickMyAccount()
				.clickRegister();

		RegisterPage r = new RegisterPage(driver);
		r.enterFirstName(randomAlphaNmeric().toUpperCase());//convert random string to upper case
		r.enterLastName("david");
		r.email(randomString() + "@gmail.com");// randomly generated the mail every time it will create new email id with 5 char
		r.entertelephone(randomNumbers());
		
		String password=randomAlphaNmeric();//store the result into variable because password and confirm password should be same
		r.enterPassword(password);
		r.enterConfirmPass(password);
		
		
		r.clickPolicyCheckBox();
		r.clickContinue();
		r.validateMessage();
	
		
		logger.info("****** completed TC_001_RegisterFunctionality  *****");
		}
		
		catch(Exception e) {
			
			logger.error("Test failed");//if any statement got failed update the  error message  in log file
			logger.debug("dubug logs");//it will capture debug logs but in the log4j2 file we must specify level as debug
			                           //then only debug log will capture otherwise won't
			Assert.fail();
		}

	}

	
	
	
	
	
}
