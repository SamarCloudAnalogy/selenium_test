package com.androjava.SeleniumAutomation;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class App4 {
    static {
        System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "/src/main/java/Drivers/chromedriver.exe");
    }

    WebDriver driver = new ChromeDriver();

    @Test(priority = 1)
    public void DemoWebshop() {
        driver.get("https://demowebshop.tricentis.com/");

        // Login
        driver.findElement(By.linkText("Log in")).click();
        driver.findElement(By.name("Email")).sendKeys("samar231@gmail.com");
        driver.findElement(By.name("Password")).sendKeys("samar@123");
        driver.findElement(By.cssSelector(".button-1.login-button")).click();

        // ✅ List of product names to add from homepage
        List<String> productNames = Arrays.asList(
            "Build your own computer",
            "14.1-inch Laptop",
            "Digital Storm VANQUISH 3 Custom Performance PC"
        );

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        for (String productName : productNames) {
            // Click product by name
            wait.until(ExpectedConditions.elementToBeClickable(By.linkText(productName))).click();

            // Click Add to cart button (use correct ID for each product page)
            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input[value='Add to cart']"))).click();

            // Optional: Wait for success notification (green bar)
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".bar-notification.success")));

            // Navigate back to homepage
            driver.findElement(By.cssSelector("img[alt='Tricentis Demo Web Shop']")).click();
        }

        // ✅ Go to Shopping Cart at the end
        driver.findElement(By.linkText("Shopping cart")).click();
    }
}
