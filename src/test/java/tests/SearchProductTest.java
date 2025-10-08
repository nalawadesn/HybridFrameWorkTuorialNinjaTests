package tests;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import data_providers.DataProviders;
import pages.HomePage;

public class SearchProductTest extends BaseTest {

	
	@Test(dataProvider="ProvidesProductData", dataProviderClass=DataProviders.class)
	public void getProductData(String productName, String expectdProductName)
	{
		HomePage home=new HomePage();
		home.searchProduct(productName);
		home.clickOnSearchedButton();
		Assert.assertTrue(home.validateProductAvailability(expectdProductName),expectdProductName+" product not found!!");
		
	}
	


}
