package com.csod.uat.stepdefs;

import com.csod.uat.pages.Transcript_Page;
import com.csod.uat.utils.TestContext;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;

// Removed: extends BaseTest
public class TranscriptStepdef {

    private final WebDriver driver;
    private final Transcript_Page transcriptPage;

    // Use Cucumber DI to get the shared driver
    public TranscriptStepdef(TestContext context) {
        this.driver = context.getDriver();
        // Initialize the page object here
        this.transcriptPage = new Transcript_Page(this.driver);
    }

    @When("User navigates to Transcript page")
    public void user_navigates_to_transcript_page() throws InterruptedException {
        // Keeping your original logic intact
        transcriptPage.navigateToTranscript();
    }

    @When("User searches for activity {string} in transcript")
    public void user_searches_for_activity_in_transcript(String activityName) throws InterruptedException {
        // Keeping your original logic intact
        transcriptPage.searchActivity(activityName);
    }

    @Then("Verify the activity {string} status in transcript")
    public void verify_the_activity_status_in_transcript(String activityName) {
        // Keeping your original logic intact
        transcriptPage.verifyActivityStatus(activityName);
    }
}