package QEA25QE026_selenium.TestNG;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends BaseClass{
	
	@BeforeMethod
	public void setupg() {
		driver.get("https://training-support.net/webelements/login-form/");
	}
	
	@DataProvider(name="data")
	public Object[][] dataProducer(){
		return new Object[][] {
			{"admin","password","Welcome Back, Admin!"},
			{"roshan","reddy","Invalid credentials"},
			{"test","wrongpassword","Invalid credentials"}
			
		};
	}
	
	@Test(dataProvider="data")
	public void Logintest(String uname,String pass,String message ) throws InterruptedException {
		driver.findElement(By.id("username")).sendKeys(uname);
		driver.findElement(By.id("password")).sendKeys(pass);
		driver.findElement(By.xpath("//button[text()='Submit']")).click();
		Thread.sleep(5000);
		String ExpectedText;
		if(uname.equals("admin")) {
			ExpectedText=driver.findElement(By.xpath("//h2")).getText();
		}else {
			ExpectedText=driver.findElement(By.xpath("(//h2)[2]")).getText();
		}

		Assert.assertEquals(ExpectedText, message);
		
		
		
	}

}
