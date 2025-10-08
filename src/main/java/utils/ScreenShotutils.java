package utils;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;

import driver_manager.DriverFactory;

public class ScreenShotutils {

	private static WebDriver driver;
	public static String captureScreenShot(String failedMethodName)
	{
		DriverFactory driv=new DriverFactory();
		driver=driv.getDriver();
		File file=((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		String currentTimeStamp=new SimpleDateFormat("yyyyMMdd_HHmmSS").format(new Date());
		String path=System.getProperty("user.dir")+"/Screenshots/"+failedMethodName+currentTimeStamp+".png";
		
		try
		{
			FileUtils.copyFile(file,new File(path));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			System.out.println("File Doesn't exists");
			e.printStackTrace();
		}
		return path;
	}
}
