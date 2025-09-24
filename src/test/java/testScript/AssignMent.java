package testScript;

import Utils.ConfigRead;
import base.BaseTest;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AssignMent extends BaseTest {

    @Test(groups = {"User"})
    public void assignment1() throws InterruptedException {
        String sendMessage = homePage.generateSendText();
        System.out.println(sendMessage);
        Assert.assertTrue(homePage.validateTitle("PeopleGrove for Career & Alumni - Home"));
        homePage.hoverCareer();
        homePage.clickCareer_Job_DropOpt();
        Assert.assertEquals(homePage.getPageTitle(), "PeopleGrove for Career & Alumni - Opportunities - Jobs");
        Assert.assertTrue(homePage.getAllJobCount()>0, "Non of the job card Displayed");
        homePage.ClickOnFirstJob();
        Assert.assertTrue(homePage.isRecommendedConnectionLinked(), "No recommended user linked to Job");
        String messageType = homePage.getDynamicMessageType();
        System.out.println("Message Type : "+messageType);
        homePage.behaveDynamicMessageType(messageType,sendMessage);
        Assert.assertTrue(homePage.validateInboxSendMessage(sendMessage));
        homePage.hoverCareer();
        homePage.clickCareer_Job_DropOpt();
        Map<String, Integer> recommendUserJob = homePage.getRecommendedUserForAllJobList();
        Assert.assertTrue(homePage.validateRecommendeduserLinkedToJob(recommendUserJob));
    }
    
    
    @Test(groups = {"User"})
    public void assignMent2() throws InterruptedException {
    	 homePage.hoverCareer();
         homePage.clickCareer_CareerPaths_DropOpt();
         Assert.assertEquals(homePage.getPageTitle(), "PeopleGrove for Career & Alumni - Career Paths");
         careerPage.scrollToInspirationForYouSection();
         List<WebElement> allInspirationCourseList =  careerPage.getCourseList("Inspiration for");
         List<String> inspirationCourse =  careerPage.clickMultipleCourseLoop(3, allInspirationCourseList);
         careerPage.scrollToRecommendedSection();
         List<String> allRecommendedCourseList = careerPage.getAllRecommendCourseList();
         List<String> recommendedFilterCourse =  careerPage.filterCourse(allRecommendedCourseList, 3);
         List<String> reversedInspiredList = careerPage.reverseInpiredCourseList(inspirationCourse);
         Assert.assertTrue(careerPage.validateCourseValue(reversedInspiredList, recommendedFilterCourse));
         
    }
}
