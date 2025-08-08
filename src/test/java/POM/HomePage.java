package POM;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends Testbase {
	@FindBy(xpath="//a[text()='LinkedIn']")
	public static WebElement ld;


	public HomePage() {
		PageFactory.initElements(driver, this);
	}
	public static void checklogin() {
		ww.until(ExpectedConditions.visibilityOf(ld));
		System.out.println("login is successfull");

}
} 