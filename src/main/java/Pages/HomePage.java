package Pages;

import Utils.CommonFnc;
import Utils.WaitTime;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.*;

public class HomePage {

    CommonFnc commonFnc;
    WebDriver driver;
    WaitTime waitTime;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        commonFnc = new CommonFnc(driver);
        waitTime = new WaitTime(driver);
    }

    @FindBy(xpath = "//div[@contenteditable='true']")
    WebElement typeMessageInbox;

    @FindBy(xpath = "//button[.='Send']")
    WebElement inboxSendButton;

    @FindBy(xpath = "//div[@class='inbox__msg__content']/descendant::p")
    List<WebElement> inboxSendMessages;

    @FindBy(xpath = "//button[text()='Career']")
    WebElement careerButton;

    @FindBy(xpath = "//ul[@class='job-list-container']/li")
    List<WebElement> jobList;
    
    @FindBy(xpath = "//div[@class='job-role']")
    List<WebElement> jobTitle ;

    @FindBy(xpath = "//div[@class='person__VbNTG undefined']")
    List<WebElement> recommendationsPersonList;

    @FindBy(xpath = "(//button[text()='Message'])[1]")
    WebElement messageButton;

    @FindBy(xpath = "//button[.='Go to Inbox']")
    WebElement goToInboxButton;

    @FindBy(xpath = "(//div[@class='ctaContainer__totDE']/button)[1]")
    WebElement dynamicMessageData;

    public String getPageTitle() {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println(driver.getTitle());
        return driver.getTitle();
    }

    public boolean validateTitle(String expectedTitle){
        System.out.println("Home Page Title : "+getPageTitle());
        return getPageTitle().contains(expectedTitle);
    }

    public void hoverCareer() {
        CommonFnc.mouseHover(careerButton);
    }

    public void clickCareer_Job_DropOpt() {
        selectCareerDropDown("Jobs");

    }

    public void clickCareer_Projects_DropOpt() {
        selectCareerDropDown("Projects");

    }

    public void clickCareer_CareerPaths_DropOpt() {
        selectCareerDropDown("Career Paths");
    }

    public void clickSendButton() {
        inboxSendButton.click();
    }


    public void selectCareerDropDown(String dropDownValue) {
        driver.findElement(By.xpath("//p[.='" + dropDownValue + "']/ancestor::button")).click();
    }


    public int  getAllJobCount(){
        return jobList.size()-1;
    }
    //p[.="Jobs"]/ancestor::button
    //p[.="Projects"]/ancestor::button
    //p[.="Career Paths"]/ancestor::button
    //ul[@class="productsList"]/button[@id="tab-option-0"]

    public void ClickOnFirstJob(){
        jobList.get(0).click();
    }

    public boolean isRecommendedConnectionLinked(){
        return recommendationsPersonList.size()-2>0;
    }

    public void ClickMessage(){
         messageButton.click();

    }

    public boolean clickGoToBack(){
        return commonFnc.isElementDisplayed(goToInboxButton);
    }

    public String getDynamicMessageType(){
        return dynamicMessageData.getText();
    }

    public void typeInboxMessage(String message) throws InterruptedException {
       // WebElement messageBox = driver.findElement(By.xpath("//div[@contenteditable='true']"));
        typeMessageInbox.click();
        typeMessageInbox.sendKeys(message);
        Thread.sleep(5000);
    }

    public String generateSendText(){
        return commonFnc.generateRandomText(7);
    }

    public List<String> getAllInboxSendMessages(){
        List<WebElement> messages = inboxSendMessages;
        List<String> sendMessagesList = new ArrayList<>();
        for (WebElement message : messages) {
            sendMessagesList.add(message.getText());
        }
        return sendMessagesList;
    }

    public boolean validateInboxSendMessage(String message){
        System.out.println(getAllInboxSendMessages());
       return getAllInboxSendMessages().contains(message);
    }

    public void behaveDynamicMessageType(String messageType,String message) throws InterruptedException {
        if(messageType.equalsIgnoreCase("Message")){
            ClickMessage();

        }
        else if(messageType.equalsIgnoreCase("Go to Inbox")){
            System.out.println("Inside go to index");
            commonFnc.scrollToElement(goToInboxButton);
            Thread.sleep(600);
            commonFnc.javaScriptClick(goToInboxButton);
          //  clickGoToBack();
            waitTime.browserSleeper();
            typeInboxMessage(message);
            clickSendButton();
        }

    }
    
    public List<String> convertElementToText(List<WebElement> list) {
    	List<String> recommendedAlluserList = new ArrayList<>();
    	for(WebElement ele : list) {
    		recommendedAlluserList.add(ele.getText());
    		
    	}
    	return recommendedAlluserList;
    }


    public  Map<String, Integer> getRecommendedUserForAllJobList() {
        Map<String, Integer> recommendUserJob = new HashMap<>();
        List<WebElement> recommendedAllUserListElement = new ArrayList<>();

        int allJobList = jobTitle.size();
        System.out.println("job list count : " + allJobList);

        for (int i = 0; i < allJobList; i++) {
            int count = i + 1; // XPath index (1-based)

            System.out.println("Count " + count);
            System.out.println("//ul[@class='job-list-container']/li[" + count + "]/descendant::a/span");

            recommendedAllUserListElement = driver.findElements(
                By.xpath("//ul[@class='job-list-container']/li[" + count + "]/descendant::a/span")
            );

            List<String> userList = convertElementToText(recommendedAllUserListElement);
            
            recommendUserJob.put(jobTitle.get(i).getText(), userList.size());
        
            
        }
        return recommendUserJob;
       
    }

    public boolean validateRecommendeduserLinkedToJob( Map<String, Integer> recommendUserJob ) {
    	
    	boolean allValuesGreaterThanOne = true;

    	for (Map.Entry<String, Integer> entry : recommendUserJob.entrySet()) {
    	    if (entry.getValue() <= 1) {
    	        allValuesGreaterThanOne = false;
    	        System.out.println("Validation failed for key: " + entry.getKey() + " with value: " + entry.getValue());
    	    }
    	}	
    	return allValuesGreaterThanOne;
    }
    


}
