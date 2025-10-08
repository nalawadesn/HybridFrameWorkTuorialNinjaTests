package driver_manager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {
	
	private static ThreadLocal<WebDriver> driver=new ThreadLocal<>();
	
	public WebDriver getDriver()
	{
		return driver.get();
	}
	public void setDriver(WebDriver driverInstance)
	{
		driver.set(driverInstance);
	}
	public void removeDriver()
	{
		driver.get().quit();
		driver.remove();
	}
	
	public void initDriver(String browserName)
	{
		WebDriver driverInstance;
		switch(browserName.toLowerCase())
		{
		case "chrome" :
			WebDriverManager.chromedriver().setup();
			driverInstance=new ChromeDriver();
			break;
			
		case "edge" :
			WebDriverManager.edgedriver().setup();
			driverInstance=new EdgeDriver();
			break;
			
		case "firefox" :
			WebDriverManager.firefoxdriver().setup();
			driverInstance=new FirefoxDriver();
			break;
			
		default :
			WebDriverManager.chromedriver().setup();
			driverInstance=new ChromeDriver();
			break;
		}
		driver.set(driverInstance);
	
	}

}
