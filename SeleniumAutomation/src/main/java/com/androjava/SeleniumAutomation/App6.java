package com.androjava.SeleniumAutomation;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class App6 {
	static {
        System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "/src/main/java/Drivers/chromedriver.exe");
    }

    WebDriver driver = new ChromeDriver();
    @Test(priority=1)
    public void myntra() {
    	driver.get("https://www.myntra.com/");
    	driver.findElement(By.xpath("//div[@class=\"desktop-navLink\"]/child::a[text()=\"Men\"]")).click();
    	new Actions(driver).moveToElement(driver.findElement(By.xpath("//div[@class=\"desktop-navLink\"]/child::a[text()=\"Men\"]")))
    	.perform();
    	new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()=\"Sweatshirts\"]")))
    	.click();
    	new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.elementToBeClickable(
                By.xpath("//img[contains(@alt, 'H&M Loose Fit Zip-Through Hoodie')]"))).click();
        String parent = driver.getWindowHandle();
        Set<String> handles = driver.getWindowHandles();
        for (String handle : handles) {
            if (!handle.equals(parent)) {
                driver.switchTo().window(handle);
                break;
            }
        }
    	driver.findElement(By.xpath("//p[text()=\"XL\"]")).click();
    	driver.findElement(By.xpath("//div[text()=\"ADD TO BAG\"]")).click();
    	driver.findElement(By.xpath("//span[@class=\"myntraweb-sprite desktop-iconBag sprites-headerBag\"]")).click();

    	WebElement product = driver.findElement(By.xpath("//div[text()=\"H&M\"]"));


    	if (product.isDisplayed()) {
    	    System.out.println("✅ Product 'H&M' is present in the cart.");
    	} else {
    	    System.out.println("❌ Product 'H&M' is NOT found in the cart.");
    	}
    	WebElement price = driver.findElement(By.xpath("//div[@class=\"itemContainer-base-price\"]"));
    	System.out.println("💵 Product Price: " + price.getText());
    	driver.findElement(By.xpath("//button[@class=\"css-ibwr57\"]/child::div")).click();
    	driver.findElement(By.xpath("//input[@autocomplete=\"new-password\"]")).sendKeys("7906155318");
    	driver.findElement(By.xpath("//input[@type=\"checkbox\"]")).click();
    	driver.findElement(By.xpath("//div[text()=\"CONTINUE\"]")).click();
    }

}
