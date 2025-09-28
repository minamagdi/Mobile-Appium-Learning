package org.AppiumTesting.pages.apiDemos.firstActivity;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.AppiumTesting.pages.apiDemos.BasePage;
import org.openqa.selenium.By;

public class APIDemos extends BasePage {
    public APIDemos(AndroidDriver driver) {
        super(driver);
    }
    private final By views = AppiumBy.accessibilityId("Views");
    private final By preference = AppiumBy.accessibilityId("Preference");

    public void clickONPreference() {
        actions.click(preference);
    }

    public void clickOnViews() {
        actions.click(views);
    }
}
