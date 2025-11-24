package hardCoding;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreatProductWithMandatoryField {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ChromeOptions settings = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);
		WebDriver driver=new ChromeDriver(settings);
		
		Random  ran=new Random();
		int randomcount=ran.nextInt(1000);
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("http://49.249.28.218:8098/");
		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		
		driver.findElement(By.linkText("Products")).click();
		driver.findElement(By.xpath("//span[text()='Add Product']")).click();
		
		driver.findElement(By.name("productName")).sendKeys("laptop"+randomcount);	
		WebElement dropdown1=driver.findElement(By.name("productCategory"));
		Select sel=new Select(dropdown1);
		sel.selectByVisibleText("Electronics");
		
		WebElement quality=driver.findElement(By.name("quantity"));
		quality.clear();
		quality.sendKeys("1");
		
		WebElement price=driver.findElement(By.name("price"));
		price.clear();
		price.sendKeys("100000");
		
		WebElement dropdown2=driver.findElement(By.name("vendorId"));
		Select sel1=new Select(dropdown2);
		sel1.selectByVisibleText("Vendor_96463 - (Electronics)");
		
		driver.findElement(By.xpath("//button[text()='Add']")).click();
		
		WebElement toastmsg=driver.findElement(By.xpath("//div[@role='alert']"));
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(toastmsg));
		String msg= toastmsg.getText();
		if(msg.contains("laptop"+randomcount))

		{
			System.out.println("Product created");
			
		}
		else
		{
			System.out.println("Product not created");
		}
		
		 WebElement icon =driver.findElement(By.xpath("//div[@class='user-icon']"));
		 Actions act= new Actions(driver);
		 act.moveToElement(icon).click().perform();
		 driver.findElement(By.xpath("//div[text()='Logout ']")).click();
		 driver.quit();
		 
		
		
		
	}

}
