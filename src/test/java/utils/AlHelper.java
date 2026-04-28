package utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AlHelper {
	
	public static WebElement FindElementWithHealing (WebDriver driver , By primary ,By... fallbacks )
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		try {
		return wait.until(ExpectedConditions.elementToBeClickable(primary));
		}
		catch(Exception e)
		{
			System.out.println("Al Activated : Trying to fallback locators...");
			
			for(By fb : fallbacks)
			try {
				return wait.until(ExpectedConditions.elementToBeClickable(fb));
			}catch (Exception ignored)
			{}
		}
		throw new RuntimeException("Element not found even after Al healing");
	}

}
