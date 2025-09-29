package pages;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import initialization.ConfigManager;
import initialization.DriverManager;
import utilities.LoggerUtil;


public class BasePage {

	protected WebDriver driver;

	protected WebDriverWait wait;

	public BasePage() {

		this.driver = DriverManager.getDriver();

		this.wait = new WebDriverWait(driver,Duration.ofSeconds(Integer.parseInt(ConfigManager.getExplicitwait())));

		PageFactory.initElements(driver, this);

	}


	protected void click (WebElement element , String elementName) {


		try {

			wait.until(ExpectedConditions.elementToBeClickable(element));

			element.click();

			LoggerUtil.info("Clicked element : " + elementName);



		}catch(Exception e) {



			LoggerUtil.error("Failed to click element : " + elementName);



			throw e;



		}



	}



	protected void type(WebElement element, String text, String elementName) {



		try {



			wait.until(ExpectedConditions.visibilityOf(element));



			element.clear();



			element.sendKeys(text);



			LoggerUtil.info("Typed value as " + text + "to element" + elementName );



		}catch(Exception e) {



			LoggerUtil.error("Failed to click element " +text + "to element : "+ elementName);



			throw e;



		}



	}



	protected String getText(WebElement element, String elementName) {



		try {



			wait.until(ExpectedConditions.visibilityOf(element));



			String text = element.getText();



			LoggerUtil.info("Successfully read the value as : " + text + "to element" + elementName);



			return text;



		}catch(Exception e) {



			LoggerUtil.error("Failed to read the value from element " + elementName);



			throw e;



		}



	}



	protected boolean isElementDisplayed(WebElement element, String elementName) {



		try {



			wait.until(ExpectedConditions.visibilityOf(element));



			boolean isDisplayed = element.isDisplayed();



			LoggerUtil.info("Successfully displayed element : " + elementName);



			return isDisplayed;


		}catch(Exception e) {

			LoggerUtil.error("Element not displayed" + elementName);

			throw e;

		}
	}

}