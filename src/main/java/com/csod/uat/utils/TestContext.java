package com.csod.uat.utils;

import org.openqa.selenium.WebDriver;

/**
 * TestContext is used for dependency injection (DI) via Cucumber's PicoContainer.
 * This class holds the single WebDriver instance for the current scenario, 
 * ensuring it is correctly shared between Hooks and all Step Definitions.
 */
public class TestContext {

    private WebDriver driver;

    public WebDriver getDriver() {
        return driver;
    }

    public void setDriver(WebDriver driver) {
        this.driver = driver;
    }
}
