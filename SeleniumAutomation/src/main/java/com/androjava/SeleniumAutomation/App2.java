package com.androjava.SeleniumAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;
public class App2 {
	 static {
	        System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "/src/main/java/Drivers/chromedriver.exe");
	    }

	WebDriver driver= new ChromeDriver();
	@Test(priority=1)
	public void RegisterUser() {
		driver.get("https://www.automationexercise.com");
		Assert.assertEquals(driver.getTitle(), "Automation Exercise");
		driver.findElement(By.linkText("Signup / Login")).click();
		driver.findElement(By.name("name")).sendKeys("samar");
		driver.findElement(By.cssSelector("input[data-qa='signup-email']")).sendKeys("samar7@gmail.com");
		driver.findElement(By.cssSelector("button[data-qa='signup-button']")).click();
		driver.findElement(By.id("id_gender1")).click();
		driver.findElement(By.id("password")).sendKeys("samar@123");
	    new Select(driver.findElement(By.id("days"))).selectByValue("15");
		new Select(driver.findElement(By.id("months"))).selectByVisibleText("July");

		new Select(driver.findElement(By.id("years"))).selectByValue("2002");
		driver.findElement(By.name("first_name")).sendKeys("Samar");
		driver.findElement(By.name("last_name")).sendKeys("Thakur");
		driver.findElement(By.name("company")).sendKeys("Cloud analogy");
		driver.findElement(By.id("address1")).sendKeys("Delta 1");
		new Select(driver.findElement(By.name("country"))).selectByValue("Israel");
		driver.findElement(By.id("state")).sendKeys("Uttar Pradesh");
		driver.findElement(By.id("city")).sendKeys("Greater Noida");
		driver.findElement(By.id("zipcode")).sendKeys("201310");
		driver.findElement(By.id("mobile_number")).sendKeys("2025205525");
		driver.findElement(By.xpath("//button[@data-qa='create-account']")).click();
		

	
			


		

		
	

	
		
	}
	}


