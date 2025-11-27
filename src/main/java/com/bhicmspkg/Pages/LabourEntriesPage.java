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
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.bhicmspkg.Helper.AlertHelper;
import com.bhicmspkg.Helper.DropdownHelper;
import com.bhicmspkg.Helper.GenericHelper;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Helper.WaitHelper;
import com.bhicmspkg.Helper.Windowhelper;

public class LabourEntriesPage
{
	WaitHelper wait;
	WebDriver driver;
	Properties pr=new Properties();
	GenericHelper gh;
	JavascriptHelper js;
	SubcontractorPage subcntr;
	WaitHelper wh;
	private final Logger logger=LoggerHelper.getLogger(ConsumptionRequestPage.class);
	public LabourEntriesPage(WebDriver driver)
		{
		this.driver=driver;
		PageFactory.initElements(driver, this);
		}
	@FindBy(xpath="//li//a[contains(text(),'RMS')]")public WebElement RMSmenu;
	@FindBy(xpath="//*[@id='yw0']/li[10]/ul/li[4]//a[contains(text(),'Labour Entries')]") public WebElement LabourEntries;
	@FindBy(xpath="//*[@id='dailyformbutton']")public WebElement labourentryaddbutton;
	@FindBy(xpath="//*[@id='Dailyreport_company_id']")public WebElement labrcompany;
	@FindBy(xpath="//*[@id='Dailyreport_projectid']")public WebElement labrproject;
	@FindBy(xpath="//*[@id='Dailyreport_subcontractor_id']")public WebElement labrsubcntrname;
	@FindBy(xpath="//*[@id='Dailyreport_expensehead_id']")public WebElement labrexphead;
	@FindBy(xpath="//*[@id='Dailyreport_description']")public WebElement labrdailyreportdesc;
	@FindBy(xpath="//*[@id='Dailyreport_template_id']")public WebElement labrprojecttempname;
	@FindBy(xpath="//*[@id='Dailyreport_scquotation_id']")public WebElement laboursubcntrqout;
	@FindBy(xpath="//*[@id='daybookform']/div/b/b/div[2]/div[2]/div[1]/div[2]/div[2]/input[1]")public WebElement nooflabours;
	@FindBy(xpath="//*[@id='buttonsubmit']")public WebElement laboursubmitbtn;
	
	@FindBy(xpath="//input[@value='Entries']")public WebElement Allentries;
	@FindBy(xpath="//*[@id='remarks']")public WebElement rmksrejtalert;
	@FindBy(xpath="//*[text()='Submit']")public WebElement submitrjtbtn;
	//@FindBy(xpath="")public WebElement
	//@FindBy(xpath="")public WebElement
	//@FindBy(xpath="")public WebElement
	//@FindBy(xpath="")public WebElement
	//@FindBy(xpath="")public WebElement
	
	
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
	public void Clicklabourentries()
	{
		clickElement(LabourEntries);
	}
	public void Clickaddlabourentriesbtn()
	{
		clickElement(labourentryaddbutton);
	}
	public void sellabourcompany(String companyname) throws InterruptedException
	{
		wait=new WaitHelper(driver);
		wait.waitForElementvisible(driver, labrcompany, Duration.ofSeconds(40));
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(this.labrcompany, companyname);
		wait=new WaitHelper(driver);
		wait.waitForElementtoselect(driver, labrcompany, Duration.ofSeconds(90));
		Thread.sleep(2000);
		wait=new WaitHelper(driver);
		wait.waitForElementvisible(driver, labrproject, Duration.ofSeconds(60));
	}
	public void sellabourproject(String projectname) throws InterruptedException
	{
		wait=new WaitHelper(driver);
		wait.waitForElementvisible(driver, labrproject, Duration.ofSeconds(40));
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(this.labrproject, projectname);
		wait=new WaitHelper(driver);
		wait.waitForElementtoselect(driver, labrproject, Duration.ofSeconds(90));
		Thread.sleep(2000);
		wait=new WaitHelper(driver);
		wait.waitForElementvisible(driver, labrsubcntrname, Duration.ofSeconds(60));
	}
	public void sellaboursubcontractor(String subcntr) throws InterruptedException
	{
		wait=new WaitHelper(driver);
		wait.waitForElementvisible(driver, labrsubcntrname, Duration.ofSeconds(40));
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(this.labrsubcntrname, subcntr);
		wait=new WaitHelper(driver);
		wait.waitForElementtoselect(driver, labrsubcntrname, Duration.ofSeconds(90));
		Thread.sleep(2000);
		wait=new WaitHelper(driver);
		wait.waitForElementvisible(driver, labrexphead, Duration.ofSeconds(60));
	}
	public void sellabourexphead(String exphead) throws InterruptedException
	{
		wait=new WaitHelper(driver);
		wait.waitForElementvisible(driver, labrexphead, Duration.ofSeconds(40));
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(this.labrexphead, exphead);
		wait=new WaitHelper(driver);
		wait.waitForElementtoselect(driver, labrexphead, Duration.ofSeconds(90));
		Thread.sleep(2000);
		wait=new WaitHelper(driver);
		wait.waitForElementvisible(driver, labrdailyreportdesc, Duration.ofSeconds(60));
	}
	public void typelabrdescr()
	{
		this.labrdailyreportdesc.sendKeys("Equipment entries from Accounts");
		wait=new WaitHelper(driver);
		wait.waitForElementvisible(driver, labrprojecttempname, Duration.ofSeconds(40));
		DropdownHelper dpsel=new DropdownHelper(driver);
	}
	
