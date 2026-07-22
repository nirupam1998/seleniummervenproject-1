package day35;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHoverAction 
{

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(2));
			
		driver.get("https://www.browserstack.com/guide/mouse-hover-in-selenium");
		
		Actions act= new Actions(driver);
		
		WebElement developersButton = driver.findElement(By.xpath("//button[@id='developers-dd-toggle']"));
		WebElement  status = driver.findElement(By.xpath("//a[@class=' bstack-mm-link bstack-mm-dev-link-status ']"));
		
		act.moveToElement(developersButton).moveToElement(status).click().perform();
		
	}

}
