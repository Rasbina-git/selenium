package implementationOfPropertyAndExcel;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertyUtility;
import genericUtility.WebDriverUtility;

public class CreateCampaignWithExpectedCloseDate {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		PropertyUtility plib=new PropertyUtility();
		ExcelUtility elib=new ExcelUtility();
		JavaUtility jlib=new JavaUtility();
		WebDriverUtility wlib=new WebDriverUtility();
		
		String BROWSER= plib.toReadDataFromPropertyFile("browser");
		String URL= plib.toReadDataFromPropertyFile("url");
		String USERNAME= plib.toReadDataFromPropertyFile("username");
		String PASSWORD= plib.toReadDataFromPropertyFile("password");
		
		
		
		String CAMPAIGNAME=elib.toReadDataFromExcelFile("Sheet1",1,1);
		String TARGETSIZE=elib.toReadDataFromExcelFile("Sheet1",1,2);
		String STATUS=elib.toReadDataFromExcelFile("Sheet1",1,3);
		
		//String CURRENTDATE=jlib.getCurrentDate();
		String EXPECTEDDATE=jlib.getExpectedDate();
		
		WebDriver driver = null;
		if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();

		} else if (BROWSER.equals("chrome")) {
			ChromeOptions settings = new ChromeOptions();
			Map<String, Object> prefs = new HashMap<>();
			prefs.put("profile.password_manager_leak_detection", false);
			settings.setExperimentalOption("prefs", prefs);
			driver = new ChromeDriver(settings);

		} else if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();

		}
		
		
		wlib.toMaximise(driver);
		wlib.waitForPageToLoad(driver);
		
		driver.get(URL);
		driver.findElement(By.id("username")).sendKeys(USERNAME);
		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		
		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		driver.findElement(By.name("campaignName")).sendKeys(CAMPAIGNAME);
		driver.findElement(By.name("campaignStatus")).sendKeys(STATUS);
		WebElement target_size=driver.findElement(By.name("targetSize"));
		target_size.clear();
		target_size.sendKeys(TARGETSIZE);
		
		driver.findElement(By.name("expectedCloseDate")).sendKeys(EXPECTEDDATE);
		
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
		WebElement toastmsg=driver.findElement(By.xpath("//div[@role='alert']"));
		wlib.waitForVisibilityOfElement(driver, toastmsg);
		
		String msg= toastmsg.getText();
		if(msg.contains(CAMPAIGNAME))

		{
			System.out.println("Campaign created");
			
		}
		else
		{
			System.out.println("campaign not created");
		}
		
		 WebElement icon =driver.findElement(By.xpath("//div[@class='user-icon']"));
		 wlib.clickOnWebElemnt(driver, icon);
		 driver.findElement(By.xpath("//div[text()='Logout ']")).click();
		 driver.quit();
		 

	}

}
