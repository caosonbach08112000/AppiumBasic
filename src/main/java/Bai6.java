import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.WebElement;
import java.net.URL;
import java.net.MalformedURLException;

public class Bai6 {
    public static void main(String[] args) throws MalformedURLException {

        // Bước 1: Khai báo capabilities
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("emulator-5554");
        options.setPlatformName("Android");
        options.setAppPackage("com.android.settings");
        options.setAppActivity("com.android.settings.Settings");
        options.setNoReset(true);

        // Bước 2: Tạo session
        URL appiumServerUrl = new URL("http://127.0.0.1:4723");
        AndroidDriver driver = new AndroidDriver(appiumServerUrl, options);

        // Bước 3: Auto Scroll cho tới khi tìm thấy
        WebElement target = driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))" +
                        ".scrollIntoView(new UiSelector().text(\"Security\"))"
        ));
        target.click();

        // Bước 4: Đợi 2 giây để nhìn kết quả
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Đã cuộn tới và bấm vào Storage");

        // Bước 5: Đóng session
        driver.quit();
    }
}
