package stepdefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.*;
import pages.CartPage;
import pages.LoginPage;
import pages.PlaceOrderPage;
import utilities.ConfigReader;
import utilities.ScreenshotUtil;

public class Nopcommerce {

    static WebDriver driver;
    ConfigReader config;
    LoginPage loginPage;
    CartPage cartPage;
    PlaceOrderPage placeOrderPage;
    @Given("user launches browser and opens demoblaze website")
    public void user_launches_browser_and_opens_demoblaze_website() throws Exception {

        config = new ConfigReader();

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get(config.getBaseUrl());

       // ScreenshotUtil.takeScreenshot(driver,"Website_Launch");

        loginPage = new LoginPage(driver);
        cartPage=new CartPage(driver);
        placeOrderPage=new PlaceOrderPage(driver);
    }
    @When("user logs into the application")
    public void user_logs_into_the_application() throws Exception {

        loginPage.loginClick();

        loginPage.enterEmail(config.getUsername());
        loginPage.enterPassword(config.getPassword());

        loginPage.clickLogin();

        ScreenshotUtil.takeScreenshot(driver,"Login_Success");
    }
    @And("user adds product to cart")
    public void user_adds_product_to_cart() throws Exception {
    	cartPage.addFourProductsToCart();

    	driver.findElement(By.id("cartur")).click();

    	Thread.sleep(2000);

    	ScreenshotUtil.takeScreenshot(driver,"Cart_Items_Added");

       
    }
   

    @And("user removes item from cart")
    public void user_removes_item_from_cart() throws Exception {

        cartPage.removeItemFromCart();

        ScreenshotUtil.takeScreenshot(driver,"Item_Removed");
    }
    
    @And("user places order")
    public void user_places_order() throws Exception {

        placeOrderPage.placeOrder();

        ScreenshotUtil.takeScreenshot(driver,"Order_Placed");
    }
    @Then("user logout")
    public void user_logout() throws Exception {

        ScreenshotUtil.takeScreenshot(driver,"Before_Logout");

        loginPage.logoutButton();

        driver.close();
    }
    }