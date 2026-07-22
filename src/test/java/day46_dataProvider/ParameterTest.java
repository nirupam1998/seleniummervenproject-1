package day46_dataProvider;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;



public class ParameterTest 
{
	WebDriver driver;
	@BeforeClass
	@Parameters({"browser"})
	void setUp(String br)
	{
		switch(br.toLowerCase())
		{
			case "chrome": driver = new ChromeDriver(); break;
			case "edge": driver = new EdgeDriver(); break;
			case "firefox": driver = new FirefoxDriver(); break;
			default: System.out.println("Invalid Browser name"); return;
		}
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
	
	@Test
	void testLogo()
	{
		boolean logo =driver.findElement(By.xpath("//div[@class='orangehrm-login-branding']")).isDisplayed();
		if(logo==true)
		{
			Assert.assertTrue(true);
		}
		else
		{
			Assert.fail();
		}
//		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
//		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
//		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
	}
	@Test
	void testTitle()
	{
		String title =driver.getTitle();
		Assert.assertEquals("OrangeHRM", title);
	}
	@Test
	void testURL()
	{
		Assert.assertEquals(driver.getCurrentUrl(), "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	@AfterTest
	void tearDown()
	{
		driver.quit();
	}
}
