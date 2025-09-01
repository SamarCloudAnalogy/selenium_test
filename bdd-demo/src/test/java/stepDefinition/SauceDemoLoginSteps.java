package stepDefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class SauceDemoLoginSteps {
    WebDriver driver;
    WebDriverWait wait;

    @Given("user is on SauceDemo login page")
    public void user_is_on_sauce_demo_login_page() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @When("user enters valid SauceDemo credentials")
    public void user_enters_valid_credentials() {
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
    }

    @And("user clicks login button")
    public void user_clicks_login_button() {
        driver.findElement(By.id("login-button")).click();
    }

    @Then("user lands on SauceDemo inventory page")
    public void user_lands_on_inventory_page() {
        WebElement inventory = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.cssSelector("span.title")));
        if (inventory.isDisplayed()) {
            System.out.println("✅ SauceDemo login successful.");
        } else {
            System.out.println("❌ Login failed.");
        }
        driver.quit();
    }
}

