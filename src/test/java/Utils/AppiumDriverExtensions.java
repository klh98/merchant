package Utils;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.WebElement;

import java.net.URL;
import java.time.Duration;

public class AppiumDriverExtensions {

    public static AppiumDriver getAppiumDriver() {

        AppiumDriver driver = null; // ✅ declare outside try

        try {
            // Setup options
            UiAutomator2Options options = new UiAutomator2Options();

            options.setPlatformName("Android");
            options.setAutomationName("UiAutomator2");
            options.setUdid("falrijtck78xrkhe");
            options.setAppPackage("com.abank.aplus_merchant.uat");
            options.setAppActivity("com.jits.mbanking.abank.partner.MainActivity");

            options.setNoReset(true);    // 👈 IMPORTANT FIX
            options.setFullReset(false);

            Thread.sleep(5000);

            URL appiumServer = new URL("http://127.0.0.1:4723");

            // ✅ Create driver
            driver = new AndroidDriver(appiumServer, options);

            // Wait
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

            // Example action (optional — better remove in framework)
//            WebElement loginLabel = driver.findElement(AppiumBy.accessibilityId("Login"));
//            loginLabel.click();

            System.out.println("Success");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return driver; // ✅ now valid
    }
}