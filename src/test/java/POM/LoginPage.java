package POM;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage  extends Testbase{
	@FindBy(xpath="//input[@placeholder='Username']")
	public static WebElement un;
	
	@FindBy(xpath="//input[@placeholder='Password']")
	public static WebElement pass;
	
	
	@FindBy(xpath="//input[@id='login-button']")
	public static WebElement log;
	
	@FindBy(tagName="h3")
	public static WebElement error;
	
	@FindBy(xpath="//img[@alt='company-branding']")
	public static WebElement logo;
	
	public LoginPage() {
		PageFactory.initElements(driver, this);
	}
	
	
	public static  void validUsername() {
		un.sendKeys("standard_user");
	}
	
	
	public static void validpassword() {
		pass.sendKeys("secret_sauce");
	}
	
	
	public static  void invalidUsername() {
		un.sendKeys("Standa");
	}
	
	public static void invalidpassword() {
		pass.sendKeys("secret");
	}
	
	public static void click() {
		log.click();
	}
	
	public static void successfullyAppcheck() {
		ww.until(ExpectedConditions.visibilityOf(log));
		System.out.println("Your application successfully launched");
	}
	
	
	public static void errorche() {
		ww.until(ExpectedConditions.visibilityOf(error));
		System.out.println("error visible");
	}
	
	
	

	
	public static boolean LogoPresent() {
		ww.until(ExpectedConditions.visibilityOf(logo));
		    boolean isVisible = logo.isDisplayed();
		    if (!isVisible) {
		        System.out.println("Logo is not displayed on the page.");
		    }
		    return isVisible;
	}	
}
	
	   
	


