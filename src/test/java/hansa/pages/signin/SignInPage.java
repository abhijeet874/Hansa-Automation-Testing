package hansa.pages.signin;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import hansa.utils.ConfigReader;
import hansa.utils.InputDelay;
import hansa.utils.TourGuard;

public class SignInPage {

    private static final String LOGIN_PATH = "/login";
    private static final String AGENTS_PATH = "/agents";

    private static final By EMAIL_FIELD = By.xpath("//input[@type='email']");
    private static final By PASSWORD_FIELD = By.xpath("//input[@type='password']");
    private static final By LOGIN_BTN = By.xpath("//button[@id='login-login-btn']");
    private static final By HANSA_AGENT_CARD = By.xpath("//button[contains(., 'Hansa') and contains(., 'AI Recruitment Agent')]");
    private static final By DASHBOARD_NAV_LINK = By.xpath("//a[@href='/hansa/dashboard']");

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
        visible(EMAIL_FIELD).sendKeys(email);
        InputDelay.pause();
    }

    public void enterPassword(String password) {
        visible(PASSWORD_FIELD).sendKeys(password);
        InputDelay.pause();
    }

    public void clickLogin() {
        WebElement loginBtn = visible(LOGIN_BTN);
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

    public void waitForAgentsPage() {
        wait.until(ExpectedConditions.urlContains(AGENTS_PATH));
        visible(HANSA_AGENT_CARD);
    }

    public void clickHansaAgent() {
        clickWithFallback(HANSA_AGENT_CARD);
    }

    public void waitForHansaDashboard() {
        visible(DASHBOARD_NAV_LINK);
    }

    private void clickWithFallback(By locator) {
        TourGuard.skipIfPresent(driver);
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
        try {
            element.click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
        InputDelay.pause();
    }

    private WebElement visible(By locator) {
        TourGuard.skipIfPresent(driver);
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
}
