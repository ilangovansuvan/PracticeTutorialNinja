package listeners;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import utils.ExtentReport;

public class MyListeners implements ITestListener {
	
	ExtentReports extentReports;
	ExtentTest test;
	
	@Override
	public void onStart(ITestContext context) {
		System.out.println("project execution started");
		extentReports = ExtentReport.generateExtentreport();
	}

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("test started");
		test=extentReports.createTest(result.getName());
		test.log(Status.INFO, result.getName());
	}	

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("test failed");
		String testname = result.getName();
		System.out.println("test failed");
		WebDriver driver=null;
		try {
			driver =(WebDriver) result.getTestClass().getRealClass().getDeclaredField("driver").get(result.getInstance());
		} catch (Exception e) {
			e.printStackTrace();
		} 
		TakesScreenshot ts= (TakesScreenshot) driver;
		File srcss = ts.getScreenshotAs(OutputType.FILE);
		String Dest = System.getProperty("user.dir")+"\\screenshots\\"+testname+".png";
		try {
			FileHandler.copy(srcss, new File(Dest));
		} catch (IOException e) {
			e.printStackTrace();
		}
		test.addScreenCaptureFromPath(Dest);
		test.log(Status.INFO, result.getThrowable());
		test.log(Status.FAIL, result.getName()+"got failed");
		
	}
	
	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("test success");
		test.log(Status.PASS, result.getName());
	}

	@Override
	public void onFinish(ITestContext context) {	
		extentReports.flush();
		String Xtentpath = System.getProperty("user.dir") + "/extentreports/ExtentReport.html";
		File file = new File(Xtentpath);
		try {
			Desktop.getDesktop().browse(file.toURI());
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	}
	

}
