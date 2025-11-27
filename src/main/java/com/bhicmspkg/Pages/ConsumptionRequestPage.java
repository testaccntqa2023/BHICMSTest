package com.bhicmspkg.Pages;

import java.time.Duration;
import java.time.LocalDate;
import java.util.List;
import java.util.Properties;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.bhicmspkg.Helper.AlertHelper;
import com.bhicmspkg.Helper.DropdownHelper;
import com.bhicmspkg.Helper.GenericHelper;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Helper.WaitHelper;
import com.bhicmspkg.TestBase.TestBase;

public class ConsumptionRequestPage  {
	WaitHelper wait;
	WebDriver driver;
	Properties pr=new Properties();
	GenericHelper gh;
	JavascriptHelper js;
	SubcontractorPage subcntr;
	WaitHelper wh;
	private final Logger logger=LoggerHelper.getLogger(ConsumptionRequestPage.class);
	public ConsumptionRequestPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//li//a[contains(text(),'RMS')]")public WebElement RMSmenu;
	
	@FindBy(xpath="//input[@type='search']")public WebElement consumptionsearch;
	@FindBy(xpath="//li//a[text()='WAREHOUSE']")public WebElement warehousemenu;
	@FindBy(xpath="//a[contains(text(),'Consumption Request')]")public WebElement consumptionrequest;
	@FindBy(xpath="//a[contains(text(),'Add consumption')]")public WebElement addconsumption;
	@FindBy(xpath="//*[@id='ConsumptionRequest_coms_project_id']")public WebElement selconpjt;
	@FindBy(xpath="//*[@id='ConsumptionRequest_warehouse_id']")public WebElement selwarehouse;
	@FindBy(xpath="//*[@id='Expenses_expensetype_id']")public WebElement consexpensehead;
	
