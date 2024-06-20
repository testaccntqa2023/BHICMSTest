package com.bhicmspkg.Pages;

import java.util.List;
import java.util.Properties;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.bhicmspkg.Helper.AlertHelper;
import com.bhicmspkg.Helper.DropdownHelper;
import com.bhicmspkg.Helper.GenericHelper;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;

public class LabourReportPage {
	WebDriver driver;
	Properties pr=new Properties();
	GenericHelper gh;
	JavascriptHelper js;
	private final Logger logger=LoggerHelper.getLogger(LabourReportPage.class);
	public LabourReportPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//li//a[text()='Labour Report']")public WebElement labourreportmenu; 
	@FindBy(xpath="//a[text()='Entries']")public WebElement lbrrptentriesbtn;
	@FindBy(xpath="//*[@id='expense']/div[2]/div/button")public WebElement lbrrptaddentries; 
	 @FindBy(xpath="//*[@id='Dailyreport_company_id']")public WebElement lbrrptselcmpny;
	 @FindBy(xpath="//*[@id='Dailyreport_projectid']")public WebElement lbrselpjt;
	 @FindBy(xpath="//*[@id='Dailyreport_subcontractor_id']")public WebElement selsubcntrnme;
	 @FindBy(xpath="//*[@id='Dailyreport_expensehead_id']")public WebElement selexphead;
	 @FindBy(xpath="//*[@id='Dailyreport_description']")public WebElement lbrdescr;
	 @FindBy(xpath="//*[@id='Dailyreport_labour']")public WebElement masonno;
	 @FindBy(xpath = "//*[@id='Dailyreport_wage']")public WebElement wagespersqfeet;
	 @FindBy(xpath="//*[@id='Dailyreport_wage_rate']")public WebElement dlywagerate;
	 @FindBy(xpath="//*[@id='buttonsubmit']")public WebElement lbraddbtn;
	 @FindBy(xpath="//*[@id='fixTable']//tbody[1]//tr[1]//td[8]//span")public WebElement actionmenu;
	 @FindBy(xpath="//*[@class='popover-content']//ul//li//button[text()='Edit']")public WebElement editbtn;
	 @FindBy(xpath="//*[@id='buttonsubmit' and text()='UPDATE']")public WebElement updatebtn;
	 @FindBy(xpath="//*[@class='popover-content']//ul//li//button[text()='Delete']")public WebElement deletebtn;
	@FindBy(xpath = "//table//tbody//tr[1]//td[7]")public WebElement labouramnt;
	@FindBy(xpath = "//*[@id='Dailyreport_expense_date']")public WebElement lbrrptdate; 
	
	public void clicklabourreportmenu()
	{
		this.labourreportmenu.click();
	}
	public void clickentriesbtn()
	{
		this.lbrrptentriesbtn.click();
	}
	public void clickaddentriesbtn()
	{
		this.lbrrptaddentries.click();
	}
	public void sellbrcompany(String company)
	{
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(this.lbrrptselcmpny, company);
	}
	public void sellbrproject(String project)
	{
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(this.lbrselpjt, project);
	}
	public void selsubcntr(String subcntrname)
	{
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(this.selsubcntrnme, subcntrname);
	}
	public void selexphead()
	{
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingIndex(this.selexphead, 2);
	}
   public void typelbrdescription()
   {
	   this.lbrdescr.clear();
	   this.lbrdescr.sendKeys("---labour description-----");
   }
   public void typemason()
   {
	   this.masonno.sendKeys("1");
   }
   public void typewagespersqfeet()
   {
	   this.wagespersqfeet.sendKeys("2");
   }
   public void typewagerate()
   {
	   this.dlywagerate.sendKeys("20");
	   this.dlywagerate.sendKeys(Keys.TAB);
   }
   public void clickaddbtn() throws InterruptedException
   {
	   Thread.sleep(2000);
	  // WebElement ele= this.lbraddbtn;
	   js=new JavascriptHelper(driver);
	   js.executeScript("arguments[0].click();",this.lbraddbtn);
	   
   }
   public void clickactionmenu()
	{
		this.actionmenu.click();
	}
   public void clickEdit()
   {
	   this.editbtn.click();
   }
   public void clickupdatebtn()
   {
	   JavascriptHelper js=new JavascriptHelper(driver);
	   js.executeScript("arguments[0].click();",this.updatebtn);
	   //this.updatebtn.click();
   }
   public void clickDelete()
   {
	   this.deletebtn.click();
   }
   public void Gotolabourreport()
   {
	   
   }
   public int Getlabouramount()
   {
	   clicklabourreportmenu();
	   String labouramnt=this.labouramnt.getText();
	   String labouramnt1=labouramnt.replaceAll("[^0-9.]", "");
	   int labouramnt2=(int)Double.parseDouble(labouramnt1.toString());
	   return labouramnt2;
   }
   //22-08-2022
   //Gettotalamount of labour (without quotation)
   
