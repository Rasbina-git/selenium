package testngprogram;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class confiqurationProgram {

	@Test
	public void testcase() {
		Reporter.log("testcase execution", true);
		
	}
	@Test
	public void testcase1() {
		Reporter.log("testcase1 execution", true);
		
	}
	@BeforeSuite
	public void beforesuite() {
		Reporter.log("establish of database connectivity", true);
		
	}
	@AfterSuite
	public void aftersuite() {
		Reporter.log("close of database connectivity", true);
		
	}
	@BeforeTest
	public void beforetest() {
		Reporter.log("used for parallel test", true);
		
	}
	@AfterTest
	public void aftertest() {
		Reporter.log("used for parallel test", true);
		
	}
	@BeforeClass
	public void beforeclass() {
		Reporter.log("launghing the browser", true);
		
	}
	@AfterClass
	public void afterclass() {
		Reporter.log("closing the browser", true);
		
	}
	@BeforeMethod
	public void beforemethod() {
		Reporter.log("login to application", true);
		
	}
	@AfterMethod
	public void aftermethod() {
		Reporter.log("logout from the application", true);
		
	}
}
