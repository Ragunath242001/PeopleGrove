package Pages;

import java.awt.print.Pageable;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Wait;

import Utils.CommonFnc;
import Utils.WaitTime;
import io.github.bonigarcia.wdm.WebDriverManager;

public class CareerPage {
	
	WebDriver driver;
	CommonFnc commonFnc;
	WaitTime waitTime;
	
	
	public CareerPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements( driver,this);
		 commonFnc = new CommonFnc(driver);
		 waitTime =  new WaitTime(driver);
		
	}
	
	@FindBy(xpath = "//p[normalize-space(text())='Inspiration for']")
	WebElement inspirationTitle;
	
	@FindBy(xpath = "//p[normalize-space(text())='Recommended Careers based on your']")
	WebElement recommendedTitle;
	
	@FindBy(xpath = "//span[.='Career Paths']")
	WebElement backToCareerPath;
	
	
	public void scrollToInspirationForYouSection() {
		waitTime.browserSleeper();
		commonFnc.scrollToElement(inspirationTitle);
	}
	
	public void scrollToRecommendedSection() {
		driver.navigate().refresh();
		waitTime.browserSleeper();
		commonFnc.scrollToElement(recommendedTitle);
		waitTime.browserSleeper();
		waitTime.browserSleeper();
	}
	
	
	public void clickBackToCareerPath() {
		
		backToCareerPath.click();
		
	}

	
	//Inspiration for
	//Recommended Careers based on your
	public List<WebElement> getCourseList(String courseTitle) {
		return  driver.findElements(By.xpath("//p[normalize-space(text())='"+courseTitle+"']/ancestor::div[@class=\"careers-row-texts\"]/following-sibling::div/descendant::a"));
	}
	
	public List<String> getAllRecommendCourseList() throws InterruptedException {
		Thread.sleep(3000);
		List<WebElement> courseListEle = driver.findElements(By.xpath("//p[text()=\"Recommended Careers based on your \"]/ancestor::div[@class='careers-row-texts']/following-sibling::div/descendant::a"));
		List<String> courselist = commonFnc.convertElementToText(courseListEle);
		System.out.println(courselist);
		return courselist;
	}
	
	public List<String> clickMultipleCourseLoop(int squinceCourceCount,List<WebElement> courseList ) {
		
		List<String> Allcourses = commonFnc.convertElementToText(courseList);
		
		List<String> selectedCourse = new ArrayList<>();
		
		System.err.println(Allcourses);
		
		for(int i=0;i<squinceCourceCount;i++) {
			selectedCourse.add(Allcourses.get(i));
			System.out.println(Allcourses.get(i));
			driver.findElement(By.xpath("//a[.='"+Allcourses.get(i)+"']")).click();
		
			waitTime.browserSleeper();
			clickBackToCareerPath();
			waitTime.browserSleeper();
			driver.navigate().refresh();
			waitTime.browserSleeper();
			waitTime.browserSleeper();
			scrollToInspirationForYouSection();
			waitTime.browserSleeper();
			
		}
		System.err.println("Selected course : "+selectedCourse);
		return selectedCourse;
		
		
	}
	

	
	public List<String> filterCourse(List<String> recommendedCourse , int Count) {
		
		List<String> courseList = new ArrayList<>();
		
		for(int i=0 ;i<Count;i++) {
			courseList.add(recommendedCourse.get(i));
		}
		
		System.err.println(courseList);
	return courseList;
	}
	
	
	public boolean validateCourseValue(List<String> inspired , List<String> recommeded) {
		
		return inspired.equals(recommeded);
		
		
	}
	
	public List<String> reverseInpiredCourseList(List<String> list) {
		return commonFnc.reverseList(list);
		
	}
	
	
	
	
	
}
