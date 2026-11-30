package hansa.pages.signin;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import hansa.utils.ConfigReader;
import hansa.utils.InputDelay;

public class SignInPage {

    private static final String LOGIN_PATH = "/login";

    private final WebDriver driver;
    private final WebDriverWait wait;

    public SignInPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void open() {
        driver.get(ConfigReader.loadConfig().getProperty("app.baseUrl") + LOGIN_PATH);
        InputDelay.pause();
    }

    public void enterEmail(String email) {
        WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='email']")));
        emailField.sendKeys(email);
        InputDelay.pause();
    }

    public void enterPassword(String password) {
        WebElement passwdField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='password']")));
        passwdField.sendKeys(password);
        InputDelay.pause();
    }

    public void clickLogin() {
        WebElement loginBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@id='login-login-btn']")));
        wait.until(ExpectedConditions.elementToBeClickable(loginBtn));
        loginBtn.click();
        InputDelay.pause();
    }

    public void login(String email, String password) {
        open();
        enterEmail(email);
        enterPassword(password);
        clickLogin();
    }
}
