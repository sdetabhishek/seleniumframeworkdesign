package com.framework.pageobjects;

import com.framework.abstractcomponents.AbstractComponents;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class ProductCatalogue extends AbstractComponents {

    WebDriver driver;

    public ProductCatalogue(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }


    @FindBy(xpath = "//div[@class='card-body']/h5")
    List<WebElement> productList;

    @FindBy(xpath = "//button[contains(text(),' Add To Cart')]")
    WebElement addToCartButton;

    public List<WebElement> getProductList() {

        waitForElementsToAppear(productList);
        return productList;
    }

    public void addProductToCart(String productName) {

        for (WebElement webElement : productList) {
            if (webElement.getText().equalsIgnoreCase(productName)) {
                //Click on add to cart button
                addToCartButton.click();
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }

        }
    }


}
