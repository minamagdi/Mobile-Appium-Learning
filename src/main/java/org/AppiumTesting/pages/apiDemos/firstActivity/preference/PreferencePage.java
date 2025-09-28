package org.AppiumTesting.pages.apiDemos.firstActivity.preference;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.AppiumTesting.pages.apiDemos.BasePage;
import org.openqa.selenium.By;

public class PreferencePage extends BasePage {
    public PreferencePage(AndroidDriver driver) {
        super(driver);
    }
    private final By preferenceDep = AppiumBy.accessibilityId("3. Preference dependencies");

    public void clickOnPreferenceDependencies() {
        actions.click(preferenceDep);
    }
}
