package ru.praktikum.scooter.tests;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import ru.praktikum.scooter.pageobjects.MainPage;
import ru.praktikum.scooter.pageobjects.OrderPage;
import ru.praktikum.scooter.pageobjects.OrderSuccessModal;

public class OrderFlowTest extends BaseTest {

    @ParameterizedTest(name = "Order can be created from {0} button")
    @CsvSource({
            "top, Иван, Иванов, Москва, Черкизовская, 89990001122, 15.05.2026, black, Позвоните заранее",
            "bottom, Анна, Петрова, Санкт-Петербург, Сокольники, 89990003344, 16.05.2026, grey, Домофон не работает"
    })
    void orderCanBeCreatedFromDifferentEntryPoints(
            String orderButtonPosition,
            String firstName,
            String lastName,
            String address,
            String metroStation,
            String phone,
            String deliveryDate,
            String scooterColor,
            String comment
    ) {
        MainPage mainPage = new MainPage(driver)
                .open()
                .acceptCookiesIfDisplayed();

        if ("bottom".equals(orderButtonPosition)) {
            mainPage.clickBottomOrderButton();
        } else {
            mainPage.clickTopOrderButton();
        }

        new OrderPage(driver)
                .typeFirstName(firstName)
                .typeLastName(lastName)
                .typeAddress(address)
                .selectMetroStation(metroStation)
                .typePhone(phone)
                .clickNextButton()
                .typeDeliveryDate(deliveryDate)
                .selectRentPeriod("сутки")
                .clickScooterColorCheckbox(scooterColor)
                .typeComment(comment)
                .clickCreateOrderButton()
                .clickConfirmOrderButton();

        assertTrue(
                new OrderSuccessModal(driver).getSuccessTitleText().contains("Заказ оформлен"),
                "Order success modal should be displayed after confirming the order"
        );
    }
}
