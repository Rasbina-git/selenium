package implementingPOM;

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

import POM.CreateCampaignPage;
import POM.HomePage;
import POM.LoginPage;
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
		//create object of login pom
		LoginPage lp=new LoginPage(driver);
		lp.getUN().sendKeys(USERNAME);;
		lp.getPWD().sendKeys(PASSWORD);
		lp.getLOGIN().click();
		
		//create object of home page
		HomePage hp=new HomePage(driver);
		hp.getCreateCampaign().click();
		//create campaign
		CreateCampaignPage ccp=new CreateCampaignPage(driver);
		ccp.getCampaignName().sendKeys(CAMPAIGNAME);
		ccp.getStatus().sendKeys(STATUS);
		ccp.getTargetSize().clear();
		ccp.getTargetSize().sendKeys(TARGETSIZE);
		ccp.getExpectedDate().sendKeys(EXPECTEDDATE);
		ccp.getCreateButton().click();
		
		WebElement toastmsg=hp.getToastmsg();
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
		
		 WebElement icon =hp.getUserIcon();
		 wlib.clickOnWebElemnt(driver, icon);
		 hp.getLogout().click();
		 driver.quit();


	}

}
