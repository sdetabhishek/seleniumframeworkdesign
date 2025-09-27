package com.framework.tests;


import com.framework.pageobjects.*;
import com.framework.testcompnents.BaseTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

public class SubmitOrderTest extends BaseTest {

    @Test(dataProvider = "getData")
    public void submitOrder(HashMap<String, String> input) throws IOException, InterruptedException {

        //Navigate to URL
        landingPage.goTo();

        // Login in application
        landingPage.loginApplication(input.get("email"), input.get("password"));

        //Add product to cart
        ProductCatalogue productCatalogue = new ProductCatalogue(driver);
        productCatalogue.getProductList();
        productCatalogue.addProductToCart(input.get("product"));

        //Click on cartLink
        productCatalogue.goToCart();

        Thread.sleep(3000);

        //Validate added product on my cart page
        CartPage cartPage = new CartPage(driver);
        cartPage.validateAddedProductOnCartPage(input.get("product"));
        cartPage.checkout();

        //Checkout details
        CheckoutDetails checkoutDetails = new CheckoutDetails(driver);
        checkoutDetails.addDetails();
        checkoutDetails.placeOrder();

        //Order confirmation message
        OrderMessage orderMessage = new OrderMessage(driver);
        orderMessage.confirmOrder();


    }

    @DataProvider
    public Object[][] getData() throws IOException {
        List<HashMap<String, String>> data = getJsonDataToMap(System.getProperty("user.dir") + "\\src\\test\\java\\com\\framework\\data\\SubmitOrder.json");
        return new Object[][]{{data.get(0)}, {data.get(1)}};

    }
}

