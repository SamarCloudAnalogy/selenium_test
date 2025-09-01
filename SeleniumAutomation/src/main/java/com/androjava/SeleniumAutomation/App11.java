package com.androjava.SeleniumAutomation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class App11 {
	static {

        System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "/src/main/java/Drivers/chromedriver.exe");

    }

    static WebDriver driver = new ChromeDriver();
    WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));

    public void openBaseURL() {
        driver.get("https://the-internet.herokuapp.com/");
    }
    
    @Test
    public void checkbox() {
    	openBaseURL();
    	driver.findElement(By.linkText("Checkboxes")).click();
    	  wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@type='checkbox']")))
    	  .click();
    	
    }
    @Test()
    public void DragandDrop(){
    	openBaseURL();
   	 driver.findElement(By.linkText("Drag and Drop")).click();
    	WebElement Source=driver.findElement(By.id("column-a"));
    	WebElement Target=driver.findElement(By.id("column-b"));
    	  Actions actions = new Actions(driver);
          actions.dragAndDrop(Source, Target).build().perform();
    }
    @Test(priority=1)
    public void StatusCode() {
    	openBaseURL();
    	driver.findElement(By.linkText("Status Codes")).click();
    	driver.findElement(By.linkText("200")).click();
        WebElement message = driver.findElement(By.cssSelector("div.example p"));
    	  wait.until(ExpectedConditions.textToBePresentInElement(
    	            message,
    	            "This page returned a 200 status code."
    	        ));
    }
    @Test(priority=2)
    public void DataTable() {
    	openBaseURL();
    	driver.findElement(By.linkText("Sortable Data Tables")).click();
    	driver.findElement(By.xpath("(//table[@id=\"table1\"]/child::tbody/child::tr/child::td)[6]//a[1]")).click();
    }

}
