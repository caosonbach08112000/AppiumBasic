import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.URL;
import java.net.MalformedURLException;
import java.time.Duration;

public class Bai7 {
    public static void main(String[] args) throws MalformedURLException {

        // Bước 1: Khai báo capabilities
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("emulator-5554");
        options.setPlatformName("Android");
        options.setAppPackage("com.android.settings");
        options.setAppActivity("com.android.settings.Settings");
        options.setNoReset(true);
        options.amend("appium:forceAppLaunch", true);
        options.amend("appium:shouldTerminateApp", true);

        // Bước 2: Tạo session
        URL appiumServerUrl = new URL("http://127.0.0.1:4723");
        AndroidDriver driver = new AndroidDriver(appiumServerUrl, options);

        // Bước 3: Auto Scroll cho tới khi tìm thấy
        WebElement target = driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))" +
                        ".scrollIntoView(new UiSelector().text(\"Storage\"))"
        ));
        target.click();

        // Bước 4:
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement storage = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true))" +
                        ".scrollIntoView(new UiSelector().text(\"Storage\"))")
        ));
        storage.click();

        System.out.println("Đã vào Storage bằng Explicit Wait");

        // Bước 5: Đóng session
        driver.quit();
    }
}