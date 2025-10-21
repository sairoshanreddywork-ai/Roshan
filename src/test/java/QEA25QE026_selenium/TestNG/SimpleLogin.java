package QEA25QE026_selenium.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
 
 
 
@Listeners(ListernClass.class)
public class SimpleLogin  {
	
	WebDriver driver;
	
	@BeforeMethod
	public void setUp(ITestContext context) {
		driver = new ChromeDriver();
		driver.get("https://training-support.net/webelements/login-form");
		context.setAttribute("drivername", driver);
	}
	
	@Test
	public void loginTestFail() {
		driver.findElement(By.id("username")).sendKeys("admin");
		driver.findElement(By.id("password")).sendKeys("");
		driver.findElement(By.xpath("//button[text() ='Submit']")).click();
		Assert.assertFalse(true);
	}
	
	@Test
	public void loginTestPass() {
		driver.findElement(By.id("username")).sendKeys("admin");
		driver.findElement(By.id("password")).sendKeys("");
		driver.findElement(By.xpath("//button[text() ='Submit']")).click();
		Assert.assertFalse(false);
	}
	
	
	@AfterMethod
	public void close() {
		driver.quit();
	}
}
