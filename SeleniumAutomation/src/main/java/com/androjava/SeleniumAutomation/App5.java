package com.androjava.SeleniumAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class App5 {

    static {
        System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "/src/main/java/Drivers/chromedriver.exe");
    }

    WebDriver driver = new ChromeDriver();

    @Test(priority = 1)
    public void GreenKart() {
        driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");

        String[] itemsToAdd = {
            "Brocolli - 1 Kg",
            "Beetroot - 1 Kg",
            "Tomato - 1 Kg"
        };

        for (String item : itemsToAdd) {
        	driver.findElement(By.xpath("//h4[text()='" + item + "']/following::button[1]")).click();

        }
        driver.findElement(By.xpath("//img[@alt=\"Cart\"]")).click();
        for (String item : itemsToAdd) {
            WebElement cartItem = driver.findElement(By.xpath("//p[text()='" + item + "']"));
            if (cartItem.isDisplayed()) {
                System.out.println("✅ " + item + " is present in the cart.");
            } else {
                System.out.println("❌ " + item + " is missing in the cart.");
            }
        }
        driver.findElement(By.xpath("//div[@class=\"action-block\"]/child::button")).click();
        driver.findElement(By.xpath("//div//following-sibling::button[text()=\"Place Order\"]")).click();
        



    }
}
