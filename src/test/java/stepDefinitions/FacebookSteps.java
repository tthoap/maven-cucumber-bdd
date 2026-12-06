package stepDefinitions;


import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;

import java.time.Duration;

public class FacebookSteps {
    WebDriver driver;
    @Given("^Open facebook app$")
    public void openFacebookApp() {
        WebDriverManager.firefoxdriver().setup();
        driver = new FirefoxDriver();
        driver.get("https://www.facebook.com");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
    }

    @Then("Input to username textbox")
    public void inputToUsernameTextbox() {
        driver.findElement(By.name("email")).sendKeys("admin");
    }
    @Then("Input to password textbox")
    public void inputToPasswordTextbox() {
        driver.findElement(By.name("pass")).sendKeys("123456");
    }
    @Then("Click submit button")
    public void clickSubmitButton() {
        driver.findElement(By.xpath("//span[text()='Log in']")).click();
    }

    @Then("Input to username textbox with {string}")
    public void inputToUsernameTextboxWith(String email) {
        driver.findElement(By.name("email")).sendKeys(email);
    }
    @Then("Input to password textbox with {string}")
    public void inputToPasswordTextboxWith(String password) {
        driver.findElement(By.name("pass")).sendKeys(password);
    }
    @Then("Input to username textbox with {string} and password textbox with {string}")
    public void inputToUsernameTextboxWithAndPasswordTextboxWith(String email, String password) {
        driver.findElement(By.name("email")).sendKeys(email);
        driver.findElement(By.name("pass")).sendKeys(password);
    }
    @And("^Close Application$")
    public void closeApplication() {
        driver.quit();
    }
}
