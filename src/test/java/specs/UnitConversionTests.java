package specs;

// This sample code supports Appium Java client >=9
// https://github.com/appium/java-client
import io.appium.java_client.remote.options.BaseOptions;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import java.net.URL;
import java.net.MalformedURLException;
import java.time.Duration;
import java.util.List;
import java.util.function.Function;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;


public class UnitConversionTests {

    private AndroidDriver driver;

    private FluentWait<WebDriver> wait;

    @BeforeClass
    public void setUp() {
        Capabilities options = new BaseOptions()
                .amend("platformName", "Android")
                .amend("appium:automationName", "UiAutomator2")
                .amend("appium:appPackage", "com.yousx.thetoolsapp")
                .amend("appium:udid", "emulator-5554")
                .amend("appium:appWaitActivity", "com.yousx.thetoolsapp.*")
                .amend("appium:ensureWebviewsHavePages", true)
                .amend("appium:nativeWebScreenshot", true)
                .amend("appium:newCommandTimeout", 3600)
                .amend("appium:isHeadless", false)
                .amend("appium:connectHardwareKeyboard", true);

        driver = new AndroidDriver(this.getUrl(), options);

        wait = getFluentWait(10);
    }
// *AutH3nt!c@t10n
    @Test
    public void sampleTest() {
        
        WebElement screenTitle = driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"Tooly\")"));
        // Verify that the screen title is correct
        assertEquals(screenTitle.getText(), "Tooly");

        WebElement unitConverterCard = driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.LinearLayout\").instance(8)"));
        unitConverterCard.click();

        // Verify that the screen title is correct
//        WebElement unitConverterScreen = driver.findElement(AppiumBy.id("com.yousx.thetoolsapp:id/section_title"));
        WebElement unitConverterScreen = wait.until(new Function<WebDriver, WebElement>() {
            public WebElement apply(WebDriver driver) {
                return driver.findElement(AppiumBy.id("com.yousx.thetoolsapp:id/section_title"));
            }
        });
//        wait.until(ExpectedConditions.visibilityOf(unitConverterScreen));
        assertEquals(unitConverterScreen.getText(), "Unit Converter");
        WebElement energyConverter = driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.LinearLayout\").instance(6)"));
        energyConverter.click();

        WebElement energyConverterScreen = wait.until(new Function<WebDriver, WebElement>() {
            public WebElement apply(WebDriver driver) {
                return driver.findElement(AppiumBy.id("com.yousx.thetoolsapp:id/tool_title"));
            }
        });

//        WebElement energyConverterScreen = driver.findElement(AppiumBy.id("com.yousx.thetoolsapp:id/tool_title"));
        assertEquals(energyConverterScreen.getText(), "Energy");
        WebElement fromUnitDropdown = driver.findElement(AppiumBy.id("com.yousx.thetoolsapp:id/tv_converter_from_unit"));
        wait.until(ExpectedConditions.visibilityOf(fromUnitDropdown));
        fromUnitDropdown.click();

//        WebElement kilojouleOption = driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.LinearLayout\").instance(4)"));
//        kilojouleOption.click();


        wait.until(new Function<WebDriver, WebElement>() {
            public WebElement apply(WebDriver driver) {
                return driver.findElement(AppiumBy.id("com.yousx.thetoolsapp:id/lsy"));
            }
        });
        WebElement kilojouleOption = driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"Kilojoule\")"));
        kilojouleOption.click();

        WebElement el9 = driver.findElement(AppiumBy.id("com.yousx.thetoolsapp:id/five"));
        el9.click();
        WebElement el10 = driver.findElement(AppiumBy.id("com.yousx.thetoolsapp:id/zero"));
        el10.click();
        WebElement el11 = driver.findElement(AppiumBy.id("com.yousx.thetoolsapp:id/five"));
        el11.click();
        WebElement result = driver.findElement(AppiumBy.id("com.yousx.thetoolsapp:id/tv_converter_to_number"));
        Double resultingValue = Double.parseDouble(result.getText());
        System.out.println("Resulting value=======>" + resultingValue );
        assertEquals(resultingValue, 505000.00);

    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }

    private URL getUrl() {
        try {
            return new URL("http://127.0.0.1:4723");
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
        return null;
    }

    private Boolean isDisplayed(By locator, long timeoutInSeconds) {
        try {
            FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver)
                    .withTimeout(Duration.ofSeconds(timeoutInSeconds))
                    .pollingEvery(Duration.ofMillis(5))
                    .ignoreAll(List.of(NoSuchElementException.class));

//            WebDriverWait wait = new WebDriverWaitt(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        } catch (org.openqa.selenium.TimeoutException e) {
            return false;
        }
        return true;
    }

    private FluentWait<WebDriver> getFluentWait(long timeoutInSeconds) {
        FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver)
                .withTimeout(Duration.ofSeconds(timeoutInSeconds))
                .pollingEvery(Duration.ofMillis(5))
                .ignoreAll(List.of(NoSuchElementException.class));

        return wait;
    }
}
