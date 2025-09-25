package rahulshettyacademy.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.AbstractComponents;

public class CheckoutPage extends AbstractComponents{
	WebDriver driver;
	 public CheckoutPage(WebDriver driver) {
		 
		 super(driver);
		 this.driver=driver;
		 PageFactory.initElements(driver, this);
		 
	 }
	 
	 @FindBy(css = "placeholder = 'Select Country']")
	 WebElement country;
	 
	 
	 @FindBy (xpath = "(//a[normalize-space()='Place Order'])[1]")
	 WebElement submit;
	 
	 @FindBy (xpath = "(//button[@type='button'])[2]")
	 WebElement selectCountry;
	 
	 By results = By.cssSelector(".ta-results");
	 
public void selectCountry(String countryName) {
	Actions a = new Actions(driver);
	a.sendKeys(country, countryName).build().perform();
	waitForElementToAppear(By.cssSelector(".ta-results"));
	
	selectCountry.click();
}
public ConfirmationPage submitOrder(){
	
	submit.click();
	JavascriptExecutor js = (JavascriptExecutor) driver;
	js.executeScript("arguments[0].click();", submit);
	return new ConfirmationPage(driver);
	
	
}
	 
	 
}
