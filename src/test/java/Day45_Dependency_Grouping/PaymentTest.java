package Day45_Dependency_Grouping;

import org.testng.annotations.Test;

/*
 * paymentinrupees   - sanity, regression (functional)
	paymentindollars   - sanity, regression  (functional)
*/

public class PaymentTest 
{
	@Test(priority=1, groups={"sanity","regression","functional"})
	void paymentInRupees()
	{
		System.out.println("Payments with Rupees .....!!");
	}
	@Test(priority=2, groups={"sanity","regression","functional"})
	void paymentInDollers()
	{
		System.out.println("Payments with Dollers .....!!");
	}
	
}
