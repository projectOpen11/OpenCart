package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.Baseclass;
import pages.HomePage;
import pages.LoginPage;
import pages.MyAccountPage;
import utilities.*;

public class TC_003_LoginDataDriven extends Baseclass{
	
	
	
	@Test(groups = {"data driven"},dataProvider = "Logindata",dataProviderClass = Dataproviders.class)//specify the name of the data provider
	                                 //.if the data provider is same class then this is enough 
	                                 //if the data provider is in different class or package need to add 
	                                 //one more additional parameter specify the data provider class
	public void testLoginDataDriven(String email, String password,String exp) {
		
		
		logger.info("****** starting TC_003_LoginDataDriven *****");
		
		HomePage page= new HomePage(driver)
				.clickMyAccount()
				.clickLogin();
		
		
		LoginPage login= new LoginPage(driver);
		login.enterEmail(email);//get the email from data provider
		login.enterPassword(password);//get the password from data provider
		login.clickLoginButton();
		
		MyAccountPage account = new MyAccountPage(driver);
		boolean msg=account.myaccountMsg();
		
		
		
		/*Valid data ---login successful   ---> passed-->logout
		valid data----login unsuccessful --->failed


		Invalid--login success--failed--->logout
		Invalid--login unsuccessful--passed*/
		
		
		//get the  result from excel sheet and compare it with actual data  and based on the result 
		if(exp.equalsIgnoreCase("valid") && msg ==true) {
			
			
			
			account.clickLogout();
			System.out.println("login successful and test case passed");
			logger.info("****** login successful *****");
			Assert.assertTrue(true);
			
			
			
		}
	
        
		else if(exp.equals("invalid") && msg==false)//Negative tc---- if the data invalid then login should not success --tc passed
			{

			
			System.out.println("login failed and teset case passed");
			logger.info("****** login failed *****");
			Assert.assertTrue(false);
			
			
		}
		

		
		logger.info("****** completed TC_003_LoginDataDriven  *****");
		
		
	
		

	}

}
