package hansa.tests.signin;

import java.util.Properties;

import org.testng.Assert;
import org.testng.annotations.Test;

import hansa.base.BaseTest;
import hansa.pages.signin.SignInPage;
import hansa.utils.ConfigReader;
import hansa.utils.InputDelay;

public class SignInTest extends BaseTest {

    @Test
    public void loginWithValidCredentials() {

        Properties config = ConfigReader.loadConfig();

        SignInPage signInPage = new SignInPage(driver, wait);
        signInPage.login(config.getProperty("login.username"), config.getProperty("login.password"));
        signInPage.waitForAgentsPage();

        signInPage.clickHansaAgent();
        signInPage.waitForHansaDashboard();

        Assert.assertTrue(driver.getCurrentUrl().contains("/hansa/dashboard"),
                "Expected the Hansa dashboard, but was: " + driver.getCurrentUrl());

        InputDelay.pauseSeconds(3);
    }
}
