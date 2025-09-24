package LoginPageTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Login {

	@Test
	public void launchBrowser() {

		WebDriverManager.chromedriver().setup();

		WebDriver driver = new ChromeDriver();

		driver.get("http://localhost/Application/eCommerceSite-PHP/");

		driver.findElement(By.linkText("Login")).click();

		driver.findElement(By.xpath("//input[@name='cust_email']")).clear();
		driver.findElement(By.xpath("//input[@name='cust_email']")).sendKeys("nragunath2001@gmail.com");
		driver.findElement(By.xpath("//input[@name='cust_password']")).clear();
		driver.findElement(By.xpath("//input[@name='cust_password']")).sendKeys("Ragunath@2001");
		driver.findElement(By.xpath("//input[@name='form1']")).click();

	}

}
