package day_44_TestNG;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class AnnotationDemo_2 
{
	@Test(priority=1)
	void login()
	{
		System.out.println("This is login Method .... !!!!");
	}
	@Test(priority=2)
	void logOut()
	{
		System.out.println("This is logout Method .... !!!!");
	}
	
	@BeforeClass
	void beforeClass()
	{
		System.out.println("This is before Class Method .... !!!!");
	}
	@AfterClass
	void afterClass()
	{
		System.out.println("This is After Class Method .... !!!!");
	}
}
