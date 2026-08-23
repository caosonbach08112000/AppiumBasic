package org.example;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.example.pages.SettingsPage;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;

public class SettingsTest {

    AndroidDriver driver;
    SettingsPage settingsPage;

    static ExtentReports extent;
    ExtentTest test;

    @BeforeClass
    public void setUpReport() {
        ExtentSparkReporter reporter = new ExtentSparkReporter("test-output/report.html");
        extent = new ExtentReports();
        extent.attachReporter(reporter);
    }

    @BeforeMethod
    public void setUp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("emulator-5554");
        options.setPlatformName("Android");
        options.setAppPackage("com.android.settings");
        options.setAppActivity("com.android.settings.Settings");
        options.setNoReset(true);
        options.amend("appium:forceAppLaunch", true);
        options.amend("appium:shouldTerminateApp", true);

        URL appiumServerUrl = new URL("http://127.0.0.1:4723");
        driver = new AndroidDriver(appiumServerUrl, options);

        settingsPage = new SettingsPage(driver);
    }

    @Test
    public void testClickNetworkInternet() {
        test = extent.createTest("Test click Network & internet");
        try {
            settingsPage.clickNetworkInternet();
            Assert.assertTrue(settingsPage.isNetworkInternetDisplayed());
            test.pass("Click thành công, hiển thị đúng màn hình Network & internet");
        } catch (Exception e) {
            test.fail("Test thất bại: " + e.getMessage());
            throw e;
        }
    }

    @Test
    public void testClickStorage() {
        test = extent.createTest("Test click Storage");
        try {
            settingsPage.clickStorage();
            test.pass("Click vào Storage thành công");
        } catch (Exception e) {
            test.fail("Test thất bại: " + e.getMessage());
            throw e;
        }
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @AfterClass
    public void flushReport() {
        extent.flush();
    }
}