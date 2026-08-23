package org.example;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Files;
import java.util.List;

public class Bai8 {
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

        // Bước 3: Kiểm tra element có tồn tại hay không bằng findElements()
        List<WebElement> emergencyInfoList = driver.findElements(
                AppiumBy.androidUIAutomator("new UiSelector().textContains(\"Emergency information\")")
        );

        if (!emergencyInfoList.isEmpty()) {
            // Nếu tìm thấy (danh sách không rỗng) -> click vào phần tử đầu tiên
            emergencyInfoList.get(0).click();
            System.out.println("Tìm thấy và đã click");
        } else {
            // Nếu không tìm thấy (danh sách rỗng)
            System.out.println("Không tìm thấy, bỏ qua");
        }

        // Bước 4: Chụp screenshot lưu vào Desktop
        try {
            File screenshot = driver.getScreenshotAs(OutputType.FILE);
            File destFile = new File("C:\\Users\\admin\\Desktop\\bai8_screenshot.png");
            Files.copy(screenshot.toPath(), destFile.toPath());
            System.out.println("Đã lưu screenshot tại: " + destFile.getPath());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Bước 5: Đóng session
        driver.quit();
    }
}
