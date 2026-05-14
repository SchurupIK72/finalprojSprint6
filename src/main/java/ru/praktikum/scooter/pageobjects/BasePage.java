package ru.praktikum.scooter.pageobjects;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.praktikum.scooter.utils.TestConfig;

public abstract class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(TestConfig.DEFAULT_TIMEOUT_SECONDS));
    }

    protected WebElement find(By locator) {
        return wait.until(currentDriver -> {
            WebElement element = currentDriver.findElement(locator);
            ((JavascriptExecutor) currentDriver)
                    .executeScript("arguments[0].scrollIntoView({block: 'center'});", element);

            if (element.isDisplayed() && isElementInViewport(element)) {
                return element;
            }

            return null;
        });
    }

    protected void click(By locator) {
        WebElement element = find(locator);
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    protected void scrollToElement(By locator) {
        WebElement element = find(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
    }

    protected void type(By locator, String value) {
        WebElement element = find(locator);
        element.clear();
        element.sendKeys(value);
    }

    protected String getText(By locator) {
        return find(locator).getText();
    }

    protected boolean isDisplayed(By locator) {
        return find(locator).isDisplayed();
    }

    private boolean isElementInViewport(WebElement element) {
        return Boolean.TRUE.equals(((JavascriptExecutor) driver).executeScript(
                "const rect = arguments[0].getBoundingClientRect();" +
                        "const viewHeight = window.innerHeight || document.documentElement.clientHeight;" +
                        "return rect.top >= 0 && rect.bottom <= viewHeight;",
                element
        ));
    }
}
