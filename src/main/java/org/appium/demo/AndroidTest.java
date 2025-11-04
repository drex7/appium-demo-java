package org.appium.demo;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class AndroidTest {

    String appUrl = "apps/Tooly_ All-in-One-Toolbox_1.12.apk";
    String appId = "io.appium.android.apis";

    UiAutomator2Options options = new UiAutomator2Options()
            .setUdid(appId)
            .setApp(appUrl);
    AndroidDriver driver = new AndroidDriver(options);

    @BeforeSuite
    public void setUp() {
        DesiredCapabilities desiredCapabilities = new DesiredCapabilities();
        desiredCapabilities.setCapability("platformName", "Android");
        AppiumDriverLocalService service = AppiumDriverLocalService.buildDefaultService();
        service.start();
    }

    @Test
    public void FirstTest() {
        driver.findElement(AppiumBy.accessibilityId("Search")).click();
    }
}
