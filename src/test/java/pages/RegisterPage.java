package pages;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;
import org.testng.annotations.Test;



public class RegisterPage extends Basepage {

	public RegisterPage(WebDriver driver) {
		super(driver);

	}

	@FindBy(name = "firstname")
	WebElement firstName;
	@FindBy(name = "lastname")
	WebElement lastName;
	@FindBy(name = "email")
	WebElement email;
	@FindBy(name = "telephone")
	WebElement telephone;

	@FindBy(name = "password")
	WebElement password;
	@FindBy(name = "confirm")
	WebElement confirm;
	@FindBy(name = "agree")
	WebElement policycheckBox;
	@FindBy(xpath = "//input[@value='Continue']")
	WebElement continueButton;
	@FindBy(xpath = "//h1[text()='Your Account Has Been Created!']")
	WebElement message;

	public void enterFirstName(String firstname) {

		firstName.sendKeys(firstname);

	}

	public void enterLastName(String lastname) {

		lastName.sendKeys(lastname);

	}

	public void email(String emailId) {

		email.sendKeys(emailId);

	}

	public void entertelephone(String teleph) {

		telephone.sendKeys(teleph);

	}

	public void enterPassword(String pass) {

		password.sendKeys(pass);

	}

	public void enterConfirmPass(String confirmPass) {

		confirm.sendKeys(confirmPass);

	}

	public void clickPolicyCheckBox() {

		policycheckBox.click();
	}

	public void clickContinue() {

		continueButton.click();
	}

	public void validateMessage() {

		try {

			Assert.assertTrue(message.isDisplayed(), "account is created");

		} catch (Exception e) {

			System.out.println("account is not cretared");
			Assert.fail("account is not created");

		}

	}

}
