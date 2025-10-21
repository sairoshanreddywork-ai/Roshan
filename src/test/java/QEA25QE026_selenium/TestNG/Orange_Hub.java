package QEA25QE026_selenium.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
 
public class Orange_Hub {
	WebDriver driver;
	
	@BeforeClass
	public void create()
	{
		driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	
	@Test
	public void password() throws InterruptedException
	{
		Thread.sleep(5000);
		driver.findElement(By.xpath("//input[@placeholder=\"Username\"]")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
		
	}
	
	@Test(dependsOnMethods = {"password"})
	public void login()
	{
		driver.findElement(By.xpath("//button[text()=' Login ']")).click();
	}
 
}
 