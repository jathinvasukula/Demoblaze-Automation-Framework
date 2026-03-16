package pages;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

//import io.cucumber.messages.types.Duration;

public class LoginPage {

    WebDriver driver;

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Locators

    @FindBy(id="login2")
    WebElement loginLink;

    @FindBy(id="loginusername")
    WebElement username;

    @FindBy(id="loginpassword")
    WebElement password;

    @FindBy(xpath="//button[text()='Log in']")
    WebElement loginButton;
    
    @FindBy(xpath="//a[@id='logout2']")WebElement logout;
    
    public void highlight(WebElement element) {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].style.border='5px solid yellow'",
                element);
    }

    // Actions / Methods
    public void logoutButton() throws Exception
    {
    	Thread.sleep(2000);
    	logout.click();
    }
    public void loginClick() {
    	highlight(loginLink);
        loginLink.click();
    }
    public void enterEmail(String user) throws Exception {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOf(username));

        highlight(username);
        username.sendKeys(user);
    }
//    public void enterEmail(String user) {
//    	highlight(username);
//        username.sendKeys(user);
//    }

    public void enterPassword(String pass) {
    	highlight(password);
        password.sendKeys(pass);
    }

    public void clickLogin() throws Exception {
    	highlight(loginButton);
        loginButton.click();
        Thread.sleep(1000);
    }
}