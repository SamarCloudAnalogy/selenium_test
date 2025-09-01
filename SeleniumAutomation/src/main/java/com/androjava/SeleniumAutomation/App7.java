


package com.androjava.SeleniumAutomation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class App7 {
	static {
        System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "/src/main/java/Drivers/chromedriver.exe");
    }

    WebDriver driver = new ChromeDriver();
    WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
    @Test
	public void MobileStore() {
    	driver.get("https://www.demoblaze.com/index.html");
    	String[] itemsToAdd= {
    			"Samsung galaxy s6",
    			"Sony xperia z5"
    	};
    	for (String item : itemsToAdd) {
    	    wait.until(ExpectedConditions.elementToBeClickable(
    	        By.xpath("//h4[@class='card-title']/a[text()='" + item + "']"))).click();

    	    wait.until(ExpectedConditions.elementToBeClickable(
    	        By.xpath("//a[text()='Add to cart']"))).click();

    	    wait.until(ExpectedConditions.alertIsPresent()).accept();

    	    driver.get("https://www.demoblaze.com/index.html");
    	}
    	driver.findElement(By.linkText("Cart")).click();
    	for (String item : itemsToAdd) {
    	    WebElement cartItem = wait.until(ExpectedConditions.presenceOfElementLocated(
    	        By.xpath("//td[text()='" + item + "']")));

    	    if (cartItem.isDisplayed()) {
    	        System.out.println("✅ " + item + " is present in the cart.");
    	    } else {
    	        System.out.println("❌ " + item + " is missing in the cart.");
    	    }
    	}
    	driver.findElement(By.xpath("//button[text()=\"Place Order\"]")).click();

    	}

    	
    }


