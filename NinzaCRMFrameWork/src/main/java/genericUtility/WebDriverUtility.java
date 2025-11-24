package genericUtility;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {

	public void toMaximise(WebDriver driver)
	{
		driver.manage().window().maximize();
	}
	public void waitForPageToLoad(WebDriver driver) 
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	public void waitForVisibilityOfElement(WebDriver driver,WebElement element) 
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(element));
		
	}
	public void mouseOverAction(WebDriver driver,WebElement element) 
	{
		Actions act=new Actions(driver);
		act.moveToElement(element).perform();
		
	}
	public void clickOnWebElemnt(WebDriver driver,WebElement element)
	{
		Actions act=new Actions(driver);
		act.moveToElement(element).click().perform();
	}
	public void dobleClickAction(WebDriver driver,WebElement element)
	{
		Actions act=new Actions(driver);
		act.doubleClick(element).perform();
	}
	public void contextClickAction(WebDriver driver,WebElement element)
	{
		Actions act=new Actions(driver);
		act.contextClick(element).perform();
	}
	public void selectByIndex(WebElement element,int index) 
	{
		Select sel=new Select(element);
		sel.selectByIndex(index);
		
	}
	public void selectByValue(WebElement element,String value) 
	{
		Select sel=new Select(element);
		sel.selectByValue(value);	
	}
	public void selectByVisibleText(WebElement element,String text) 
	{
		Select sel=new Select(element);
		sel.selectByVisibleText(text);	
	}
	public void switchToFrame(WebDriver driver,int index) 
	{
		driver.switchTo().frame(index);
	}
	public void switchToFrame(WebDriver driver,String value) 
	{
		driver.switchTo().frame(value);
	}
	public void switchToFrame(WebDriver driver,WebElement element) 
	{
		driver.switchTo().frame(element);
	}
	public void alertANDAccept(WebDriver driver) 
	{
		driver.switchTo().alert().accept();
		
	}
	public void alertANDDismiss(WebDriver driver) 
	{
		driver.switchTo().alert().dismiss();
		
	}
	public void alertANDSendkeys(WebDriver driver,String text) 
	{
		driver.switchTo().alert().sendKeys(text);
		
	}
	public String alertANDGetText(WebDriver driver) 
	{
	   String text=driver.switchTo().alert().getText();
	   return text;
		
	}
	public void switchToWindow(WebDriver driver) 
	{
		String parent=driver.getWindowHandle();
		Set<String> child = driver.getWindowHandles();
		child.remove(parent);
		for(String id : child)
		{
			driver.switchTo().window(id);
		}
		
	}
}
