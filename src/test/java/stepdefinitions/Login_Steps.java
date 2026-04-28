package stepdefinitions;


import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.messages.types.Hook;
import pages.Login_page;
import utils.driver_Factory;
public class Login_Steps {
	Login_page lp;

	@Given( "user is on Amazon homepage")
	public void user_on_HomePage()
	{
		driver_Factory.getDriver().get("https://www.amazon.in");
		lp=new Login_page(driver_Factory.getDriver());
	}
   @ When("user clicks on sign in") 
   public void  click_Sign_in() throws InterruptedException
   {
	   lp.click_SignIn();
   }
   @ And("user enters email {string}") 
   public void enter_email(String email) throws InterruptedException
   {
	   lp.enter_Email(email);
   }
    @And("clicks on continue") 
    public void click_Continue() throws InterruptedException
    {
    	lp.click_continue();
    }

	
}
