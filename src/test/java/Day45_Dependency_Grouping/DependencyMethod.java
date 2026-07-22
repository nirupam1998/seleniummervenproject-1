package Day45_Dependency_Grouping;

import org.testng.Assert;
import org.testng.annotations.Test;

/*
 * openapp
login
search
advsearch
logout
*/
public class DependencyMethod 
{
	@Test(priority=1)
	void openApp()
	{
		System.out.println("This is open App .....!!!");
		Assert.assertTrue(true);
	}
	@Test(priority=2, dependsOnMethods= {"openApp"})
	void login()
	{
		System.out.println("This is login .... !!!");
		Assert.assertTrue(true);
	}
	@Test(priority=3, dependsOnMethods= {"login"})
	void Search()
	{
		System.out.println("This is Search .... !!!!");
		Assert.assertTrue(true);
	}
	@Test(priority=4, dependsOnMethods= {"login","Search"})
	void advanceSearch()
	{
		System.out.println("This is advance Search .... !!!");
		Assert.assertTrue(true);
	}
	@Test(priority=5, dependsOnMethods= {"login"})
	void logout()
	{
		System.out.println("This is log out ....!!!");
		Assert.assertTrue(true);
	}
}
