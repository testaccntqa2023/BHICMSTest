package com.bhicmspkg.Pages;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import com.bhicmspkg.Helper.AlertHelper;
import com.bhicmspkg.Helper.DropdownHelper;
import com.bhicmspkg.Helper.GenericHelper;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Helper.WaitHelper;

import ch.qos.logback.classic.Logger;

public class HomePage {
	WebDriver driver;
	AlertHelper alert;
	WaitHelper wh;
	private final org.apache.log4j.Logger logger=LoggerHelper.getLogger(HomePage.class);
	Properties pr=new Properties();
	@FindBy(xpath="//a[contains(text(),'Home')]")public WebElement homebtn;
	@FindBy(linkText="Purchase")public WebElement purchasebtn;
	@FindBy(linkText="WAREHOUSE")public WebElement warehousebtn;
	@FindBy(linkText="Sales")public WebElement salesbtn;
	@FindBy(linkText="Day Book")public WebElement daybookbtn;
	@FindBy(linkText="Daily Expenses")public WebElement dailyexpensebtn;
	@FindBy(linkText="Labour Report")public WebElement labourreportbtn;
	@FindBy(linkText="Vendors")public WebElement vendorbtnbtn;
	@FindBy(linkText="Sub Contractors")public WebElement subcontractorbtn;
	@FindBy(linkText="Settings")public WebElement settingsbtnbtn;
	@FindBy(linkText="Reports")public WebElement reportsbtn;
	@FindBy(xpath="//*[@class='pending_concil pull-right']//a[@title='! Pending Reconciliations']")public WebElement PendingReconciliationbtn;
	@FindBy(xpath="//tbody//tr//td[11]")public WebElement adddate;
	@FindBy(xpath = "//*[@id='submitdate']")public WebElement savebtn;
	@FindBy(xpath = "//*[@id='Reconciliation_company_id']")public WebElement selectreconcmpny;
	@FindBy(xpath = "//*[@value='Go']")public WebElement filtergobtn;
	@FindBy(xpath="//*[@id='Reconciliation_fromdate']")public WebElement reconciliationfrmdate;
	@FindBy(xpath="//*[@id='Reconciliation_todate']")public WebElement reconciliationtodate;
	@FindBy(xpath="//*[@id='Reconciliation_company_id']")public WebElement reconciliationcmpny;
	@FindBy(xpath="//*[@id='Reconciliation_reconciliation_status']")public WebElement reconciliationstatus;
	@FindBy(xpath="//*[@id='Reconciliation_reconciliation_chequeno']")public WebElement reconciliationchqno;
	@FindBy(xpath="//*[@value='Go']")public WebElement reconciliationgobtn;
	@FindBy(xpath="//table//tbody[1]//tr[1]//td[9]")public WebElement pendreconcivndramount;
	@FindBy(xpath="//li[3]//a[@data-id='3']//span[2]")public WebElement editrequestcount;//normal user
	@FindBy(xpath="//li[4]//a[@data-id='4']//span[2]")public WebElement deleterequestcount;
	@FindBy(xpath="//span[contains(text(),'EDIT REQUEST')]")public WebElement editrequest;
	@FindBy(xpath="//span[contains(text(),'DELETE REQUEST')]")public WebElement deleterequest;
	/*
	
	
	
	
	@FindBy(xpath="")public WebElement;
	@FindBy(xpath="")public WebElement;*/
	public HomePage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void clickhomebtn() 
	{
		this.homebtn.click();
	}
	
	public void getinstyleelementhome()
	{
		String homepgeinlineStyle =homebtn.getAttribute("style");
		 if (homepgeinlineStyle != null && !homepgeinlineStyle.isEmpty()) {
		        System.out.println("Element has inline style: " + homepgeinlineStyle);
		        logger.info("=======Home page Element has inline style====="+homepgeinlineStyle);
		        Assert.assertTrue(false,"Daybook page has Inline style");
		    } else {
		        System.out.println("Home page Element does not have inline style.");
		        logger.info("=======Home page Element does not have inline style=====");
		        Assert.assertTrue(true);
		    }	
		 
		//return homebtn.getCssValue("<style");
	}
	
	
	
