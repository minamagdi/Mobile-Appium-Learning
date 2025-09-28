package tests;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import org.AppiumTesting.pages.apiDemos.firstActivity.APIDemos;
import org.AppiumTesting.pages.apiDemos.firstActivity.preference.PreferencePage;
import org.AppiumTesting.pages.apiDemos.firstActivity.preference.preferenceDependances.PreferenceDependencies;
import org.AppiumTesting.pages.apiDemos.firstActivity.views.ViewPage;
import org.AppiumTesting.pages.apiDemos.firstActivity.views.dragAndDrop.DragAndDropPage;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.*;
import utils.ConfigManager;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;

public class BaseTest {
    protected AndroidDriver driver;
    private final AppiumDriverLocalService appiumService;
    protected APIDemos apiDemos;
    protected PreferencePage preferencePage;
    protected PreferenceDependencies preferenceDependencies;
    protected ViewPage viewPage;
    protected DragAndDropPage dragAndDropPage;
    WebDriverWait wait;
    private final Logger logger = LoggerFactory.getLogger(BaseTest.class);

    public BaseTest() {
        ConfigManager.initialize();
        this.appiumService = new AppiumServiceBuilder()
                .withAppiumJS(new File(ConfigManager.getProperty("appium.js.path")))
                .withIPAddress(ConfigManager.getProperty("ip.address"))
                .usingPort(Integer.parseInt(ConfigManager.getProperty("port.number"))).build();
    }
    @BeforeClass
    public void initAppiumServer() {
        if(appiumService.isRunning()){
            logger.info("Appium server is already running");
        }else {
            appiumService.start();
        }
    }

    @BeforeMethod
    public void startDriver()  throws URISyntaxException, MalformedURLException{
        createDriver();
        createObject();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterMethod
    public void closeDriver() {
        driver.quit();
    }
    @AfterClass
    public void closeAppiumServer() {
        appiumService.stop();
    }

    private void createDriver() throws URISyntaxException, MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName(ConfigManager.getProperty("device.name"));
        options.setApp(ConfigManager.getProperty("app.path"));
        driver = new AndroidDriver(new URI(ConfigManager.getProperty("appium.url")).toURL(), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
    }

    public void createObject() {
        this.apiDemos = new APIDemos(driver);
        this.preferencePage = new PreferencePage(driver);
        this.preferenceDependencies = new PreferenceDependencies(driver);
        this.viewPage = new ViewPage(driver);
        this.dragAndDropPage = new DragAndDropPage(driver);
    }
}