	public void sellabourprojtemp(String pjttemp) throws InterruptedException
	{
		wait=new WaitHelper(driver);
		wait.waitForElementvisible(driver, labrprojecttempname, Duration.ofSeconds(40));
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(this.labrprojecttempname, pjttemp);
		wait=new WaitHelper(driver);
		wait.waitForElementtoselect(driver, labrprojecttempname, Duration.ofSeconds(90));
		Thread.sleep(2000);
		wait=new WaitHelper(driver);
		wait.waitForElementvisible(driver, labrdailyreportdesc, Duration.ofSeconds(60));
	}
	public void sellaboursubcntrquotation(String quotation) throws InterruptedException
	{
		wait=new WaitHelper(driver);
		wait.waitForElementvisible(driver, laboursubcntrqout, Duration.ofSeconds(40));
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(this.laboursubcntrqout, quotation);
		wait=new WaitHelper(driver);
		wait.waitForElementtoselect(driver, laboursubcntrqout, Duration.ofSeconds(90));
		Thread.sleep(2000);
		wait=new WaitHelper(driver);
		wait.waitForElementvisible(driver, labrdailyreportdesc, Duration.ofSeconds(60));
	}
	public void typenooflabours()
	{
		for(int i=1;i<=1;i++)
		{
			driver.findElement(By.xpath("//*[@id='daybookform']/div/b/b/div[2]/div[2]/div[1]/div['+i+']/div[2]/input[1]")).sendKeys("1");
		}
	}
	public void clicklaboursubmit()
	{
		JavascriptHelper js=new JavascriptHelper(driver);
		js.scrollToElemet(laboursubmitbtn);
		clickElement(laboursubmitbtn);
	}
	public void clickalllabourentries()
	{
		this.Allentries.click();
		Windowhelper window=new Windowhelper(driver);
		window.switchToFirstWindow();
	}
	//Approve labour entries
	public void clicklabouractionmenu()
	{
		List<WebElement>lstelem=driver.findElements(By.xpath("//table//tbody//tr//td"));
		for(int i=1;i<=lstelem.size();i++)
		{
			String status=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[11]")).getText();
			if (status.equals("Pending"))
			{
				driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[1]")).click();
			    //driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[2]//span")).click();
				driver.findElement(By.xpath("//*[@id='bulkApprove']")).click();
				//driver.close();
				break;
			}
	   }
	}
	
	//Reject Labour Entries
	public void clicklabouractionmenuReject()
	{
		List<WebElement>lstelem=driver.findElements(By.xpath("//table//tbody//tr//td"));
		for(int i=1;i<=lstelem.size();i++)
		{
			String status=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[11]")).getText();
			if (status.equals("Pending"))
			{
				driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[2]")).click();
			    //driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[2]//span")).click();
				driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td//li//a[@title='Reject']")).click();
				rmksrejtalert.sendKeys("rejected test");
				submitrjtbtn.click();
				AlertHelper alert=new AlertHelper(driver);
				alert.AcceptAlert();
				
				break;
			}
			else
			{
				driver.findElement(By.xpath("//*[@id='yw1']/li[4]/a")).click();
				List<WebElement>lstelem1=driver.findElements(By.xpath("//table//tbody//tr//td"));
				for(int j=1;j<=lstelem1.size();j++)
				{
					String statustxt=driver.findElement(By.xpath("//table//tbody//tr["+j+"]//td[11]")).getText();
					if (statustxt.equals("Pending"))
					{
						driver.findElement(By.xpath("//table//tbody//tr["+j+"]//td[2]")).click();
					    //driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[2]//span")).click();
						driver.findElement(By.xpath("//table//tbody//tr["+j+"]//td//li//a[@title='Reject']")).click();
						rmksrejtalert.sendKeys("rejected test");
						submitrjtbtn.click();
						AlertHelper alert=new AlertHelper(driver);
						alert.AcceptAlert();
						
						break;
					}
				}
			}
	   }
		Windowhelper window=new Windowhelper(driver);
		window.SwitchtofirstWindow();
	}
	
}










