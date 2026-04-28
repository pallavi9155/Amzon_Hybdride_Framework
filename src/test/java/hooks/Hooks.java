package hooks;

import io.cucumber.java.*;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;


import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import io.cucumber.java.Scenario;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import utils.ConfigReader;
import utils.driver_Factory;
public class Hooks {
	/*
@Before
public void setUp() {
    driver_Factory.initDriver()
        .get(ConfigReader.getProperty("url"));
}


@After
public void tearDown(Scenario sc) {
	if(sc.isFailed())
	{
		if(driver_Factory.getDriver()!=null)
		{
			 final byte[] screenshot= ((TakesScreenshot) driver_Factory.getDriver()) .getScreenshotAs(OutputType.BYTES);
			  sc.attach(screenshot,"image/png", "failed-test");
		}
	}
	if(driver_Factory.getDriver()!=null) {
    driver_Factory.getDriver().quit();
}
}
}
*/
	 private static ExtentReports extent;
	    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

	    @Before
	    public void setUp(Scenario sc) {

	        driver_Factory.initDriver()
	                .get(ConfigReader.getProperty("url"));

	        if (extent == null) {
	            ExtentSparkReporter spark =
	                    new ExtentSparkReporter("test-output/ExtentReport.html");

	            extent = new ExtentReports();
	            extent.attachReporter(spark);
	        }

	        test.set(extent.createTest(sc.getName()));
	    }

	    // 🔥 Capture screenshot after EACH step if failed
	    @AfterStep
	    public void addScreenshotOnFailure(Scenario sc) {

	        if (sc.isFailed() && driver_Factory.getDriver() != null) {

	            String base64 = ((TakesScreenshot) driver_Factory.getDriver())
	                    .getScreenshotAs(OutputType.BASE64);

	            test.get().fail(
	                MediaEntityBuilder
	                    .createScreenCaptureFromBase64String(base64)
	                    .build()
	            );
	        }
	    }

	    @After
	    public void tearDown(Scenario sc) {

	        if (driver_Factory.getDriver() != null) {
	            driver_Factory.getDriver().quit();
	        }

	        extent.flush();
	    }
}
