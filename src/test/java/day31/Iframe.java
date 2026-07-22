package day31;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Iframe 
{

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.navigate().to("https://ui.vision/demo/webtest/frames/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		// move to frame-1
		WebElement frame_1 = driver.findElement(By.xpath("//frame[@src=\"frame_1.html\"]"));
		driver.switchTo().frame(frame_1);
		driver.findElement(By.xpath("//input[@name=\"mytext1\"]")).sendKeys("Hello World");
		driver.switchTo().defaultContent();
		
		// Frame-3
		WebElement frame_3 = driver.findElement(By.xpath("//frame[@src=\"frame_3.html\"]"));
		driver.switchTo().frame(frame_3);
		driver.findElement(By.xpath("//form[@name=\"name3\"]//input")).sendKeys("I am in Frame-3");
		driver.switchTo().frame(0); //Switch to inner frame
		driver.findElement(By.xpath("//div[@id=\"i21\"]//div[@class=\"uHMk6b fsHoPb\"]")).click();
		driver.switchTo().defaultContent();
		
		//Frame-4
		WebElement frame_4 = driver.findElement(By.xpath("//frame[@src=\"frame_4.html\"]"));
		driver.switchTo().frame(frame_4);
		driver.findElement(By.xpath("//input[@name=\"mytext4\"]")).sendKeys("abcxyz");
		
		Thread.sleep(5000);
		driver.close();
	}

}
