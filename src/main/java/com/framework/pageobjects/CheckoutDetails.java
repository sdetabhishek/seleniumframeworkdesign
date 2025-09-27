package com.framework.pageobjects;

import com.framework.abstractcomponents.AbstractComponents;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class CheckoutDetails extends AbstractComponents {

    WebDriver driver;

    public CheckoutDetails(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//input[@placeholder='Select Country']")
    WebElement selectCountryField;

    @FindBy(css = ".ta-results button span")
    List<WebElement> allDropdownCountriesOptions;

    @FindBy(xpath = "//div//a[text()='Place Order ']")
    WebElement placeOrderButton;


    public void addDetails() {
        scrollToBottomPage();
        selectCountryField.sendKeys("Ind");

        try {
            Thread.sleep(3000);
        } catch (InterruptedException ex) {
            throw new RuntimeException(ex);
        }
        waitForElementsToAppear(allDropdownCountriesOptions);
        for (WebElement allDropdownCountriesOption : allDropdownCountriesOptions) {
            if (allDropdownCountriesOption.getText().equalsIgnoreCase("India")) {
                allDropdownCountriesOption.click();
                break;
            }
        }

    }

    public void placeOrder() {
        waitForElementToAppear(placeOrderButton);
        placeOrderButton.click();

    }


}