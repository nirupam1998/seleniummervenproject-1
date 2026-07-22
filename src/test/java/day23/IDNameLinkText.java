package day23;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class IDNameLinkText
{

	public static void main(String[] args) 
	{
		
		WebDriver driver  = new ChromeDriver();
		
		driver.get("https://www.opencart.com/");
		
		driver.manage().window().maximize();
		
		//driver.findElement(By.name("newsletter")).sendKeys("abc@gmail.com");
		//driver.findElement(By.className("form-control")).sendKeys("abc@gmail.com");
		
		
		//boolean a = driver.findElement(By.className("navbar-brand")).isDisplayed();
		//System.out.println("Logo display stats: "+a);  //Logo display stats: true

		
		//driver.findElement(By.linkList<A>("OpenCart Books")).click();
		
		List <WebElement> x = driver.findElements(By.tagName("a"));
		System.out.println(x.size());
	}

}
