package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import utils.ElementActions;

public class LoginPage {

	private WebDriver driver;
	private ElementActions actions;

	private By usernameField = By.id("userName");
	private By passwordField = By.id("password");
	private By loginButton = By.id("login");
	private By userNameValue = By.xpath("//label[contains(@id,'userName') and contains(@id,'value')]");
	private By WelcomeToLoginScreenTxt = By.xpath("//h5[text()='Login in Book Store']");

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		actions = new ElementActions(driver);
	}

	public void login(String username, String password) throws InterruptedException {
		actions.enterText(usernameField, username);
		actions.enterText(passwordField, password);
		actions.scrollAndClick(loginButton);
		actions.waitForElementVisible(userNameValue, 10);
		Assert.assertEquals(actions.getElement(userNameValue).getText(), username);
	}

	public void verifyWelcomeLoginScreen() {
		Assert.assertTrue(actions.getElement(WelcomeToLoginScreenTxt).isDisplayed());
	}

}
