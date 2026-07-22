package day35;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClick 
{

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://swisnl.github.io/jQuery-contextMenu/demo.html");
		WebElement button=driver.findElement(By.xpath("//span[@class='context-menu-one btn btn-neutral']"));
		
		Actions act= new Actions(driver);
		act.contextClick(button).perform();
		
		WebElement deleteButton = driver.findElement(By.xpath("//ul//li//span[contains(.,'Delete')]"));
		act.moveToElement(deleteButton).click().perform();
		
		Alert x = driver.switchTo().alert();
		String alertText = x.getText();
		System.out.println("Alert Text:: " + alertText);
		x.accept();
	}

}
