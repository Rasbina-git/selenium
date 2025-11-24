package testngprogram;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class DependsOnMethod {

	@Test()
	public void createAccount() {
		Reporter.log("account created sucessfully", true);
		
	}
	@Test(dependsOnMethods = "createAccount")
	public void updateAccount() {
		Reporter.log("account updated sucessfully", true);
		
	}
	@Test(dependsOnMethods = {"createAccount","updateAccount"})
	public void deleteAccount() {
		Reporter.log("account deleted sucessfully", true);
		
	}
}
