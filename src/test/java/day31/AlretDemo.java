package day31;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlretDemo 
{

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		/*driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']")).click();
		Alert myalert = driver.switchTo().alert();
		Thread.sleep(5000);
		myalert.accept();
		
		String s = driver.findElement(By.xpath("//p[@id='result']")).getText();
		if(s.contains("successful"))
		{
			System.out.println("Test Case Passed");
		}
		*/
		
		/* // Confirm Box
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Confirm']")).click();
		Alert myAlert = driver.switchTo().alert();
		Thread.sleep(5000);
		System.out.println(myAlert.getText());
		myAlert.accept();
		*/
		
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']")).click();
		Alert myAlert = driver.switchTo().alert();
		myAlert.sendKeys("John");
		myAlert.accept();
		String s = driver.findElement(By.xpath("//p[@id='result']")).getText();
		if(s.contains("John"))
		{
			System.out.println("Test Case Passed");
		}
		else
		{
			System.out.println("Test Case Failed");
		}
		
		
		

	}

}
