package pages;

import static org.testng.Assert.fail;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class MyAccountPage extends Basepage {

	public MyAccountPage(WebDriver driver) {
		super(driver);

	}

	@FindBy(xpath = "//h2[text()='My Account']")
	WebElement msgHeading;

	@FindBy(linkText = "Logout")
	WebElement logout;

	public void validateMessage() {

		try {
			Assert.assertTrue(msgHeading.isDisplayed(), "login successful");
		}

		catch (Exception e) {

			System.out.println("login failed" + e.getMessage());
			Assert.fail("login failed");

		}

	}

	public boolean myaccountMsg() {

		try {

			return (msgHeading.isDisplayed());
		}

		catch (Exception e) {

			return false;

		}

	}

	public void clickLogout() {

		logout.click();

	}

}
