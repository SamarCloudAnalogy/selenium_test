package stepDefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import io.github.bonigarcia.wdm.WebDriverManager;
import io.cucumber.java.en.*;

import java.time.Duration;

public class LoginSteps {
    WebDriver driver;
    WebDriverWait wait;

    @Given("user is on login page")
    public void user_is_on_login_page() {
        WebDriverManager.chromedriver().setup();  // use this instead of hardcoding driver path
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/");
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @When("user enters username and password")
    public void user_enters_username_and_password() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username"))).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
    }
    @When("user enters invalid username and password")
    public void user_enters_invalid_username_and_password() {
    	 wait.until(ExpectedConditions.visibilityOfElementLocated((By.name("username")))).clear();
        driver.findElement(By.name("username")).sendKeys("wrongUser");
        driver.findElement(By.name("password")).clear();
        driver.findElement(By.name("password")).sendKeys("wrongPass");
    }

    @And("user click on login button")
    public void user_click_on_login_button() {
        driver.findElement(By.cssSelector("button[type='submit']")).click();
    }

    @Then("user land on home page")
    public void user_land_on_home_page() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Dashboard']")));
        WebElement dashboard = driver.findElement(By.xpath("//h6[text()='Dashboard']"));
        if (dashboard.isDisplayed()) {
            System.out.println("✅ Login Successful - User landed on Home Page");
        } else {
            System.out.println("❌ Login Failed");
        }
        driver.quit(); // Optional: close browser after test
    }
    

    @Then("user see error message")
    public void user_see_error_message() {
        WebElement error = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.cssSelector(".oxd-alert-content-text")));
        if (error.isDisplayed()) {
            System.out.println("✅ Invalid login attempt detected correctly.");
        } else {
            System.out.println("❌ Error message not displayed.");
        }
        driver.quit();
    }

}
