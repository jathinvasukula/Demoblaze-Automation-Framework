package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utilities.ExcelReader;

public class RegisterPage {

    WebDriver driver;
    public static String generatedEmail;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    public void registerUser() throws Exception {
    	
    	driver.findElement(By.linkText("Register")).click();

        Thread.sleep(2000);

        String firstname = ExcelReader.getData("Register",1,0);
        String lastname = ExcelReader.getData("Register",1,1);
        String password = ExcelReader.getData("Register",1,2);

        generatedEmail = "user" + System.currentTimeMillis() + "@gmail.com";

        driver.findElement(By.id("FirstName")).sendKeys(firstname);
        Thread.sleep(1000);

        driver.findElement(By.id("LastName")).sendKeys(lastname);
        Thread.sleep(1000);

        driver.findElement(By.id("Email")).sendKeys(generatedEmail);
        Thread.sleep(1000);

        driver.findElement(By.id("Password")).sendKeys(password);
        Thread.sleep(1000);

        driver.findElement(By.id("ConfirmPassword")).sendKeys(password);
        Thread.sleep(2000);

        driver.findElement(By.id("register-button")).click();
    }

    public void logout() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Log out")));

        driver.findElement(By.linkText("Log out")).click();
    }
}