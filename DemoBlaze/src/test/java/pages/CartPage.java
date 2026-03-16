package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        js = (JavascriptExecutor) driver;
        PageFactory.initElements(driver, this);
    }

    // Locators
    @FindBy(xpath = "//div[@id='tbodyid']//h4/a")
    List<WebElement> products;

    @FindBy(xpath = "//a[text()='Add to cart']")
    WebElement addToCartBtn;

    @FindBy(id = "nava")
    WebElement homeLink;

    @FindBy(id = "cartur")
    WebElement cartLink;

    @FindBy(xpath = "//a[text()='Delete']")
    WebElement deleteBtn;

    // Highlight element
    public void highlight(WebElement element) {
        js.executeScript("arguments[0].style.border='4px solid yellow'", element);
    }

    // Add 4 products to cart
    public void addFourProductsToCart() throws Exception {

        // Scroll down
        js.executeScript("window.scrollBy(0,300)");

        for (int i = 0; i < 4; i++) {

            highlight(products.get(i));
            products.get(i).click();

            wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn));

            highlight(addToCartBtn);
            addToCartBtn.click();

            Thread.sleep(2000);
            driver.switchTo().alert().accept();

            Thread.sleep(1000);

            highlight(homeLink);
            homeLink.click();

            // Scroll down again to see products
            js.executeScript("window.scrollBy(0,500)");

            Thread.sleep(2000);
        }

        // Scroll back up
        js.executeScript("window.scrollBy(0,-500)");
    }

    // Remove item from cart
    public void removeItemFromCart() throws Exception {

        highlight(cartLink);
        cartLink.click();

        Thread.sleep(2000);

        highlight(deleteBtn);
        deleteBtn.click();

        Thread.sleep(2000);
    }
}















/*package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {

    WebDriver driver;
    WebDriverWait wait;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    // Locators
    @FindBy(xpath = "//div[@id='tbodyid']//h4/a")
    List<WebElement> products;

    @FindBy(xpath = "//a[text()='Add to cart']")
    WebElement addToCartBtn;

    @FindBy(id = "nava")
    WebElement homeLink;

    @FindBy(id = "cartur")
    WebElement cartLink;

    @FindBy(xpath = "//a[text()='Delete']")
    WebElement deleteBtn;
    
    public void highlight(WebElement element) {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].style.border='5px solid yellow'",
                element);
    }

    // Add 4 products
   
    public void addFourProductsToCart() throws Exception {
    	
    	JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,300)");

        for (int i = 0; i < 4; i++) {

            products.get(i).click();
            wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn));

            addToCartBtn.click();

            Thread.sleep(3000);
            driver.switchTo().alert().accept();

            homeLink.click();
            JavascriptExecutor jsp = (JavascriptExecutor) driver;
    		jsp.executeScript("window.scrollBy(0,500)");
            

            Thread.sleep(2000);
        }
        JavascriptExecutor jsp = (JavascriptExecutor) driver;
		jsp.executeScript("window.scrollBy(0,-500)");
        
    }

    // Remove one item
    public void removeItemFromCart() throws Exception {

        cartLink.click();

        Thread.sleep(2000);

        deleteBtn.click();
        Thread.sleep(2000);
    }
}*/