package ru.praktikum.scooter.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrderSuccessModal extends BasePage {

    // Заголовок модального окна об успешном создании заказа
    private final By successModalTitle = By.xpath("//div[contains(@class,'Order_ModalHeader')]");

    // Кнопка "Посмотреть статус"
    private final By viewStatusButton = By.xpath("//button[contains(text(),'Посмотреть статус')]");

    public OrderSuccessModal(WebDriver driver) {
        super(driver);
    }

    public String getSuccessTitleText() {
        return getText(successModalTitle);
    }

    public void clickViewStatusButton() {
        click(viewStatusButton);
    }
}

