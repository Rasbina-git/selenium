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

import POM.CreateProductPage;
import POM.HomePage;
import POM.LoginPage;
import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertyUtility;
import genericUtility.WebDriverUtility;

public class CreatProductWithMandatoryField {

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
		
		
		String PRODUCT_NAME=elib.toReadDataFromExcelFile("Sheet3", 1, 1);
		String QUANTITY=elib.toReadDataFromExcelFile("Sheet3", 1, 2);
		String PRICE=elib.toReadDataFromExcelFile("Sheet3", 1, 3);
		String CATEGORY=elib.toReadDataFromExcelFile("Sheet3", 1, 4);
		String VENDOR=elib.toReadDataFromExcelFile("Sheet3", 1, 5);
		
		int RANDOMCOUNT=jlib.getRandomNumber();
		//System.out.println(PRODUCT_NAME+"_"+RANDOMCOUNT);
		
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
		
		HomePage hp=new HomePage(driver);
		hp.getProducts().click();
		CreateProductPage cpp=new CreateProductPage(driver);
		cpp.getAddProduct().click();
		cpp.getProductName().sendKeys(PRODUCT_NAME+RANDOMCOUNT);
		
		WebElement dropdown1=cpp.getProductCategory();
		wlib.selectByVisibleText(dropdown1, CATEGORY);
		
		cpp.getQuantity().clear();
		cpp.getQuantity().sendKeys(QUANTITY);
		
		cpp.getPrice().clear();
		cpp.getPrice().sendKeys(PRICE);
		
		WebElement dropdown2=cpp.getVendorId();
		wlib.selectByVisibleText(dropdown2, VENDOR);
		
		cpp.getAdd().click();
		
		WebElement toastmsg=hp.getToastmsg();
		wlib.waitForVisibilityOfElement(driver, toastmsg);
		String msg= toastmsg.getText();
		if(msg.contains(PRODUCT_NAME))

		{
			System.out.println("Product created");
			
		}
		else
		{
			System.out.println("Product not created");
		}
		
		 WebElement icon =hp.getUserIcon();
		 wlib.clickOnWebElemnt(driver, icon);
		 hp.getLogout().click();
		 driver.quit();
		 
		
		
		
	}

}
