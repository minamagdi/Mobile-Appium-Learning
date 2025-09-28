package org.AppiumTesting.utilities;

import com.google.common.collect.ImmutableMap;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Actions {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    public Actions(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public void click(By locator) {
        driver.findElement(locator).click();
    }
    public void pressBackBtn() {
        driver.pressKey(new KeyEvent(AndroidKey.BACK));
    }

    public void sendTextToElement(By locator, String txt) {
        driver.findElement(locator).sendKeys(txt);
    }

    public void longClick(By element) {
        ((JavascriptExecutor) driver).executeScript("mobile: longClickGesture", ImmutableMap.of(
                "elementId", ((RemoteWebElement) driver.findElement(element)).getId()
        ));
    }

    public void dragDrop(By element, int endX, int endY) {
        ((JavascriptExecutor) driver).executeScript("mobile: dragGesture", ImmutableMap.of(
                "elementId", ((RemoteWebElement) driver.findElement(element)).getId(),
                "endX", endX,
                "endY", endY
        ));
    }
}
