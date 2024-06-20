package com.bhicmspkg.Pages;

import java.awt.AWTException;
import java.awt.Cursor;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.text.ParseException;
import java.time.LocalDate;
import java.util.List;
import java.util.Properties;

import org.apache.commons.lang.RandomStringUtils;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import com.bhicmspkg.Helper.Dateselectionhelper;
import com.bhicmspkg.Helper.DropdownHelper;
import com.bhicmspkg.Helper.GenericHelper;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;

import net.bytebuddy.asm.Advice.Local;

public class SalesPage {
	WebDriver driver;
	Properties pr=new Properties();
	JavascriptHelper js=new JavascriptHelper(driver);
	private final Logger logger=LoggerHelper.getLogger(SalesPage.class);
	public SalesPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//body/div[1]/nav[1]/div[1]/div[2]/ul[1]/li[4]/a[1]")public WebElement SalesMenu;
	@FindBy(xpath="//body/div[1]/nav[1]/div[1]/div[2]/ul[1]/li[4]/ul[1]/li[1]/a[1]")public WebElement salesoption;
	@FindBy(xpath = "//body/div[1]/nav[1]/div[1]/div[2]/ul[1]/li[4]/ul[1]/li[2]/a[1]")public WebElement Salessalesmenu;
	@FindBy(xpath = "//li//a[text()='Quotation']")public WebElement Quotationmenu;
	@FindBy(xpath = "//a[text()='Add  Quotation']")public WebElement addquotation;
	@FindBy(xpath = "//*[@id='company_id']")public WebElement selcmpny;
	@FindBy(xpath = "//*[@name='client']")public WebElement selclient;
	@FindBy(xpath = "//*[@id='project']")public WebElement selproject;
	@FindBy(xpath = "//*[@id='datepicker']")public WebElement typedate;
	@FindBy(xpath = "//*[@id='inv_no']")public WebElement quotno;
	@FindBy(xpath = "//*[@id='description']")public WebElement description; 
	@FindBy(xpath = "//*[@id='hsn_code']")public WebElement hsncode;
	@FindBy(xpath = "//*[@id='quantity']")public WebElement quantity;
	@FindBy(xpath = "//*[@id='unit']")public WebElement unit;
	@FindBy(xpath = "//*[@id='rate']")public WebElement rate;
	@FindBy(xpath = "//*[@id='sgst']")public WebElement sgst;
	@FindBy(xpath = "//*[@id='cgst']")public WebElement cgst;
	@FindBy(xpath = "//*[@id='igst']")public WebElement igst;
	@FindBy(xpath = "//*[@value='Save']")public WebElement savebtn;
	@FindBy(xpath = "//*[@value='Go']")public WebElement gobtn;
	@FindBy(xpath = "//*[@id='Quotation_fromdate']")public WebElement frmdate;
	@FindBy(xpath = "//*[@id='Quotation_todate']")public WebElement  todate;
	@FindBy(xpath = "//table//tbody//tr//td[9]")public WebElement salesquotamount;
	@FindBy(xpath = "//*[@id='projectid']")public WebElement filtrpjt;
	@FindBy(xpath = "//*[@name='Quotation[client_id]']")public WebElement quotclientname;
	@FindBy(xpath = "//*[@id='project_cost']")public WebElement totalpjtcost;
	@FindBy(xpath = "//body/div[1]/div[1]/div[2]/div[1]/div[1]/div[3]/div[2]/div[1]/form[1]/div[1]/input[3]")public WebElement paymntstge;	
	@FindBy(xpath = "//body/div[1]/div[1]/div[2]/div[1]/div[1]/div[3]/div[2]/div[1]/form[1]/div[2]/input[2]")public WebElement paymntpercentage;
	@FindBy(xpath = "//body/div[1]/div[1]/div[2]/div[1]/div[1]/div[3]/div[2]/div[1]/div[3]/input[1]")public WebElement paymntstgeamnt;
	@FindBy(xpath = "//button[contains(text(),'Save')]")public WebElement paymntaddbtn;
	@FindBy(xpath = "//li//a[text()='Sales Invoice']")public WebElement salesinvoice;
	@FindBy(xpath = "//a[text()='Add Entry']")public WebElement addtimeentry;
	@FindBy(xpath = "//li//a[contains(text(),'Quotation Generator')]")public WebElement quotationgenerator;
	/*
    
	@FindBy(xpath = "")public WebElement
	@FindBy(xpath = "")public WebElement 
	@FindBy(xpath = "")public WebElement 
	@FindBy(xpath = "")public WebElement 
	@FindBy(xpath = "")public WebElement
	*/
	
