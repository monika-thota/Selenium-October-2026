package pages;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class Checkoutpage {
	WebDriver driver;
	
	@FindBy(id ="first-name")
	WebElement firstname;
	
	@FindBy(id ="last-name")
	WebElement lastname;
	
	@FindBy(id ="postal-code")
	WebElement postalcode;
	
	@FindBy(id="continue")
	WebElement continueButton;
	
	
	
	public Checkoutpage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}	
	
	public void checkout(String fname, String lname, String postal) {
		firstname.sendKeys(fname);
		lastname.sendKeys(lname);
		postalcode.sendKeys(postal);
		continueButton.click();	
	}
	
	
	
}
