package com.androjava.SeleniumAutomation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class App14 {
	 static {
	        System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "/src/main/java/Drivers/chromedriver.exe");
	    }

	    WebDriver driver = new ChromeDriver();
	    WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
	    Actions action= new Actions(driver);
	    @Test
		public void ArtOfTesting() {
	    		driver.get("https://artoftesting.com/samplesiteforselenium");
	    		String actualText = driver.findElement(By.id("idOfDiv")).getText();
	    		Assert.assertEquals("This is sample text!", actualText);

	    	}
	    @Test
		public void Alert() {
	    	 driver.get("https://artoftesting.com/samplesiteforselenium");
	         WebElement element = driver.findElement(By.id("dblClkBtn"));
	         action.doubleClick(element).perform();
	         driver.switchTo().alert().accept();
	    }
	    @Test
		public void checkbox() {
	    	driver.get("https://artoftesting.com/samplesiteforselenium");
	    	WebElement checkBox =driver.findElement(By.className("Automation"));  
	    	checkBox.click();

	        if (checkBox.isSelected()) {
	            System.out.println("Checkbox is checked");
	    	}
	    }
	    @Test()
	    public void DropdownMenu() {
	    	driver.get("https://artoftesting.com/samplesiteforselenium");
	    	new Select(driver.findElement(By.id("testingDropdown"))).selectByVisibleText("Manual Testing");	    
	    	
	    }
	    @Test()
	    public void DragAndDrop() {
	    	driver.get("https://artoftesting.com/samplesiteforselenium"); 
	    	WebElement Source= driver.findElement(By.id("myImage"));
	    	WebElement Target= driver.findElement(By.id("targetDiv"));
	    	action.dragAndDrop(Source, Target);

	    	
	    	
	    }
	    
	    }


