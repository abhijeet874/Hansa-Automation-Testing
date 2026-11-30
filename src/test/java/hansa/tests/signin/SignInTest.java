package hansa.tests.signin;

import java.util.Properties;

import org.testng.annotations.Test;

import hansa.base.BaseTest;
import hansa.pages.signin.SignInPage;
import hansa.utils.ConfigReader;

public class SignInTest extends BaseTest {

    @Test(enabled = false)
    public void loginToStaging() throws InterruptedException {

        Properties creds = ConfigReader.loadStagingProperties(); // magically loads all the creds from potential files of src/test/resources

        SignInPage signInPage = new SignInPage(driver, wait);
        signInPage.login(creds.getProperty("username"), creds.getProperty("password"));

        Thread.sleep(3000);
    }
}
