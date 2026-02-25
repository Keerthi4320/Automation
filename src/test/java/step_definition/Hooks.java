package step_definition;

import org.openqa.selenium.WebDriver;

import driverfactory.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Hooks {
	DriverFactory driversetup = new DriverFactory();
	@Before
	public void setup() {
		String browser = System.getProperty("browser");
		 driversetup.initDriver(browser);	
	}
	@After
	public void tearDown() throws InterruptedException {
		Thread.sleep(4000);
		 driversetup.getDriver().quit();
	}
}
