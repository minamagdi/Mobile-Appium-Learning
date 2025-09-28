package org.AppiumTesting.pages.apiDemos;

import io.appium.java_client.android.AndroidDriver;
import org.AppiumTesting.utilities.Actions;

public class BasePage {

    AndroidDriver driver;
    protected Actions actions;

    public BasePage(AndroidDriver driver) {
        this.driver = driver;
        actions = new Actions(driver);
    }
}
