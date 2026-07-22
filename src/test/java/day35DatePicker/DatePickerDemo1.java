package day35DatePicker;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePickerDemo1 
{
	/*public static void PastMonth(WebDriver driver,String month,String year,String date)
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='demo-frame']")));
		
		while(true)
		{
			String Month = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
			String Year = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
			
			if(Month.equals(month) && Year.equals(year))
			{
				break;
			}
			driver.findElement(By.xpath("//span[contains(.,'Prev')]")).click();
		}
		//table//tbody//tr//td//a[@class='ui-state-default']
		List<WebElement> dates = driver.findElements(By.xpath("//table//tbody//tr//td//a[@class='ui-state-default']"));
		for(WebElement dt:dates)
		{
			if(dt.getText().equals(date))
			{
				dt.click();
				break;
			}
		}
	}
*/
	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://jqueryui.com/datepicker/");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		 
		
		// Method-1
		 WebElement input_date = driver.findElement(By.xpath("//input[@id='datepicker']"));
		input_date.clear();
		input_date.sendKeys("01/24/1998");
		
		
		// Method-2
	
		//PastMonth(driver,"January","24","1998");
		//driver.findElement(By.xpath("//input[@id='datepicker']")).click(); 
		//driver.findElement(By.xpath("//span[@class='ui-datepicker-month']"));
		
	}

}
