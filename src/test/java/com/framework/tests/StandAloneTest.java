package com.framework.tests;


import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class StandAloneTest {

    public static void main(String[] args) throws InterruptedException {

        String productName = "ZARA COAT 3";

        // Launch browser and maximized
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        JavascriptExecutor js = (JavascriptExecutor) driver;

        //Navigate to URL
        driver.get("https://rahulshettyacademy.com/client/#");

        // Login in application
        driver.findElement(By.id("userEmail")).sendKeys("aman123@yahoo.com");
        driver.findElement(By.id("userPassword")).sendKeys("Aman@1234");
        driver.findElement(By.id("login")).click();

        Thread.sleep(5000);

        //Add product to cart
        List<WebElement> allProducts = driver.findElements(By.xpath("//div[@class='card-body']/h5"));
        for (WebElement allProduct : allProducts) {
            if (allProduct.getText().equals(productName)) {

                //Click on add to cart button
                driver.findElement(By.xpath("//button[contains(text(),' Add To Cart')]")).click();


            }
        }


        Thread.sleep(2000);

        //Goto cart
        driver.findElement(By.xpath("//button[@routerlink='/dashboard/cart']")).click();

        Thread.sleep(5000);

        //Validate added product on my cart page
        List<WebElement> addedProducts = driver.findElements(By.xpath("//div[@class='cartSection']/h3"));
        for (WebElement addedProduct : addedProducts) {
            if (addedProduct.getText().equals(productName)) {

                //Click on checkout button
                js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
                Thread.sleep(2000);
                driver.findElement(By.xpath("//button[normalize-space()='Checkout']")).click();
            }

        }


        //Add details on payment page
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@placeholder='Select Country']")).sendKeys("Ind");
        Thread.sleep(3000);
        List<WebElement> allDropdownOptions = driver.findElements(By.cssSelector(".ta-results button span"));
        for (WebElement allDropdownOption : allDropdownOptions) {
            if (allDropdownOption.getText().equalsIgnoreCase("India")) {
                allDropdownOption.click();
                break;
            }

        }

        Thread.sleep(5000);

        try {
            //Click on place order
            driver.findElement(By.xpath("//div//a[text()='Place Order ']")).click();
        } catch (StaleElementReferenceException e) {
            System.out.println(e.getMessage());
        }

        Thread.sleep(3000);
        WebElement orderMessage = driver.findElement(By.xpath("//h1[text()=' Thankyou for the order. ']"));
        System.out.println(orderMessage.getText());


        driver.quit();


    }
}
