package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import utilities.LoggerUtil;
import java.util.List;
import java.util.ArrayList;

public class ProductsPage extends BasePage {

    @FindBy(xpath= "(//button[contains(text(), 'ADD TO CART')])[1]")
    private WebElement firstItemAddToCartButton;

    @FindBy(xpath= "(//button[contains(text(), 'Remove')])[1]")
    private WebElement firstItemRemoveButton;

    @FindBy(xpath= "//div[@id= 'shopping_cart_container']//span")
    private List<WebElement> cartHighlighter;

    @FindBy(id = "shopping_cart_container")
    private WebElement shoppingCartContainer;
    
    @FindBy(xpath = "//button[contains(text(), 'Add to cart')]")
    private List<WebElement> addToCartButtons;

    @FindBy(className = "product_sort_container")
    private WebElement sortDropdown;

    @FindBy(className = "inventory_item_price")
    private List<WebElement> itemPrices;

    public ProductsPage() {
        super();
        PageFactory.initElements(driver, this);
    }

    public void addFirstProductToCart() {
        click(firstItemAddToCartButton, "First Item Add To Cart Button");
    }

    public void removeFirstProductFromCart() {
        click(firstItemRemoveButton, "First Item Remove Button");
    }

    public void addMultipleProductsToCart(int count) {
        for (int i = 0; i < count && i < addToCartButtons.size(); i++) {
            click(addToCartButtons.get(i), "Product " + (i + 1) + " Add to Cart Button");
        }
        LoggerUtil.info("Added " + count + " items to the cart.");
    }

    public boolean verifyOneItemAddedToCart() {
        if(!cartHighlighter.isEmpty() && getText(cartHighlighter.get(0), "Cart highlighter icon").equals("1")) {
            LoggerUtil.info("Successfully verified that 1 item was added to the cart.");
            return true;
        } else {
            LoggerUtil.error("Failed to verify that 1 item was added to the cart.");
            return false;
        }
    }

    public boolean isCartEmpty() {
        if (cartHighlighter.isEmpty()) {
            LoggerUtil.info("Successfully verified the cart is empty.");
            return true;
        } else {
            return false;
        }
    }

    public int getCartItemCount() {
        if (!cartHighlighter.isEmpty()) {
            return Integer.parseInt(getText(cartHighlighter.get(0), "Cart Item Count"));
        }
        return 0;
    }

    public void navigateToCart() {
        click(shoppingCartContainer, "Shopping Cart Icon");
    }

    public boolean isOnProductsPage() {
        try {
            isElementDisplayed(shoppingCartContainer, "Products page");
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void selectSortOption(String optionText) {
        Select select = new Select(sortDropdown);
        select.selectByVisibleText(optionText);
        LoggerUtil.info("Selected sort option: " + optionText);
    }

    public List<Double> getPricesAsList() {
        List<Double> prices = new ArrayList<>();
        for (WebElement priceElement : itemPrices) {
            String priceText = priceElement.getText().replace("$", "");
            prices.add(Double.parseDouble(priceText));
        }
        return prices;
    }
}
