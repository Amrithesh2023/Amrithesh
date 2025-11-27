package pageobject;

import org.openqa.selenium.WebDriver;

public class BasePage {
	protected WebDriver driver;  //null
	//Initialization
public BasePage(WebDriver driver) {
this.driver=driver;
}

}
