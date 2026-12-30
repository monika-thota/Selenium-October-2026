package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.Checkoutpage;
import pages.Loginpage;
import pages.Logoutpage;
import pages.OrderCompletionpage;
import pages.ProductandCartpage;

public class EndtoEndTest extends BaseTest{
	
	@Test
	public void CompleteOrder() throws InterruptedException {
	Loginpage login = new Loginpage(driver);
    ProductandCartpage products = new ProductandCartpage(driver);
    Checkoutpage checkout = new Checkoutpage(driver);
    OrderCompletionpage order = new OrderCompletionpage(driver);
    Logoutpage logout = new Logoutpage(driver);
    
    Thread.sleep(3000);
    // Login
    login.login("standard_user", "secret_sauce");

    // Add product and proceed to checkout
    products.addProductToCart();
    products.clickShoppingCart();
    products.clickCheckout();

    // Enter checkout details
    checkout.checkout("Monu", "Monu", "500020");

    // Finish order
    order.clickFinish();

    // Verify confirmation message
    Assert.assertEquals(order.getConfirmationMessage(),"Thank you for your order!" );

    // Logout
    logout.logout();
}
		
		
		
}



	