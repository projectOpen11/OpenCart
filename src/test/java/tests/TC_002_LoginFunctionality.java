package tests;

import org.testng.annotations.Test;

import base.Baseclass;
import pages.HomePage;
import pages.LoginPage;
import pages.MyAccountPage;

public class TC_002_LoginFunctionality  extends Baseclass{
	
	
	
	@Test(groups = {"Sanity","Master"})
	
	public void testLogin() {
		
		
		logger.info("****** starting TC_002_LoginFunctionality  *****");
		
		HomePage page= new HomePage(driver)
				.clickMyAccount()
				.clickLogin();
		
		
		LoginPage login= new LoginPage(driver);
		login.enterEmail(property.getProperty("email"));//read the email from config property file
		login.enterPassword(property.getProperty("password"));//read the pass from config property file
		login.clickLoginButton();
		
		MyAccountPage account = new MyAccountPage(driver);
		account.validateMessage();
		logger.info("****** login successful  *****");
		logger.info("****** completed TC_002_LoginFunctionality  *****");
		
		
	
		

	}

}
