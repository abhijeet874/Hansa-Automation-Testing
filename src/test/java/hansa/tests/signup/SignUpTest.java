package hansa.tests.signup;

import java.util.Properties;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import hansa.base.BaseTest;
import hansa.pages.signup.SignUpPage;
import hansa.utils.ConfigReader;
import hansa.utils.HumanCheckpoint;

public class SignUpTest extends BaseTest {

    protected SignUpPage signUpPage() {
        return new SignUpPage(driver, wait);
    }

    @Test
    public void signUpThroughHansaDashboard() {
        SignUpPage signUpPage = signUpPage();
        signUpPage.open();

        Properties config = ConfigReader.loadConfig();
        Properties signupData = ConfigReader.loadTestData("signup");
        Properties onboardingData = ConfigReader.loadTestData("onboarding");

        signUpPage.enterName(signupData.getProperty("signup.name"));
        signUpPage.enterEmail(signupData.getProperty("signup.email"));
        signUpPage.enterPhone(signupData.getProperty("signup.phone"));

        signUpPage.clickSubmit();

        HumanCheckpoint.awaitOtpEntry();

        signUpPage.clickVerifyAndContinue();

        String password = config.getProperty("signup.password");
        signUpPage.enterPassword(password);
        signUpPage.enterConfirmPassword(password);
        signUpPage.clickCreatePasswordContinue();

        signUpPage.completeOnboarding(onboardingData);
        wait.until(ExpectedConditions.urlContains("/agents"));

        signUpPage.selectHansaAgent();
        signUpPage.clickGetStarted();
        signUpPage.clickStartFreeTrial();

        signUpPage.skipHansaIntroIfShown();
        signUpPage.waitForHansaDashboard();

        Assert.assertTrue(driver.getCurrentUrl().contains("/hansa/dashboard"),
            "Expected the Hansa dashboard, but was: " + driver.getCurrentUrl());

        signUpPage.openConnectorsFromOthers();
        signUpPage.openPlivoConnector();
        signUpPage.enterPlivoCredentials(config.getProperty("plivo.authId"), config.getProperty("plivo.authToken"));
        signUpPage.clickConnectAccount();
        signUpPage.selectFirstNumberAndAdd();
        signUpPage.waitForPlivoActiveNumber();
    }

    @Test
    public void loginLinkOpensLoginPage() {
        SignUpPage signUpPage = signUpPage();
        signUpPage.open();

        signUpPage.clickLoginLink();
    }
}
