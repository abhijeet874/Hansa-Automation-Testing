package hansa.pages.signup;

import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import hansa.utils.ConfigReader;
import hansa.utils.InputDelay;
import hansa.utils.TourGuard;

public class SignUpPage {

    private static final String SIGNUP_PATH = "/signup";
    private static final String DASHBOARD_PATH = "/hansa/dashboard";
    private static final long INTRO_TIMEOUT_SECONDS = 5;

    private static final By NAME_FIELD = By.xpath("//input[@placeholder='Enter Name']");
    private static final By EMAIL_FIELD = By.xpath("//input[@type='email' and @placeholder='Enter Your Work Email']");
    private static final By COUNTRY_CODE_SELECT = By.xpath("//select");
    private static final By PHONE_FIELD = By.xpath("//input[@placeholder='Enter Phone Number']");
    private static final By SUBMIT_BTN = By.xpath("//button[@id='signup-submit-btn']");
    private static final By LOGIN_LINK = By.xpath("//a[@href='/login']");
    private static final By VERIFY_CONTINUE_BTN = By.xpath("//button[@id='otp-verification-verify-&-continue-btn']");
    private static final By PASSWORD_INPUT = By.xpath("//input[@data-test-id='create-password-create-password-input']");
    private static final By CONFIRM_PASSWORD_INPUT = By.xpath("//input[@data-test-id='create-password-confirm-password-input']");
    private static final By CREATE_PASSWORD_CONTINUE_BTN = By.xpath("//button[@data-test-id='create-password-continue-btn']");

    private static final By ONBOARDING_START_BTN = By.xpath("//button[@id='onboarding-start-btn']");
    private static final By COMPANY_NAME_INPUT = By.xpath("//input[@placeholder='Enter company name']");
    private static final By COMPANY_DESCRIPTION_TEXTAREA = By.xpath("//textarea[@placeholder='Tell us about your company']");
    private static final By WEBSITE_INPUT = By.xpath("//input[@placeholder='Website URL (optional)']");
    private static final By LINKEDIN_INPUT = By.xpath("//input[@placeholder='LinkedIn URL (optional)']");
    private static final By TEAM_SIZE_COMBOBOX = By.xpath("(//button[@role='combobox'])[1]");
    private static final By HIRING_COUNT_INPUT = By.xpath("//input[@placeholder='Enter no. of hiring']");
    private static final By HIRING_PERIOD_COMBOBOX = By.xpath("(//button[@role='combobox'])[2]");
    private static final By NONE_MANUAL_TOOL_BTN = By.xpath("//button[normalize-space()='None/Manual']");
    private static final By ONBOARDING_NEXT_OR_SUBMIT_BTN = By.xpath("//button[@id='onboading-next-and-submit-btn']");

    private static final By HANSA_AGENT_CARD = By.xpath("//button[contains(., 'Hansa') and contains(., 'AI Recruitment Agent')]");
    private static final By GET_STARTED_BTN = By.xpath("//button[normalize-space()='Get Started']");
    private static final By START_FREE_TRIAL_BTN = By.xpath("//button[normalize-space()='Start Free Trial']");
    private static final By OTHERS_MENU = By.id("tour-nav-others");
    private static final By CONNECTORS_MENU_ITEM = By.xpath("//*[normalize-space(text())='Connectors']");
    private static final By PLIVO_ADD_ACCOUNT_CARD = By.xpath("//button[contains(., 'Plivo') and contains(., 'Add Account')]");
    private static final By CONNECT_YOUR_ACCOUNT_BTN = By.xpath("//button[contains(., 'Connect Your Account')]");
    private static final By PLIVO_AUTH_ID_FIELD = By.xpath("//input[@placeholder='Enter Auth ID']");
    private static final By PLIVO_AUTH_TOKEN_FIELD = By.xpath("//input[@placeholder='Enter Auth Token']");
    private static final By CONNECT_ACCOUNT_BTN = By.xpath("//button[normalize-space()='Connect Account']");
    private static final By FIRST_NUMBER_CHECKBOX = By.xpath("(//*[@role='checkbox'] | //input[@type='checkbox'])[1]");
    private static final By ADD_NUMBERS_BTN = By.xpath("//button[normalize-space()='Add Numbers']");
    private static final By PLIVO_ACTIVE_ROW = By.xpath("//tr[contains(., 'Plivo') and contains(., 'Active')]");

