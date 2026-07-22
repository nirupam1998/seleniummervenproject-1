package day29;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigateCommend 
{

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[contains(.,'Login')]")).click();
		
		Thread.sleep(10000);
		driver.findElement(By.xpath("//button[@type=\"button\" and @title=\"Assign Leave\"]")).click(); //Click on Assign Button
		driver.findElement(By.xpath("//input[@placeholder=\"Type for hints...\"]")).sendKeys("Mat Leave");
		Thread.sleep(10000);
		
		driver.navigate().back();
		driver.navigate().refresh();
		
	}

}
