package ru.praktikum.scooter.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class OrderPage extends BasePage {

    private final By scooterLogo = By.className("Header_LogoScooter__3lsAR");
    private final By firstNameError = By.xpath("//*[normalize-space()='Введите корректное имя']");
    private final By lastNameError = By.xpath("//*[normalize-space()='Введите корректную фамилию']");
    private final By addressError = By.xpath("//*[normalize-space()='Введите корректный адрес']");
    private final By metroStationError = By.xpath("//*[normalize-space()='Выберите станцию']");
    private final By phoneError = By.xpath("//*[normalize-space()='Введите корректный номер']");
    private final By deliveryDateError = By.xpath("//*[normalize-space()='Введите корректную дату']");
    private final By rentPeriodError = By.xpath("//*[normalize-space()='Выберите срок аренды']");

    // Поле "Имя"
    private final By firstNameInput = By.xpath("//input[@placeholder='* Имя']");

    // Поле "Фамилия"
    private final By lastNameInput = By.xpath("//input[@placeholder='* Фамилия']");

    // Поле "Адрес"
    private final By addressInput = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");

    // Поле "Станция метро"
    private final By metroStationInput = By.xpath("//input[@placeholder='* Станция метро']");

    // Поле "Телефон"
    private final By phoneInput = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");

    // Кнопка "Далее"
    private final By nextButton = By.xpath("//button[text()='Далее']");

    // Поле "Когда привезти самокат"
    private final By deliveryDateInput = By.xpath("//input[@placeholder='* Когда привезти самокат']");

    // Поле "Срок аренды"
    private final By rentPeriodDropdown = By.className("Dropdown-root");

    // Чекбокс цвета самоката
    // Поле "Комментарий для курьера"
    private final By commentInput = By.xpath("//input[@placeholder='Комментарий для курьера']");

    // Кнопка "Заказать" на втором шаге
    private final By createOrderButton = By.xpath("//div[contains(@class,'Order_Buttons')]//button[text()='Заказать']");

    // Кнопка подтверждения заказа "Да"
    private final By confirmOrderButton = By.xpath("//button[text()='Да']");

    public OrderPage(WebDriver driver) {
        super(driver);
    }

    public OrderPage typeFirstName(String firstName) {
        type(firstNameInput, firstName);
        return this;
    }

    public OrderPage typeLastName(String lastName) {
        type(lastNameInput, lastName);
        return this;
    }

    public OrderPage typeAddress(String address) {
        type(addressInput, address);
        return this;
    }

    public OrderPage typeMetroStation(String metroStation) {
        type(metroStationInput, metroStation);
        return this;
    }

    public OrderPage selectMetroStation(String metroStation) {
        typeMetroStation(metroStation);
        click(By.xpath(String.format("//div[contains(@class,'select-search__select')]//button[normalize-space()='%s']", metroStation)));
        return this;
    }

    public OrderPage typePhone(String phone) {
        type(phoneInput, phone);
        return this;
    }

    public OrderPage clickNextButton() {
        click(nextButton);
        return this;
    }

    public OrderPage typeDeliveryDate(String deliveryDate) {
        type(deliveryDateInput, deliveryDate);
        find(deliveryDateInput).sendKeys(Keys.ENTER);
        return this;
    }

    public OrderPage clickRentPeriodDropdown() {
        click(rentPeriodDropdown);
        return this;
    }

    public OrderPage selectRentPeriod(String rentPeriod) {
        clickRentPeriodDropdown();
        click(By.xpath(String.format("//div[contains(@class,'Dropdown-option') and text()='%s']", rentPeriod)));
        return this;
    }

    public OrderPage clickScooterColorCheckbox(String color) {
        click(By.id(color));
        return this;
    }

    public OrderPage typeComment(String comment) {
        type(commentInput, comment);
        return this;
    }

    public OrderPage clickCreateOrderButton() {
        click(createOrderButton);
        return this;
    }

    public OrderPage clickConfirmOrderButton() {
        click(confirmOrderButton);
        return this;
    }

    public OrderPage clickScooterLogo() {
        click(scooterLogo);
        return this;
    }

    public boolean isFirstNameErrorDisplayed() {
        return isDisplayed(firstNameError);
    }

    public boolean isLastNameErrorDisplayed() {
        return isDisplayed(lastNameError);
    }

    public boolean isAddressErrorDisplayed() {
        return isDisplayed(addressError);
    }

    public boolean isMetroStationErrorDisplayed() {
        return isDisplayed(metroStationError);
    }

    public boolean isPhoneErrorDisplayed() {
        return isDisplayed(phoneError);
    }

    public boolean isDeliveryDateErrorDisplayed() {
        return isDisplayed(deliveryDateError);
    }

    public boolean isRentPeriodErrorDisplayed() {
        return isDisplayed(rentPeriodError);
    }
}