	public void Checkstyletag()
	{
		List<WebElement> styleTags = driver.findElements(By.tagName("style"));

        if (!styleTags.isEmpty()) {
            System.out.println("Found " + styleTags.size() + " <style> tag(s) on the webpage.");
            Assert.assertTrue(false);
        } 
        else {
            System.out.println("No <style> tags found on the webpage.");
            Assert.assertTrue(true, " <style> tag(s) present on the webpage.");
        }
	}
	public void clickpurchasebtn() 
	{
		this.purchasebtn.click();
	}
	public void clickpendingreconciiation()
	{
		this.PendingReconciliationbtn.click();
	}
	public void typeadddate(String chqno) throws InterruptedException
	{
		//Thread.sleep(2000);
		//switchWindow();//table[@id='fixTable']
		Thread.sleep(2000);
		List<WebElement>listelms=driver.findElements(By.xpath("//table[@id='fixTable']//tbody//tr//td[12]"));
		Thread.sleep(2000);
		for(int i=1;i<=listelms.size();i++)
		{
			WebElement elem;
			try {
				
			 elem=driver.findElement(By.xpath("//table[@id='fixTable']//tbody["+i+"]//tr[1]//td[12]"));
			}
			catch(Exception ex)
			{
				elem=driver.findElement(By.xpath("//table[@id='fixTable']//tbody[2]//tr["+i+"]//td[12]"));	
			}
			String chqnotxt=elem.getText();
			Thread.sleep(2000);
			if(chqno.equals(chqnotxt)) 
			{
				LocalDate todaydate=java.time.LocalDate.now();
				 System.out.println("Today date is "+todaydate);
				 String [] Date=todaydate.toString().split("[-]");
				 String year=Date[0].toString();
				 System.out.println("year is "+year);
				 String month=Date[1].toString();
				 System.out.println("month is "+month);
				 String day=Date[2].toString();
				 System.out.println("day is "+day); 
				 Thread.sleep(2000);
				 System.out.println("Date is "+day+"-"+month+"-"+year); 
				 Thread.sleep(2000);
				Actions builder = new Actions(driver);
				 builder.moveToElement(elem).build().perform();
				 Thread.sleep(2000);
				 driver.findElement(By.xpath("//table[@id='fixTable']//tbody//tr["+i+"]//td[13]//input[@id='txtDate0']")).click();
				 Thread.sleep(2000);
				driver.findElement(By.xpath("//table[@id='fixTable']//tbody//tr["+i+"]//td[13]//input[@id='txtDate0']")).sendKeys(""+day+"-"+month+"-"+year);
				Thread.sleep(2000);
				driver.findElement(By.xpath("//table[@id='fixTable']//tbody//tr["+i+"]//td[13]//input[@id='txtDate0']")).sendKeys(Keys.ENTER);
				Thread.sleep(2000);
				break;
			}
		}
	}
	
	public void clicksavebutton()
	{
	JavascriptHelper js=new JavascriptHelper(driver);
		js.executeScript("arguments[0].click();",this.savebtn);
		//this.savebtn.click();
		
	}
	public void switchWindow()  
	{
		  Set<String> handles = driver.getWindowHandles();
		  String current = driver.getWindowHandle();
		  if (handles.size() > 1) {
		    handles.remove(current);
		  }
		  String newTab = handles.iterator().next();
		  driver.switchTo().window(newTab);
		}

