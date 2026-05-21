package com.qentelli.mavenDemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "user-name")
    WebElement usernameTextBox;

    @FindBy(id = "password")
    WebElement passwordTextBox;

    @FindBy(id = "login-button")
    WebElement loginBtn;

    @FindBy(className = "title")
    WebElement productsTitle;

    @FindBy(css = "h3[data-test='error']")
    WebElement errorMsg;

    public void login(String username,
                      String password) {

        usernameTextBox.sendKeys(username);

        passwordTextBox.sendKeys(password);

        loginBtn.click();
    }

    public String getProductsTitle() {

        return productsTitle.getText();
    }

    public String getErrorMessage() {

        return errorMsg.getText();
    }
}