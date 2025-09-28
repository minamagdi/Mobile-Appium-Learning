package tests.apiDemosTest;
import org.testng.annotations.Test;
import tests.BaseTest;
import tests.apiDemosTest.testDataModule.WifiTestData;
import utils.ConfigManager;
import utils.JsonUtils;

public class APIDemosTest extends BaseTest {
    private final WifiTestData wifiTestData;

    public APIDemosTest() {
        wifiTestData = JsonUtils.getTestData(ConfigManager.getProperty("wifi.testData"), WifiTestData.class);
    }

    @Test
    public void wifiTest() throws InterruptedException {
        apiDemos.clickONPreference();
        preferencePage.clickOnPreferenceDependencies();
        preferenceDependencies.clickOnWifiCheckbox();
        preferenceDependencies.clickOnSetting();
        preferenceDependencies.sendKeyToWifiName(wifiTestData.personalWifiName());
        preferenceDependencies.clickOnOkBtn();
    }

    @Test
    public void companyWifiTest() throws InterruptedException {
        apiDemos.clickONPreference();
        preferencePage.clickOnPreferenceDependencies();
        preferenceDependencies.clickOnWifiCheckbox();
        preferenceDependencies.clickOnSetting();
        preferenceDependencies.sendKeyToWifiName(wifiTestData.companyWifiName().secondaryWifiName());
        preferenceDependencies.clickOnOkBtn();
    }

    @Test
    public void dragAndDropTest() throws InterruptedException {
        apiDemos.clickOnViews();
        viewPage.clickOnDragDropBtn();
        dragAndDropPage.dragFirstDotToSecondDot();
        Thread.sleep(2000);
    }
}
