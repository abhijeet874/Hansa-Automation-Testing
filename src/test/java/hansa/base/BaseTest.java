package hansa.base;

import java.time.Duration;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import hansa.utils.InputDelay;

public class BaseTest {

    protected WebDriver driver;
    protected WebDriverWait wait;

    @BeforeClass
    public void openBrowser() {

        Logger.getLogger("org.openqa.selenium").setLevel(Level.OFF);

        ChromeOptions siptu = new ChromeOptions();
        siptu.addArguments("--no-sandbox");
        driver = new ChromeDriver(siptu);
        driver.manage().window().maximize();
        InputDelay.pause();

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterClass
    public void closeBrowser() {
        InputDelay.pause();
        driver.quit();
    }
}
