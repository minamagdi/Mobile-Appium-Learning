import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;

public class BaseTest {
    protected AndroidDriver driver;
    private final AppiumDriverLocalService appiumService;
    WebDriverWait wait;

    public BaseTest() {
        this.appiumService = new AppiumServiceBuilder()
                .withAppiumJS(new File("C:\\Users\\Asus\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js"))
                .withIPAddress("127.0.0.1").usingPort(4723).build();
    }
    @BeforeClass
    public void initAppiumServer() {
        appiumService.start();
    }

    @BeforeMethod
    public void startDriver()  throws URISyntaxException, MalformedURLException{
        this.createDriver();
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
        options.setDeviceName("Mina3");
        options.setApp("D:\\APPIUM\\Appium_demo\\src\\test\\resources\\ApiDemos-debug.apk");
        driver = new AndroidDriver(new URI("http://127.0.0.1:4723/").toURL(), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
    }
}
