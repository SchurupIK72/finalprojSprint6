package ru.praktikum.scooter.tests;

import static org.junit.jupiter.api.Assertions.assertTrue;
import java.lang.Thread;
import java.time.Duration;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.praktikum.scooter.pageobjects.MainPage;
import ru.praktikum.scooter.pageobjects.OrderPage;
import ru.praktikum.scooter.utils.TestConfig;

public class ScooterLogoClickTest extends BaseTest {

    @Test
    void scooterLogoClickShouldOpenScooterHomePage() {
        new MainPage(driver)
                .open()
                .acceptCookiesIfDisplayed()
                .clickTopOrderButton();

        new OrderPage(driver).clickScooterLogo();

        assertTrue(
                driver.getCurrentUrl().startsWith(TestConfig.BASE_URL),
                "Clicking the scooter logo should open the scooter home page"
        );
    }

    @Test
    void yandexLogoClickShouldOpenYandexHomePageInNewWindow() throws InterruptedException {
        String originalWindow = driver.getWindowHandle();

        new MainPage(driver)
                .open()
                .acceptCookiesIfDisplayed()
                .clickYandexLogo();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));

        for (String windowHandle : driver.getWindowHandles()) {
            if (!windowHandle.equals(originalWindow)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }
    // Pause the current thread for 2 seconds (2000 milliseconds)
    Thread.sleep(2000);
        assertTrue(
                driver.getCurrentUrl().contains("ya.ru"),
                "Clicking the Yandex logo should open the Yandex home page in a new window"
        );
    }
}
