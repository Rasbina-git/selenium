package listener;

import java.io.File;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import config.BaseClass;

public class ListenerImplementation implements ITestListener,ISuiteListener
{
	public ExtentReports report;
	public ExtentTest test;
	@Override
	public void onTestStart(ITestResult result) {
		test=report.createTest(result.getMethod().getMethodName());
		test.log(Status.INFO, "====="+result.getMethod().getMethodName()+"execution started");
		
		
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		test.log(Status.PASS, "====="+result.getMethod().getMethodName()+"execution successfully done");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String testname=result.getMethod().getMethodName();
		Date d=new Date();
		String newdate=d.toString().replace(" ","_").replace(":","_");
		TakesScreenshot ts=(TakesScreenshot)BaseClass.sdriver;
		String temp=ts.getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(temp, testname+newdate);
		test.log(Status.FAIL, "====="+result.getMethod().getMethodName()+"execution failed");
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		test.log(Status.SKIP, "====="+result.getMethod().getMethodName()+"execution skipped");
	}

	@Override
	public void onStart(ISuite suite) {
		Date d=new Date();
		String newdate=d.toString().replace(" ", "_").replace(":","_");
		ExtentSparkReporter spark=new ExtentSparkReporter("./AdvanceReport/report"+newdate+".html");
		spark.config().setDocumentTitle("NinzaCRMReport");
		spark.config().setReportName("CRM Reports");
		spark.config().setTheme(Theme.DARK);
		
		report=new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", "Window 11");
		report.setSystemInfo("Browser", "Chrome");
	}

	@Override
	public void onFinish(ISuite suite) {
		report.flush();
	}

}
