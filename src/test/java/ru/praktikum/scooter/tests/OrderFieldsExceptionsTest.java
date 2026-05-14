package ru.praktikum.scooter.tests;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import ru.praktikum.scooter.pageobjects.MainPage;
import ru.praktikum.scooter.pageobjects.OrderPage;

public class OrderFieldsExceptionsTest extends BaseTest {

    @Test
    void firstStepFieldsShouldShowErrorsWhenSubmittedEmpty() {
        new MainPage(driver)
                .open()
                .acceptCookiesIfDisplayed()
                .clickTopOrderButton();

        OrderPage orderPage = new OrderPage(driver)
                .clickNextButton();

        assertAll(
                () -> assertTrue(orderPage.isFirstNameErrorDisplayed(), "Введите корректное имя"),
                () -> assertTrue(orderPage.isLastNameErrorDisplayed(), "Введите корректную фамилию"),
                () -> assertTrue(orderPage.isAddressErrorDisplayed(), "Введите корректный адрес"),
                //() -> assertTrue(orderPage.isMetroStationErrorDisplayed(), "Metro station error should be displayed"),
                () -> assertTrue(orderPage.isPhoneErrorDisplayed(), "Введите корректный номер")
        );
    }
    @Disabled("not working yet")
    @Test
    void secondStepFieldsShouldShowErrorsWhenSubmittedEmpty() {
        new MainPage(driver)
                .open()
                .acceptCookiesIfDisplayed()
                .clickTopOrderButton();

        OrderPage orderPage = new OrderPage(driver)
                .typeFirstName("Иван")
                .typeLastName("Иванов")
                .typeAddress("Москва")
                .selectMetroStation("Черкизовская")
                .typePhone("89990001122")
                .clickNextButton()
                .clickCreateOrderButton();

        assertAll(
                () -> assertTrue(orderPage.isDeliveryDateErrorDisplayed(), "Введите корректную дату"),
                () -> assertTrue(orderPage.isRentPeriodErrorDisplayed(), "Выберите длинну аренды")
        );
    }
}
