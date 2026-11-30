package hansa.tests.signin;

import java.util.Properties;

import org.testng.Assert;
import org.testng.annotations.Test;

import hansa.base.BaseTest;
import hansa.pages.signin.SignInPage;
import hansa.utils.ConfigReader;

public class SignInTest extends BaseTest {

    @Test
    public void loginWithValidCredentials() {

        Properties config = ConfigReader.loadConfig();

        SignInPage signInPage = new SignInPage(driver, wait);
        signInPage.login(config.getProperty("login.username"), config.getProperty("login.password"));
        signInPage.waitForAgentsPage();

        Assert.assertTrue(driver.getCurrentUrl().contains("/agents"),
                "Expected the agents page after login, but was: " + driver.getCurrentUrl());
    }
}
