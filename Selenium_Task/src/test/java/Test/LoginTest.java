package Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import locaters.LoginLocaters;

public class LoginTest {

	public static WebDriver driver;

	@BeforeTest
	public void browserLaunch() {
		WebDriverManager.chromedriver().setup();

		driver = new ChromeDriver();

		driver.get("http://localhost/Application/eCommerceSite-PHP/");
	}

	@Test
	public void locatersrun() {

		LoginLocaters t = PageFactory.initElements(driver, LoginLocaters.class);

		t.loginelementclick();
		t.passwordsendkeys();

	}

	public void browserclose() {

		driver.close();

	}

}
