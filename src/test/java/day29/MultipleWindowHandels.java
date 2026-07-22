package day29;


import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleWindowHandels 
{
	public static void main(String args[])
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
	
		driver.findElement(By.xpath("//button[normalize-space()='Upgrade']")).click();  // Click On Upgrade Button
		
		
		Set<String> windowIDs = driver.getWindowHandles();
		List<String> windowList = new ArrayList<String>(windowIDs);
		
		String parentID = windowList.get(0);
		String childID = windowList.get(1);
		
		driver.switchTo().window(childID);		
		System.out.println("Title of child Window:: " + driver.getTitle());
		
		
		driver.switchTo().window(parentID);
		System.out.println("Title of Parent Window:: " + driver.getTitle());
		
		
		
		//driver.close();
	}
}
