package data_providers;

import org.testng.annotations.DataProvider;
import utils.Excelutils;

public class DataProviders {
	
	
@DataProvider(name="ProvidesProductData")
public static Object[][] provideProductData()
{
	return Excelutils.getExcelData("SearchData");
}

@DataProvider(name="ProvidesCredentialsData")
public static Object[][] provideCredentialsData()
{
	return Excelutils.getExcelData("LoginCredentials");
}


}
