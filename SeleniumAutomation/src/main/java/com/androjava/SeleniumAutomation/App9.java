package com.androjava.SeleniumAutomation;
import org.testng.Assert;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;



@Test
public class App9 {
	static {
        System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "/src/main/java/Drivers/chromedriver.exe");
    }

    WebDriver driver = new ChromeDriver();
    WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
    public void LoginUser() {
    	driver.get("https://www.automationexercise.com/test_cases");
    	driver.findElement(By.xpath("//a[text()=' Signup / Login']")).click();
    	WebElement loginHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(
    		    By.xpath("//h2[text()='Login to your account']")
    		));

    	Assert.assertTrue(loginHeader.isDisplayed(), "Login page is not visible");
    	driver.findElement(By.name("email")).sendKeys("samar6@gmail.com");
    	driver.findElement(By.name("password")).sendKeys("samar@123");
    	driver.findElement(By.xpath("//button[text()='Login']")).click();
    	WebElement LoginUser=driver.findElement(By.xpath("//b[text()=\"samar\"]"));
    	Assert.assertTrue(LoginUser.isDisplayed(),"Not visible");
    	driver.findElement(By.xpath("//a[text()=' Delete Account']")).click();
    	WebElement deletedMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(
    		    By.xpath("//h2[@data-qa='account-deleted']")));
    		Assert.assertTrue(deletedMsg.isDisplayed(), "Account deletion message is not visible");


    	

    }
    

}
