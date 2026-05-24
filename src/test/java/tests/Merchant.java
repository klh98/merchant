package tests;

import Utils.AppiumDriverExtensions;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Merchant {

    private AppiumDriver appiumDriver;

    @BeforeClass
    public void setUp() {

        appiumDriver = AppiumDriverExtensions.getAppiumDriver();

        System.out.println("App launched successfully");
    }

    @Test(priority = 1)
    public void Refund() {

        WebElement viewAllBtn = appiumDriver.findElement(
                AppiumBy.accessibilityId("View all")
        );
        viewAllBtn.click();

        WebElement dateFilterBtn = appiumDriver.findElement(
                AppiumBy.className("android.widget.ImageView")
        );
        dateFilterBtn.click();

        WebElement closeBtn = appiumDriver.findElement(
                AppiumBy.className("android.view.View")
        );
        closeBtn.click();

        WebElement backBtn = appiumDriver.findElement(
                AppiumBy.accessibilityId("Back")
        );
        backBtn.click();
    }

    @Test(priority = 2)
    public void Settlement() {

        WebElement settlementBtn = appiumDriver.findElement(
                AppiumBy.xpath("(//android.widget.ImageView)[14]")
        );
        settlementBtn.click();
    }
}