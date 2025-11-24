package product;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import POM.CreateProductPage;
import POM.HomePage;
import POM.LoginPage;
import config.BaseClass;
import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertyUtility;
import genericUtility.WebDriverUtility;
@Listeners(listener.ListenerImplementation.class)
public class CreateProduct extends BaseClass {
	@Test(groups = "regression")
	public void CreateProductWithManitoryTest() throws EncryptedDocumentException, IOException {
		
		
		String PRODUCT_NAME=elib.toReadDataFromExcelFile("Sheet3", 1, 1);
		String QUANTITY=elib.toReadDataFromExcelFile("Sheet3", 1, 2);
		String PRICE=elib.toReadDataFromExcelFile("Sheet3", 1, 3);
		String CATEGORY=elib.toReadDataFromExcelFile("Sheet3", 1, 4);
		String VENDOR=elib.toReadDataFromExcelFile("Sheet3", 1, 5);
		
		int RANDOMCOUNT=jlib.getRandomNumber();
		//System.out.println(PRODUCT_NAME+"_"+RANDOMCOUNT);
		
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
