package tests;

import Utils.AppiumDriverExtensions;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebElement;


public class Login {

    public static void main(String[] args)
    {
        //Launch the target app
        AppiumDriver appiumDriver = AppiumDriverExtensions.getAppiumDriver();

        WebElement allowBtn = appiumDriver.findElement(
                AppiumBy.xpath("//android.widget.Button[@resource-id=\"com.android.permissioncontroller:id/permission_allow_button\"]")
        );
        allowBtn.click();

        //input username
        WebElement userNameContainer = appiumDriver.findElement(
                AppiumBy.accessibilityId("User Name")
        );
        userNameContainer.click();

//        Thread.sleep(1000); // temporary wait (replace later with WebDriverWait)

        WebElement userNameInput = appiumDriver.findElement(
                AppiumBy.xpath("//android.widget.EditText")
        );

        userNameInput.clear();
        userNameInput.sendKeys("MA0000330");

        //Click on the login btn
        WebElement loginLabel = appiumDriver.findElement(AppiumBy.accessibilityId("Login"));
        loginLabel.click();

        // enter password field



        //back key
//        WebElement backKey = appiumDriver.findElement(
//                AppiumBy.xpath("//android.widget.ImageView")
//        );
//        backKey.click();

        //settlement
//        WebElement settlement = appiumDriver.findElement(
//                AppiumBy.accessibilityId("Settlement")
//        );
//        settlement.click();
    }
}
