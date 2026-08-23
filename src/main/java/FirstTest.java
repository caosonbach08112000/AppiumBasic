import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import java.net.URL;
import java.net.MalformedURLException;

public class FirstTest {
    public static void main(String[] args) throws MalformedURLException {

        // Bước 1: Khai báo "capabilities" - tức là thông tin về thiết bị/app cần test
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("emulator-5554");   // tên emulator (xem bằng lệnh: adb devices)
        options.setPlatformName("Android");
        options.setAppPackage("com.android.settings"); // package name của app Calculator
        options.setAppActivity("com.android.settings.Settings"); // màn hình chính của app

        // Bước 2: Kết nối tới Appium Server (đang chạy ở localhost port 4723)
        URL appiumServerUrl = new URL("http://127.0.0.1:4723");
        AndroidDriver driver = new AndroidDriver(appiumServerUrl, options);

        // Bước 3: In ra thông báo khi mở app thành công
        System.out.println("Mở app thành công!");

        // Bước 4: Đợi 5 giây để bạn nhìn thấy app trên emulator
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Bước 5: Đóng session (tắt kết nối)
        driver.quit();
    }
}