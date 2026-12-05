package com.qa.opencart.listeners;

import java.io.IOException;

import static com.qa.opencart.factory.PlaywrightFactory.takeScreenshot;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Calendar;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.qa.opencart.factory.PlaywrightFactory;

import lombok.Data;

public class ExtentReportListener extends PlaywrightFactory implements ITestListener{
	
	private static final String OUTPUT_FOLDER = "./build/";
	private static final String FILE_NAME = "TestExecutionReport.html";
	
	private static ExtentReports extent = init();
	private static ThreadLocal<ExtentTest> test = new ThreadLocal<ExtentTest>();
	private static ExtentReports extentReports;
	
	private static ExtentReports init() {
		Path path = Paths.get(OUTPUT_FOLDER);
		//if directory exists?
		if(!Files.exists(path)) {
			try {
				Files.createDirectories(path);
			}catch(IOException e) {
				//fail to create directory
				e.printStackTrace();
			}
		}
		extentReports = new ExtentReports();
		ExtentSparkReporter reporter = new ExtentSparkReporter(OUTPUT_FOLDER + FILE_NAME);
		reporter.config().setReportName("Open Cart Automation Results");
		extentReports.attachReporter(reporter);
		extentReports.setSystemInfo("System", "MAC");
		extentReports.setSystemInfo("Author", "Naveen AutomationLabs");
		extentReports.setSystemInfo("Builds", "1.1");
		extentReports.setSystemInfo("Team", "OMS");
		extentReports.setSystemInfo("Customer Name", "NAL");
		
		//extentReports.setSystemInfo("ENV NAME" , System.getProperty("env"));
		
		return extentReports;
	}
	@Override
	public synchronized void onStart(ITestContext context) {
		System.out.println("Test suite started");
	}
	@Override
	public synchronized void onFinish(ITestContext context) {
		System.out.println("Test is ending");
		extent.flush();
		test.remove();
	}
	@Override
	public synchronized void onTestStart(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		String qualificationName = result.getMethod().getQualifiedName();
		int last =qualificationName.lastIndexOf(".");
		int mid =qualificationName.substring(0, last).lastIndexOf(".");
		String className = qualificationName.substring(mid + 1, last);
		
		System.out.println(methodName + "Started");
		ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName(),
			result.getMethod().getDescription());
		extentTest.assignCategory(result.getTestContext().getSuite().getName());
		/*
		 * methodName = StringUtils.capitalize(StringUtils.join(StringUtils.
		 * splitByCharacterTypeCamelCase(methodNmae), StringUtils.SPACE));
		 */
		extentTest.assignCategory(className);
		test.set(extentTest);
		test.get().getModel().setStartTime(getTime(result.getStartMillis()));
	}
	
	public synchronized void onTestSuccess(ITestResult result) {
		System.out.println(result.getMethod().getMethodName()+ "passed");
		test.get().pass("Test Passed");
		test.get().pass(result.getThrowable(), MediaEntityBuilder.createScreenCaptureFromPath(takeScreenshot()).build());
		test.get().getModel().setEndTime(getTime(result.getEndMillis()));
	}
	public synchronized void onTestFailure(ITestResult result) {
		System.out.println(result.getMethod().getMethodName()+ "failed");
		test.get().fail(result.getThrowable(), MediaEntityBuilder.createScreenCaptureFromPath(takeScreenshot()).build());
		test.get().getModel().setEndTime(getTime(result.getEndMillis()));
	}
	
	
	//page.screenshot(new Page.ScreenshotOptions()
		//	  .setPath(Paths.get("screenshot.png"))
			//  .setFullPage(true));
	
	public synchronized void onTestSkipped(ITestResult result) {
		System.out.println(result.getMethod().getMethodName()+ "skipped");
		test.get().skip(result.getThrowable(), MediaEntityBuilder.createScreenCaptureFromPath(takeScreenshot()).build());
		test.get().getModel().setEndTime(getTime(result.getEndMillis()));
	}
	public synchronized void onTestFaileButWithinSuccessPercentage(ITestResult result) {
		System.out.println("OnTestFailedButWithSuccessPercentage for " + result.getMethod().getMethodName());
	}
	private Date getTime(long mills) {
		Calendar calendar = Calendar.getInstance();
		calendar.setTimeInMillis(mills);
		return calendar.getTime();
	
	

	

	
		
		
		
		
		
	}
	

}


