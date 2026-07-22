package Day45_Dependency_Grouping;


import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class WindoHandel
{

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		Actions act = new Actions(driver);
		WebElement regLink = driver.findElement(By.xpath("//span[normalize-space()='Wish List (0)']"));
		act.keyDown(Keys.CONTROL).click(regLink).keyUp(Keys.CONTROL).perform();
		
		Set<String> windows = driver.getWindowHandles();
		List<String> windowList = new ArrayList<String>(windows);
		
		driver.switchTo().window(windowList.get(1)); // Switch to watchlist window
		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys("acbfgat@gmail.com");
		
		
		
		driver.switchTo().window(windowList.get(0));
		driver.findElement(By.xpath("//input[@name='search']")).sendKeys("iphone");
		driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();
		
	}

}
