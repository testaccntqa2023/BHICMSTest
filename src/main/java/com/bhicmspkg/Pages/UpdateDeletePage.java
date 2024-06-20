package com.bhicmspkg.Pages;

import java.time.Duration;
import java.util.List;
import java.util.Properties;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.bhicmspkg.Helper.DropdownHelper;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Helper.WaitHelper;

public class UpdateDeletePage {
	WebDriver driver;
	Properties pr=new Properties();
	JavascriptHelper js;
	@SuppressWarnings("unused")
	private final Logger logger=LoggerHelper.getLogger(UpdateDeletePage.class);
	ReportDownloadPage rptdwnld;
	public UpdateDeletePage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//*[@id='JpLog_fromdate']")public WebElement fromdate;
	@FindBy(xpath="//*[@id='JpLog_todate']")public WebElement todate;
	@FindBy(xpath="//*[@id='JpLog_log_action_by']")public WebElement selectuser;
	@FindBy(xpath="//*[@value='Go']")public WebElement gobutton;
	

	public void clickfromdate()
	{
		this.fromdate.click();
	}
	public void clicktodate()
	{
		this.todate.click();
	}
	public void selectuser(String user)
	{
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(selectuser, user);
	}
	public void clickgobutton()
	{
		gobutton.click();
	}
	public boolean Verifypaymentid(int vndrpaymntid) throws InterruptedException
	{
		boolean status=false;
		//try {
            // Find the table element
          //  WebElement table = driver.findElement(By.xpath("//table[@class='table  list-view sorter']"));
			//List<WebElement>navigelem=driver.findElements(By.xpath("//*[@id='yw1']//li"));
			
            // Find all rows within the table
            java.util.List<WebElement> rows = driver.findElements(By.xpath("//table//tbody//tr//td[2]"));
            int j=rows.size();
            logger.info(j);
            // Loop through each row to find the ID 49
            //for (WebElement row : rows) 
            for(int i=1;i<=rows.size();i++)
            {
            	//java.util.List<WebElement> rows = driver.findElements(By.xpath("//table//tbody//tr//td[2]"));
                // Find the cell containing the ID
            	 WebElement idCell = driver.findElement(By.xpath("//*[@id='jp-log-grid']/div[2]/div//table//tbody["+i+"]//tr[1]//td[2]//span[2]"));
            	WaitHelper wh=new WaitHelper(driver);
            	wh.waitForElement(driver, Duration.ofSeconds(30), idCell);
               // WebElement idCell = driver.findElement(By.xpath("//*[@id='jp-log-grid']/div[2]/div//table//tbody["+i+"]//tr[1]//td[2]//span[2]"));

                // Get the text of the ID cell
                String idText = idCell.getText();

                // Check if the ID matches the desired value (49)
                if (idText.contains( ""+vndrpaymntid+"")) {
                    wh=new WaitHelper(driver);
                	wh.waitForElement(driver, Duration.ofSeconds(30), idCell);
                    // Find the corresponding data cell
                    WebElement dataCell = driver.findElement(By.xpath("//*[@id='jp-log-grid']/div[2]/div//table//tbody["+i+"]//tr[1]//td[2]//span[2]"));

                    // Extract and print the value of ID 49
                    System.out.println("Value of ID : " + dataCell.getText()+" Exist in delete log :");
                    status=true;
                    
                    break; // Exit loop since ID 49 is found
                }
                if(i==rows.size())
                {
                	
                  		WebElement nextelem=driver.findElement(By.xpath("//*[@id='yw1']//li[@class='next']//a[contains(text(),'Next >')]"));
                		if(nextelem.isDisplayed())
                		{
                			JavascriptHelper js=new JavascriptHelper(driver);
                			js.scrollToElemet(nextelem);
                			nextelem.click();
                			rows = driver.findElements(By.xpath("//table//tbody//tr//td[2]"));
                			i=1;
                			Thread.sleep(2000);
                		}
                   }
                
                }
        //} //catch (Exception e) {
          //  e.printStackTrace();
        //}
		return status;
		
	
	}
	
}
