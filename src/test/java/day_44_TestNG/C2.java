package day_44_TestNG;

import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class C2 
{
	@Test
	void xyz()
	{
		System.out.println(" this is xyz from C2..");
	}
	

	@AfterTest
	void at()
	{
		System.out.println("this is AfterTest method....");
	}
}
