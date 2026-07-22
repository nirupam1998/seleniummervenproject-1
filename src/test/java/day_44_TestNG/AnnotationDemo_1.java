package day_44_TestNG;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AnnotationDemo_1 
{
	
	@Test(priority=1)
	void search()
	{
		System.out.println("This is search function ....!!");
	}
	@Test(priority=2)
	void advanceSearch()
	{
		System.out.println("This is Advance search function ....!!");
	}
	@BeforeMethod
	void beforeMethod()
	{
		System.out.println("This is Before Test Method .........!!!!");
	}
	@AfterMethod
	void afterMethod()
	{
		System.out.println("This is After Test Method .........!!!!");
	}
	
}
