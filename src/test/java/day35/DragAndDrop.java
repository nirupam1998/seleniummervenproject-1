package day35;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DragAndDrop 
{

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.navigate().to("https://demo.guru99.com/test/drag_drop.html");
		driver.manage().window().maximize();
		
		/*WebElement bank = driver.findElement(By.xpath("//a[normalize-space()='BANK']"));
		WebElement debitAccount = driver.findElement(By.xpath("//ol[@id='bank']//li[@class='placeholder']"));
		
		WebElement debitAmount = driver.findElement(By.xpath("//ol[@id='amt7']//li[@class='placeholder']"));
		WebElement creditAccount = driver.findElement(By.xpath("//ol[@id='loan']//li[@class='placeholder']"));
		*/
	}

}
