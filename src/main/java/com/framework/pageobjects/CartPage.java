package com.framework.pageobjects;

import com.framework.abstractcomponents.AbstractComponents;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class CartPage extends AbstractComponents {

    WebDriver driver;

    public CartPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }


    @FindBy(xpath = "//div[@class='cartSection']/h3")
    List<WebElement> addedProductsList;

    @FindBy(xpath = "//button[normalize-space()='Checkout']")
    WebElement checkoutButton;

    public String validateAddedProductOnCartPage(String productName) {

        waitForElementsToAppear(addedProductsList);
        for (WebElement addedProduct : addedProductsList) {
            if (addedProduct.getText().equals(productName)) {

                System.out.println("Product is in cart");
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

            }
        }
        scrollToBottomPage();
        return productName;


    }

    public void checkout() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        checkoutButton.click();

    }
}