package com.csod.uat.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import org.testng.Assert; 

public class Search_Page {

    private final WebDriver driver;
    // Main explicit wait for general interactions (15 seconds)
    private final WebDriverWait wait; 

    // --- Locators (Original and New) ---
    private final By searchInput = By.id("txtGlobalSearch");
    // New locator for the search input *after* it becomes visible/active for sending keys
    private final By searchInputActive = By.xpath("//input[@class='c-search-input']");
    
    // Locators for search filtering and results
    private final By everythingDropdown = By.xpath("//a[@id='dk_button_ctl00_ContentPlaceHolder1_ddlSearchEngine']");
    private final By trainingOption = By.xpath("(//li[@role='presentation'])[5]//a[text()='Training']");
    private final By resultsSearchButton = By.xpath("//button[@type='button' and @class='bd']");
    
    // Locators for result validation and clicking
    private final By SEARCH_RESULTS_CONTAINER = By.xpath("//ul[contains(@class, 'search-results-list')]");
    private final By INDIVIDUAL_RESULT_ITEM = By.xpath("//ul[contains(@class, 'search-results-list')]/li");
    private final By RESULT_ITEM_TITLE_LINK = By.xpath(".//a[contains(@class, 'result-title-link')]");
    
    // Locators for Course Actions 
    private final By courseDetailsPageIdentifier = By.xpath("//*[@id=\"clamped-content-LD_Call_To_Action_Title\"]");
    private final By COMPLETED_STATUS_BADGE = By.xpath("//span[text()='Completed']");
    private final By REQUEST_BUTTON = By.xpath("//button[text()='Request']"); 
    private final By REGISTER_BUTTON = By.xpath("//button[text()='Register']"); 
    private final By LAUNCH_BUTTON = By.xpath("//button[text()='Launch']"); 

