package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.LoggerUtil;

import java.util.List;

public class CartPage extends BasePage {

    @FindBy(className = "cart_item")
    private List<WebElement> cartItems;

    @FindBy(className = "shopping_cart_badge")
    private WebElement cartHighlighter;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    @FindBy(className = "removed_cart_item")
    private List<WebElement> removedItems;
    
    @FindBy(xpath = "//button[text()='Remove']")
    private WebElement firstRemoveButton;

    @FindBy(className = "cart_list")
    private WebElement cartList;

    public CartPage() {
        super();
        PageFactory.initElements(driver, this);
    }
    
    public boolean verifyItemInCart() {
        return !cartItems.isEmpty();
    }
    
    public int getCartItemCount() {
        return cartItems.size();
    }

    public boolean isCartEmpty() {
        try {
            return !cartHighlighter.isDisplayed();
        } catch (Exception e) {
            return true;
        }
    }

    public void removeItemFromCart() {
        click(firstRemoveButton, "First Remove Button");
        LoggerUtil.info("Successfully removed the first item from the cart.");
    }

    public void clickCheckout() {
        click(checkoutButton, "Checkout Button");
        LoggerUtil.info("Clicked on the Checkout button.");
    }
}
