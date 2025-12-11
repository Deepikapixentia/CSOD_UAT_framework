package com.csod.uat.stepdefs;

import com.csod.uat.pages.Search_Page;
import com.csod.uat.utils.TestContext;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

/**
 * Step definitions for the Search feature.
 * Uses the Search_Page object to perform the full search, filter, 
 * result validation, and course action processing workflow.
 */
public class SearchStepdef {

    private final Search_Page searchPage;
    // Variable to store the final status returned by the comprehensive search method
    private String finalCourseStatus; 

    public SearchStepdef(TestContext context) {
        // Retrieve the shared driver instance
        WebDriver driver = context.getDriver();
        // Initialize Search_Page with the shared driver
        this.searchPage = new Search_Page(driver);
    }

    @When("User searches for course {string}")
    public void user_searches_for_course(String courseName) {
        System.out.println("Initiating full search and course action workflow for: " + courseName);
        
        // Call the single, comprehensive method from the page object which handles 
        // search, filtering, result click, and action status check.
        this.finalCourseStatus = searchPage.searchAndProcessCourse(courseName);
    }

    @Then("User launches or registers the course successfully")
    public void user_launches_or_registers_the_course_successfully() {
        // Assertions are performed here based on the status returned by the page object.
        
        // 1. Assert that the process did not fail due to critical errors (exceptions, page loads)
        Assert.assertNotEquals(this.finalCourseStatus, "FAILED", 
            "The course action workflow failed due to a critical error during execution.");
        
        // 2. Assert that the course link was found and clicked
        Assert.assertNotEquals(this.finalCourseStatus, "CLICK_FAILED", 
            "Failed to find and click the course link after searching.");

        // 3. Assert that the search successfully matched the desired course title
        Assert.assertNotEquals(this.finalCourseStatus, "SEARCH_MATCH_FAILED", 
            "Search results did not match the expected course title.");
            
        // 4. Assert that a valid course action status was determined (i.e., not NO_ACTION_AVAILABLE)
        Assert.assertNotEquals(this.finalCourseStatus, "NO_ACTION_AVAILABLE", 
            "Navigated to course details but could not find Launch, Register, Request, or Completed status.");
            
        System.out.println("Final Course Action Status Verified: " + this.finalCourseStatus);
    }
}
