import com.google.common.collect.ImmutableMap;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.Test;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;


public class Basics {

    AndroidDriver driver;

    @Test
    public void appiumBasics() throws URISyntaxException, MalformedURLException, InterruptedException {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("Mina3");
        options.setApp("D:\\APPIUM\\Appium_demo\\src\\test\\resources\\ApiDemos-debug.apk");
        driver = new AndroidDriver(new URI("http://127.0.0.1:4723/").toURL(), options);

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        By preference = AppiumBy.accessibilityId("Preference");
        By preferenceDep = AppiumBy.accessibilityId("3. Preference dependencies");
        By wifiCheckbox = AppiumBy.id("android:id/checkbox");
        By setting = AppiumBy.xpath("//android.widget.TextView[@resource-id=\"android:id/title\" and @text=\"WiFi settings\"]");
        By wifiName =AppiumBy.id("android:id/edit");
        By okBtn = AppiumBy.id("android:id/button1");

        By view = AppiumBy.accessibilityId("Views");
        By expandableList = AppiumBy.accessibilityId("Expandable Lists");
        By customAdaptor = AppiumBy.accessibilityId("1. Custom Adapter");
        By peopleNames = AppiumBy.xpath("//android.widget.TextView[@text=\"People Names\"]");
        By switches = AppiumBy.accessibilityId("Tabs");

//        click(preference);
//        click(preferenceDep);
//        click(wifiCheckbox);
//        click(setting);
//        sendKey(wifiName, "mina Magdy");
//        click(okBtn);
//        Thread.sleep(5000);
        click(view);
        canScrollMore("down");
//        click(expandableList);
//        click(customAdaptor);
//        longClick(peopleNames);
        canScrollMore("down");
        Thread.sleep(3000);

        AppiumDriverLocalService appiumService = new AppiumServiceBuilder().withAppiumJS(new File("C:\\Users\\Asus\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js")).withIPAddress("127.0.0.1").usingPort(4723).build();
        appiumService.start();

        UiAutomator2Options option = new UiAutomator2Options();
        option.setDeviceName("Mina3");
        option.setApp("D:\\APPIUM\\Appium_demo\\src\\test\\resources\\ApiDemos-debug.apk");
        driver = new AndroidDriver(new URI("http://127.0.0.1:4723/").toURL(), option);

        driver.quit();
        appiumService.stop();
        /*
         * open appium server
         * initiate driver
         * run test
         * close driver
         * close server
         * */

    }

    public void click(By locator) {
        driver.findElement(locator).click();
    }

    public void sendKey(By locator, String txt) {
        driver.findElement(locator).sendKeys(txt);
    }
    public void longClick(By element) {
        ((JavascriptExecutor) driver).executeScript("mobile: longClickGesture", ImmutableMap.of(
                "elementId", ((RemoteWebElement) driver.findElement(element)).getId()
        ));
    }
    public void canScrollMore(String direction) {
        boolean canScrollMore = (Boolean) ((JavascriptExecutor) driver).executeScript("mobile: scrollGesture", ImmutableMap.of(
                "left", 100, "top", 100, "width", 200, "height", 2500,
                "direction", "down",
                "percent", 3.0
        ));

    }
    /**
     * The method scrolls the element to the specific direction.
     *
     * @param element the element to be scrolled
     * @param direction the direction to be scrolled, it should be either "up" or "down"
     */
//    public void canScrollMore(By element, String direction) {
//         ((JavascriptExecutor) driver).executeScript("mobile: scrollGesture", ImmutableMap.of(
//                 "elementId", ((RemoteWebElement) driver.findElement(element)).getId(),
//                "left", 100, "top", 100, "width", 200, "height", 200,
//                "direction", direction,
//                "percent", .3
//        ));
//    }
}
