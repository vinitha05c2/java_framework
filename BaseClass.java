package testcomponents;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.Listeners;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import io.github.bonigarcia.wdm.WebDriverManager;
import pages.BookStoreLandingPage;
import pages.LoginPage;
import utils.ConfigReader;
import utils.DriverProvider;

@Listeners(utils.TestListener.class)
public class BaseClass implements DriverProvider {

	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

	public static WebDriver getDriverThreadLocal() {
		return driver.get();
	}

	protected LoginPage lp;
	protected BookStoreLandingPage bslp;

	@BeforeMethod
	public void setUp() {
	    String browser = ConfigReader.getProperty("browser").toLowerCase();
	    WebDriver localDriver;

	    switch (browser) {
	        case "chrome":
	            WebDriverManager.chromedriver().setup();
	            ChromeOptions chromeOptions = new ChromeOptions();
	            chromeOptions.addArguments("--incognito");
	            localDriver = new ChromeDriver(chromeOptions);
	            break;

	        case "edge":
	            WebDriverManager.edgedriver().setup();
	            EdgeOptions edgeOptions = new EdgeOptions();
	            edgeOptions.addArguments("--inprivate");
	            localDriver = new EdgeDriver(edgeOptions);
	            break;

	        default:
	            throw new RuntimeException("Unsupported browser: " + browser);
	    }

	    driver.set(localDriver); 
	    localDriver.manage().window().maximize();
	    localDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	    localDriver.get(ConfigReader.getProperty("baseURL"));

	    lp = new LoginPage(localDriver);
	    bslp = new BookStoreLandingPage(localDriver);
	}


	@AfterMethod
	public void tearDown() {
		if (driver.get() != null) {
			driver.get().quit();
			driver.remove();
		}
	}

	@Override
	public WebDriver getDriver() {
		return driver.get();
	}

}