    public Search_Page(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15)); 
    }

    // Utility method to wrap Thread.sleep and satisfy the user's original logic
    private void sleep(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Performs the full search and navigation workflow as defined by the user.
     * @param courseName The training course title to search for.
     * @return The final status of the course action (e.g., "LAUNCH_AVAILABLE", "SEARCH_MATCH_FAILED").
     */
    public String searchAndProcessCourse(String courseName) {
        System.out.println("Step 1: Searching for the Course: " + courseName);
        
        // 1. Click search input box (Clicking the global search input to activate the search bar)
        wait.until(ExpectedConditions.elementToBeClickable(searchInput)).click();
        sleep(5000);
        
        // 2. Locate the active input using its class and enter text (as per original code logic)
        // This addresses the WebElement searchinput= getDriver().findElement(By.xpath("//input[@class='c-search-input']")); line
        WebElement searchInputElem = wait.until(ExpectedConditions.visibilityOfElementLocated(searchInputActive)); 
        searchInputElem.sendKeys(courseName);
        
        // 3. Press ENTER
        searchInputElem.sendKeys(Keys.ENTER);
        sleep(5000);
        
        // 4. Click 'Everything' dropdown under results
        wait.until(ExpectedConditions.elementToBeClickable(everythingDropdown)).click();
        sleep(2000);
        
        // 5. Select 'Training' from the dropdown list
        wait.until(ExpectedConditions.elementToBeClickable(trainingOption)).click();
        sleep(2000);
        
        // 6. Click the search button in the results tab
        wait.until(ExpectedConditions.elementToBeClickable(resultsSearchButton)).click();
        
        // Wait for the page to fully reload by ensuring the dropdown is clickable again
        wait.until(ExpectedConditions.elementToBeClickable(everythingDropdown));
        
        System.out.println("Successfully navigated to the Results for " + courseName);

        // 7. Perform Course select from list & validation
        boolean isMatched = isFirstResultAMatch(courseName);
        if (!isMatched) {
            System.err.println("Verification Failed: The first result did not match the expected title: " + courseName);
            return "SEARCH_MATCH_FAILED";
        }
        System.out.println("Verification successful: The first result is a match!");

        boolean wasClicked = findAndClickResultByTitle(courseName);
        if (!wasClicked) {
            System.err.println("CRITICAL: Failed to find and click the search result for '" + courseName + "'.");
            return "CLICK_FAILED";
        }
        
        // 8. Launching/Processing the Course (Step 2)
        System.out.println("Step 2: Launching/Processing the Course based on Status.");
        String finalStatus = processCourseActions();
        
        System.out.println("WORKFLOW COMPLETED! The robot reported a final status of: " + finalStatus);
        
        return finalStatus;
    }
    
    // --- Helper Methods Refactored from User's Logic ---

    private boolean isFirstResultAMatch(String expectedTitle) {
        // Increased wait time to 20s for search results visibility to counter potential lag
        WebDriverWait localWait = new WebDriverWait(driver, Duration.ofSeconds(20));
        try {
            localWait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_RESULTS_CONTAINER));
            List<WebElement> results = driver.findElements(INDIVIDUAL_RESULT_ITEM);
            
            if (results.isEmpty()) {
                System.out.println("ERROR: No <li> result items were found!");
                return false;
            }
            
            WebElement firstResult = results.get(0);
            localWait.until(ExpectedConditions.visibilityOf(firstResult));
            
            // Look for the title link inside the first result
            String firstResultTitle = firstResult.findElement(RESULT_ITEM_TITLE_LINK).getText().trim();
            
            System.out.println("DEBUG: Expected Title = '" + expectedTitle + "'");
            System.out.println("DEBUG: Actual Title Found = '" + firstResultTitle + "'");

            return firstResultTitle.contains(expectedTitle);
            
        } catch (Exception e) {
            System.err.println("Error while checking the first search result: " + e.getMessage());
            return false;
        }
    }

    private boolean findAndClickResultByTitle(String titleToClick) {
        WebDriverWait localWait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            localWait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_RESULTS_CONTAINER));
            List<WebElement> results = driver.findElements(INDIVIDUAL_RESULT_ITEM);

            for (WebElement result : results) {
                WebElement titleLink = result.findElement(RESULT_ITEM_TITLE_LINK);
                String currentTitle = titleLink.getText().trim();
                System.out.println("Checking item: '" + currentTitle + "'");
                
                if (currentTitle.contains(titleToClick)) {
                    System.out.println(">>> Match found! Clicking on: '" + currentTitle + "'");
                    titleLink.click();
                    return true;
                }
            }
             System.err.println("Could not find any result with the title: '" + titleToClick + "'");
            return false;
            
        } catch (Exception e) {
            System.err.println("Error while searching for and clicking result by title: " + e.getMessage());
            return false;
        }
    }
    
    private String processCourseActions() {
        WebDriverWait actionWait = new WebDriverWait(driver, Duration.ofSeconds(20));
        System.out.println("Processing course page to determine next action...");

        try {
            actionWait.until(ExpectedConditions.visibilityOfElementLocated(courseDetailsPageIdentifier));
            System.out.println("Course Details page has loaded.");

            boolean isCompleted = false;
            try {
                WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
                shortWait.until(ExpectedConditions.visibilityOfElementLocated(COMPLETED_STATUS_BADGE));
                isCompleted = true;
            } catch (Exception e) {
                System.out.println("DEBUG: The 'Completed' badge was NOT found. The error was: " + e.getClass().getSimpleName());
                isCompleted = false;
            }

            if (isCompleted) {
                System.out.println("STATUS FOUND: Course is already 'Completed'. No action will be taken.");
                return "ALREADY_COMPLETED";
            }
            
            // --- Determine Action Button ---
            if (!driver.findElements(REQUEST_BUTTON).isEmpty()) {
                System.out.println("ACTION: Found 'Request' button...");
                return "REQUEST_AVAILABLE"; 
            }
            else if (!driver.findElements(REGISTER_BUTTON).isEmpty()) {
                System.out.println("ACTION: Found 'Register' button...");
                return "REGISTER_AVAILABLE"; 
            }
            else if (!driver.findElements(LAUNCH_BUTTON).isEmpty()) {
                System.out.println("ACTION: Found 'Launch' button...");
                return "LAUNCH_AVAILABLE"; 
            }
            else {
                System.err.println("This page is invalid. No valid action was found.");
                return "NO_ACTION_AVAILABLE";
            }

        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("A critical error occurred during the course action processing: "  + e.getMessage());
            return "FAILED";
        }
    }
}
