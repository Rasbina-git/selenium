package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	WebDriver driver;
	
	public HomePage(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(linkText = "Campaigns")
	private WebElement campaign;
	
	public WebElement getCampaign() {
		return campaign;
	}

	public void setCampaign(WebElement campaign) {
		this.campaign = campaign;
	}

	public WebElement getProducts() {
		return products;
	}

	public void setProducts(WebElement products) {
		this.products = products;
	}

	public WebElement getUserIcon() {
		return userIcon;
	}

	public void setUserIcon(WebElement userIcon) {
		this.userIcon = userIcon;
	}

	public WebElement getLogout() {
		return logout;
	}

	public void setLogout(WebElement logout) {
		this.logout = logout;
	}

	public WebElement getToastmsg() {
		return toastmsg;
	}

	public void setToastmsg(WebElement toastmsg) {
		this.toastmsg = toastmsg;
	}

	public WebElement getClosemsg() {
		return closemsg;
	}

	public void setClosemsg(WebElement closemsg) {
		this.closemsg = closemsg;
	}

	@FindBy(linkText = "Products")
	private WebElement products;
	
	@FindBy(className = "user-icon")
	private WebElement userIcon;
	
	@FindBy(xpath = "//div[text()='Logout ']")
	private WebElement logout;
	
	@FindBy(xpath = "//div[@role='alert']")
	private WebElement toastmsg;
	
	@FindBy(xpath = "//button[@aria-label='close']")
	private WebElement closemsg;
	
	@FindBy(xpath ="//span[text()='Create Campaign']")
	private WebElement createCampaign;

	public WebDriver getDriver() {
		return driver;
	}

	public void setDriver(WebDriver driver) {
		this.driver = driver;
	}

	public WebElement getCreateCampaign() {
		return createCampaign;
	}

	public void setCreateCampaign(WebElement createCampaign) {
		this.createCampaign = createCampaign;
	}
	
	

}