	public void clickSalesmenu()
	{
		this.SalesMenu.click();
		logger.info("---click sales menu--------------");
	}
	
	
	public void getinstyleelementsalesmenu()
	{
		String salespageinlineStyle= SalesMenu.getAttribute("style");
		 // Check if inline style exists or not
	    if (salespageinlineStyle != null && !salespageinlineStyle.isEmpty()) {
	        System.out.println("Element has inline style: " + salespageinlineStyle);
	        logger.info("=======Home page Element has inline style====="+salespageinlineStyle);
	        Assert.assertTrue(false,"Daybook page has Inline style");
	    } else {
	        System.out.println("Sales Menu Element does not have inline style.");
	        logger.info("======Sales Menu Element does not have inline style.=====");
	        Assert.assertTrue(true);
	    }
		//return SalesMenu.getCssValue("<style");
	}
	public void Checkstyletagsalespage()
	{
		//List<WebElement> styleTags = driver.findElements(By.tagName("style"));
		List<WebElement> styleTags = driver.findElements(By.tagName("style"));
        if (!styleTags.isEmpty()) {
            System.out.println("Found " + styleTags.size() + " <style> tag(s) on the webpage.");
            Assert.assertTrue(false,"<style> tag(s) present on the webpage.");
            logger.info("=======<style> tag(s) present on the webpage..=====");
        } 
        else {
            System.out.println("No <style> tags found on the webpage.");
            Assert.assertTrue(true, " No <style> tags found on the webpage.");
            logger.info("=======No <style> tags found on the webpage.=====");
        }
	}
	//to check count of style attribute in a sales webpage
	