	public String getvendorname(String cmpname,String expvndornme) throws InterruptedException
	{
		switchWindow();
		Thread.sleep(2000);

		String vendorname = null;
		List<WebElement> cmpnames=driver.findElements(By.xpath("//table//tbody//tr//td[5]"));
		for(int i=1;i<=cmpnames.size();i++)
		{
		
			String actvndrnme=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[8]")).getText();
			Thread.sleep(2000);
			if(!actvndrnme.isEmpty())
			{
			String cmpnme=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[5]")).getText();
			if(cmpname.equals(cmpnme)&&expvndornme.equals(actvndrnme))
			{
				vendorname=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[8]")).getText();
				 break;
			}
			}
		}
		
		return vendorname;
	}
	public String getrecchqno(String cmpname,String chqno) throws InterruptedException
	{
		switchWindow();
		Thread.sleep(2000);
		String reconchqno = null;
		List<WebElement> cmpnames=driver.findElements(By.xpath("//table//tbody//tr//td[5]"));
		for(int i=1;i<=cmpnames.size();i++)
		{
			String actchqno=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[12]")).getText();
			Thread.sleep(2000);
			String cmpnme=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[5]")).getText();
			Thread.sleep(2000);
			if(cmpname.equals(cmpnme)&&actchqno.equals(chqno))
			{
				reconchqno=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[12]")).getText();
				 break;
			}
			
		}
		
		return reconchqno;
	}
	public String getrecchqno_dlyexp(String cmpname,String chqno) throws InterruptedException
	{
		switchWindow();
		Thread.sleep(2000);
		String reconchqno = null;
		List<WebElement> cmpnames=driver.findElements(By.xpath("//table//tbody//tr//td[5]"));
		for(int i=1;i<=cmpnames.size();i++)
		{
			String actchqno=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[12]")).getText();
			Thread.sleep(2000);
			String cmpnme=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[5]")).getText();
			Thread.sleep(2000);
			if(cmpname.equals(cmpnme)&&actchqno.equals(chqno))
			{
				reconchqno=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[12]")).getText();
				 break;
			}
			
		}
		
		return reconchqno;
	}
	public String getrecchqno_dlyexp1(String cmpname,String chqno) throws InterruptedException
	{
		switchWindow();
		Thread.sleep(2000);
		String reconchqno = null;
		List<WebElement> cmpnames=driver.findElements(By.xpath("//table//tbody//tr//td[5]"));
		for(int i=1;i<=cmpnames.size();i++)
		{
			String actchqno=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[12]")).getText();
			Thread.sleep(2000);
			String cmpnme=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[5]")).getText();
			Thread.sleep(2000);
			if(cmpname.equals(cmpnme)&&actchqno.equals(chqno))
			{
				reconchqno=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[12]")).getText();
				 break;
			}
			
		}
		
		return reconchqno;
	}
	public String Getchecquenodlyexp(String cmpname) throws InterruptedException
	{
		switchWindow();
		Thread.sleep(2000);
		String reconchqno = null;
		List<WebElement> cmpnames=driver.findElements(By.xpath("//table//tbody//tr//td[5]"));
		for(int i=1;i<=cmpnames.size();i++)
		{
			String cmpnme=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[5]")).getText();
			Thread.sleep(2000);
			if(cmpname.equals(cmpnme))
			{
				reconchqno=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[12]")).getText();
				if(!reconchqno.isEmpty())
				{
				 break;
				}
			}
			
		}
		
		return reconchqno;
	}
	public String GetReconciliationamount(String cmpname,String recchqno) throws InterruptedException
	{
		//switchWindow();
		Thread.sleep(2000);
		String reconamnt = null;
		List<WebElement> cmpnames=driver.findElements(By.xpath("//table//tbody//tr//td[5]"));
		for(int i=1;i<=cmpnames.size();i++)
		{
			String cmpnme=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[5]")).getText();
			Thread.sleep(2000);
			String chqno=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[12]")).getText();
			Thread.sleep(2000);
			if(cmpname.equals(cmpnme)&&recchqno.equals(chqno))
			{
				reconamnt=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[10]")).getText();
				Thread.sleep(2000);
				if(!reconamnt.isEmpty())
				{
				 break;
				}
			}
			
		}
		
		return reconamnt;
	}
	
