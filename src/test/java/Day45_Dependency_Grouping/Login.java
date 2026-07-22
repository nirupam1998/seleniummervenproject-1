package Day45_Dependency_Grouping;

import org.testng.annotations.Test;

/*
loginByfacebook - sanity
loginby emial  -sanity
login by twitter  -sanity
*/
public class Login 
{
	@Test(priority=1, groups="sanity")
	void logInByFB()
	{
		System.out.println("This is login with Facebook .... !!!");
	}
	@Test(priority=2, groups="sanity")
	void logInByX()
	{
		System.out.println("This is login with X .... !!!");
	}
	@Test(priority=3, groups="sanity")
	void logInByGmail()
	{
		System.out.println("This is login with Gmail.... !!!");
	}
	
}
