package testdata;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductsPage;
import pages.CartPage;
import pages.CheckoutPage;

public class ShoppingTest extends BaseTest {

    @Test(description = "Verify successful login with valid credentials")
    public void testSuccessfulLogin() {
        LoginPage loginPage = new LoginPage();
        loginPage.navigateToLoginPage();
        loginPage.login();
        
     
        ProductsPage productsPage = new ProductsPage();
        Assert.assertTrue(productsPage.isOnProductsPage(), "Failed to navigate to the products page after successful login.");
    }

    @Test(description = "Verify adding a single item to the cart")
    public void testAddItemToCart() {
        LoginPage loginPage = new LoginPage();
        loginPage.navigateToLoginPage();
        loginPage.login();

        ProductsPage productsPage = new ProductsPage();
        productsPage.addFirstProductToCart();
        productsPage.navigateToCart();

        CartPage cartPage = new CartPage();
        Assert.assertTrue(cartPage.verifyItemInCart(), "Item was not added to the cart.");
        Assert.assertEquals(cartPage.getCartItemCount(), 1, "Cart item count is incorrect.");
    }

    @Test(description = "Verify removing a single item from the cart")
    public void testRemoveItemFromCart() {
        LoginPage loginPage = new LoginPage();
        loginPage.navigateToLoginPage();
        loginPage.login();

        ProductsPage productsPage = new ProductsPage();
        productsPage.addFirstProductToCart();
        productsPage.navigateToCart();

        CartPage cartPage = new CartPage();
        Assert.assertFalse(cartPage.isCartEmpty(), "Cart should not be empty before removal.");
        cartPage.removeItemFromCart();
        
        Assert.assertTrue(cartPage.isCartEmpty(), "Cart was not emptied after removing the item.");
    }

    @Test(description = "Verify successful checkout flow")
    public void testSuccessfulCheckout() {
        LoginPage loginPage = new LoginPage();
        loginPage.navigateToLoginPage();
        loginPage.login();
        
        ProductsPage productsPage = new ProductsPage();
        productsPage.addFirstProductToCart();
        productsPage.navigateToCart();

        CartPage cartPage = new CartPage();
        cartPage.clickCheckout();

        CheckoutPage checkoutPage = new CheckoutPage();
        Assert.assertTrue(checkoutPage.isCheckoutPageDisplayed(), "Failed to navigate to checkout page.");
        
        checkoutPage.fillCheckoutForm("John", "Doe", "12345");
        checkoutPage.continueCheckout();
        
        Assert.assertTrue(checkoutPage.isOverviewPageDisplayed(), "Failed to navigate to checkout overview page.");
        
        checkoutPage.finishCheckout();

        Assert.assertTrue(checkoutPage.isCheckoutComplete(), "Failed to complete the checkout process.");
    }
}
