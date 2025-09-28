package org.AppiumTesting.pages.apiDemos.firstActivity.views.dragAndDrop;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.AppiumTesting.pages.apiDemos.BasePage;
import org.openqa.selenium.By;

public class DragAndDropPage extends BasePage {
    By firstDot = AppiumBy.xpath
            ("//android.view.View[@resource-id=\"io.appium.android.apis:id/drag_dot_3\"]");
    public DragAndDropPage(AndroidDriver driver) {
        super(driver);
    }

    public void dragFirstDotToSecondDot() {
        actions.dragDrop(firstDot, 628, 1038);
    }
}