	public int Sales_Getcountofstyleattribute()
	{
		 // Find all elements on the page
        List<WebElement> allElements = driver.findElements(By.xpath("//*"));

        int elementsWithStyleAttributeCount = 0;

        // Loop through all elements to check for the 'style' attribute
        for (WebElement element : allElements) {
        	if (element.getAttribute("style") != null && !element.getAttribute("style").isEmpty()&& !element.getAttribute("link").contains("stylesheet"))
                
        	//if (element.getAttribute("style") != null && !element.getAttribute("style").isEmpty())
            {
                elementsWithStyleAttributeCount++;
            }
        }
        return  elementsWithStyleAttributeCount++;
	}
	public void sales_checkinternalstyletag()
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
	public void clickSalesoption()
	{
		this.salesoption.click();
		logger.info("---click sales option 	--------------");
	}
	public void clickquotation()
	{
		this.Quotationmenu.click();
	}
	public void clickaddquotation()
	{
		this.addquotation.click();
	}
	public void selcmpny(String cmpny)
	{
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(selcmpny, cmpny);
	}
	public void selclient(String client)
	{
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(selclient, client);
	}
	public void selproject(String pjt)
	{
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(selproject, pjt);
	}
	public void typedate(String date) throws InterruptedException, AWTException
	{
		this.typedate.clear();
		this.typedate.click();
		Thread.sleep(2000);
		this.typedate.sendKeys(date);
		//.sleep(2000);
		
		//LocalDate Today_date=java.time.LocalDate.now();
		//String strtdate=Today_date.toString();
		//JavascriptHelper jsdate=new JavascriptHelper(driver);
		//jsdate.selectDateByJS(driver, this.typedate, date);
		
		//Robot robo=new Robot();
		//robo.keyPress(KeyEvent.VK_ENTER);
			
			//this.typedate.sendKeys(""+day+"-"+month+"-"+year);
			//Thread.sleep(2000);
		// System.out.println("day is "+day); 
		// Thread.sleep(2000);
		// System.out.println("Date is "+day+"-"+month+"-"+year); 
		 
	}
	public String getdateformat() throws InterruptedException
	{
		LocalDate todaydate=java.time.LocalDate.now();
		Thread.sleep(2000);
		 System.out.println("Today date is "+todaydate);
		 Thread.sleep(2000);
		 String [] Date=todaydate.toString().split("[-]");
		 Thread.sleep(2000);
		 String year=Date[0].toString();
		 Thread.sleep(2000);
		 //System.out.println("year is "+year);
		 String month=Date[1].toString();
		 Thread.sleep(2000);
		 //System.out.println("month is "+month);
		 String day=Date[2].toString();
		 Thread.sleep(2000);
		 String date=day+"-"+month+"-"+year;
		 return date;
	}
	public void selecttaskstartdate(String exDay, String exMonth, String exYear)
	{
		this.typedate.click();
		this.typedate.clear();
		Dateselectionhelper selecttaskstartdate=new Dateselectionhelper(driver);
		selecttaskstartdate.selectDate(exDay, exMonth, exYear);
		logger.info("---------select task start date -------------");
	}
	public void typequotno() throws InterruptedException
	{
		String quotno=RandomStringUtils.randomNumeric(3);
		this.quotno.click();
		Thread.sleep(2000);
		this.quotno.sendKeys(quotno);
		Thread.sleep(2000);
		//this.typedate.click();
		// Thread.sleep(2000);
	}
	public void typepaymntstge() throws InterruptedException, AWTException
	{
		Robot robo=new Robot();
		robo.keyPress(KeyEvent.VK_TAB);
		robo.keyRelease(KeyEvent.VK_TAB);
		Thread.sleep(2000);
		this.paymntstge.sendKeys("stage"+RandomStringUtils.randomAlphanumeric(3));
		//String quotstge=RandomStringUtils.randomAlphanumeric(3);
		/*WebElement element = this.paymntstge;
		JavascriptExecutor jse = (JavascriptExecutor)driver;
		 jse.executeScript("arguments[0].value='stage1';", element);*/
		//this.paymntstge.sendKeys("stage"+RandomStringUtils.randomAlphanumeric(3));
		
	}
	public void typepaymntpercentage() throws InterruptedException
	{
		/*JavascriptExecutor jse = ((JavascriptExecutor)driver);
		WebElement percentage = this.paymntpercentage;
		jse. executeScript("arguments[0]. value='20';", percentage);
		Thread.sleep(2000);*/
		
		//this.paymntpercentage.click();
		this.paymntpercentage.sendKeys(""+20);
		Thread.sleep(2000);
		
	}
	public void typepaymntamount() throws InterruptedException
	{
		
		this.paymntstgeamnt.click();
		
		//this.paymntstgeamnt.sendKeys(RandomStringUtils.randomAlphanumeric(3));
		
	}
	public void clickaddbtn() throws InterruptedException
	{
		
		this.paymntaddbtn.click();
		
	}
	public void typedescription()
	{
		this.description.sendKeys("sales quotation");
	}
	public void typehsncode()
	{
		this.hsncode.sendKeys("HSN"+RandomStringUtils.randomAlphanumeric(3));
	}
	public void typetotalpjtcost()
	{
		//String cost=RandomStringUtils.randomAlphanumeric(3);
		this.totalpjtcost.sendKeys(""+3000);
		this.totalpjtcost.sendKeys(Keys.TAB);
	}
	public void typequantity()
	{
		this.quantity.sendKeys(""+1);
	}
	public void typeunit()
	{
		this.unit.sendKeys("nos");
	}
	public void typerate()
	{
		this.rate.sendKeys(""+100);
	}
	public void typesgst()
	{
		this.sgst.sendKeys(""+1);
	}
	public void typecgst()
	{
		this.cgst.sendKeys(""+1);
	}
	public void typeigst()
	{
		this.igst.sendKeys(""+1);
	}
	public void clicksavebutton()
	{
		this.savebtn.click();
	}
	public int 	Gettotalamount(String cmpnyname)
	{
		int totalamount=0;
		int sum=0;
		List<WebElement> cmpnylst=driver.findElements(By.xpath("//table//tbody//tr//td[9]"));
		for(int i=1;i<=cmpnylst.size();i++)
		{
			int total=0;
			String cmpnynme=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[4]")).getText();
			if(cmpnynme.equals(cmpnyname))
			{
			String amnt=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[9]")).getText();
			String amount=amnt.replaceAll("[^0-9.]", "");
			totalamount=(int)Double.parseDouble(amount.toString());
			sum+=totalamount;
		   }
			
		}
		return sum;
	}
	public void Getsalesquotationfilter(String pjt,String client,LocalDate fromdate,LocalDate todate) throws InterruptedException, ParseException
	{
		filtrselpjt(pjt);
		Thread.sleep(2000);
		filtrselclient(client);
		typedatefrom(fromdate);
		typetodate(todate);
		clickgobtn();
	}
	 public void typedatefrom(LocalDate fromdate)
	 {
		// LocalDate fromdate=java.time.LocalDate.now();
		 this.frmdate.click();
		 this.frmdate.sendKeys(""+fromdate);
	 }
	 public void typetodate(LocalDate todate)
	 {
		 //LocalDate todate=java.time.LocalDate.now();
		 this.todate.click();
		 this.todate.sendKeys(""+todate);
	 }
	public void clickgobtn() {
		this.gobtn.click();
	}
	public void filtrselpjt(String pjt)
	{
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(filtrpjt, pjt);
	}
	public void filtrselclient(String client)
	{
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(quotclientname, client);
}
	public void clicksalesinvoice()
	{
		this.salesinvoice.click();
	}
	public void clickaddtimeentry() 
	{
		this.addtimeentry.click();
	}
	//**************06-02-2023
	
