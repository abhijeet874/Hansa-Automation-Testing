package hansa.tests.signup;

import hansa.base.BaseTest;
import hansa.pages.signup.SignUpPage;

public class SignUpTest extends BaseTest {

    protected SignUpPage signUpPage() {
        return new SignUpPage(driver, wait);
    }
}