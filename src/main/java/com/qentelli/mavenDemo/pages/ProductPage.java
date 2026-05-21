package com.qentelli.mavenDemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {

    WebDriver driver;

    public ProductPage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "title")
    WebElement productsTitle;

    @FindBy(id = "add-to-cart-sauce-labs-backpack")
    WebElement addToCartBtn;

    @FindBy(className = "shopping_cart_badge")
    WebElement cartBadge;

    public String getProductsTitle() {

        return productsTitle.getText();
    }

    public void clickAddToCart() {

        addToCartBtn.click();

        try {

            Thread.sleep(2000);

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public String getCartCount() {

        return cartBadge.getText().trim();
    }
}