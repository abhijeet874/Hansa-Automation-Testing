package hansa.pages.signup;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SignUpPage {

    private static final String SIGNUP_URL = "https://brahmaa-stage-app.web.app/signup";

    private static final By NAME_FIELD = By.xpath("//input[@placeholder='Enter Name']");
    private static final By EMAIL_FIELD = By.xpath("//input[@type='email' and @placeholder='Enter Your Work Email']");
    private static final By COUNTRY_CODE_SELECT = By.xpath("//select");
    private static final By PHONE_FIELD = By.xpath("//input[@placeholder='Enter Phone Number']");
    private static final By SUBMIT_BTN = By.xpath("//button[@id='signup-submit-btn']");
    private static final By LOGIN_LINK = By.xpath("//a[@href='/login']");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public SignUpPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void open() {
        driver.get(SIGNUP_URL);
    }

    public void enterName(String name) {
        visible(NAME_FIELD).sendKeys(name);
    }

    public void enterEmail(String email) {
        visible(EMAIL_FIELD).sendKeys(email);
    }

    public void selectCountryCode(String visibleText) {
        new Select(visible(COUNTRY_CODE_SELECT)).selectByVisibleText(visibleText);
    }

    public void enterPhone(String phone) {
        visible(PHONE_FIELD).sendKeys(phone);
    }

    public boolean isSubmitEnabled() {
        return visible(SUBMIT_BTN).isEnabled();
    }

    public void clickSubmit() {
        WebElement submitBtn = wait.until(ExpectedConditions.elementToBeClickable(SUBMIT_BTN));
        submitBtn.click();
    }

    public void clickLoginLink() {
        visible(LOGIN_LINK).click();
    }

    private WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
}