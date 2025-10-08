package listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import reports.ExtentReport;
import utils.ScreenShotutils;

public class TestListners implements ITestListener{
	
	private ExtentReports report;
	private static ThreadLocal<ExtentTest> test=new ThreadLocal<>();

	@Override
	public void onTestStart(ITestResult result) {
		ExtentTest tests=report.createTest(result.getMethod().getMethodName());
		test.set(tests);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		test.get().pass(result.getMethod().getMethodName()+ " Test is passed");
		test.remove();
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String path=ScreenShotutils.captureScreenShot(result.getMethod().getMethodName());
		test.get().addScreenCaptureFromPath(path);
		test.get().fail(result.getMethod().getMethodName()+ " Test is failed");
		test.remove();
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		test.get().skip(result.getMethod().getMethodName()+ " Test is passed");
		test.remove();
	}


	@Override
	public void onStart(ITestContext context) {
		report=ExtentReport.getReportInstace();		
	}

	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
	      report.flush();
	}
	

}
