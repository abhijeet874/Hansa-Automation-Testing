package hansa.tests.signin;

import java.util.Properties;

import org.testng.annotations.Test;

import hansa.base.BaseTest;
import hansa.pages.signin.SignInPage;
import hansa.utils.ConfigReader;

public class SignInTest extends BaseTest {

    @Test(enabled = false)
    public void loginToStaging() throws InterruptedException {

        Properties config = ConfigReader.loadConfig();

        SignInPage signInPage = new SignInPage(driver, wait);
        signInPage.login(config.getProperty("login.username"), config.getProperty("login.password"));

        Thread.sleep(3000);
    }
}
