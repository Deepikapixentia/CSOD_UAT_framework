package com.csod.uat.hooks;

import com.csod.uat.utils.ConfigReader;
import com.csod.uat.utils.TestContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class BeforeAfterMethods {

    // Inject the TestContext to share the driver instance
    private final TestContext context;

    // Cucumber DI automatically provides an instance of TestContext
    public BeforeAfterMethods(TestContext context) {
        this.context = context;
    }

    @Before
    public void setup() {
        // Initialize WebDriver using WebDriverManager
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        
        // Set the driver instance in the shared TestContext
        context.setDriver(driver);
        
        // Apply standard configurations
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        // Navigate to the application URL once per scenario launch
        driver.get(ConfigReader.getProperty("app.url"));
    }

    @After
    public void tearDown() {
        // Retrieve the driver from the context and quit it.
        WebDriver driver = context.getDriver();
        if (driver != null) {
            driver.quit();
        }
    }
}