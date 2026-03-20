package com.balwantsingh.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    private final WebDriver driver;
    private final By profileMenu = By.xpath("//a[@class='button secondary radius']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isLoaded() {
        return !driver.findElements(profileMenu).isEmpty();
    }
}