package tests;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.URL;
import java.time.Duration;

public class MerchantAppLaunch {

    public static void main(String[] args) {

        // Call method
        AppiumDriver driver = getAppiumDriver();

        // Optional: just to confirm
        if (driver != null) {
            System.out.println("Driver started successfully");
        }
    }

    public static AppiumDriver getAppiumDriver() {

        AppiumDriver driver = null;

        try {
            // Setup options
            UiAutomator2Options options = new UiAutomator2Options();

            options.setPlatformName("Android");
            options.setAutomationName("UiAutomator2");
            options.setUdid("falrijtck78xrkhe");
            options.setAppPackage("com.abank.aplus_merchant.uat");
            options.setAppActivity("com.jits.mbanking.abank.partner.MainActivity");

            URL appiumServer = new URL("http://127.0.0.1:4723");

            // Create driver
            driver = new AndroidDriver(appiumServer, options);

            // Wait
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

            System.out.println("App launched successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return driver;
    }
}