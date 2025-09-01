package com.androjava.SeleniumAutomation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class App15 {
	 static {
	        System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "/src/main/java/Drivers/chromedriver.exe");
	    }

	    WebDriver driver = new ChromeDriver();
	    WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
	    
	    public void openBaseURL() {
	        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	       
	    }
	    @Test(enabled = false)
	    public void LoginValidIdPassword() {
	    	openBaseURL();
	    	 wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
	    	driver.findElement(By.name("username")).sendKeys("Admin");
	    	driver.findElement(By.name("password")).sendKeys("admin123");
	    	driver.findElement(By.xpath("//button[@type='submit']")).click();
	    	Assert.assertEquals(driver.getTitle(), "OrangeHRM");
	    	}
	    @Test()
	    public void invalidPassword() {
	        openBaseURL();
	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
	        driver.findElement(By.name("username")).sendKeys("Admin");
	        driver.findElement(By.name("password")).sendKeys("wrongpass");
	        driver.findElement(By.xpath("//button[@type='submit']")).click();
	        wait.until(ExpectedConditions.visibilityOfElementLocated((By.xpath("//p[text()='Invalid credentials']"))));
	        Assert.assertTrue(driver.findElement(By.xpath("//p[text()='Invalid credentials']")).isDisplayed());

	    }
	    @Test()
	    public void invalidUsername() {
	        openBaseURL();
	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
	        driver.findElement(By.name("username")).sendKeys("samar");
	        driver.findElement(By.name("password")).sendKeys("admin123");
	        driver.findElement(By.xpath("//button[@type='submit']")).click();
	        wait.until(ExpectedConditions.visibilityOfElementLocated((By.xpath("//p[text()='Invalid credentials']"))));
	        Assert.assertTrue(driver.findElement(By.xpath("//p[text()='Invalid credentials']")).isDisplayed());

	    }
	    @Test()
	    public void invalidUsernamePassword() {
	        openBaseURL();
	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
	        driver.findElement(By.name("username")).sendKeys("samar");
	        driver.findElement(By.name("password")).sendKeys("admin");
	        driver.findElement(By.xpath("//button[@type='submit']")).click();
	        wait.until(ExpectedConditions.visibilityOfElementLocated((By.xpath("//p[text()='Invalid credentials']"))));
	        Assert.assertTrue(driver.findElement(By.xpath("//p[text()='Invalid credentials']")).isDisplayed());

	    }
	    @Test()
	    public void testMobileView() {
	        driver.manage().window().setSize(new Dimension(375, 812)); 

	        openBaseURL();
	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
	        Assert.assertTrue(driver.findElement(By.name("username")).isDisplayed());
	        Assert.assertTrue(driver.findElement(By.name("password")).isDisplayed());
	        System.out.println("Mobile view tested");

	       
	    }
	    @Test()
	    public void testTabletView() {
	        driver.manage().window().setSize(new Dimension(768, 1024)); 

	        openBaseURL();
	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
	        Assert.assertTrue(driver.findElement(By.name("username")).isDisplayed());
	        Assert.assertTrue(driver.findElement(By.name("password")).isDisplayed());
	        System.out.println("Mobile view tested");

	       
	    }
	    

}