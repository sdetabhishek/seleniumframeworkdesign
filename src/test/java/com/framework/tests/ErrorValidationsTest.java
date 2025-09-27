package com.framework.tests;


import com.framework.pageobjects.CartPage;
import com.framework.pageobjects.CheckoutDetails;
import com.framework.pageobjects.OrderMessage;
import com.framework.pageobjects.ProductCatalogue;
import com.framework.testcompnents.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;

public class ErrorValidationsTest extends BaseTest {

    @Test(groups = {"ErrorValidation"})
    public void loginErrorValidation() throws IOException, InterruptedException {

        //Navigate to URL
        landingPage.goTo();

        // Login in application
        landingPage.loginApplication("aman123@yahoo.com", "Aman@123");
        String errorMessageText = landingPage.loginErrorMessage();
        Assert.assertEquals(errorMessageText, "Incorrect email or password.");


    }


    @Test
    public void productErrorValidation() throws InterruptedException {

        String productName = "ZARA COAT 3";

        //Navigate to URL
        landingPage.goTo();

        // Login in application
        landingPage.loginApplication("aman123@yahoo.com", "Aman@1234");

        //Add product to cart
        ProductCatalogue productCatalogue = new ProductCatalogue(driver);
        productCatalogue.getProductList();
        productCatalogue.addProductToCart(productName);

        //Click on cartLink
        productCatalogue.goToCart();

        Thread.sleep(2000);

        //Validate added product on my cart page
        CartPage cartPage = new CartPage(driver);
        String addedProductName = cartPage.validateAddedProductOnCartPage(productName);
        Assert.assertFalse(addedProductName.contains("ZARA COAT 33"));

    }


}

