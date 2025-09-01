package com.androjava.SeleniumAutomation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class App10 {
	static {
        System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "/src/main/java/Drivers/chromedriver.exe");
    }

    WebDriver driver = new ChromeDriver();
    WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
    @Test
    public void VerifyProd() {
    	driver.get("http://automationexercise.com");
    	Assert.assertEquals(driver.getTitle(), "Automation Exercise");
    	driver.findElement(By.xpath("//a[text()=' Products']")).click();
    	Assert.assertEquals(driver.getTitle(), "Automation Exercise - All Products");
    	driver.findElement(By.xpath("(//a[text()='View Product'])[1]")).click();
    	WebElement ProductInfo =wait.until(ExpectedConditions.visibilityOfElementLocated(
    		    By.xpath("//div[@class='product-information']")));
    	Assert.assertTrue(ProductInfo.isDisplayed(),"Not Visible");
    }

}
