package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends Basepage {

	public LoginPage(WebDriver driver) {
		super(driver);

	}

	@FindBy(name = "email")
	WebElement txtemail;
	
	@FindBy(name = "password")
	WebElement txtpassword;
	
	@FindBy(xpath = "//input[@value='Login']")
	WebElement btnlogin;

	public void enterEmail(String email) {

		txtemail.sendKeys(email);

	}

	public void enterPassword(String pass) {

		txtpassword.sendKeys(pass);

	}

	public void clickLoginButton() {

		btnlogin.click();
	}

}