   public int Gettotalamountoflabournoquot(String cmpname,String pjtname,String subcntrname)
	 { 
		// int totalsubcntrpaymntamnt2=0;
		clicklabourreportmenu();
		int sum=0;
		String actcmpname=null;
		String prjtname=null;
		String subcntrnme=null;
		String amount=null;
		List<WebElement>cmpelem=driver.findElements(By.xpath("//table//tbody//tr//td[2]"));
		for(int i=1;i<=cmpelem.size();i++)
		{
			if(i==1)
			{
			actcmpname=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[2]")).getText();
			prjtname=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[3]")).getText();
			subcntrnme=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[4]")).getText();
			amount=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[7]//span")).getText();
			if(cmpname.equals(actcmpname)&&pjtname.equals(prjtname)&&subcntrname.equals(subcntrnme))
			{
				
					String amount1=amount.replaceAll("[^0-9.]", "");
					int total=(int)Double.parseDouble(amount1.toString());
					sum+=total;
				
			
			}
			}
			else
			{
				actcmpname=driver.findElement(By.xpath("//table//tbody[2]//tr["+(i-1)+"]//td[2]")).getText();
				prjtname=driver.findElement(By.xpath("//table//tbody[2]//tr["+(i-1)+"]//td[3]")).getText();
				subcntrnme=driver.findElement(By.xpath("//table//tbody[2]//tr["+(i-1)+"]//td[4]")).getText();
				amount=driver.findElement(By.xpath("//table//tbody[2]//tr["+(i-1)+"]//td[7]//span")).getText();
				if(cmpname.equals(actcmpname)&&pjtname.equals(prjtname)&&subcntrname.equals(subcntrnme))
				{
					
						String amount1=amount.replaceAll("[^0-9.]", "");
						int total=(int)Double.parseDouble(amount1.toString());
						sum+=total;
					
				
				}
				
			}
		}
		return sum;
		}
  
   public int Gettotalamountoflabour(String cmpname,String subcntrname)
	 { 
		// int totalsubcntrpaymntamnt2=0;
		clicklabourreportmenu();
		int sum=0;
		List<WebElement>cmpelem=driver.findElements(By.xpath("//table//tbody//tr//td[2]"));
		for(int i=1;i<=cmpelem.size();i++)
		{
			String actcmpname=null;
			String subcntrnme=null;
			String amount=null;
			if(i==1)
			{
			 actcmpname=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[2]")).getText();
			 subcntrnme=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[4]")).getText();
			 amount=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[7]")).getText();
			}
			if(i>1&i<=cmpelem.size())
			
			{
				 actcmpname=driver.findElement(By.xpath("//table//tbody[2]//tr["+(i-1)+"]//td[2]")).getText();
				 subcntrnme=driver.findElement(By.xpath("//table//tbody[2]//tr["+(i-1)+"]//td[4]")).getText();
				 amount=driver.findElement(By.xpath("//table//tbody[2]//tr["+(i-1)+"]//td[7]")).getText();
			}
			 
			
			if(cmpname.equals(actcmpname))
			{
				if(subcntrname.equals(subcntrnme))
				{
					String amount1=amount.replaceAll("[^0-9.]", "");
					int total=(int)Double.parseDouble(amount1.toString());
					sum+=total;
				}
			
			}
				
		}
		return  sum;
	 }
   public String Getlabourdate()
   {
	   
	   String lbrdate=this.lbrrptdate.getAttribute("value").toString();
	   return lbrdate;
   }
   public void deletelabourreport()
   {
	   try {
		   List<WebElement>lstlbr=driver.findElements(By.xpath("//*[@id='fixTable']//tbody//tr//td[8]"));
		   for(int i=1;i<=lstlbr.size();i++)
		   {
			   driver.findElement(By.xpath("//*[@id='fixTable']//tbody//tr//td[1]//span")).click();
			   this.deletebtn.click();
			   Thread.sleep(2000);
			   AlertHelper alert=new AlertHelper(driver);
				 alert.AcceptAlertIfPresent();
				 Thread.sleep(2000);
		   }
	   }
	   catch (Exception e)
	   {
		   logger.info("No elements present to delete");
	   }
	   
   }
}
