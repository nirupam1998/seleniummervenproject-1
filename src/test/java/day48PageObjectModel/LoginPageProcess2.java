package day48PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPageProcess2 
{
	// Using PageFactory
	//Constructor
	WebDriver driver;
	LoginPageProcess2(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	//Locator
	@FindBy(xpath="//input[@placeholder='Username']") WebElement txt_username;
	@FindBy(xpath="//input[@placeholder='Password']") WebElement password;
	@FindBy(xpath = "//button[normalize-space()='Login']") WebElement loginbtn;
	
	//Action Method
	public void setUsername(String username)
	{
		txt_username.sendKeys(username);
	}
	public void setPassword(String pwd)
	{
		password.sendKeys(pwd);
	}
	public void loginClick()
	{
		loginbtn.click();
	}
}
