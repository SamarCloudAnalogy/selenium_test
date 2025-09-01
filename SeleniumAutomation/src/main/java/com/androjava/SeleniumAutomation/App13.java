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

public class App13 {
	static {

        System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "/src/main/java/Drivers/chromedriver.exe");

    }

    static WebDriver driver = new ChromeDriver();
    WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
   Actions actions = new Actions(driver);
    	@Test
        public void sampleTest() {
            driver.get("https://sample.clas.ufl.edu/iframe-url-test/");

            hover(By.id("menu-item-118"));
            hover(By.id("menu-item-336"));
            click(By.xpath("//li[@id='menu-item-336']/ul/li[3]/a"));

            driver.navigate().back();

            hover(By.id("menu-item-118"));
            click(By.xpath("//li[@id='menu-item-118']/ul/li[4]/a"));
            driver.navigate().back();

           
        }

       

        private void hover(By locator) {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            actions.moveToElement(element).perform();
        }

        
        private void click(By locator) {
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
            element.click();
        }
    }



