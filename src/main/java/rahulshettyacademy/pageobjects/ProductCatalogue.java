package rahulshettyacademy.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.AbstractComponents;

public class ProductCatalogue extends AbstractComponents {

	
	WebDriver driver;
		
		public ProductCatalogue(WebDriver driver) {
			
			super (driver);
			
			this.driver = driver;
			PageFactory.initElements(driver, this);
			
		}
	
		
		// Page factory
		//List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));

		@FindBy(css = ".mb-3")
	      List<WebElement> products;
		@FindBy(css = ".ng-animating")
	      WebElement spinner;
		By productsBy = By.cssSelector(".mb-3");
		By addToCart = By.xpath("//button[@routerlink='/dashboard/cart']");
		By toastMessage = By.cssSelector("#toast-container");
		By addToCartbtn = By.xpath("//button[@class ='btn w-10 rounded']");
		public List<WebElement> getproductList(){
			
			
			waitForElementToAppear(productsBy);
			return products;
			
		}
		public WebElement getProductByName(String productName) {
			
			WebElement prod = products.stream().filter(product-> 
			product.findElement(By.cssSelector("b")).getText().equalsIgnoreCase("ZARA COAT 3")).findFirst().orElse(null);
			
			
			return prod;
		}
		public void addProductToCart(String productName) throws InterruptedException {
			Thread.sleep(2000);
			WebElement prod = getProductByName(productName);
			prod.findElement(addToCart).click();
			waitForElementToAppear(toastMessage);
			//waitForElementToDisappear(spinner);
			
			
		}
		
		
	}


