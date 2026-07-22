package Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHoverEvent 
{
	public static void main(String args[])
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://dribbble.com/tags/mouse-over");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement explore = driver.findElement(By.xpath("//a[normalize-space()='Explore']"));
		WebElement mobile = driver.findElement(By.xpath("//a[@class='site-nav-sub__link'][normalize-space()='Mobile']"));
		
		
		Actions act = new Actions(driver);
		act.moveToElement(explore).moveToElement(mobile).click().perform();
		
	}
	
	
}
