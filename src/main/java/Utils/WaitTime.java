package Utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import java.time.Duration;

public class WaitTime {
    WebDriver driver;
    public WaitTime(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);

    }

    public  void browserSleeper(){
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3000));
    }


}
