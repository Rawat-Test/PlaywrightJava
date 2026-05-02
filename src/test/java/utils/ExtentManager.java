package utils;

import java.time.LocalDate;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
private static ExtentReports extent;
public static ExtentReports getInstance() {
	if(extent == null) {
	//	LocalDate Date = LocalDate.now();
	//	LocalTime time = LocalTime.now();
		ExtentSparkReporter reporter = new ExtentSparkReporter("test-output/ExtentReport" /*+ Date*/ + ".html");
		extent = new ExtentReports();
		extent.attachReporter(reporter);
	}
	return extent;
}
}
