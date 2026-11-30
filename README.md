# Hansa Automation Suite

UI automation for the Hansa AI staging environment, built with Selenium WebDriver (Java 21), TestNG, and Maven. The suite follows the Page Object Model: one page class per screen, one test class per module.

## Project structure

```
Automation Suite/
├── pom.xml
├── .gitignore
├── README.md
└── src/test/
    ├── java/hansa/
    │   ├── base/           BaseTest: browser setup and teardown shared by all tests
    │   ├── pages/
    │   │   ├── signin/     SignInPage: sign-in screen locators and actions
    │   │   └── signup/     SignUpPage: sign-up, OTP, password, onboarding, Hansa trial and dashboard
    │   ├── tests/
    │   │   ├── signin/     SignInTest
    │   │   └── signup/     SignUpTest
    │   └── utils/          ConfigReader, InputDelay, HumanCheckpoint
    └── resources/
        ├── config/
        │   ├── staging.properties.example   template, committed
        │   └── staging.properties           local secrets, gitignored
        └── testdata/
            ├── signup.properties            sign-up test data
            └── onboarding.properties        company and hiring test data
```

## Prerequisites

- JDK 21
- Apache Maven 3.9 or later, with `mvn` on your PATH
- Google Chrome (the matching ChromeDriver is downloaded automatically by Selenium Manager)
- Git, and access to the repository

## Setup

1. Copy `src/test/resources/config/staging.properties.example` to `staging.properties` in the same folder.
2. Fill in the sign-in username and password. Do not commit this file.
3. Update `testdata/signup.properties` and `testdata/onboarding.properties` before each run. Use a new email and phone number for every sign-up, because the app rejects duplicates.

## Running the tests

Run one module:

```powershell
mvn test "-Dtest=hansa.tests.signup.SignUpTest"
```

Run every test:

```powershell
mvn test
```

Sign-up needs a person: after you click Continue, type the OTP in the browser within 5 seconds. The suite then continues on its own.

Test data and config values can be overridden from the command line, for example `mvn test "-Dsignup.email=someone@yopmail.com"`.

## Conventions

- Locators are XPath, kept in the page class of the screen they belong to.
- Each click or data entry is followed by a 1-second pause (`InputDelay`), so the flow stays readable in the browser.
- Test data lives in `testdata/`, and environment settings and secrets live in `config/`.
- Test classes do not contain locators, and page classes do not contain assertions.
- Do not add comments to code files.

## Modules

| Module | Test class | Status |
|---|---|---|
| Sign-up (including onboarding and Hansa free trial) | `SignUpTest` | Code complete, end-to-end run in progress |
| Sign-in | `SignInTest` | Page and test written, test disabled until verified |
