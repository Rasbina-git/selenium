package testngprogram;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class ifElse {

	@Test
	public void Instagram() { 
		String expectedResult="insta";
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");
	    String actualResult=driver.getTitle();
	    System.out.println(actualResult);
	    if(expectedResult.equals(actualResult))
	    {
	    	System.out.println("Testcases passes");
	    }
	    else
	    {
	    	System.out.println("Testcases failed");
	    }
	   
	}
	
}
