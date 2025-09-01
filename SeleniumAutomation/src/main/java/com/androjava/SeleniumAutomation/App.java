package com.androjava.SeleniumAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class App {

    // Set driver path once for all tests
    static {
        System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "/src/main/java/Drivers/chromedriver.exe");
    }

    
    WebDriver driver = new ChromeDriver();

    @Test(priority = 1)
    public void openFacebook() {
        driver.get("https://www.facebook.com");
      /*WebElement emailField = driver.findElement(By.id("email"));
        emailField.sendKeys("fakeuser@example.com");
        WebElement passwordField = driver.findElement(By.id("pass"));
        passwordField.sendKeys("fakeuser123");
        WebElement loginButton = driver.findElement(By.name("login"));
        loginButton.click();*/
        
         driver.findElement(By.id("email")).sendKeys("fakeuser@example.com");
         driver.findElement(By.id("pass")).sendKeys("fakeuser123");
         driver.findElement(By.name("login")).click();

    }
}
