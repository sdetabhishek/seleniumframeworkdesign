package com.framework.pageobjects;

import com.framework.abstractcomponents.AbstractComponents;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrderMessage extends AbstractComponents {

    WebDriver driver;

    public OrderMessage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h1[text()=' Thankyou for the order. ']")
    WebElement orderConfirmationMessage;


    public void confirmOrder() {

        waitForElementToAppear(orderConfirmationMessage);
        String orderSuccessMessage = orderConfirmationMessage.getText();
        System.out.println(orderSuccessMessage);

    }


}