	@FindBy(xpath="//table//tbody//tr//td[5]//span") public WebElement clicksalesactionmenu;
	@FindBy(xpath="//tbody/tr[1]/td[5]/div[1]/div[2]/ul[1]/li[2]/a[1]") public WebElement converttoinvoicebtn;
	@FindBy(xpath="//div[@class='form-group']//input[@id='hsn_code']")public WebElement salesinvoicehsncode;
	@FindBy(xpath = "//*[@value='Save']")public WebElement salessavebtn;
	public void ClickEdit(String cmpname,String Pjtname) throws InterruptedException
	{
		String cmpnme,pjtnme;
		List<WebElement>lstcmp=driver.findElements(By.xpath("//table//tbody//tr"));
		for(int i=1;i<=lstcmp.size();i++)
		{
			cmpnme=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[5]")).getText();
			pjtnme=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[3]")).getText();
			
			if(cmpname.equals(cmpnme)&&Pjtname.equals(pjtnme))
			{
				driver.findElement(By.xpath("//tbody/tr["+i+"]/td[1]/span[1]")).click();
				Thread.sleep(2000);
				driver.findElement(By.xpath("//tbody/tr["+i+"]/td[1]/div[1]/div[2]/ul[1]/li[2]/a[1]")).click();
				Thread.sleep(2000);
				break;
			}
		}
	}
	
	public void ClickDelete(String cmpname,String Pjtname) throws InterruptedException
	{
		String cmpnme,pjtnme;
		List<WebElement>lstcmp=driver.findElements(By.xpath("//table//tbody//tr"));
		for(int i=1;i<=lstcmp.size();i++)
		{
			cmpnme=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[5]")).getText();
			pjtnme=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[3]")).getText();
			
			if(cmpname.equals(cmpnme)&&Pjtname.equals(pjtnme))
			{
				driver.findElement(By.xpath("//tbody/tr["+i+"]/td[1]/span[1]")).click();
				Thread.sleep(2000);
				driver.findElement(By.xpath("//tbody/tr["+i+"]/td[1]/div[1]/div[2]/ul[1]/li[3]//button[1]")).click();
				Thread.sleep(2000);
				
			}
		}
	}
	public void ClicksalesDelete(String cmpname,String Pjtname) throws InterruptedException
	{
		JavascriptHelper js;
		String cmpnme,pjtnme,status;
		List<WebElement>lstcmp=driver.findElements(By.xpath("//table//tbody//tr"));
		for(int i=1;i<=lstcmp.size();i++)
		{
			
			js=new JavascriptHelper(driver);
			cmpnme=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[3]")).getText();
			pjtnme=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[6]")).getText();
			status=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[8]")).getText();
			if(cmpname.equals(cmpnme)&&Pjtname.equals(pjtnme))
			{
				if(status.equals("Draft"))
				{
					WebElement actionelem=driver.findElement(By.xpath("//tbody/tr["+i+"]/td[1]/span[1]"));
					js.scrollDownByPixel();
					js.scrollToElemet(Quotationmenu);
					actionelem.click();
				Thread.sleep(2000);
				WebElement elemdeletebtn=driver.findElement(By.xpath("//tbody/tr["+i+"]/td[1]/div[1]/div[2]/ul[1]/li[3]//button[1]"));
				js.scrollToElemet(elemdeletebtn);
				elemdeletebtn.click();
				Thread.sleep(2000);
				i=i-1;
				}
				else
				{
					WebElement elemdeletebtn=driver.findElement(By.xpath("//tbody/tr["+i+"]/td[1]/div[1]/div[2]/ul[1]/li[3]//button[1]"));
					js.scrollToElemet(elemdeletebtn);
					elemdeletebtn.click();
					Thread.sleep(2000);
				}
				
			}
		}
	}
	public void ClickActionmenuOnsalesTable()
	{
		this.clicksalesactionmenu.click();
		logger.info("------click on sales action menu-------");
	}
	public void clickconverttoInvoice()
	{
		this.converttoinvoicebtn.click();
		logger.info("----click convert to invoice button-----");
	}
	public void clicksalessalesmenu()
	{
		this.Salessalesmenu.click();
		logger.info("----click on sales option from sales menu---");
	}
	public String Getinvoiceno(String cmpname,String Pjtname) throws InterruptedException
	{
		String status,invoicenumber=null;
		List<WebElement> lstsales=driver.findElements(By.xpath("//table//tbody//tr"));
		for(int i=1;i<=lstsales.size();i++)
		{
			status=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[8]")).getText();
			Thread.sleep(2000);
			
			if(status.equals("Saved"))
			{
				invoicenumber=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[4]")).getText();
				Thread.sleep(2000);
				break;
			}
		}
		
		return invoicenumber;
	}
	public void clicksavedstatus(String cmpname,String Pjtname) throws InterruptedException
	{
				
		
		String cmpnme,pjtnme,status;
		List<WebElement>lstcmp=driver.findElements(By.xpath("//table//tbody//tr"));
		for(int i=1;i<=lstcmp.size();i++)
		{
			cmpnme=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[3]")).getText();
			pjtnme=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[6]")).getText();
			status=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[8]")).getText();
			if(cmpname.equals(cmpnme)&&Pjtname.equals(pjtnme))
			{
				if(status.equals("Draft"))
				{
				driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[8]")).click();
				Thread.sleep(2000);
				driver.findElement(By.xpath("//table//tbody/tr["+i+"]/td[1]/span[1]")).click();
				Thread.sleep(2000);
				driver.findElement(By.xpath("//tbody/tr["+i+"]/td[1]/div[1]/div[2]/ul[1]/li[2]/a[1]")).click();
				Thread.sleep(2000);
				break;
				}
				
			}
		}
	}
	
