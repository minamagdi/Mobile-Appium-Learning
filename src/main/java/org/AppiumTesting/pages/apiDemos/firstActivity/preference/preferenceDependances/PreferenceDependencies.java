package org.AppiumTesting.pages.apiDemos.firstActivity.preference.preferenceDependances;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.AppiumTesting.pages.apiDemos.BasePage;
import org.openqa.selenium.By;

public class PreferenceDependencies extends BasePage {

    public PreferenceDependencies(AndroidDriver driver) {
        super(driver);
    }
    private final By wifiCheckbox = AppiumBy.id("android:id/checkbox");
    private final By setting = AppiumBy.xpath("//android.widget.TextView[@resource-id=\"android:id/title\" and @text=\"WiFi settings\"]");
    private final By wifiName =AppiumBy.id("android:id/edit");
    private final By okBtn = AppiumBy.id("android:id/button1");


    public void clickOnWifiCheckbox() {
        actions.click(wifiCheckbox);
    }
    public void clickOnSetting() {
        actions.click(setting);
    }
    public void sendKeyToWifiName(String name) {
        actions.sendTextToElement(wifiName, name);
    }
    public void clickOnOkBtn() {
        actions.click(okBtn);
    }

}
