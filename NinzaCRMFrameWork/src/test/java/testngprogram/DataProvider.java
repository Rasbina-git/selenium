package testngprogram;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DataProvider {
	@Test(dataProvider = "logindetails")
	
		public void login(String un,String pwd) {
			WebDriver driver=new ChromeDriver();
			System.out.println(un+"===="+pwd);
			
		}
		@org.testng.annotations.DataProvider
		public Object[][] logindetails() 
		{
			
			Object[][] obj=new Object[3][2];
			obj[0][0]="rasbina";
			obj[0][1]="R@123";
			
			obj[1][0]="nahas";
			obj[1][1]="N@123";
			
			obj[2][0]="Haazin";
			obj[2][1]="H@123";
			
			return obj;
		}
}