	public void typesaleshsncode()
	{
		 WebElement element =  this.salesinvoicehsncode;
	      Actions action1 = new Actions(driver);
	      action1.moveToElement(element).sendKeys("898-99");
	    //  action1.sendKeys("898-99");
		
		/*
		JavascriptHelper js=new JavascriptHelper(driver);
		js.executeScript("arguments[0].click()",this.salesinvoicehsncode);
		this.salesinvoicehsncode.sendKeys("HSN"+RandomStringUtils.randomNumeric(2));
		*/
		logger.info("---------type HSN code-----------");
		
	}
	public void clicksalessavebtn()
	{
		this.salessavebtn.click();
		logger.info("--------user click on sales save button---------");
	}
	//******************************08-02-2023****************************Sales/Invoicesave status
	public String ClickDraftToSaveStatus() throws InterruptedException
	{
		JavascriptHelper js=new JavascriptHelper(driver);
		
		LocalDate todaydate=java.time.LocalDate.now();
		
		logger.info("Today date is---------"+todaydate);
		System.out.println("Today date is "+todaydate);
		 String [] Date=todaydate.toString().split("[-]");
		 String year=Date[0].toString();
		 System.out.println("year is "+year);
		 String month=Date[1].toString();
		 System.out.println("month is "+month);
		 String day=Date[2].toString();
		 System.out.println("day is "+day); 
		 Thread.sleep(2000);
		 String todaydatec=day+"-"+month+"-"+year;
		 System.out.println("Date is "+todaydatec); 
		 Thread.sleep(2000);
		List<WebElement>invoicelst=driver.findElements(By.xpath("//table//tbody//tr"));
		String  getinvoiceno=null;
		for(int i=1;i<=invoicelst.size();i++)
		{
			
			String date=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[7]")).getText();
			logger.info("------Table date is------"+date);
			if(todaydatec.equals(date)) 
			{
				WebElement getstatuselem,drsaelem;
				getstatuselem=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[8]"));
				js.scrollToElemet(getstatuselem);
				Thread.sleep(2000);
				String getstatus=getstatuselem.getText();
				Thread.sleep(2000);
				if(getstatus.equals("Draft"))
				{
					drsaelem=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[8]"));
					js.scrollToElemet(drsaelem);
					drsaelem.click();
					Thread.sleep(2000);
					 getinvoiceno=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[4]")).getText();
					break;
				}
			}
			
		}
		
		return  getinvoiceno;
	}
	public void clickquotationgenerator()
	{
		quotationgenerator.click();
	}
}
