package com.csod.uat.stepdefs;

import com.csod.uat.pages.Login_Page;
import com.csod.uat.utils.ConfigReader;
import com.csod.uat.utils.TestContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class LoginStepdef {

    private final WebDriver driver;
    private final Login_Page loginPage;

    // Use Cucumber Dependency Injection (DI) to get the shared TestContext
    public LoginStepdef(TestContext context) {
        // Retrieve the single driver instance created in the @Before hook
        this.driver = context.getDriver(); 
        // Initialize page object using the shared driver
        this.loginPage = new Login_Page(this.driver); 
    }

    // Login logic using config keys
    private void user_login(String userKey) {
        String usernameKey = userKey + ".username";
        String passwordKey = userKey + ".password";
        
        String username = ConfigReader.getProperty(usernameKey);
        String password = ConfigReader.getProperty(passwordKey);

        if (username == null || password == null) {
            Assert.fail("Configuration error: Credentials not found for user key: " + userKey);
        }

        // Perform login (keeping your original logic intact)
        loginPage.loginAsLearner(username, password);
        System.out.println("Login successful for user: " + username);
    }

    // Original step definition mapping, defaulting to learner
    @Given("User logs in as a learner")
    public void user_logs_in_as_a_learner() {
        // Driver is already open and navigated to the URL via the @Before hook
        user_login("learner"); 
    }

    @Then("Home page title should be validated")
    public void home_page_title_should_be_validated() {
        String expectedTitle = "Welcome - Realize Your Potential: serviceslearn";
        String actualTitle = driver.getTitle();
        // Keeping your original assertion intact
        Assert.assertEquals(actualTitle, expectedTitle, "Home page title does not match after login.");
        System.out.println("Home page title validated successfully.");

        // Driver quit logic is correctly handled in the @After hook.
    }
}