    private static final By INTRO_SKIP_BTN = By.xpath("//button[normalize-space()='Skip']");
    private static final By DASHBOARD_NAV_LINK = By.xpath("//a[@href='/hansa/dashboard']");
    private static final By JOBS_NAV_LINK = By.xpath("//a[@href='/hansa/jobs']");
    private static final By INTERVIEWS_NAV_LINK = By.xpath("//a[@href='/hansa/interviews']");
    private static final By TASKS_NAV_LINK = By.xpath("//a[@href='/hansa/tasks']");
    private static final By FREE_TRIAL_BANNER = By.xpath("//*[contains(., 'free trial')]");
    private static final By ONBOARDING_PROGRESS = By.xpath("//*[normalize-space()='Onboarding Progress']");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public SignUpPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void open() {
        driver.get(ConfigReader.loadConfig().getProperty("app.baseUrl") + SIGNUP_PATH);
        InputDelay.pause();
    }

    public void enterName(String name) {
        visible(NAME_FIELD).sendKeys(name);
        InputDelay.pause();
    }

    public void enterEmail(String email) {
        visible(EMAIL_FIELD).sendKeys(email);
        InputDelay.pause();
    }

    public void selectCountryCode(String visibleText) {
        new Select(visible(COUNTRY_CODE_SELECT)).selectByVisibleText(visibleText);
        InputDelay.pause();
    }

    public void enterPhone(String phone) {
        visible(PHONE_FIELD).sendKeys(phone);
        InputDelay.pause();
    }

    public boolean isSubmitEnabled() {
        return visible(SUBMIT_BTN).isEnabled();
    }

    public void clickSubmit() {
        WebElement submitBtn = wait.until(ExpectedConditions.elementToBeClickable(SUBMIT_BTN));
        submitBtn.click();
        InputDelay.pause();
    }

    public void clickVerifyAndContinue() {
        WebElement verifyBtn = wait.until(ExpectedConditions.elementToBeClickable(VERIFY_CONTINUE_BTN));
        verifyBtn.click();
        InputDelay.pause();
    }

    public void enterPassword(String password) {
        visible(PASSWORD_INPUT).sendKeys(password);
        InputDelay.pause();
    }

    public void enterConfirmPassword(String password) {
        visible(CONFIRM_PASSWORD_INPUT).sendKeys(password);
        InputDelay.pause();
    }

    public void clickCreatePasswordContinue() {
        WebElement continueBtn = wait.until(ExpectedConditions.elementToBeClickable(CREATE_PASSWORD_CONTINUE_BTN));
        continueBtn.click();
        InputDelay.pause();
    }

    public void startOnboarding() {
        visible(ONBOARDING_START_BTN).click();
        InputDelay.pause();
    }

    public void enterCompanyName(String name) {
        visible(COMPANY_NAME_INPUT).sendKeys(name);
        InputDelay.pause();
    }

    public void enterCompanyDescription(String description) {
        visible(COMPANY_DESCRIPTION_TEXTAREA).sendKeys(description);
        InputDelay.pause();
    }

    public void enterWebsite(String website) {
        visible(WEBSITE_INPUT).sendKeys(website);
        InputDelay.pause();
    }

    public void enterLinkedin(String linkedin) {
        visible(LINKEDIN_INPUT).sendKeys(linkedin);
        InputDelay.pause();
    }

    public void selectTeamSize(String optionText) {
        selectFromDropdown(TEAM_SIZE_COMBOBOX, optionText);
    }

    public void enterHiringCount(String count) {
        visible(HIRING_COUNT_INPUT).sendKeys(count);
        InputDelay.pause();
    }

    public void selectHiringPeriod(String optionText) {
        selectFromDropdown(HIRING_PERIOD_COMBOBOX, optionText);
    }

    public void selectHiringTool(String toolName) {
        visible(By.xpath("//button[normalize-space()='" + toolName + "']")).click();
        InputDelay.pause();
    }

