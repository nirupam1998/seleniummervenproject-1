package Day27;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetMethod 
{

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		
		System.out.println("Page Title::  " + driver.getTitle());
		
		System.out.println("Page Current URL::  " + driver.getCurrentUrl());
		
		String windowID = driver.getWindowHandle();
		System.out.println(windowID);
		
		boolean display = driver.findElement(By.xpath("//span[normalize-space()='For Selenium, Cypress & Playwright']")).isDisplayed();
		System.out.println("Display status: "  + display);
		
		
		if(driver.findElement(By.xpath("//input[@id='name']")).isEnabled())
		{
			driver.findElement(By.xpath("//input[@id='name']")).sendKeys("Nirupam Majumdar");
		}
		Thread.sleep(5000);
		boolean b = driver.findElement(By.xpath("//input[@id='male']")).isSelected();
		if(!b)
		{
			driver.findElement(By.xpath("//input[@id='male']")).click();
			System.out.println("Male Selected");
		}
		Thread.sleep(5000);
		driver.close();

	}

}