	public String Getchecquenosubcntrpaymnt(String cmpname,String chqnumber) throws InterruptedException
	{
		switchWindow();
		Thread.sleep(2000);
		String reconchqno = null;
		List<WebElement> cmpnames=driver.findElements(By.xpath("//table//tbody//tr//td[5]"));
		for(int i=1;i<=cmpnames.size();i++)
		{
			String cmpnme=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[5]")).getText();
			Thread.sleep(2000);
			if(cmpname.equals(cmpnme))
			{
				reconchqno=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[12]")).getText();
				Thread.sleep(2000);
				if(!reconchqno.isEmpty()&&reconchqno.equals(reconchqno))
				{
				 break;
				}
			}
			
		}
		
		return reconchqno;
	}
	public void selreconcompany(String cmpnyname)
	{
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(this.selectreconcmpny, cmpnyname);
	}
	public void clickgobtn()
	{
		this.filtergobtn.click();
	}
	public void Reconciliationfilter(String company,String chqno,String reconstatus) throws InterruptedException
	{
		LocalDate todaydate=java.time.LocalDate.now();
		switchWindow();
		Thread.sleep(2000);
		this.reconciliationfrmdate.click();
		this.reconciliationfrmdate.sendKeys(""+todaydate.minusDays(15));
		this.reconciliationfrmdate.sendKeys(Keys.ENTER);
		this.reconciliationtodate.sendKeys(""+todaydate);
		this.reconciliationtodate.sendKeys(Keys.ENTER);
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(this.reconciliationcmpny, company);
		//this.reconciliationchqno.sendKeys(chqno);
		DropdownHelper dpsel1=new DropdownHelper(driver);
		dpsel1.SelectUsingVisibleText(this.reconciliationstatus, reconstatus);
		this.reconciliationgobtn.click();
		
	}
	//Completed reconciliation filter with company name
	public void Reconciliationfilterwhcmpstatus(String company,String reconstatus) throws InterruptedException
	{
		LocalDate todaydate=java.time.LocalDate.now();
		switchWindow();
		Thread.sleep(2000);
		/*this.reconciliationfrmdate.click();
		this.reconciliationfrmdate.sendKeys(""+todaydate);
		this.reconciliationfrmdate.sendKeys(Keys.ENTER);
		this.reconciliationtodate.sendKeys(""+todaydate);
		this.reconciliationtodate.sendKeys(Keys.ENTER);
		
		*/
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(this.reconciliationcmpny, company);
		//this.reconciliationchqno.sendKeys(chqno);
		DropdownHelper dpsel1=new DropdownHelper(driver);
		dpsel1.SelectUsingVisibleText(this.reconciliationstatus, reconstatus);
		this.reconciliationgobtn.click();
		
	}
	//Reconciliation filter without company name
	public void Reconciliationfilterwhcmpstatus1(String reconstatus) throws InterruptedException
	{
		LocalDate todaydate=java.time.LocalDate.now();
		switchWindow();
		Thread.sleep(2000);
		/*this.reconciliationfrmdate.click();
		this.reconciliationfrmdate.sendKeys(""+todaydate);
		this.reconciliationfrmdate.sendKeys(Keys.ENTER);
		this.reconciliationtodate.sendKeys(""+todaydate);
		this.reconciliationtodate.sendKeys(Keys.ENTER);
		
		*/
		DropdownHelper dpsel=new DropdownHelper(driver);
		//dpsel.SelectUsingVisibleText(this.reconciliationcmpny, company);
		//this.reconciliationchqno.sendKeys(chqno);
		DropdownHelper dpsel1=new DropdownHelper(driver);
		dpsel1.SelectUsingVisibleText(this.reconciliationstatus, reconstatus);
		this.reconciliationgobtn.click();
		
	}
    public void Clickchangestatus() throws InterruptedException
    {
    	List<WebElement> lstchngestatus=driver.findElements(By.xpath("//table//tbody//tr//td[13]//div//input[@value='Change Status']"));
    	for(int i=2;i<=lstchngestatus.size();i++)
    	{
    		driver.findElement(By.xpath("//table//tbody["+i+"]//tr//td[13]//div//input[@value='Change Status']")).click();
    		Thread.sleep(2000);
    		 alert=new AlertHelper(driver);
    		alert.AcceptAlertIfPresent();
    		Thread.sleep(2000);
    	}
    }
	public void Reconciliationfilterstatus(String reconstatus) throws InterruptedException
	{
		LocalDate todaydate=java.time.LocalDate.now();
		switchWindow();
		Thread.sleep(2000);
		DropdownHelper dpsel1=new DropdownHelper(driver);
		dpsel1.SelectUsingVisibleText(this.reconciliationstatus, reconstatus);
		this.reconciliationgobtn.click();
	
	}
	public boolean Verifyreconciled(String company,String chqno)
	{
		boolean reconstatus=false;
		try {
			List<WebElement> lstrec=driver.findElements(By.xpath("//table//tbody//tr//td[12]"));
			for(int i=1;i<=lstrec.size();i++)
			{
				String cmpname=driver.findElement(By.xpath("//table//tbody//tr[1]//td[5]")).getText();
				if(company.equals(cmpname))
				{
					String chequenumber=driver.findElement(By.xpath("//table//tbody[1]//tr[1]//td[12]")).getText();
					if(chqno.equals(chequenumber))
					{
						reconstatus=true;
						break;
					}
				}
				
			}
			
		} 
		catch (Exception e)
		{
			logger.info("reconcilation not done.");
			reconstatus=false;
		}
		return reconstatus;
	}
	
