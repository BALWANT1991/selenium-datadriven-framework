package com.balwantsingh.automation.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private static final Logger log = LogManager.getLogger(LoginPage.class);

    private final By usernameInput = By.id("username");
    private final By passwordInput = By.id("password");
    private final By loginButton   = By.xpath("//button[@type='submit']");
    private final By logoutButton = By.xpath("//a[@class='button secondary radius']");
    private final By errorBanner   = By.xpath("//div[@class='flash error']");

    public LoginPage(WebDriver driver, int explicitWaitSeconds) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWaitSeconds));
    }

    public LoginPage enterUsername(String username) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameInput)).clear();
        driver.findElement(usernameInput).sendKeys(username);
        log.info("Entered username: {}", username);
        return this;
    }

    public LoginPage enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput)).clear();
        driver.findElement(passwordInput).sendKeys(password);
        log.info("Entered password: ******");
        return this;
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
        log.info("Clicked Login button");
    }

    public void clickOnLogoutButton() {
        driver.findElement(logoutButton).click();
        log.info("Clicked Logout button");
    }

    public String getErrorMessage() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(errorBanner)).getText();
        } catch (TimeoutException e) {
            return null;
        }
    }
}