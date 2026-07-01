package pages;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import utils.ElementActions;

public class BookStoreLandingPage {

	private WebDriver driver;
	private ElementActions actions;

	private By bookTitleNamesList = By.xpath("//span[contains(@id,'see-book')]/a");
	private By searchBoxField = By.id("searchBox");
	private By gotoStoreButton = By.id("gotoStore");
	private By rowsPerPageDropdown = By.xpath("//select[@aria-label='rows per page']");
	private By rowsList = By.xpath("//div[@class='rt-tr-group']");

	public BookStoreLandingPage(WebDriver driver) {
		this.driver = driver;
		actions = new ElementActions(driver);
	}

	public void verifySearchField() {
		actions.scrollAndClick(gotoStoreButton);
		List<WebElement> productList = actions.getElements(bookTitleNamesList);
		List<String> productNames = productList.stream().map(WebElement::getText).collect(Collectors.toList());
		if (productNames.size() < 2) {
			throw new RuntimeException("Less than 2 products found!");
		}
		String secondProduct = productNames.get(1);
		actions.enterText(searchBoxField, secondProduct);
		List<WebElement> searchResults = actions.getElements(bookTitleNamesList);

		boolean matchFound = searchResults.stream().map(WebElement::getText)
				.anyMatch(result -> result.equalsIgnoreCase(secondProduct));
		Assert.assertTrue(matchFound, "The second product '" + secondProduct + "' was not found in search results!");
	}

	public void verifyRowsPerPage() throws InterruptedException {
		List<Integer> values = Arrays.asList(5, 10, 20, 25, 50, 100);
		for (int value : values) {
			actions.selectByValue(rowsPerPageDropdown, String.valueOf(value));
			Assert.assertEquals(value, actions.getElements(rowsList).size());
		}
	}

	public void verifyGoToStore(String gotostore) {
		Assert.assertEquals(gotostore, actions.getElement(gotoStoreButton).getText());
	}

}
