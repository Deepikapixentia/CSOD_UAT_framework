package com.csod.uat.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Transcript_Page {

    private WebDriver driver;
    private WebDriverWait wait;

    // --- Locators ---
    @FindBy(xpath = "//i[@class='fa-icon-reorder']")
    private WebElement menuIcon;

    @FindBy(xpath = "//a[contains(@href,'/ui/lms-learner-home/home') and @data-tag='Learning']")
    private WebElement learningLink;

    @FindBy(xpath = "//a[text()='View Your Transcript']")
    private WebElement viewTranscriptLink;

    @FindBy(xpath = "//input[@name='_bj_w' and @placeholder='Search']")
    private WebElement transcriptSearchBox;

    private By statusBlock = By.cssSelector(".c-text-group.c-pad-md.lbl-allign");

    // --- Constructor ---
    public Transcript_Page(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    // --- Actions ---
    public void navigateToTranscript() throws InterruptedException {
        System.out.println("Step 1: Navigating to Transcript page...");
        menuIcon.click();
        Thread.sleep(2000);

        learningLink.click();
        Thread.sleep(2000);

        viewTranscriptLink.click();
        Thread.sleep(2000);
    }

    public void searchActivity(String activityName) throws InterruptedException {
        System.out.println("Step 2: Searching activity in transcript: " + activityName);
        transcriptSearchBox.clear();
        transcriptSearchBox.sendKeys(activityName);
        transcriptSearchBox.sendKeys(Keys.ENTER);
        Thread.sleep(3000);
    }

    public void verifyActivityStatus(String activityName) {
        System.out.println("Step 3: Verifying status for: " + activityName);

        String fullText = wait.until(ExpectedConditions.visibilityOfElementLocated(statusBlock)).getText();

        String status = fullText.lines()
            .filter(line -> line.trim().startsWith("Status :"))
            .map(line -> line.replace("Status :", "").trim())
            .findFirst()
            .orElseThrow(() -> new RuntimeException("Activity Status not found for: " + activityName));

        System.out.println("Activity Status for '" + activityName + "' is: " + status);

        // Valid statuses
        List<String> validStatuses = List.of("In Progress", "Completed", "Registered", "Active");

        Assert.assertTrue(
            validStatuses.contains(status),
            "Unexpected activity status: " + status
        );
    }
}
