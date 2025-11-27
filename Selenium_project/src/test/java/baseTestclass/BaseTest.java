package baseTestclass;

import org.openqa.selenium.WebDriver;

import browsermanager.BrowserFactory;
import pageobject.LoginPage;

public class BaseTest {
	private WebDriver driver;
	protected LoginPage lp;
	@BeforeClass
	public void configApplication() {
		BrowserFactory factory = new BrowserFactory();
		driver = factory.initBrowser("chrome", "https://demoapps.qspiders.com/ui/login?scenario=1");
		lp = new LoginPage(driver);
	}
	@AfterClass
	public void terminateApplication() {
		driver.quit();
	}

}
