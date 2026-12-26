package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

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
	
	@FindBy(id="finish")
	WebElement finishButton;
	
	@FindBy(className="complete-header")
	WebElement confirmationmessage;
	
	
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
		
	public void clickFinish() {
		finishButton.click();
	}
	
	public String getConfirmationMessage() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.visibilityOf(confirmationmessage));
	    return confirmationmessage.getText();
	}
	
	
}
