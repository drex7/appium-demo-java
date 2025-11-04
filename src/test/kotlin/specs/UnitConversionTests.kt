package specs

import io.appium.java_client.android.AndroidDriver

class UnitConversionTests {

    val driver: AndroidDriver
    val wait: FluentWait<WebDriver>

    fun setUp() {
        val options = BaseOptions()
        amend("platformName", "Android")
            .amend("appium:automationName", "UiAutomator2")
            .amend("appium:appPackage", "com.yousx.thetoolsapp")
            .amend("appium:udid", "emulator-5554")
            .amend("appium:appWaitActivity", "com.yousx.thetoolsapp.*")
            .amend("appium:ensureWebviewsHavePages", true)
            .amend("appium:nativeWebScreenshot", true)
            .amend("appium:newCommandTimeout", 3600)
            .amend("appium:isHeadless", false)
            .amend("appium:connectHardwareKeyboard", true);

        driver = ThreadLocal<AndroidDriver>()

    }

}