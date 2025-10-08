package base;


import org.testng.annotations.*;
import driver_manager.DriverFactory;
import utils.ConfigReader;


public class BaseTest {
	protected ConfigReader config;
	protected DriverFactory driver; 

	@BeforeMethod
	public void setUp()
	{
		driver=new DriverFactory();
		config=new ConfigReader();
		driver.initDriver(config.getProperty("browser"));
		driver.getDriver().get(config.getProperty("url"));
		driver.getDriver().manage().window().maximize();		
	}
	
	@AfterMethod
	public void tearDown() throws InterruptedException
	{
		Thread.sleep(3000);
	    driver.removeDriver();
	}
}
