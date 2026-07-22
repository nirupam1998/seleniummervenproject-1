package day48PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPageProcess1 
{
	WebDriver driver;
	//Constructor
	LoginPageProcess1(WebDriver driver)
	{
		this.driver = driver;
	}
	// Locator 
	
	By user_name = By.xpath("//input[@placeholder='Username']");
	By password = By.xpath("//input[@placeholder='Password']");
	By login_button = By.xpath("//button[normalize-space()='Login']");
	
	// Action Method
	public void setUsername(String username)
	{
		driver.findElement(user_name).sendKeys(username);
	}
	
	public void setPassword(String pwd)
	{
		driver.findElement(password).sendKeys(pwd);
	}
	public void loginClick()
	{
		driver.findElement(login_button).click();
	}
}
