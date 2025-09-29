package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import initialization.ConfigManager;
import utilities.LoggerUtil;

public class LoginPage extends BasePage {

    @FindBy(id="user-name")
    private WebElement username;
    
    @FindBy(id="password")
    private WebElement password;

    @FindBy(id="login-button")
    private WebElement loginButton;

    @FindBy(className = "shopping_cart_link")
    private WebElement shoppingCartLink;

    public LoginPage() {
        super();
        PageFactory.initElements(driver, this);
    }

    public void navigateToLoginPage() {
        driver.get(ConfigManager.getBaseUrl());
        LoggerUtil.info("Navigated to website base url : " + ConfigManager.getBaseUrl());
    }

    public void login() {
        type(username, ConfigManager.getProperty("valid.username"), "UserName");
        type(password, ConfigManager.getProperty("valid.password"), "Password");
        click(loginButton, "Login Button");
        
        wait.until(ExpectedConditions.visibilityOf(shoppingCartLink));
        LoggerUtil.info("Login successful. Waited for the products page to load.");
    }

    public void loginWithCredentials(String user, String pass) {
        type(username, user, "UserName");
        type(password, pass, "Password");
        click(loginButton, "Login Button");
    }

    public boolean isErrorMessageDisplayed() {
       
        return driver.getPageSource().contains("Epic sadface: ");
    }
}
