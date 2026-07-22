package day48PageObjectModel;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class LoginTest 
{
	// LoginPageProcess1 
	WebDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
	
	@Test
	public void login()
	{
		
		//LoginPageProcess1 ob = new LoginPageProcess1(driver);
		LoginPageProcess2 ob = new LoginPageProcess2(driver);
		ob.setUsername("Admin");
		ob.setPassword("admin123");
		ob.loginClick();
		
		Assert.assertEquals(driver.getTitle(), "OrangeHRM");
	}
	
	@AfterTest
	public void stepDown()
	{
		//driver.quit();
	}
}
