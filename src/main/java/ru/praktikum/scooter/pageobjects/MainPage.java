package ru.praktikum.scooter.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import ru.praktikum.scooter.utils.TestConfig;

public class MainPage extends BasePage {

    // Логотип "Самокат"
    private final By scooterLogo = By.className("Header_LogoScooter__3lsAR");

    // Логотип "Яндекс"
    private final By yandexLogo = By.className("Header_LogoYandex__3TSOI"); 

    // Верхняя кнопка "Заказать"
    private final By topOrderButton = By.className("Button_Button__ra12g");

    // Нижняя кнопка "Заказать"
    private final By bottomOrderButton =
            By.xpath(".//div[contains(@class,'Home_StatusBrick__1PsW9')]/following::button[text()='Заказать'][1]");

    // Кнопка "Статус заказа"
    private final By orderStatusButton = By.xpath(".//button[text()='Статус заказа']");

    // Поле ввода номера заказа
    private final By orderNumberInput = By.xpath(".//input[contains(@class,'Header_Input__xIoUq')]");

    // Кнопка подтверждения поиска заказа
    private final By goButton = By.xpath(".//button[text()='Go!']");

    // Кнопка принятия cookies
    private final By cookieButton = By.id("rcc-confirm-button");

    // Блок "Вопросы о важном"
    private final By faqSection = By.className("accordion__panel");

    // Вопрос FAQ по индексу
    private final String faqQuestionIdPattern = "accordion__heading-%d";

    // Ответ FAQ по индексу
    private final String faqAnswerIdPattern = "accordion__panel-%d";

    public MainPage(WebDriver driver) {
        super(driver);
    }

    public MainPage open() {
        driver.get(TestConfig.BASE_URL);
        return this;
    }

    public MainPage acceptCookiesIfDisplayed() {
        if (!driver.findElements(cookieButton).isEmpty()) {
            click(cookieButton);
        }
        return this;
    }

    public MainPage clickTopOrderButton() {
        click(topOrderButton);
        return this;
    }

    public MainPage clickBottomOrderButton() {
        scrollToElement(bottomOrderButton);
        click(bottomOrderButton);
        return this;
    }

    public MainPage clickOrderStatusButton() {
        click(orderStatusButton);
        return this;
    }

    public MainPage typeOrderNumber(String orderNumber) {
        type(orderNumberInput, orderNumber);
        return this;
    }

    public MainPage clickGoButton() {
        click(goButton);
        return this;
    }

    public MainPage searchOrderByNumber(String orderNumber) {
        return clickOrderStatusButton()
                .typeOrderNumber(orderNumber)
                .clickGoButton();
    }

    public MainPage clickYandexLogo() {
        click(yandexLogo);
        return this;
    }

    public MainPage openFaqItem(int index) {
        By faqQuestion = By.id(String.format(faqQuestionIdPattern, index));
        scrollToElement(faqQuestion);
        click(faqQuestion);
        return this;
    }

    public String getFaqAnswerText(int index) {
        return getText(By.id(String.format(faqAnswerIdPattern, index)));
    }

    public boolean isMissingOrderBlockDisplayed() {
        return isDisplayed(By.className("Track_NotFound__6oaoY"));
    }

    public By getFaqSection() {
        return faqSection;
    }

    public By getScooterLogo() {
        return scooterLogo;
    }

    public By getYandexLogo() {
        return yandexLogo;
    }
}
