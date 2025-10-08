package reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReport {
	private static ExtentReports report;
	
	public static ExtentReports getReportInstace()
	{
		if(report==null)
		{
			report=new ExtentReports();
			ExtentSparkReporter spark=new ExtentSparkReporter("TestReports");
			spark.config().setDocumentTitle("Tutorial Ninja Test");
			spark.config().setReportName("Search Tests");
			report.attachReporter(spark);
			report.setSystemInfo("os",System.getProperty("os.name"));	
		}
		
		return report;
	}
}
