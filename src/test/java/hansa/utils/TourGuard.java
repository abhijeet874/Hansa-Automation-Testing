package hansa.utils;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public final class TourGuard {

    private static final By TOUR_SKIP_BTN = By.xpath("//button[normalize-space()='Skip']");

    private TourGuard() {
    }

    public static void skipIfPresent(WebDriver driver) {
        List<WebElement> skipButtons = driver.findElements(TOUR_SKIP_BTN);
        for (WebElement skipButton : skipButtons) {
            try {
                if (skipButton.isDisplayed()) {
                    skipButton.click();
                    InputDelay.pause();
                    return;
                }
            } catch (StaleElementReferenceException e) {
                return;
            }
        }
    }
}
