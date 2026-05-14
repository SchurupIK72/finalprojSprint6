package ru.praktikum.scooter.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import ru.praktikum.scooter.pageobjects.MainPage;

public class FaqTest extends BaseTest {

    @ParameterizedTest(name = "FAQ item {0} should open correct text")
    @CsvSource({
            "'0', 'Сутки — 400 рублей. Оплата курьеру — наличными или картой.'",
            "'1', 'Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим.'",
            "'2', 'Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30.'",
            "'3', 'Только начиная с завтрашнего дня. Но скоро станем расторопнее.'",
            "'4', 'Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010.'",
            "'7', 'Да, обязательно. Всем самокатов! И Москве, и Московской области.'"
        })

    void faqAnswerShouldBeDisplayedAfterClick(int questionIndex, String expectedAnswer) {
        MainPage mainPage = new MainPage(driver)
                .open()
                .acceptCookiesIfDisplayed()
                .openFaqItem(questionIndex);

        assertEquals(expectedAnswer, mainPage.getFaqAnswerText(questionIndex));
    }
}
