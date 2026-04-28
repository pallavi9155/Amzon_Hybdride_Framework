package pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.AlHelper;

public class Login_page {
	WebDriver driver; 
	
	public Login_page(WebDriver driver)
	{
		this.driver=driver;
	}
	By signInBtn = By.xpath("//*[text()='Hellon']");//primary 
	By signInBtn1 = By.id("nav-link-accountList-nav-line-1");
	By signInBtn3 = By.xpath("//*[@id='nav-link-accountList']/a/span");
	
	 public void click_SignIn () throws InterruptedException
	    {
		 
	    	AlHelper.FindElementWithHealing(driver, 
	    			signInBtn,
	    			signInBtn1,
	    			signInBtn3).click();
	    }
	
	
  By email = By.id("ap_ema");//primary
  By email1 = By.name("email");
  By email2 = By.className("a-input-text");
  By email3 = By.xpath("//input[@type='email']");
  public void enter_Email (String e) throws InterruptedException
  {
		AlHelper.FindElementWithHealing(driver, 
				email,
				email1,
				email2,
				email3).sendKeys(e);
  
  }
 
    By continueBtn = By.id("contine");
    public void click_continue () throws InterruptedException
    {
    	Thread.sleep(3000);
    	driver.findElement(continueBtn).click();
    }

}

	