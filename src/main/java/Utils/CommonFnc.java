package Utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class CommonFnc {


    WebDriver driver;
    public static Actions actions;


    public CommonFnc(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        actions = new Actions(driver);

    }


    public static void mouseHover(WebElement element) {
        actions.moveToElement(element).perform();
    }

    public boolean isElementDisplayed(WebElement locator) {
        try {
            return locator.isDisplayed();
        } catch (NoSuchElementException e) {
            return false; // element not found, return false instead of exception
        }
    }

    public void scrollToElement(WebElement locator) {

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", locator);
    }

    public void javaScriptClick(WebElement locator) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", locator);


    }

    public void javaScriptTypeText(WebElement locator, String text) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].value='" + text + "';", locator);
    }

    public String generateRandomText(int range) {
        StringBuilder randomString = new StringBuilder();
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        Random random = new Random();
        int number = random.nextInt();
        for (int i = 1; i < range; i++) {
            randomString.append(chars.charAt(random.nextInt(i)));

        }
        System.out.println(randomString.toString());
        return randomString.toString().toLowerCase();


    }
    
    public List<String> convertElementToText(List<WebElement> list) {
    	List<String> recommendedAlluserList = new ArrayList<>();
    	for(WebElement ele : list) {
    		recommendedAlluserList.add(ele.getText());
    		
    	}
    	return recommendedAlluserList;
    }
    
    public List<String> reverseList(List<String> listvalue) {
    	
    	List<String> reverseList = new ArrayList<>();	
    	Collections.reverse(listvalue);
    	System.out.println(reverseList);
    	return reverseList;
    	
    	
    }

}
