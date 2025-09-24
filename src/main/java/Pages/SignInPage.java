package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SignInPage {

    WebDriver driver;

    public  SignInPage(WebDriver driver){
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//input[@id='email'][@type='email']")
    WebElement emailField;

    @FindBy(xpath = "//input[@id='password'][@type='password']")
    WebElement passwordField;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement loginButton;

    @FindBy(xpath = "//button[.='Sign In']")
    WebElement signInButton;


    //Actions

    public void enterEmail(String email){
        emailField.sendKeys(email);
    }

    public void enterPassword(String password){
        passwordField.sendKeys(password);
    }
    public void clickLoginButton(){
        loginButton.click();
    }

    public void clickSignInButton(){
        signInButton.click();
    }


    public  void fillLoginDetail(String email,String password){
        clickSignInButton();
        enterEmail(email);
        enterPassword(password);
        clickLoginButton();
    }

}
