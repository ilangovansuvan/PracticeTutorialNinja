package utils;

import java.io.File;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReport {
	
	public static ExtentReports generateExtentreport() {
		ExtentReports extentReports = new ExtentReports();
		File file = new File(System.getProperty("user.dir") + "/extentreports/ExtentReport.html");
		ExtentSparkReporter extentSparkReporter = new ExtentSparkReporter(file);
		extentReports.attachReporter(extentSparkReporter);
		return extentReports;
	}

}
