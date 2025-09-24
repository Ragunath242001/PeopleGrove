package locaters;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import Test.LoginTest;

public class LoginLocaters extends LoginTest {
	WebDriver driver;

	public LoginLocaters(WebDriver driver) {

      this.driver=driver;

	}

	// locaters

	

	@FindBy(linkText = "Login")
	WebElement loginele;

	@FindBy(xpath = "//input[@name='cust_email']")
	WebElement emailele;

	@FindBy(xpath = "//input[@name='cust_password']")
	WebElement passele;

	// action

	public void loginelementclick() {
		loginele.click();
		emailele.sendKeys("nragunath201");

	}

	public void passwordsendkeys() {
		passele.sendKeys("Ragunath2001");
	}

}
