package campaign;

import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import POM.CreateCampaignPage;
import POM.HomePage;
import config.BaseClass;
@Listeners(listener.ListenerImplementation.class)


public class CreateCampaign extends BaseClass {

	@Test(groups = "smoke")
	public void CreatecampaignWithManitoryTest() throws EncryptedDocumentException, IOException {
		
		
		String CAMPAIGNAME=elib.toReadDataFromExcelFile("Sheet1",1,1);
		String TARGETSIZE=elib.toReadDataFromExcelFile("Sheet1",1,2);
		String cn=CAMPAIGNAME+jlib.randomAlphabets();
		
		//create object of home page
		HomePage hp=new HomePage(driver);
		hp.getCreateCampaign().click();
		//create campaign
		CreateCampaignPage ccp=new CreateCampaignPage(driver);
		ccp.getCampaignName().sendKeys(CAMPAIGNAME);
		ccp.getTargetSize().clear();
		ccp.getTargetSize().sendKeys(TARGETSIZE);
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
		
	
		 
		
		
	}
	@Test(groups = "regression")
	public void CreatecampaignWithStatusTest() throws EncryptedDocumentException, IOException {
				
				String CAMPAIGNAME=elib.toReadDataFromExcelFile("Sheet1",1,1);
				String TARGETSIZE=elib.toReadDataFromExcelFile("Sheet1",1,2);
				String STATUS=elib.toReadDataFromExcelFile("Sheet1",1,3);
				
				
						
						//create object of home page
						HomePage hp=new HomePage(driver);
						hp.getCreateCampaign().click();
						//create campaign
						CreateCampaignPage ccp=new CreateCampaignPage(driver);
						ccp.getCampaignName().sendKeys(CAMPAIGNAME);
						ccp.getStatus().sendKeys(STATUS);
						ccp.getTargetSize().clear();
						ccp.getTargetSize().sendKeys(TARGETSIZE);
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
						
						
	}
	@Test(groups = "smoke")
	public void CreatecampaignWithExpectedDateTest() throws EncryptedDocumentException, IOException {
		
		String CAMPAIGNAME=elib.toReadDataFromExcelFile("Sheet1",1,1);
		String TARGETSIZE=elib.toReadDataFromExcelFile("Sheet1",1,2);
		String STATUS=elib.toReadDataFromExcelFile("Sheet1",1,3);
		
		//String CURRENTDATE=jlib.getCurrentDate();
		String EXPECTEDDATE=jlib.getExpectedDate();
		
		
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
		
		

	}
}
