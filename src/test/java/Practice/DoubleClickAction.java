package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClickAction 
{
	public static void main(String Args[])
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement input1 = driver.findElement(By.xpath("//input[@id='field1']")); //Field-1
		//-213ppWebElement input2 = driver.findElement(By.xpath("//input[@id='field2']")); //Field-2
		WebElement Copy_btn = driver.findElement(By.xpath("//button[normalize-space()='Copy Text']"));
		
		input1.clear();
		input1.sendKeys("Welcome India");
		
		Actions act = new Actions(driver);
		act.doubleClick(Copy_btn).perform();
	}
}
