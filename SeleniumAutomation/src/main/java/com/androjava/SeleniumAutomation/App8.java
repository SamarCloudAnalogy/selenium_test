package com.androjava.SeleniumAutomation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class App8 {
	static {
        System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "/src/main/java/Drivers/chromedriver.exe");
    }

    WebDriver driver = new ChromeDriver();
    WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
    @Test
    public void QApractise() {
    	driver.get("https://qa-practice.netlify.app/auth_ecommerce");
    	driver.findElement(By.id("email")).sendKeys("admin@admin.com");
    	driver.findElement(By.id("password")).sendKeys("admin123");
    	driver.findElement(By.id("submitLoginBtn")).click();
    	String[] itemAdd= {
    			
    			"Apple iPhone 12, 128GB, Black",
    			"Samsung Galaxy A32, 128GB, White"	
    	};
    	for(String item:itemAdd) {
    		wait.until(ExpectedConditions.elementToBeClickable(
        	        By.xpath("//span[text()='"+ item +"']//following-sibling::div//child::button"))).click();
    	}
    	wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='PROCEED TO CHECKOUT']"))).click();
    	
    	
    }

}
