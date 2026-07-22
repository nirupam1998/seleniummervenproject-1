package Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyBoardAction 
{
	public static void main(String args[])
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://text-compare.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//textarea[@id='inputText1']")).sendKeys("Welcome India");
		
		Actions ac = new Actions(driver);
		// CTRL+A
		ac.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).perform();
		
		// CTRL+ C
		ac.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).perform();
		//TAB
		ac.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
		// CTRL+ V
		ac.keyDown(Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL).build().perform();
		
		driver.findElement(By.xpath("//div[@class='compareButtonText']")).click();
		
		String message = driver.findElement(By.xpath("//span[@class='messageForUser']")).getText();
		System.out.println(message);
		
		System.out.println("India");
		/*if(message.equals("The two texts are identical!"))
		{
			System.out.println("both string are equals ...!!");
			Assert.assertTrue(true);
		}
		else
		{
			System.out.println("both string are not equals ...!!");
			Assert.assertTrue(false);
		}
		*/
		
		//driver.close();
	}
}
