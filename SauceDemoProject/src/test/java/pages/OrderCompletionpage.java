package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OrderCompletionpage {
	WebDriver driver;
	
	@FindBy(id="finish")
	WebElement finishButton;
	
	@FindBy(className="complete-header")
	WebElement confirmationmessage;
	
	public  OrderCompletionpage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
	public void clickFinish() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(finishButton));
		finishButton.click();
	}
	
	public String getConfirmationMessage() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.visibilityOf(confirmationmessage));
	    return confirmationmessage.getText();
	}
}
