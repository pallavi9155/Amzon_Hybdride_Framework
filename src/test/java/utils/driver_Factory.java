package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.epam.healenium.SelfHealingDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeOptions;
import utils.ConfigReader;
public class driver_Factory {
	/*
public static WebDriver driver ; 
	public static WebDriver initDriver(String browser)
	{
		WebDriver baseDriver =null; //
		switch (browser.toLowerCase())
		{
		case "chrome":
				WebDriverManager.chromedriver().setup();
				baseDriver = new ChromeDriver();
				break;
		case "edge":
			WebDriverManager.edgedriver().setup();
			baseDriver = new EdgeDriver();
			break;
		case"firefox":	
			WebDriverManager.firefoxdriver().setup();
			baseDriver = new FirefoxDriver();
			break;
		}
		
		driver= SelfHealingDriver.create(baseDriver);
		return driver;
		
	}
	*/
	 private static WebDriver driver;

	    public static WebDriver initDriver() {

	        String browser = ConfigReader.getProperty("browser");

	        switch (browser.toLowerCase()) {
	            case "chrome":
	                WebDriverManager.chromedriver().setup();
	                driver = new ChromeDriver();
	                break;

	            case "edge":
	                WebDriverManager.edgedriver().setup();
	                driver = new EdgeDriver();
	                break;

	            case "firefox":
	                WebDriverManager.firefoxdriver().setup();
	                driver = new FirefoxDriver();
	                break;

	            default:
	                driver = new ChromeDriver();
	        }

	        driver.manage().window().maximize();
	        return driver;
	    }

	    public static WebDriver getDriver() {
	        return driver;
	    }
	}
   

