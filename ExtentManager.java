package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
	private static ExtentReports extent;

	public static ExtentReports createInstance() {
		ExtentSparkReporter sparkReporter = new ExtentSparkReporter("test-output/ExtentReport.html");
		sparkReporter.config().setDocumentTitle("Book Store Test");
		sparkReporter.config().setReportName("Selenium Automation Test Results");

		extent = new ExtentReports();
		extent.attachReporter(sparkReporter);
		extent.setSystemInfo("Tester", "Mallela Vinay Kumar Reddy");
		extent.setSystemInfo("Environment", "QA");

		return extent;
	}

	public static ExtentReports getInstance() {
		if (extent == null) {
			extent = createInstance();
		}
		return extent;
	}
}
