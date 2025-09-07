import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class Demo extends BaseTest{

    @Test
    public void demo() {

/*
        By preference = AppiumBy.accessibilityId("Preference");
        By preferenceDep = AppiumBy.accessibilityId("3. Preference dependencies");
        By wifiCheckbox = AppiumBy.id("android:id/checkbox");
        By setting = AppiumBy.xpath("//android.widget.TextView[@resource-id=\"android:id/title\" and @text=\"WiFi settings\"]");
        By wifiName =AppiumBy.id("android:id/edit");
        By okBtn = AppiumBy.id("android:id/button1");
*/

        By view = AppiumBy.accessibilityId("Views");
/*
        By expandableList = AppiumBy.accessibilityId("Expandable Lists");
        By customAdaptor = AppiumBy.accessibilityId("1. Custom Adapter");
        By peopleNames = AppiumBy.xpath("//android.widget.TextView[@text=\"People Names\"]");
        By switches = AppiumBy.accessibilityId("Tabs");
        click(preference);
        click(preferenceDep);
        click(wifiCheckbox);
        click(setting);
        sendKey(wifiName, "mina Magdy");
        click(okBtn);
        Thread.sleep(5000);
*/

        click(view);
    }

    public void click(By locator) {
        driver.findElement(locator).click();
    }
}