	@FindBy(xpath="//*[@id='ConsumptionRequest_date']")public WebElement consumptionrequestdate;
	@FindBy(xpath="//*[@name='PmsAccWprItemConsumed[materials][0][material_id]']")public WebElement materialname;
	@FindBy(xpath="//*[@id='PmsAccWprItemConsumed_item_id_0']")public WebElement specificationname;
	@FindBy(xpath="//*[@id='PmsAccWprItemConsumed_item_rate_0']")public WebElement specificationrate;
	@FindBy(xpath="//*[@name='PmsAccWprItemConsumed[materials][0][item_qty]']")public WebElement materialquantity;
	@FindBy(xpath="//*[@id='submitButton']")public WebElement consumptioncreatebutton;
	@FindBy(xpath="//*[@id='msg']")public WebElement message;
	@FindBy(xpath="//*[@id='remarksText']")public WebElement alertpromptbox;
	@FindBy(xpath="//*[@id='submitRemarks']")public WebElement alertapprovebutton;
	
	
	//@FindBy(xpath="//*[@id='consumption_table_filter']")public WebElement 
	
	
	public void clickElement(WebElement element) {
	    try {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.elementToBeClickable(element));
	        element.click();
	        System.out.println("Clicked on the element successfully.");
	    } catch (Exception e) {
	        System.out.println("Failed to click on the element: " + e.getMessage());
	    }
	}
	public void clickrmsmenu()
	{
		this.RMSmenu.click();
	}
	
	public void clickwarehousemenu()
	{
		this.warehousemenu.click();
	}
	public void clickconsumptionrequest()
	{
		this.consumptionrequest.click();
	}
	public void GotoConsumptionrequestList()
	{
		clickElement(RMSmenu);
		clickElement(consumptionrequest);
	}
	public void Addconsumption()
	{
		clickElement(RMSmenu);
		clickElement(consumptionrequest);
		clickElement(addconsumption);
		wait=new WaitHelper(driver);
		wait.waitForElementvisible(driver, selconpjt, Duration.ofSeconds(50));
		
	}
	public void selconsumptionpjt(String pjtnme)
	{
		wait=new WaitHelper(driver);
		wait.waitForElementvisible(driver, selconpjt, Duration.ofSeconds(40));
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(this.selconpjt, pjtnme);
		wait=new WaitHelper(driver);
		wait.waitForElementtoselect(driver, selconpjt, Duration.ofSeconds(40));
		wait=new WaitHelper(driver);
		wait.waitForElementvisible(driver, selwarehouse, Duration.ofSeconds(50));
	}
	public void selconsumptionwarehouse(String warehousename)
	{
		
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(this.selwarehouse, warehousename);
		wait=new WaitHelper(driver);
		wait.waitForElementtoselect(driver, selwarehouse, Duration.ofMinutes(1));
		wait=new WaitHelper(driver);
		wait.waitForElementvisible(driver, consexpensehead, Duration.ofMinutes(1));
	}
	public void selconsumptionexpensehead(String expensehead)
	{
		
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(this.consexpensehead, expensehead);
		wait=new WaitHelper(driver);
		wait.waitForElementtoselect(driver, consexpensehead, Duration.ofMinutes(1));
		wait=new WaitHelper(driver);
		wait.waitForElementvisible(driver, consumptionrequestdate, Duration.ofMinutes(1));
	}
	
	public void typedate()
	{
		this.consumptionrequestdate.clear();
		LocalDate Today_date=java.time.LocalDate.now();
		  this.consumptionrequestdate.sendKeys(""+Today_date);
		this.consumptionrequestdate.sendKeys(Keys.ENTER);
		wait=new WaitHelper(driver);
		wait.waitForElementvisible(driver, materialname, Duration.ofSeconds(50));
		
	}
	public void selconsumptionmaterialname()
	{
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingIndex(this.materialname, 1);
		wait=new WaitHelper(driver);
		wait.waitForElementvisible(driver, specificationname, Duration.ofSeconds(60));
		
	}
	
	public void selspecificationname()
	{
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingIndex(this.specificationname, 1);
		
		wait=new WaitHelper(driver);
		wait.waitForElementtoselect(driver, specificationname, Duration.ofMinutes(1));
		wait.waitForElementvisible(driver, specificationrate, Duration.ofSeconds(40));
	}
	public void selspecificationrate()
	{
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingIndex(this.specificationrate, 1);
	}
	public void typematerialqnty() 
	{     
		this.materialquantity.sendKeys(Keys.CLEAR);
		this.materialquantity.sendKeys("1");
	}
	public void clickcreateconsumption()
	{
		clickElement(consumptioncreatebutton);
	}
	public void searchconsproject(String projectname)
	{
		this.consumptionsearch.sendKeys(projectname);
		this.consumptionsearch.sendKeys(Keys.ENTER);
	}
	public void ApproveConsumption(String Projectname)
	{
		List<WebElement>consumptionlst=driver.findElements(By.xpath("//table//tbody//tr"));
		for(int i=1;i<=consumptionlst.size();i++)
		{
			String pjtname=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[3]")).getText();
			String status=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[8]")).getText();
			if(Projectname.equals(pjtname)&&status.equals("Pending"))
			{
				driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[1]//span")).click();
				
				driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[1]//div[1]//ul//li[2]//input[1][@value='Approve']")).click();
				logger.info("-------Consumption Request Approved successfully---------");
				break;
			}
		}
	}
	
	public void ViewConsumption(String Projectname)
	{
		List<WebElement>consumptionlst=driver.findElements(By.xpath("//table//tbody//tr"));
		for(int i=1;i<=consumptionlst.size();i++)
		{
			String pjtname=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[3]")).getText();
			String status=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[8]")).getText();
			if(Projectname.equals(pjtname)&&status.equals("Approved"))
			{
				driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[1]//span")).click();
				
				driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[1]//div[1]//ul//li[3]//input[1][@value='View']")).click();
				logger.info("-------Consumption Request Viewed successfully---------");
				break;
			}
		}
	}
	
	
	public void EditConsumption(String Projectname)
	{
		List<WebElement>consumptionlst=driver.findElements(By.xpath("//table//tbody//tr"));
		for(int i=1;i<=consumptionlst.size();i++)
		{
			String pjtname=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[3]")).getText();
			String status=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[8]")).getText();
			if(Projectname.equals(pjtname)&&status.equals("Pending"))
			{
				driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[1]//span")).click();
				
				driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[1]//div[1]//ul//li[3]//input[1][@value='Edit']")).click();
				typematerialqnty();
				 clickcreateconsumption();
				logger.info("-------Consumption Request Updated successfully---------");
				break;
			}
		}
	}
	public boolean verifysuccessfull()
	{
		boolean status;
		String msg=message.getText();
		if(msg.contentEquals("requested quqntity"))
		{
			status=false;
		}
		else
		{
			status=true;
		}
		
		return status;
				//new GenericHelper().isDisplayed(message);
		
	}
	
	public void ClcikApprovealertbutton()
	{
		
	alertpromptbox.sendKeys("test , Approved");
	alertapprovebutton.click();
		
	}
}








