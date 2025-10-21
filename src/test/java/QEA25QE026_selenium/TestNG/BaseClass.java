package QEA25QE026_selenium.TestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
 
public class BaseClass {
	
	WebDriver driver;
	
	@BeforeTest
	public void setup() {
		 driver=new ChromeDriver();
		 //System.out.println("Setup success");
	}
	
}
