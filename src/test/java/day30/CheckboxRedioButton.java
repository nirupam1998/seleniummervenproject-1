package day30;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckboxRedioButton 
{

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.navigate().to("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//driver.findElement(By.xpath("//input[@id='sunday']")).click();
		List<WebElement> chkBox = driver.findElements(By.xpath("//input[@class=\"form-check-input\" and @type=\"checkbox\"]"));
		System.out.println("Number of Check Boxes:: " + chkBox.size());
		
		/*for(WebElement x:chkBox) //Access all check boxes using for each loop
		{
			x.click();
		}
		*/
		for(int i=0;i<chkBox.size();i++)
		{
			chkBox.get(i).click();
		}

	}

}
