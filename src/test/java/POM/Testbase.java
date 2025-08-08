package POM;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Testbase {
	public static WebDriver driver;
	 public static WebDriverWait ww;
	 public static void browsersetup() {
		 
		 ChromeOptions ch=new ChromeOptions();
		 ch.addArguments("---guest");
		 driver=new ChromeDriver();
		 ww=new WebDriverWait(driver,Duration.ofSeconds(10));
	 }
	 
	 public static void max() {
		 driver.manage().window().maximize();
	 }
	 
	 
	 public static  void puturl(String a) {
		driver.get(a); 
	 }
	 
	 public static void teardown() {
		 driver.quit();
	 }
	 
	 
}
