package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateCampaignPage {
	WebDriver driver;
	
	public CreateCampaignPage(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(name = "campaignName")
	private WebElement campaignName;
	
	@FindBy(name = "campaignStatus")
	private WebElement status;
	
	@FindBy(name = "targetSize")
	private WebElement targetSize;
	
	@FindBy(name = "expectedCloseDate")
	private WebElement expectedDate;
	
	@FindBy(xpath = "//button[text()='Create Campaign']")
	private WebElement createButton;

	public WebDriver getDriver() {
		return driver;
	}

	public void setDriver(WebDriver driver) {
		this.driver = driver;
	}

	public WebElement getCreateButton() {
		return createButton;
	}

	public void setCreateButton(WebElement createButton) {
		this.createButton = createButton;
	}

	public WebElement getCampaignName() {
		return campaignName;
	}

	public void setCampaignName(WebElement campaignName) {
		this.campaignName = campaignName;
	}

	public WebElement getStatus() {
		return status;
	}

	public void setStatus(WebElement status) {
		this.status = status;
	}

	public WebElement getTargetSize() {
		return targetSize;
	}

	public void setTargetSize(WebElement targetSize) {
		this.targetSize = targetSize;
	}

	public WebElement getExpectedDate() {
		return expectedDate;
	}

	public void setExpectedDate(WebElement expectedDate) {
		this.expectedDate = expectedDate;
	}
	
	
}
