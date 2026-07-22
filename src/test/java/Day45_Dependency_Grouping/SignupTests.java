package Day45_Dependency_Grouping;

import org.testng.annotations.Test;

/*
 * signupbyfacebook -regression
signupbytwitter  -regression
signupbyemail   - regression
*/
public class SignupTests 
{
	@Test(priority=1, groups="regression")
	void SignupByFB()
	{
		System.out.println("This is Signup with Facebook .... !!!");
	}
	@Test(priority=2, groups="regression")
	void SignupByX()
	{
		System.out.println("This is Signup with X .... !!!");
	}
	@Test(priority=3, groups="regression")
	void SignupByGmail()
	{
		System.out.println("This is Signup with Gmail.... !!!");
	}
}
