package day46_dataProvider;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderDemo 
{
	WebDriver driver;
	@BeforeClass
	void setUp()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}
	@Test(dataProvider="dp")
	void testLogin(String email,String password)
	{
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(email);
		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(password);
		driver.findElement(By.xpath("//input[@value='Login']")).click();
		
		boolean ac_status=driver.findElement(By.xpath("//h2[normalize-space()='My Account']")).isDisplayed();
		if(ac_status)
		{
			System.out.println("Log in successsful ....!!!!");
			driver.findElement(By.xpath("//a[@class='list-group-item'][normalize-space()='Logout']")).click();
			Assert.assertTrue(ac_status);
			
		}
		else {
			Assert.fail();
		}
	}
	
	@DataProvider(name="dp")
	Object [][] dataProvider()
	{
		Object [][] data = {
				{"nirupam123@gmail.com", "be8ki3sta#52Wq"}, //valid credential
				{"abc@gmail.com", "test123"},
				{"okboy@gmail.com","@kQ5AdRj4iSNLY"}, //valid credential
				{"pavanol123@gmail.com", "test@123"}
		};
		return data;
	}
	@AfterClass
	void tearDown()
	{
		driver.close();
	}
}
