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
		System.out.println(PRODUCT_NAME+"_"+RANDOMCOUNT);
		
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
		
		
		driver.findElement(By.linkText("Products")).click();
		driver.findElement(By.xpath("//span[text()='Add Product']")).click();
		driver.findElement(By.name("productName")).sendKeys(PRODUCT_NAME+RANDOMCOUNT);
		
		WebElement dropdown1=driver.findElement(By.name("productCategory"));
		wlib.selectByVisibleText(dropdown1, CATEGORY);
		
		WebElement quality=driver.findElement(By.name("quantity"));
		quality.clear();
		quality.sendKeys(QUANTITY);
		
		WebElement price=driver.findElement(By.name("price"));
		price.clear();
		price.sendKeys(PRICE);
		
		WebElement dropdown2=driver.findElement(By.name("vendorId"));
		wlib.selectByVisibleText(dropdown2, VENDOR);
		
		driver.findElement(By.xpath("//button[text()='Add']")).click();
		
		WebElement toastmsg=driver.findElement(By.xpath("//div[@role='alert']"));
		wlib.waitForVisibilityOfElement(driver, toastmsg);
		String msg= toastmsg.getText();
		if(msg.contains(PRODUCT_NAME+RANDOMCOUNT))

		{
			System.out.println("Product created");
			
		}
		else
		{
			System.out.println("Product not created");
		}
		
		 WebElement icon =driver.findElement(By.xpath("//div[@class='user-icon']"));
		 wlib.clickOnWebElemnt(driver, icon);
		 driver.findElement(By.xpath("//div[text()='Logout ']")).click();
		 driver.quit();
		 
		
		
		
	}

}
