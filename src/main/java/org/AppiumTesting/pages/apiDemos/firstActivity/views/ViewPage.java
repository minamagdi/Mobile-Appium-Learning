package org.AppiumTesting.pages.apiDemos.firstActivity.views;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.AppiumTesting.pages.apiDemos.BasePage;
import org.openqa.selenium.By;

public class ViewPage extends BasePage {
    public ViewPage(AndroidDriver driver) {
        super(driver);
    }

    private final By dragDropBtn = AppiumBy.accessibilityId("Drag and Drop");


    public void clickOnDragDropBtn() {
        actions.click(dragDropBtn);
    }

}