	public String Getvndrpaymnttransactionid()
	{
		String vndrpaymnttranid=driver.findElement(By.xpath("//table[@id='fixTable']//tbody[1]//tr[1]//td[3]")).getText();
		return vndrpaymnttranid;
	}
	public int Getpendingreconciliationamnt() throws InterruptedException
	{
		 String ids=driver.findElement(By.xpath("//table[@id='fixTable']//tbody[1]//tr//td[3]")).getText();
		int sum=0;
		
		List<WebElement> amntlist=driver.findElements(By.xpath("//table//tbody//tr//td[10]"));
		List<String> all_elements_text=new ArrayList<>();
	    for(int i=0; i<amntlist.size(); i++){
			        //loading text of each element in to array all_elements_text
			        all_elements_text.add(amntlist.get(i).getText());
			        //to print 
			        System.out.println("Vendor amount is "+amntlist.get(i).getText());
			        sum=sum+(int)Double.parseDouble(amntlist.get(i).getText().toString());
			        System.out.println("Total Vendor amount is "+sum);
			    }
		
			return sum;
	}
	public String Getvndrpendreconamnt(String transid)
	{
		String vndrreconciamount = null;
		String ids=driver.findElement(By.xpath("//table[@id='fixTable']//tbody[1]//tr//td[3]")).getText();
		if(ids.equals(transid))
		{
			 vndrreconciamount=driver.findElement(By.xpath("//table//tbody[1]//tr[1]//td[10]")).getText();
		}
		return vndrreconciamount;
	}
	public void typereconciladddate() throws InterruptedException
	{
		//Thread.sleep(2000);
		//switchWindow();
		Thread.sleep(2000);
		List<WebElement>listelms=driver.findElements(By.xpath("//table[@id='fixTable']//tbody//tr//td[12]"));
		Thread.sleep(2000);
		for(int i=1;i<=listelms.size();i++)
		{
			WebElement elem=driver.findElement(By.xpath("//table[@id='fixTable']//tbody//tr["+i+"]//td[11]"));
			String chqnotxt=elem.getText();
			Thread.sleep(2000);
			//if(chqno.equals(chqnotxt)) 
			//{
				LocalDate todaydate=java.time.LocalDate.now();
				 System.out.println("Today date is "+todaydate);
				 String [] Date=todaydate.toString().split("[-]");
				 String year=Date[0].toString();
				 System.out.println("year is "+year);
				 String month=Date[1].toString();
				 System.out.println("month is "+month);
				 String day=Date[2].toString();
				 System.out.println("day is "+day); 
				 Thread.sleep(2000);
				 System.out.println("Date is "+day+"-"+month+"-"+year); 
				 Thread.sleep(2000);
				Actions builder = new Actions(driver);
				 builder.moveToElement(elem).build().perform();
				 Thread.sleep(2000);
				 driver.findElement(By.xpath("//table[@id='fixTable']//tbody//tr["+i+"]//td[13]//input[@id='txtDate0']")).click();
				 Thread.sleep(2000);
				driver.findElement(By.xpath("//table[@id='fixTable']//tbody//tr["+i+"]//td[13]//input[@id='txtDate0']")).sendKeys(""+day+"-"+month+"-"+year);
				Thread.sleep(2000);
				driver.findElement(By.xpath("//table[@id='fixTable']//tbody//tr["+i+"]//td[13]//input[@id='txtDate0']")).sendKeys(Keys.ENTER);
				Thread.sleep(2000);
				break;
			//}
		}
	}
	//--check tagname style present on the web page parent
	public void checkinternalstyletag()
	{
		// Find all <style> elements on the page
        List<WebElement> styleTags = driver.findElements(By.tagName("style"));

        int internalStyleTagCount = 0;

        // Check for internal <style> tags
        for (WebElement styleTag : styleTags) {
            // Check if the <style> tag is inside the <head> or <body> tag
            WebElement parent = styleTag.findElement(By.xpath("./parent::*"));
            if (parent.getTagName().equalsIgnoreCase("head") || parent.getTagName().equalsIgnoreCase("body")) {
                internalStyleTagCount++;
            }
        }

        System.out.println("Total internal <style> tags in the <head> or <body>: " + internalStyleTagCount);

	}
	// -- to check tagname style present on the web page========-done
	
