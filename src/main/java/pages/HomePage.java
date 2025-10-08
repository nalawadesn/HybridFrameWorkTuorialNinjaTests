package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import driver_manager.DriverFactory;

public class HomePage {
	
	private DriverFactory driverFromDF;
	private WebDriver driver;
	private By searchBox = By.name("search");
	private By searchButton= By.xpath("//button[@class='btn btn-default btn-lg']");
	public HomePage()
	{
		driverFromDF=new DriverFactory();
		driver=driverFromDF.getDriver();
	}
	
	public void searchProduct(String productName)
	{
		driver.findElement(searchBox).clear();
		driver.findElement(searchBox).sendKeys(productName);
	}
	
	public void clickOnSearchedButton()
	{
		driver.findElement(searchButton).click();		
	}
	
	public boolean validateProductAvailability(String productToBeChecked)
	{
		return driver.findElements(By.linkText(productToBeChecked)).size()>0;
	}
}
