package testngprogram;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class PriorityProgram {

	@Test(priority = 1)
	public void createAccount() {
		Reporter.log("account created sucessfully", true);
		
	}
	@Test(priority = 2)
	public void updateAccount() {
		Reporter.log("account updated sucessfully", true);
		
	}
	@Test(priority = 3)
	public void deleteAccount() {
		Reporter.log("account deleted sucessfully", true);
		
	}
}
