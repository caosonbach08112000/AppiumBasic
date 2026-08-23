package org.example.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SettingsPage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public SettingsPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private final String networkInternetLocator =
            "new UiSelector().text(\"Network & internet\")";

    private final String storageLocator =
            "new UiScrollable(new UiSelector().scrollable(true))" +
                    ".scrollIntoView(new UiSelector().text(\"Storage\"))";

    public void clickNetworkInternet() {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator(networkInternetLocator)));
        element.click();
    }

    public void clickStorage() {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator(storageLocator)));
        element.click();
    }

    public boolean isNetworkInternetDisplayed() {
        WebElement element = driver.findElement(
                AppiumBy.androidUIAutomator(networkInternetLocator));
        return element.isDisplayed();
    }
}