	public void Checkstyletag_page1()
	{
		//List<WebElement> styleTags = driver.findElements(By.tagName("style"));
		List<WebElement> styleTags = driver.findElements(By.tagName("style"));
        if (!styleTags.isEmpty()) {
            System.out.println("  Found " + styleTags.size() + " <style> tag(s) on the webpage.");
            logger.info( +styleTags.size()+ "---<style> tag(s) present on the webpage..=====");
            Assert.assertTrue(true,styleTags.size() +"   <style> tag(s) present on the webpage.");
        } 
        else {
            System.out.println("No <style> tags found on the webpage.");
            logger.info("=======No <style> tags found on the webpage.=====");
            Assert.assertTrue(true, " No <style> tags found on the webpage.");
            
        }
	}
	public void Checkstyletag_page(String webpage)
	{
		List<WebElement> styleTags = driver.findElements(By.tagName("style"));
        if (!styleTags.isEmpty()) {
            System.out.println("  Found " + styleTags.size() + " <style> tag(s) on the  "+webpage+"   webpage.");
            logger.info( +styleTags.size()+ "---<style> tag(s) present on the "+webpage+"  webpage..=====");
            Assert.assertTrue(true,styleTags.size() +"   <style> tag(s) present on the  "+webpage+"   webpage.");
        } 
        else {
            System.out.println("No <style> tags found on the "+webpage+" webpage.");
            logger.info("=======No <style> tags found on the "+webpage+"    webpage.=====");
            Assert.assertTrue(true, " No <style> tags found on the  "+webpage+"  webpage.");
            
        }
	}
	
	public int Webpage_Getcountofstyleattribute()
	{
		 // Find all elements on the page
        List<WebElement> allElements = driver.findElements(By.xpath("//*"));

        int elementsWithStyleAttributeCount = 0;

        // Loop through all elements to check for the 'style' attribute
        for (WebElement element : allElements) {
        	//if (element.getAttribute("style") != null && !element.getAttribute("style").isEmpty()&& !element.getAttribute("link").contains("stylesheet"))
                
        	if (element.getAttribute("style") != null && !element.getAttribute("style").isEmpty())
            {
                elementsWithStyleAttributeCount++;
            }
        }
        return  elementsWithStyleAttributeCount++;
	}
	
	public void CheckInlinestylewebpage()
	{
		 // Get all elements on the page
       // List<WebElement> allElements = driver.findElements(By.cssSelector("*"));
		 List<WebElement> allElements = driver.findElements(By.xpath("//*"));
        int elementsWithStyleAttributeCount = 0;
        // Iterate through each element to check for inline style
        for (WebElement element : allElements) {
            String inlineStyle = element.getAttribute("style");
           // if (inlineStyle != null && !inlineStyle.isEmpty()&& !element.getAttribute("link").contains("stylesheet")) //&& !element.getAttribute("link").contains("stylesheet")
            if (element.getAttribute("style") != null && !element.getAttribute("style").isEmpty())     
            {
                System.out.println("Element: " + element.getTagName() + " has inline style: " + element.getAttribute("style"));
                logger.info("Element: " + element.getTagName() + " has inline style: " + element.getAttribute("style"));
                elementsWithStyleAttributeCount++;
            }
            else
            {
            	System.out.println("Element: " + element.getTagName() + " has not inline style: " + element.getAttribute("style"));
                logger.info("Element: " + element.getTagName() + " has not inline style: " + element.getAttribute("style"));
                elementsWithStyleAttributeCount=0;
                Assert.assertTrue(true);
            }
        }
        logger.info("---Count of style attribute in a sales web page------"+elementsWithStyleAttributeCount);
    	if(elementsWithStyleAttributeCount>0)
    	{
    		logger.info("Style attribute= "+elementsWithStyleAttributeCount+"  Present in the sales page");
    		Assert.assertTrue(false, "Style attribute "+elementsWithStyleAttributeCount+"  Present in the sales page");
    		
    	}
    	else
    	{
    		logger.info("Style attribute= "+elementsWithStyleAttributeCount+"  Present in the sales page");
    		logger.info("Style attribute is not Present in the sales page");
    		Assert.assertTrue(true, "Style attribute "+elementsWithStyleAttributeCount+" Present in the sales page");
    		
    	}
	}
	public int Geteditrequestcount()
	{
		int editreqcnt=0;
		try {
		clickhomebtn();
		wh=new WaitHelper(driver);
		wh.waitForElementvisible(driver,this.editrequestcount,Duration.ofSeconds(30));
		String editrequestcnt=editrequestcount.getText();
		 editreqcnt=Integer.parseInt(editrequestcnt);
		return editreqcnt;
		}
		catch(Exception ex)
		{
			return editreqcnt;
		}
		
		
	}
	
