package com.androjava.SeleniumAutomation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
public class App3 {
	 static {
	        System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "/src/main/java/Drivers/chromedriver.exe");
	    }

	WebDriver driver= new ChromeDriver();
	@Test(priority=1)
	public void DemoWebshop() {
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.name("Email")).sendKeys("samar231@gmail.com");
		driver.findElement(By.name("Password")).sendKeys("samar@123");
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
	   wait .until(ExpectedConditions.visibilityOfElementLocated(By.id("small-searchterms")))
	    .sendKeys("laptop");
		driver.findElement(By.cssSelector(".button-1.search-box-button")).click();
		  wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input[value='Add to cart']")))
		    .click();
		driver.findElement(By.linkText("Shopping cart")).click();
		driver.findElement(By.id("termsofservice")).click();
		driver.findElement(By.id("checkout")).click();
		



		
	}
}