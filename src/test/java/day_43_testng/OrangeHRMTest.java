package day_43_testng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

/*
1) open application
2) test logo presence
3) login
4) close
//Eclipse XML Editors and Tools
*/

public class OrangeHRMTest 
{
	WebDriver driver;
	@Test(priority=1)
	void openApplication()
	{
		driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	@Test(priority=2)
	void logoIsDisplay() throws InterruptedException
	{
		Thread.sleep(Duration.ofSeconds(10));
		boolean res = driver.findElement(By.xpath("//div[@class='orangehrm-login-branding']")).isDisplayed();
		System.out.println("Logo display ... " + res);
	}
	@Test(priority=3)
	void login()
	{
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		System.out.println("Login Successful ...!! ");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
	
	@Test(priority=4)
	void AppClosed()
	{
		
		driver.close();
	}
	
}