	public void DeclineEditRequest()
	{
		//editrequestcount.click();
		try {
		editrequest.click();
		List<WebElement> list=driver.findElements(By.xpath("//body/div[1]/div[1]/div[2]/div[1]/div[2]/div[2]/div[2]/div[1]/div[1]/div[1]/div[6]/div[1]/div[2]/div[1]/div"));
		for(int i=1;i<=list.size();i++)
		{
			//editrequestcount.click();
			editrequest.click();
			driver.findElement(By.xpath("//body/div[1]/div[1]/div[2]/div[1]/div[2]/div[2]/div[2]/div[1]/div[1]/div[1]/div[6]/div[1]/div[2]/div[1]/div["+i+"]/div[1]/div[3]/div[1]/button[2]")).click();
			AlertHelper alert=new AlertHelper(driver);
			alert.AcceptAlert();
			driver.navigate().refresh();
		}
		}
		catch (Exception e) {
			logger.info("---edit request data does not exist----");
			
		}
		//int listcnt=list.size();
		//String count=editrequestcount.getText();
		//int cnt=Integer.parseInt(count);
		
		
	}
	public void ApproveEditRequest()
	{
		//editrequestcount.click();
		try {
		editrequest.click();
		List<WebElement> list=driver.findElements(By.xpath("//body/div[1]/div[1]/div[2]/div[1]/div[2]/div[2]/div[2]/div[1]/div[1]/div[1]/div[6]/div[1]/div[2]/div[1]/div"));
		for(int i=1;i<=list.size();i++)
		{
			//editrequestcount.click();
			editrequest.click();
			driver.findElement(By.xpath("//body/div[1]/div[1]/div[2]/div[1]/div[2]/div[2]/div[2]/div[1]/div[1]/div[1]/div[6]/div[1]/div[2]/div[1]/div["+i+"]/div[1]/div[3]/div[1]/button[1]")).click();
			AlertHelper alert=new AlertHelper(driver);
			alert.AcceptAlert();
			driver.navigate().refresh();
		}
		}
		catch (Exception e) {
			logger.info("---edit request data does not exist----");
			
		}
		//int listcnt=list.size();
		//String count=editrequestcount.getText();
		//int cnt=Integer.parseInt(count);
		
		
	}
	public int Getdeleterequestcount()
	{
		int deletereqcnt=0;
		try {
		clickhomebtn();
		wh=new WaitHelper(driver);
		wh.waitForElementvisible(driver,this.deleterequestcount,Duration.ofSeconds(30));
		String deleterequestcount1=deleterequestcount.getText();
		deletereqcnt=Integer.parseInt(deleterequestcount1);
		return deletereqcnt;
		}
		catch(Exception ex)
		{
			return deletereqcnt;
		}
		
	}
	public void Approveeditrequest(String editdate,String editdata)
	{
		editrequest.click();
		List<WebElement>editlist=driver.findElements(By.xpath("//*[@id='newlist']//div[1]//div"));
		for(int i=1;i<=editlist.size();i++)
		{
			logger.info("listed approved count is "+editlist.size());
			String datetext=driver.findElement(By.xpath("//*[@id='newlist']/div["+i+"]/div[1]/div[2]/div/div[2]/div/span")).getText();
			WebElement chkvendortxt=driver.findElement(By.xpath("//*[@id='newlist']//div["+i+"]//div[1]/div[2]/div/div[1]/div/b[2]"));
			String textdata=chkvendortxt.getText();
			//WebElement Amountelem=driver.findElement(By.xpath("//body[1]/div[1]/div[1]/div[2]/div[1]/div[2]/div[2]/div[2]/div[1]/div[1]/div[1]/div[7]/div[1]/div[2]/div[1]/div[1]/div[1]/div[1]/div["+i+"]/div[1]/div[2]/div[1]/div[1]/div[2]/b[2]")) ;
			//String amounttext=Amountelem.getText();
			//int amount= Integer.parseInt(amounttext);
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
	        LocalDateTime dateTime = LocalDateTime.parse(datetext, formatter);

	        // Define the desired date format
	        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

	        // Format the LocalDateTime object to date using the dateFormatter
	        String formattedDate = dateTime.format(dateFormatter);
			if (formattedDate.equals(editdate)&&textdata.contains(editdata))
			{
			WebElement elem=driver.findElement(By.xpath("//body/div[1]/div[1]/div[2]/div[1]/div[2]/div[2]/div[2]/div[1]/div[1]/div[1]/div[6]/div[1]/div[2]/div[1]/div["+i+"]/div[1]/div[3]/div[1]/button[1]"));
			JavascriptHelper js=new JavascriptHelper(driver);
			js.scrollIntoView(elem);
			elem.click();
			//driver.findElement(By.xpath("//body/div[1]/div[1]/div[2]/div[1]/div[2]/div[2]/div[2]/div[1]/div[1]/div[1]/div[7]/div[1]/div[2]/div[1]/div[1]/div[1]/div[1]/div["+i+"]/div[1]/div[3]/div[1]/button[1]")).click();
			AlertHelper alert=new AlertHelper(driver);
			alert.AcceptAlert();
			logger.info("---Edit request approved successfully!!!----");
			break;
			}	
			
		}
	}
	public void Approvedeleterequest(String deletedate,int getamount)
	{
		deleterequest.click();
		List<WebElement>deletelist=driver.findElements(By.xpath("//*[@id='yw7']/div[1]/div/div"));
		for(int i=1;i<=deletelist.size();i++)
		{
			logger.info("listed approved count is "+deletelist.size());
			String datetext=driver.findElement(By.xpath("//*[@id='yw7']/div[1]/div/div["+i+"]/div[1]/div[2]/div/div[2]/div/span")).getText();
			WebElement Amountelem=driver.findElement(By.xpath("//body[1]/div[1]/div[1]/div[2]/div[1]/div[2]/div[2]/div[2]/div[1]/div[1]/div[1]/div[7]/div[1]/div[2]/div[1]/div[1]/div[1]/div[1]/div["+i+"]/div[1]/div[2]/div[1]/div[1]/div[2]/b[2]")) ;
			String amounttext=Amountelem.getText();
			int amount= Integer.parseInt(amounttext);
			if (datetext.equals(deletedate)&&amount==getamount)
			{
			WebElement elem=driver.findElement(By.xpath("//body/div[1]/div[1]/div[2]/div[1]/div[2]/div[2]/div[2]/div[1]/div[1]/div[1]/div[7]/div[1]/div[2]/div[1]/div[1]/div[1]/div[1]/div["+i+"]/div[1]/div[3]/div[1]/button[1]"));
			JavascriptHelper js=new JavascriptHelper(driver);
			js.scrollIntoView(elem);
			driver.findElement(By.xpath("//body/div[1]/div[1]/div[2]/div[1]/div[2]/div[2]/div[2]/div[1]/div[1]/div[1]/div[7]/div[1]/div[2]/div[1]/div[1]/div[1]/div[1]/div["+i+"]/div[1]/div[3]/div[1]/button[1]")).click();
			AlertHelper alert=new AlertHelper(driver);
			alert.AcceptAlert();
			logger.info("---Delete request approved successfully!!!----");
			break;
			}	
			
		}
	}
	
	public boolean verifysuccessfull()
	{
		GenericHelper genh=new GenericHelper();
		wh=new WaitHelper(driver);
		wh.waitForElementvisible(driver, homebtn, Duration.ofSeconds(50));
		return genh.isDisplayed(homebtn);
	}
}
