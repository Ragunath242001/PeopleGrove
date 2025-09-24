package base;

import Utils.ConfigRead;
import Utils.WaitTime;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import Pages.CareerPage;
import Pages.HomePage;
import Pages.SignInPage;

public class BaseTest {
    ConfigRead config;
    public static WebDriver driver;
    public SignInPage signInPage;
    public HomePage homePage;
    public CareerPage careerPage;

    String userName;
    String password;
    @BeforeMethod
    public void beforeMethod()
    {
        config = new ConfigRead();
        homePage=new HomePage(driver);
        careerPage = new CareerPage(driver);
    }
    @BeforeSuite
    public void init() {
         config= new ConfigRead();
        readCredential();
    }


    @BeforeTest()
    public void browserinit(){

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get(config.getConfig("url"));
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
    }


    @AfterTest
    public void tearDown() throws InterruptedException {
        Thread.sleep(5000);
       // driver.quit();
    }

    public void readCredential(){
        userName = config.getConfig("userName");
        password = config.getConfig("password");

        System.out.println("Username : " + userName);
        System.out.println("Password : " + password);
    }

    @BeforeMethod(alwaysRun = true,onlyForGroups = "User")
    public HomePage login(){
        signInPage = new SignInPage(driver);
        new WaitTime(driver).browserSleeper();
        signInPage.fillLoginDetail(userName, password);
        return new HomePage(driver);
    }

}
