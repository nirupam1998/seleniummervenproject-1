package day21;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;

public class FirstTestCase 
{

	public static void main(String[] args) 
	{
		
		//ChromeDriver driver = new ChromeDriver();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.opencart.com/");
		
		String title = driver.getTitle();
		
		if(title.equals("OpenCart - Open Source Shopping Cart Solution"))
		{
			System.out.println("Test Case Pass");
		}
		else
		{
			System.out.println("Test Case failed");
		}
		
		driver.close();
	}

}
