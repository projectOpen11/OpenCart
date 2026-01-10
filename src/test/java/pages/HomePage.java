package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;



public class HomePage extends Basepage {

//important
	/*
	 * Key concept (Interview point) If a parent class has only parameterized
	 * constructor Then child class MUST call super(parameters) Otherwise, compiler
	 * error occurs
	 */

	// If the parent class has a default constructor, Java will implicitly call it
	// from the child class — we don’t need to write super().

	public HomePage(WebDriver driver) {

		super(driver);// invoke the parent class constructor
						// immediate parent class constructor we can invoke using super keyword

	}

	// locators

	@FindBy(xpath = "//span[text()='My Account']")
	WebElement myAccount;
	
	@FindBy(linkText = "Register")
	WebElement register;
	
	@FindBy(linkText = "Login")
	WebElement Login;
	
	

	public HomePage clickMyAccount() {

		myAccount.click();
		
		return this;

	}

	public HomePage clickRegister() {

		register.click();
		return this;
		
	}
	
	public HomePage clickLogin() {

		Login.click();
		return this;
		
	}

}
