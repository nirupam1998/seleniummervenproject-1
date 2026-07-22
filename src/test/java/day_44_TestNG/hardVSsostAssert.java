package day_44_TestNG;

//import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
public class hardVSsostAssert 
{
	SoftAssert sa;
	//@Test
	/*void HardAssart()
	{
		System.out.println("Testing Step-1....!!");
		System.out.println("Testing Step-2....!!");
		Assert.assertEquals(123,"abc"); // Not excuted rest of the code
		System.out.println("Testing Step-3....!!");
		System.out.println("Testing Step-4....!!");
	}
	*/
	@Test
	void SoftAssert()
	{
		System.out.println("Testing Step-1....!!");
		System.out.println("Testing Step-2....!!");
		
		sa= new SoftAssert();
		sa.assertEquals(123,"abc"); // Continue execution rest of code
		
		System.out.println("Testing Step-3....!!");
		System.out.println("Testing Step-4....!!");
		
		sa.assertAll();
	}
	
}
