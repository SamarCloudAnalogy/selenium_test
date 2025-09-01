package com.androjava.SeleniumAutomation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class App12 {
	static {

        System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "/src/main/java/Drivers/chromedriver.exe");

    }

    static WebDriver driver = new ChromeDriver();
    WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));

    public void openBaseURL() {
        driver.get("https://practice.expandtesting.com/inputs");
    }
    @Test()
    public void WebInput() {
    	openBaseURL();
    	driver.findElement(By.name("input-number")).sendKeys("7906");
    	driver.findElement(By.name("input-text")).sendKeys("Samar");
    	driver.findElement(By.name("input-password")).sendKeys("Samar123");
        driver.findElement(By.name("input-date")).sendKeys("12/07/1999");
        }
    	

    	
    
    @Test()
    public void Forgotemailpass() {
    	driver.get("https://practice.expandtesting.com/forgot-password");
    	driver.findElement(By.name("email")).sendKeys("samar10@gmail.com");
    	driver.findElement(By.xpath("//button[@type='submit']")).click();
    	WebElement titleElement =wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h1")));
    	if (titleElement.isDisplayed()){
    	    System.out.println("PASS: Title is displayed correctly.");
    	} else {
    	    System.out.println("FAIL: Title is not displayed or text is incorrect.");
    	}
    	
    	
    }
    @Test()
    public void DynamicTable() {
    	driver.get("https://practice.expandtesting.com/dynamic-table");
    	 WebElement actualCPU = driver.findElement(By.xpath("//tr[1]/child::td[3]"));
    	    WebElement expectedCPU = driver.findElement(By.xpath("//p[@id='chrome-cpu']"));

    	    String actualText = actualCPU.getText();
    	    String expectedText = expectedCPU.getText();

    	    if (actualText.equals(expectedText)) {
    	        System.out.println("PASS: CPU usage matches - " + actualText);
    	    } else {
    	        System.out.println("FAIL: CPU usage mismatch.");
    	}
    	
    	
    }
    @Test()
    public void BrowserInfo() {
    	driver.get("https://practice.expandtesting.com/my-browser");
    	driver.findElement(By.id("browser-toggle")).click();
    	WebElement BrowserInfoTable=driver.findElement(By.id("browser-info"));
    	Assert.assertTrue(BrowserInfoTable.isDisplayed(),"Not Visible");
    }
    @Test()
    public void Scroll() {
    	driver.get("https://practice.expandtesting.com/infinite-scroll");
    	JavascriptExecutor js = (JavascriptExecutor) driver;

    	for (int i = 0; i < 50; i++) {
    	    js.executeScript("window.scrollBy(0,500)");
    	    try {
    	        Thread.sleep(500);
    	    } catch (Exception e) {
    	       
    	    }
    	}
    }
    @Test
    public void File() {
        driver.get("https://practice.expandtesting.com/upload");
        driver.findElement(By.name("file")).sendKeys("C:\\Users\\ca\\Pictures\\Screenshot 2025-06-16 055132.png");
        wait.until(ExpectedConditions.elementToBeClickable(By.id("fileSubmit"))).click();
    }

}
