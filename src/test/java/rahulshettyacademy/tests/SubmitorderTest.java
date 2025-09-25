package rahulshettyacademy.tests;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.CheckoutPage;
import rahulshettyacademy.pageobjects.ConfirmationPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;

public class SubmitorderTest {
	public static void main(String[] args) throws InterruptedException{
	
		String productName = "ZARA COAT 3";
		ChromeOptions options = new ChromeOptions();
	     // 1. Disable password manager popup
        Map<String, Object> prefs = new HashMap<String,Object>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        Map<String,Object> profile = new HashMap<String,Object>();
        profile.put("password_manager_leak_detection", false);
        prefs.put("profile", profile);
        options.setExperimentalOption("prefs", prefs);
	
		WebDriver driver = new ChromeDriver(options);
		LandingPage landingPage = new LandingPage(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		LandingPage landingpage = new LandingPage(driver);
		landingpage.goTo();
		ProductCatalogue productCatalogue =  landingpage.loginApplication("shetty@gmail.com", "Iamking@000");
		
		List<WebElement> products = productCatalogue.getproductList();
		productCatalogue.addProductToCart(productName);
		CartPage cartPage = productCatalogue.goToCartPage();
		
		Boolean match = cartPage.VerifyproductDisplay(productName);
		Assert.assertTrue(match);
		
		CheckoutPage checkoutPage = cartPage.goToCheckout();
		checkoutPage.selectCountry("india");
	    ConfirmationPage confirmationPage =	checkoutPage.submitOrder();
	     
	    String confrimationpage = confirmationPage.getConfirmationMessage();
	    
		
		
		
		
		
		
		
		
		
		
		
		
		
		//wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		
		
		//wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));
		
		
		
		
		 
		
		
		 
		
		 
		
		
		
		
		
		
		
		
		
		

		
	
	 
	
	
	

}
}
