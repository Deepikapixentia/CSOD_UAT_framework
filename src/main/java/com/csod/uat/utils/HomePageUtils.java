package com.csod.uat.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePageUtils {

    private WebDriver driver;

    public HomePageUtils(WebDriver driver) {
        this.driver = driver;
    }

    // Ensure we are on home page
    public void ensureHomePage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("home-page-unique-element")));
        } catch (Exception e) {
            // If not on home, click home button
            driver.findElement(By.id("home-button")).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("home-page-unique-element")));
        }
    }
}
