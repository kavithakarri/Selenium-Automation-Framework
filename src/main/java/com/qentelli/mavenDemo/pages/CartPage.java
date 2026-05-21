package com.qentelli.mavenDemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.qentelli.mavenDemo.utils.WaitUtils;

public class CartPage {

   private WebDriver driver;

    public CartPage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "title")
    WebElement cartTitle;

    @FindBy(id = "checkout")
    WebElement checkoutBtn;

    @FindBy(id = "continue-shopping")
    WebElement continueShoppingBtn;

    @FindBy(id = "remove-sauce-labs-backpack")
    WebElement removeBtn;


    public String getCartTitle() {

        WaitUtils.waitForVisible(driver, cartTitle, 10);

        return cartTitle.getText();
    }

    public void clickCheckout() {

        WaitUtils.waitForVisible(driver, checkoutBtn, 10);

        checkoutBtn.click();
    }

    public void clickContinueShopping() {

        WaitUtils.waitForVisible(driver, continueShoppingBtn, 10);

        continueShoppingBtn.click();
    }

    public void clickRemove() {

        WaitUtils.waitForVisible(driver, removeBtn, 10);

        removeBtn.click();
    }
}