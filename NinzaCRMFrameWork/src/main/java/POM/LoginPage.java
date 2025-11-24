package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {


	WebDriver driver;
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(id="username")
	private WebElement UN;
	
	public WebDriver getDriver() {
		return driver;
	}
	public void setDriver(WebDriver driver) {
		this.driver = driver;
	}
	public WebElement getLOGIN() {
		return LOGIN;
	}
	public void setLOGIN(WebElement lOGIN) {
		LOGIN = lOGIN;
	}
	public void setUN(WebElement uN) {
		UN = uN;
	}
	public void setPWD(WebElement pWD) {
		PWD = pWD;
	}
	@FindBy(id="inputPassword")
	private WebElement PWD;
	
	@FindBy(xpath = "//button[text()='Sign In']")
	private WebElement LOGIN;
	
	public WebElement getUN()
	{
		return UN;
		
	}
	public WebElement getPWD()
	{
		return PWD;
		
	}
	public WebElement LOGIN()
	{
		return LOGIN;
		
	}
	
	

}
