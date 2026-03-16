package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
//import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utilities.ScreenshotUtil;

public class PlaceOrderPage {

    WebDriver driver;
    WebDriverWait wait;

    public PlaceOrderPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Locators

    @FindBy(xpath = "//button[text()='Place Order']")
    WebElement placeOrderBtn;

    @FindBy(id = "name")
    WebElement name;

    @FindBy(id = "country")
    WebElement country;

    @FindBy(id = "city")
    WebElement city;

    @FindBy(id = "card")
    WebElement card;

    @FindBy(id = "month")
    WebElement month;

    @FindBy(id = "year")
    WebElement year;

    @FindBy(xpath = "//button[text()='Purchase']")
    WebElement purchaseBtn;

    @FindBy(xpath = "//button[text()='OK']")
    WebElement okBtn;
    
    @FindBy(id="logout2")
    WebElement logoutBtn;
    
    public void highlight(WebElement element) {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].style.border='5px solid yellow'",
                element);
    }

    // Method

    public void placeOrder() throws Exception {
    	
    	Thread.sleep(2000);
    	highlight(placeOrderBtn);
        placeOrderBtn.click();

        Thread.sleep(2000);
        highlight(name);
        name.sendKeys("Bhavana");
        highlight(country);
        country.sendKeys("India");
        Thread.sleep(2000);
        highlight(city);
        city.sendKeys("Hyderabad");
        highlight(card);
        card.sendKeys("12345678");
        highlight(month);
        month.sendKeys("June");
        highlight(year);
        year.sendKeys("2026");
        Thread.sleep(3000);
        highlight(purchaseBtn);
        purchaseBtn.click();

        Thread.sleep(2000);

        ScreenshotUtil.takeScreenshot(driver,"Order_Success_Popup");

        okBtn.click();
                
        Thread.sleep(2000);
//        wait.until(ExpectedConditions.elementToBeClickable(logoutBtn));
        highlight(logoutBtn);
        logoutBtn.click();
    }
}