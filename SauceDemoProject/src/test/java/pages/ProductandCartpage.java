package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductandCartpage {
	
	WebDriver driver;
	
	@FindBy(id="add-to-cart-test.allthethings()-t-shirt-(red)") 
	WebElement addToCart;
	
	@FindBy(className="shopping_cart_link")
	WebElement shoppingcart;
	
	@FindBy(id="checkout")
	WebElement checkoutButton;
	
	public ProductandCartpage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void addProductToCart() {
		addToCart.click();
	}
	
	public void clickShoppingCart() {
	shoppingcart.click();
	}
	
	public void clickCheckout() {
		
		checkoutButton.click();
		}
	
	
}
