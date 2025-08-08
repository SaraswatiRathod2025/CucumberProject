package CucumberPack;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import POM.HomePage;
import POM.LoginPage;
import POM.Testbase;

import io.cucumber.java.en.*;


public class StepDefinition {
	
	LoginPage lp;
	HomePage hp;

	@Given("User tries to launch the  browser")
	public void user_tries_to_launch_the_browser() {
		Testbase.browsersetup();
		lp= new LoginPage();
		hp=new HomePage();
				
	}
	
	@When("User tries to put the url")
	public void user_tries_to_put_the_url() {
		Testbase.puturl("https://www.saucedemo.com/");
		
	}
	
	@Then("Validate whether the application is launched properly")
	public void validate_whether_the_application_is_launched_properly() {
		lp.successfullyAppcheck();
	}

	@And("USer tries to pass the valid username")
	public void u_ser_tries_to_pass_the_valid_username() {
		lp.validUsername();
	}

	@And("User tries to pass the valid password")
	public void user_tries_to_pass_the_valid_password() {
		lp.validpassword();
	}

	@Then("User tries to click the login button")
	public void user_tries_to_click_the_login_button() {
		lp.click();
	}

	@And("Validate whether user is succesffuly logged in")
	public void validate_whether_user_is_succesffuly_logged_in() {
		hp.checklogin();
	}
	@And("Close all the browser")
	public void close_all_the_browser1() {
    Testbase.teardown();
	}

	
//invalid user
	@Given("User tries to launch the browser")
	public void user_tries_to_launch_the_browser1() {
		Testbase.browsersetup();
		lp= new LoginPage();
		hp=new HomePage();
	}



 
  
	@Then("USer tries to pass the invalid username")
	public void u_ser_tries_to_pass_the_invalid_username() {
		lp.invalidUsername();
	}

	@Then("User tries to pass the invalid password")
	public void user_tries_to_pass_the_invalid_password() {
		lp.invalidpassword();
	}

	@And("Validate whether user is not succesffuly logged in  to home screen")
	public void validate_whether_user_is_not_succesffuly_logged_in_to_home_screen() {
		lp.successfullyAppcheck();
	}

	@And("Validate error msg is displayed")
	public void validate_error_msg_is_displayed() {
		lp.errorche();
	}
	
	@Then("USer tries to pass the valid {string} in username field")
	public void u_ser_tries_to_pass_the_valid_in_username_field(String string) {
		lp.un.sendKeys(string);;
	}
	
	@Then("User tries to pass the valid  {string} in password field")
	public void user_tries_to_pass_the_valid_in_password_field(String string) {
		lp.pass.sendKeys(string);
	}
	
	
	@Given("I launch chrome browser")
	public void i_launch_chrome_browser() {
		Testbase.browsersetup();
		lp= new LoginPage();
		hp=new HomePage();
	}
	
	
	@When("Open oranger hrm homepage")
	public void open_oranger_hrm_homepage() {
		Testbase.puturl("https://opensource-demo.orangehrmlive.com/");
	}
	
	
	@Then("varify  that logo present on page")
	public void varify_that_logo_present_on_page() {

	 Assert.assertTrue(lp.LogoPresent());

	 
	}
	
	
	@And("close browser")
	public void close_browser() {
		Testbase.teardown();
	}


	

}