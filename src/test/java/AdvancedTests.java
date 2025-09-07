import com.google.common.collect.ImmutableMap;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;

public class AdvancedTests {

    AndroidDriver driver;
    @BeforeTest
    public void setup() throws URISyntaxException, MalformedURLException {
        UiAutomator2Options uiAutomator2Options = new UiAutomator2Options();
        uiAutomator2Options.setDeviceName("Mina3");
        uiAutomator2Options.setApp("D:\\APPIUM\\Appium_demo\\src\\test\\resources\\ApiDemos-debug.apk");
        driver = new AndroidDriver(new URI("http://127.0.0.1:4723/").toURL(), uiAutomator2Options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
    }

    @Test
    public void appiumBasics() {
        // locators
        By view = AppiumBy.accessibilityId("Views");
        By gallery = AppiumBy.accessibilityId("Gallery");
        By photoOne = AppiumBy.accessibilityId("1. Photos");
        By pictureTwo = AppiumBy.xpath("//android.widget.Gallery[@resource-id=\"io.appium.android.apis:id/gallery\"]/android.widget.ImageView[2]");


        // Actions
        click(view);
        click(gallery);
        click(photoOne);
        swipe(pictureTwo, "right");
        assertElementHasAttributeAndKeyValue(pictureTwo, "focusable", "true");
    }
    @Test
    public void testPressBack() {
        // locators
        By view = AppiumBy.accessibilityId("Views");
        By expandableList = AppiumBy.accessibilityId("Expandable Lists");
        By dragDropBtn = AppiumBy.accessibilityId("Drag and Drop");
        By circle = AppiumBy.xpath
                ("//android.view.View[@resource-id=\"io.appium.android.apis:id/drag_dot_3\"]");
        By droppedMsg = AppiumBy.id("io.appium.android.apis:id/drag_result_text");
        // Actions
        click(view);
        click(expandableList);
        pressBackBtn();
        click(dragDropBtn);
        dragDrop(circle, 628, 1038);
        assertElementHasAttributeAndKeyValue(droppedMsg, "text", "Dropped!");
    }
    public void swipe(By element, String direction) {
        ((JavascriptExecutor) driver).executeScript("mobile: swipeGesture", ImmutableMap.of(
                "elementId", ((RemoteWebElement) driver.findElement(element)).getId(),
                "direction", direction,
                "percent", 0.01
        ));
    }
    public void dragDrop(By element, int endX, int endY) {
        ((JavascriptExecutor) driver).executeScript("mobile: dragGesture", ImmutableMap.of(
                "elementId", ((RemoteWebElement) driver.findElement(element)).getId(),
                "endX", endX,
                "endY", endY
        ));
    }
    public void scrollToElement(String direction) {
        Boolean canScrollMore;
        do {
        canScrollMore = (Boolean) ((JavascriptExecutor) driver).executeScript("mobile: scrollGesture", ImmutableMap.of(
                "left", 100, "top", 100, "width", 200, "height", 2500,
                "direction", direction,
                "percent", 3
        ));
        } while (canScrollMore);
    }
    public void click(By locator) {
        driver.findElement(locator).click();
    }
    public void pressBackBtn() {
        driver.pressKey(new KeyEvent(AndroidKey.BACK));
    }
    public void assertElementHasAttributeAndKeyValue(By locator, String attribute, String value) {
        Assert.assertEquals(driver.findElement(locator).getAttribute(attribute), value);
    }
    @BeforeTest
    public void tearsDown() throws InterruptedException {
        Thread.sleep(3000);
    }
}