    public void clickOnboardingNext() {
        WebElement nextBtn = wait.until(ExpectedConditions.elementToBeClickable(ONBOARDING_NEXT_OR_SUBMIT_BTN));
        nextBtn.click();
        InputDelay.pause();
    }

    public void completeOnboarding(Properties data) {
        startOnboarding();

        enterCompanyName(data.getProperty("company.name"));
        clickOnboardingNext();

        visible(COMPANY_DESCRIPTION_TEXTAREA);
        enterCompanyDescription(data.getProperty("company.description"));
        clickOnboardingNext();

        visible(WEBSITE_INPUT);
        String website = data.getProperty("company.website", "");
        if (!website.isBlank()) {
            enterWebsite(website);
        }
        String linkedin = data.getProperty("company.linkedin", "");
        if (!linkedin.isBlank()) {
            enterLinkedin(linkedin);
        }
        clickOnboardingNext();

        visible(TEAM_SIZE_COMBOBOX);
        selectTeamSize(data.getProperty("company.teamSize"));
        enterHiringCount(data.getProperty("company.hiringCount"));
        selectHiringPeriod(data.getProperty("company.hiringPeriod"));
        clickOnboardingNext();

        visible(NONE_MANUAL_TOOL_BTN);
        selectHiringTool(data.getProperty("company.hiringTool"));
        clickOnboardingNext();
    }

    public void selectHansaAgent() {
        clickWithFallback(HANSA_AGENT_CARD);
    }

    public void clickGetStarted() {
        clickWithFallback(GET_STARTED_BTN);
    }

    public void clickStartFreeTrial() {
        clickWithFallback(START_FREE_TRIAL_BTN);
    }

    public void skipHansaIntroIfShown() {
        WebDriverWait introWait = new WebDriverWait(driver, Duration.ofSeconds(INTRO_TIMEOUT_SECONDS));
        try {
            introWait.until(ExpectedConditions.elementToBeClickable(INTRO_SKIP_BTN)).click();
            InputDelay.pause();
        } catch (TimeoutException e) {
            InputDelay.pause();
        }
    }

    public void waitForHansaDashboard() {
        wait.until(ExpectedConditions.urlContains(DASHBOARD_PATH));
        visible(DASHBOARD_NAV_LINK);
        visible(JOBS_NAV_LINK);
        visible(INTERVIEWS_NAV_LINK);
        visible(TASKS_NAV_LINK);
        visible(FREE_TRIAL_BANNER);
        visible(ONBOARDING_PROGRESS);
    }

    public void openConnectorsFromOthers() {
        clickWithFallback(OTHERS_MENU);
        clickWithFallback(CONNECTORS_MENU_ITEM);
    }

    public void openPlivoConnector() {
        clickWithFallback(PLIVO_ADD_ACCOUNT_CARD);
        clickWithFallback(CONNECT_YOUR_ACCOUNT_BTN);
    }

    public void enterPlivoCredentials(String authId, String authToken) {
        replaceText(PLIVO_AUTH_ID_FIELD, authId);
        replaceText(PLIVO_AUTH_TOKEN_FIELD, authToken);
    }

    public void clickConnectAccount() {
        clickWithFallback(CONNECT_ACCOUNT_BTN);
    }

    public void selectFirstNumberAndAdd() {
        clickWithFallback(FIRST_NUMBER_CHECKBOX);
        clickWithFallback(ADD_NUMBERS_BTN);
    }

    public void waitForPlivoActiveNumber() {
        visible(PLIVO_ACTIVE_ROW);
    }

    private void replaceText(By locator, String text) {
        WebElement field = visible(locator);
        field.click();
        field.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
        InputDelay.pause();
        field.sendKeys(text);
        InputDelay.pause();
    }

    public void clickLoginLink() {
        visible(LOGIN_LINK).click();
        InputDelay.pause();
    }

    private void selectFromDropdown(By comboboxLocator, String optionText) {
        visible(comboboxLocator).click();
        InputDelay.pause();
        visible(By.xpath("//*[@role='option' and normalize-space()='" + optionText + "']")).click();
        InputDelay.pause();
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
