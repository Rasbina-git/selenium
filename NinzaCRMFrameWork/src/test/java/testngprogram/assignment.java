package testngprogram;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class assignment {
	
	@Test(dataProvider = "details")
	public void flipcart(String brand,String version) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.name("q")).sendKeys(brand+" "+version);
		
		Thread.sleep(2000);
		//driver.close();
	}
	@DataProvider
	public Object[][] details() throws EncryptedDocumentException, IOException
	{
		FileInputStream fis=new FileInputStream("./src/test/resources/Book1.xlsx");
	    Workbook wb=WorkbookFactory.create(fis);
	    Sheet sh=wb.getSheet("Sheet5");
	    int rownum=sh.getLastRowNum();
	    Object[][] obj=new Object[rownum][2];
	    for(int i=0;i<rownum;i++)
	    {
	    	obj[i][0]=sh.getRow(i+1).getCell(0).getStringCellValue();
	    	obj[i][1]=sh.getRow(i+1).getCell(1).getStringCellValue();
	    	
	    }
	    return obj;
	    
	}
}
