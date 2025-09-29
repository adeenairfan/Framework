package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utilities.LoggerUtil;

public class CheckoutPage extends BasePage {

    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(id = "first-name")
    private WebElement firstName;

    @FindBy(id = "last-name")
    private WebElement lastName;

    @FindBy(id = "postal-code")
    private WebElement postalCode;

    @FindBy(id = "continue")
    private WebElement continueButton;

    @FindBy(id = "cancel")
    private WebElement cancelButton;

    @FindBy(id = "finish")
    private WebElement finishButton;

    @FindBy(className = "complete-header")
    private WebElement completeHeader;

    public CheckoutPage() {
        super();
        PageFactory.initElements(driver, this);
    }

    public boolean isCheckoutPageDisplayed() {
        wait.until(ExpectedConditions.visibilityOf(pageTitle));
        return pageTitle.getText().equals("Checkout: Your Information");
    }

    public void fillCheckoutForm(String fName, String lName, String pCode) {
        type(firstName, fName, "First Name");
        type(lastName, lName, "Last Name");
        type(postalCode, pCode, "Postal Code");
        LoggerUtil.info("Filled checkout form with user details.");
    }
    
    public void continueCheckout() {
        click(continueButton, "Continue Button");
        LoggerUtil.info("Clicked on continue.");
    }

    public boolean isOverviewPageDisplayed() {
        wait.until(ExpectedConditions.visibilityOf(pageTitle));
        return pageTitle.getText().equals("Checkout: Overview");
    }
    
    public void finishCheckout() {
        click(finishButton, "Finish Button");
        LoggerUtil.info("Clicked on finish to complete the order.");
    }

    public boolean isCheckoutComplete() {
        wait.until(ExpectedConditions.visibilityOf(completeHeader));
        return completeHeader.getText().equals("Thank you for your order!");
    }
    
    public void cancelCheckout() {
        click(cancelButton, "Cancel Button");
        LoggerUtil.info("Canceled the checkout process.");
    }
}
