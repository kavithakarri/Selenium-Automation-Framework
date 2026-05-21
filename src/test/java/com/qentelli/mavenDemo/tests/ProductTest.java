package com.qentelli.mavenDemo.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qentelli.mavenDemo.base.BaseTest;
import com.qentelli.mavenDemo.pages.LoginPage;
import com.qentelli.mavenDemo.pages.ProductPage;
import com.qentelli.mavenDemo.utils.ConfigReader;

public class ProductTest extends BaseTest {

    @Test
    public void verifyAddToCart() {

        LoginPage loginPage =
                new LoginPage(driver);

        String username =
                ConfigReader.getProperty(
                        "username");

        String password =
                ConfigReader.getProperty(
                        "password");

        loginPage.login(
                username,
                password);

        ProductPage productPage =
                new ProductPage(driver);

        Assert.assertEquals(
                productPage.getProductsTitle(),
                "Products");

        System.out.println(
                "Login Successful");

        productPage.clickAddToCart();

        System.out.println(
                "Clicked Add To Cart");

        Assert.assertEquals(
                productPage.getCartCount(),
                "1");

        System.out.println(
                "Product Added Successfully");
    }
}