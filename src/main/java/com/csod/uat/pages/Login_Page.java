package com.csod.uat.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login_Page {

    private WebDriver driver;

    public Login_Page(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this); // uses the driver from BaseTest
    }

    // existing locators - unchanged
    @FindBy(xpath = "//input[@id='userNameBox']")
    private WebElement usernameInput;

    @FindBy(xpath = "//input[@id='passWordBox']")
    private WebElement passwordInput;

    @FindBy(xpath = "//a[@data-tag='submit']")
    private WebElement loginButton;

    // login method
    public void loginAsLearner(String username, String password) {
        usernameInput.clear();
        usernameInput.sendKeys(username);
        passwordInput.clear();
        passwordInput.sendKeys(password);
        loginButton.click();
    }

    // you can still call driver.getTitle() directly from stepdef for validation
}
