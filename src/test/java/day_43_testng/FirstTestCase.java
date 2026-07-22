package day_43_testng;

import org.testng.annotations.Test;

public class FirstTestCase 
{
	
	@Test(priority=1)
	void openApp()
	{
		System.out.println("This is open application functionality.......!!");
	}
	@Test(priority=3)
	void logout()
	{
		System.out.println("This is logout functionality......!!");
	}
	@Test(priority=2)
	void appLogin()
	{
		System.out.println("This is login functionality.......!!!");
	}

}
