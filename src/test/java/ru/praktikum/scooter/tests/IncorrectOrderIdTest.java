package ru.praktikum.scooter.tests;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import ru.praktikum.scooter.pageobjects.MainPage;

public class IncorrectOrderIdTest extends BaseTest {

    @Test
    void incorrectOrderIdShouldOpenStatusPageWithNotFoundMessage() {
        MainPage mainPage = new MainPage(driver)
                .open()
                .acceptCookiesIfDisplayed()
                .searchOrderByNumber("999999");

        assertTrue(
                driver.getCurrentUrl().contains("/track"),
                "Incorrect order id should open the order status page"
        );
        assertTrue(
                mainPage.isMissingOrderBlockDisplayed(),
                "Order status page should show the not found block for a missing order"
        );
    }
}
