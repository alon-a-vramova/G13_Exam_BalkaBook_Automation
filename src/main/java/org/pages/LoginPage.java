package org.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends ParentPage {

    @FindBy(xpath = ".//a[@href=\"https://balka-book.com/?base=client&lang=ua\"]")
    private WebElement linkToRegistrationForm;

    @FindBy(xpath = ".//input[@name=\"firstname\"]")
    private WebElement inputNameRegistration;

    @FindBy(xpath = ".//input[@name=\"secondname\"]")
    private WebElement inputSurNameRegistration;

    @FindBy(xpath = ".//input[@name=\"email\"]")
    private WebElement inputEmailRegistration;

    @FindBy(xpath = ".//input[@name=\"pass\"]")
    private WebElement inputPasswordRegistration;

    @FindBy(xpath = ".//input[@name=\"pass2\"]")
    private WebElement inputPassword2Registration;

    @FindBy(xpath = ".//input[@name=\"phone\"]")
    private WebElement inputPhoneRegistration;

    @FindBy(xpath = ".//button[text()=\"Зареєструватись\"]")
    private WebElement buttonRegister;

    public LoginPage(WebDriver webDriver) {
        super(webDriver);
    }

    @Override
    protected String getRelativeUrl() {
        return "/";
    }

    public LoginPage openLoginPage() {
        webDriver.get(baseUrl);
        logger.info("Login page was opened");
        return this;
    }

    public LoginPage clickOnRegistrationLink() {
        clickOnElement(linkToRegistrationForm);
        return this;
    }

    public LoginPage enterNameIntoRegistrationField(String name) {
        clearAndEnterTextIntoElement(inputNameRegistration, name);
        return this;
    }

    public LoginPage enterSurNameIntoRegistrationField(String surName) {
        clearAndEnterTextIntoElement(inputSurNameRegistration, surName);
        return this;
    }

    public LoginPage enterEmailIntoRegistrationField(String email) {
        clearAndEnterTextIntoElement(inputEmailRegistration, email);
        return this;
    }

    public LoginPage enterPasswordIntoRegistrationField(String password) {
        clearAndEnterTextIntoElement(inputPasswordRegistration, password);
        return this;
    }

    public LoginPage enterPassword2IntoRegistrationField(String password) {
        clearAndEnterTextIntoElement(inputPassword2Registration, password);
        return this;
    }

    public LoginPage enterPhoneIntoRegistrationField(String phone) {
        clearAndEnterTextIntoElement(inputPhoneRegistration, phone);
        return this;
    }

    public void clickOnButtonRegister() {
        clickOnElement(buttonRegister);
    }
}