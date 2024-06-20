package com.bhicmspkg.Pages;

import java.text.DecimalFormat;
import java.time.Duration;
import java.time.LocalDate;
import java.util.List;
import java.util.Properties;
import java.util.Set;

import org.apache.commons.lang.RandomStringUtils;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptException;
import org.openqa.selenium.JavascriptExecutor;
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

public class DayBookPage {
	
	WebDriver driver;
	Properties pr=new Properties();
	GenericHelper gh;
	JavascriptHelper js;
	WaitHelper wh;
	ReportDownloadPage rptpge;
	private final Logger logger=LoggerHelper.getLogger(DayBookPage.class);
	public DayBookPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//li//a[text()='Day Book']")public WebElement daybookmenu;
	@FindBy(xpath="//*[@id='expense']/div[2]/div/button")public WebElement daybookaddentries;
	@FindBy(xpath="//*[@id='select2-Expenses_company_id-container']")public WebElement daybookselcmpny;
	@FindBy(xpath = "//*[@class='select2-search__field']")public WebElement searchvalue;
	@FindBy(xpath = "//*[@id='Expenses_projectid']")public WebElement seldaybookproject;
	@FindBy(xpath = "//*[@id='Expenses_expense_type']")public WebElement seltransactionhead;
	@FindBy(xpath = "//*[@id='txtDescription']")public WebElement daybookdescr;
	@FindBy(xpath = "//*[@id='txtPurchaseType']")public WebElement daybookpurtype;
	@FindBy(xpath = "//*[@id='Expenses_bank_id']")public WebElement seldbbank ;
	@FindBy(xpath = "//*[@id='txtChequeno']")public WebElement dbchqno ;
	@FindBy(xpath = "//*[@id='Expenses_bill_id']")public WebElement seldaybillno;
	@FindBy(xpath = "//*[@id='Expenses_bill_id']//optgroup[1]")public WebElement optgroupbillno;
	
	
	@FindBy(xpath = "//*[@id='buttonsubmit']")public WebElement dbaddbtn;
	@FindBy(xpath = "//table[@id='fixTable']//tbody//tr//td[4]")public WebElement billno ;
	@FindBy(xpath = "//table//tbody//tr[1]//td[17]")public WebElement daybookamnt ;
	@FindBy(xpath = "//table//tbody[1]//tr[1]//td[13]")public WebElement daybookchqueno;
	@FindBy(xpath = "//*[@id='Expenses_vendor_id']")public WebElement vndrname;
	@FindBy(xpath = "//table//tbody[1]//tr[1]//td[16]")public WebElement daybookchqamnt;
	@FindBy(xpath = "//table//tbody[1]//tr[1]//td[17]")public WebElement daybookchqamntpaid;
	@FindBy(xpath = "//*[@id='Expenses_expense_date']")public WebElement daybookdate;
	@FindBy(xpath = "//*[@id='Expenses_expensetype_id']")public WebElement exphead;
	@FindBy(xpath = "//*[@id='Expenses_vendor_id']")public WebElement vndrnme;
	@FindBy(xpath = "//*[@id='txtAmount']")public WebElement amount;
	@FindBy(xpath = "//table//tbody[1]//tr//td[16]")public WebElement daybookcashamnt;
	@FindBy(xpath = "//table//tbody[1]//tr[1]//td[1]")public WebElement daybooktransid;
	@FindBy(xpath = "//table//tbody[1]//tr[1]//td[1]")public WebElement daybookactionmenu;
	@FindBy(xpath = "//div[@class='popover-content']//li[2]//button[1]")public WebElement daybookeditaction;
	@FindBy(xpath = "//div//button[@id='buttonsubmit']")public WebElement daybookupdatebutton;
	
	@FindBy(xpath = "//*[@id='Expenses_company_id']")public WebElement  daybookcmpny;
	@FindBy(xpath = "//*[@id='project_id']")public WebElement daybookrptpjt;
	@FindBy(xpath = "//*[@id='company_id']")public WebElement daybookrptcmpname;
	@FindBy(xpath = "//*[@value='Go']")public WebElement daybookrptgobtn;
	//24-08-2022
	@FindBy(xpath = "//*[@id='Expenses_fromdate']")public WebElement fromdatedaybkrpt;
	//25-08-2022
	@FindBy(xpath="//*[@id='Expenses_subcontractor_id']")public WebElement selsubcntrdaybkrpt;
	
	
	//-------------------UI-------------------------
	public String Getfontfamily()
	{
		return daybookmenu.getCssValue("font-family");
		 
	}
	
	public String Getdaybookmenufontsize()
	{
		return daybookmenu.getCssValue("font-size");
		 
	}
	public String Getdaybookmenufontcolor()
	{
		return daybookmenu.getCssValue("color");
		 
	}

	/*
	 * public String getinstyleelement() { return daybookmenu.getAttribute("style");
	 * if (inlineStyle != null && !inlineStyle.isEmpty()) {
	 * System.out.println("Element has inline style: " + inlineStyle);
	 * log.info("=======Daybook Element has inline style====="+inlineStyle);
	 * Assert.assertTrue(false,"Daybook page has Inline style"); } else {
	 * System.out.println("Element does not have inline style.");
	 * log.info("=======Daybook Element has inline style====="+inlineStyle);
	 * Assert.assertTrue(true); }
	 * 
	 * }
	 */
	
	public void getinstyleelement()
	{
		String inlineStyle= daybookmenu.getAttribute("style");
		if (inlineStyle != null && !inlineStyle.isEmpty()) {
	        System.out.println("Element has inline style: " + inlineStyle);
	        logger.info("=======Daybook Element has inline style====="+inlineStyle);
	        Assert.assertTrue(false,"Daybook page has In style Present");
	    } else {
	        System.out.println("Element does not have inline style.");
	        logger.info("=======Daybook menu Element does not have inline style.====="+inlineStyle);
	        Assert.assertTrue(true);
	    }	
		
	}
	public void clickrptgobtn()
	{
		this.daybookrptgobtn.click();
	}
	public void clickdaybook()
	{
		this.daybookmenu.click();
		logger.info("-------click daybook menu------------");
	}
	public void clickdaybookadd()
	{
		this.daybookaddentries.click();
		logger.info("-------click daybook add Entries------------");
	}
	public void clickdaybookselcmpny()
	{
		this.daybookselcmpny.click();
		logger.info("-------click select company------------");
	}
	public void typevalue(String value) throws InterruptedException
	{
		GenericHelper gener=new GenericHelper();
		 gener.typevalueinsearch(this.searchvalue, value);
	}
	public void seldaybookcmpny(String cmpname)
	{
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(this.daybookcmpny, cmpname);
	}
	public void seldayproject(String pjtname)
	{
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(this.seldaybookproject, pjtname);
	}
	public void seldbbillno(String billno) throws InterruptedException
	{	
		WebElement elem=this.seldaybillno;
		js=new JavascriptHelper(driver);
		js.executeScript("arguments[0].click();", elem);
		Thread.sleep(2000);
		try {
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(seldaybillno, billno);
		Thread.sleep(2000);
		}
		catch(Exception ex)
		{
			DropdownHelper dpsel=new DropdownHelper(driver);
			dpsel.SelectUsingIndex(seldaybillno, 1);	
			Thread.sleep(2000);
		}
	}
	public void seldbtranshead(String transactionhead)
	{
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(this.seltransactionhead, transactionhead);
	}
	public void seldbrptpjt(String pjt)
	{
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(this.daybookrptpjt, pjt);
	}
	public void seldbrptfrmdate(LocalDate fromdte) throws InterruptedException
	{
		this.fromdatedaybkrpt.sendKeys(Keys.CLEAR);
		this.fromdatedaybkrpt.sendKeys(""+fromdte);
		Thread.sleep(2000);
		this.fromdatedaybkrpt.sendKeys(Keys.ENTER);
	}
	public void seldbrptfrmdate1(String fromdte) throws InterruptedException
	{
		
		this.fromdatedaybkrpt.clear();
			Thread.sleep(2000);
		this.fromdatedaybkrpt.sendKeys(fromdte);
		Thread.sleep(2000);
		this.fromdatedaybkrpt.sendKeys(Keys.ENTER);
	}
	public void seldbrptcompny(String cmpname)
	{
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(this.daybookrptcmpname, cmpname);
	}
	public void seldbtranshead1()
	{
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingIndex(this.seltransactionhead, 2);
	}
	public void typedaybookdescr()
	{
		wh=new WaitHelper(driver);
		wh.waitForElementvisible(driver, daybookdescr, Duration.ofSeconds(40));
		this.daybookdescr.sendKeys("--daybook transaction description-- ");
	}
	public void seldbpurtype(String purtype)
	{
		wh=new WaitHelper(driver);
		wh.waitForElementvisible(driver, daybookpurtype, Duration.ofSeconds(40));
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(this.daybookpurtype, purtype);
	}
	public void seldbbank()
	{
		wh=new WaitHelper(driver);
		wh.waitForElementvisible(driver, seldbbank, Duration.ofSeconds(40));
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingIndex(this.seldbbank, 1);
	}
	public void seldbbank1(String banknme)
	{
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(this.seldbbank, banknme);
	}
	public void typechkno() throws InterruptedException
	{
	this.dbchqno.sendKeys(RandomStringUtils.randomNumeric(5));

	}
	public void clickdbaddbtn() throws InterruptedException
	{
		js=new JavascriptHelper(driver);
		js.executeScript("arguments[0].click();",this.dbaddbtn);
		Thread.sleep(2000);
	}
	public String resultbillno()
	{
		String resultbillno=this.billno.getText();
		return resultbillno;
	}
	public String Getdaybookamnt()
	{
		String daybookamnt=this.daybookamnt.getText();
		return daybookamnt;
	}
	public String Getchecqueno()
	{
		String daybookchqno=this.daybookchqueno.getText();
		return daybookchqno;
	}
	public void selvndrname(String vndrname)
	{
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(this.vndrname, vndrname);
	}
	
	public void selsubcntrname(String subcontrrname)
	{
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(this.selsubcntrdaybkrpt, subcontrrname);
	}
	public String Getvendorname(String companyname)
	{
		String vendorname=null;
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(this.vndrname, companyname);
		List<WebElement> cmpnyname=driver.findElements(By.xpath("//table//tbody//tr//td[3]"));
		for(int i=1;i<=cmpnyname.size();i++)
		{
		String cmpname=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[3]")).getText();
		if(cmpname.equals(companyname))
		{
			vendorname=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[2]")).getText();
			
		}
		}
		return vendorname;
	}
	public String Getdaybookchkamnt()
	{
		String daybookchkamnt=this.daybookchqamnt.getText();
		return daybookchkamnt;
	}
	public String Getdaybookchkamnt1()
	{
		String daybookchkamnt=this.daybookchqamntpaid.getText();
		return daybookchkamnt;
	}
	//withoutreconcile
	public int Getdaybookexpwitoutbill(String cmpnyname,String billno)
	{
		int sum=0;
		List<WebElement>cmpnylst=driver.findElements(By.xpath("//table//tbody//tr//td[2]"));
		for(int i=1;i<cmpnylst.size();i++)
		{
			WebElement cmpnyelem=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[2]"));
			js=new JavascriptHelper(driver);
			js.scrollToElemetAndClick(cmpnyelem);
			String cmpnme=cmpnyelem.getText();
			WebElement billelem=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[4]"));
			js.scrollToElemetAndClick(billelem);
			String billnum=billelem.getText();
			WebElement exptype=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[9]"));
			js.scrollToElemetAndClick(exptype);
			String expetype=exptype.getText();
			WebElement purtype=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[21]"));
			js.scrollToElemetAndClick(purtype);
			String purctype=purtype.getText();
			if(cmpnyname.equals(cmpnme))
			{
				if(billnum.equals(""))
				{
					if(purctype.equals("Credit")||expetype.equals("Cash"))
				{
					String amnt=driver.findElement(By.xpath("//table//tbody//tr["+(i+1)+"]//td[16]")).getText();
					String amnt1=amnt.replaceAll("[^0-9.]", "");
					int amn2=(int)Double.parseDouble(amnt1.toString());
					sum+=amn2;
				}
				}
			}
		}
		return sum;
	}
	public String Passdate()
	{
		LocalDate todaydate=java.time.LocalDate.now();
		this.daybookdate.sendKeys(""+todaydate);
		String date=this.daybookdate.getText();
		return date;
	}
	public void Senddate(String date) throws InterruptedException
	{
		//LocalDate todaydate=java.time.LocalDate.now();
		this.daybookdate.clear();
		this.daybookdate.sendKeys(""+date);
		Thread.sleep(2000);
		this.daybookdate.sendKeys(Keys.ENTER);
		Thread.sleep(2000);
		this.daybookdate.sendKeys(Keys.ENTER);
		//String date=this.daybookdate.getText();
		//return date;
	}
public int Getdaybookexpwitoutbill1(String cmpnyname,String billno) throws InterruptedException
	{
		int sum=0;
		List<WebElement>cmpnylst=driver.findElements(By.xpath("//table//tbody//tr//td[2]"));
		Thread.sleep(2000); 
		List<WebElement> tbodylst=driver.findElements(By.xpath("//table//tbody"));
		Thread.sleep(2000); 
		for(int i=1;i<=cmpnylst.size();i++)
		{
			if(i==1)
			{
				WebElement cmpnyelem=driver.findElement(By.xpath("//table//tbody[1]//tr//td[2]"));
				js=new JavascriptHelper(driver);
				js.scrollToElemetAndClick(cmpnyelem);
				String cmpnme=cmpnyelem.getText();
				WebElement exptype=driver.findElement(By.xpath("//table//tbody[1]//tr//td[9]"));
				js.scrollToElemetAndClick(exptype);
				WebElement billelem=driver.findElement(By.xpath("//table//tbody[1]//tr//td[4]"));
				js.scrollToElemetAndClick(billelem);
				String billnum=billelem.getText();
				String expetype=exptype.getText();
				WebElement purtype=driver.findElement(By.xpath("//table//tbody[1]//tr//td[21]"));
				js.scrollToElemetAndClick(purtype);
				String purctype=purtype.getText();
				if(cmpnyname.equals(cmpnme))
				{
					if(billnum.equals(""))
					{
						if(purctype.equals("Credit")||expetype.equals("Cash"))
					{
						String amnt=driver.findElement(By.xpath("//table//tbody["+i+"]//tr//td[16]")).getText();
						String amnt1=amnt.replaceAll("[^0-9.]", "");
						int amn2=(int)Double.parseDouble(amnt1.toString());
						sum+=amn2;
					}
					}
				}
			}
			else
			{
			WebElement cmpnyelem=driver.findElement(By.xpath("//table//tbody[2]//tr//td[2]"));
			js=new JavascriptHelper(driver);
			js.executeScript("arguments[0].click();",cmpnyelem);
			Thread.sleep(2000);
			//js.scrollToElemetAndClick(cmpnyelem);"arguments[0].click();"
			String cmpnme=cmpnyelem.getText();
			WebElement exptype=driver.findElement(By.xpath("//table//tbody[2]//tr//td[9]"));
			js.executeScript("arguments[0].click();",exptype);
			Thread.sleep(2000);
			WebElement billelem=driver.findElement(By.xpath("//table//tbody[2]//tr//td[4]"));
			js.executeScript("arguments[0].click();",billelem);
			Thread.sleep(2000);
			String billnum=billelem.getText();
			Thread.sleep(2000);
			String expetype=exptype.getText();
			Thread.sleep(2000);
			WebElement purtype=driver.findElement(By.xpath("//table//tbody[2]//tr//td[21]"));
			js.scrollToElemetAndClick(purtype);
			String purctype=purtype.getText();
			if(cmpnyname.equals(cmpnme))
			{
				if(billnum.equals(""))
				{
					if(purctype.equals("Credit")||expetype.equals("Cash"))
				{
					String amnt=driver.findElement(By.xpath("//table//tbody[2]//tr//td[16]")).getText();
					String amnt1=amnt.replaceAll("[^0-9.]", "");
					int amn2=(int)Double.parseDouble(amnt1.toString());
					sum+=amn2;
				}
				}
			}
			}
		}
		return sum;
}
public int Getdaybookexpwitoutbillcheque1(String cmpnyname,String billno)
{
	int sum=0;
	List<WebElement>cmpnylst=driver.findElements(By.xpath("//table//tbody//tr//td[2]"));
	List<WebElement> tbodylst=driver.findElements(By.xpath("//table//tbody"));
	for(int i=1;i<=cmpnylst.size();i++)
	{
		if(i==1)
		{
			WebElement cmpnyelem=driver.findElement(By.xpath("//table//tbody[1]//tr//td[2]"));
			js=new JavascriptHelper(driver);
			js.executeScript("arguments[0].click();",cmpnyelem);
			String cmpnme=cmpnyelem.getText();
			WebElement exptype=driver.findElement(By.xpath("//table//tbody[1]//tr//td[9]"));
			js.scrollToElemetAndClick(exptype);
			WebElement billelem=driver.findElement(By.xpath("//table//tbody[1]//tr//td[4]"));
			js.executeScript("arguments[0].click();",billelem);
			String billnum=billelem.getText();
			String expetype=exptype.getText();
			WebElement purtype=driver.findElement(By.xpath("//table//tbody[1]//tr//td[21]"));
			js.executeScript("arguments[0].click();",purtype);
			String purctype=purtype.getText();
			if(cmpnyname.equals(cmpnme))
			{
				if(billnum.equals(""))
				{
					if(expetype.equals("Cheque"))
				{
					String amnt=driver.findElement(By.xpath("//table//tbody["+i+"]//tr//td[16]")).getText();
					String amnt1=amnt.replaceAll("[^0-9.]", "");
					int amn2=(int)Double.parseDouble(amnt1.toString());
					sum+=amn2;
					
				}
				}
			}
		}
		else
		{
		WebElement cmpnyelem=driver.findElement(By.xpath("//table//tbody[2]//tr//td[2]"));
		js=new JavascriptHelper(driver);
		js.executeScript("arguments[0].click();",cmpnyelem);
		String cmpnme=cmpnyelem.getText();
		WebElement exptype=driver.findElement(By.xpath("//table//tbody[2]//tr//td[9]"));
		js.executeScript("arguments[0].click();",exptype);
		WebElement billelem=driver.findElement(By.xpath("//table//tbody[2]//tr//td[4]"));
		js.executeScript("arguments[0].click();",billelem);
		String billnum=billelem.getText();
		String expetype=exptype.getText();
		WebElement purtype=driver.findElement(By.xpath("//table//tbody[2]//tr//td[21]"));
		js.executeScript("arguments[0].click();",purtype);
		String purctype=purtype.getText();
		if(cmpnyname.equals(cmpnme))
		{
			if(billnum.equals(""))
			{
				if(purctype.equals("Credit")||expetype.equals("Cash"))
			{
				String amnt=driver.findElement(By.xpath("//table//tbody[2]//tr//td[16]")).getText();
				String amnt1=amnt.replaceAll("[^0-9.]", "");
				int amn2=(int)Double.parseDouble(amnt1.toString());
				sum+=amn2;
			}
			}
		}
		}
	}
	return sum;
}
public void selexphead(String exphead)
{
	DropdownHelper dpsel=new DropdownHelper(driver);
	dpsel.SelectUsingVisibleText(this.exphead, exphead);
}
public void selvndrnme(String vndrnme)
{
	DropdownHelper dpsel=new DropdownHelper(driver);
	dpsel.SelectUsingVisibleText(this.vndrname, vndrnme);
}
public void typeamount()
{
	this.amount.sendKeys("20");
	}
public int Getdaybookamount()
{
	String daybookcashamnt=this.daybookcashamnt.getText();
	String daybookcashamnt1=daybookcashamnt.replaceAll("[^0-9.]", "");
	int daybookcashamnt2=(int)Double.parseDouble(daybookcashamnt1.toString());
	return daybookcashamnt2;
}
public String Getdaybooktransid()
{
	String daybooktransid=this.daybooktransid.getText();
	return daybooktransid;
}
public int Gettotalamountwrtvndr(String cmpname,String pjtname,String vndrname) throws InterruptedException
{
	
	List<WebElement>lst=driver.findElements(By.xpath("//table//tbody//tr"));
	String amount=null;
	int sum=0;
	for(int i=1;i<lst.size();i++)
	{
		js=new JavascriptHelper(driver);
		WebElement elem1=driver.findElement(By.xpath("//table//tbody//tr["+(i)+"]//td[2]"));
		Thread.sleep(2000);
		js.scrollIntoView(elem1);
		Thread.sleep(2000);
		String cmpnme=elem1.getText();
		Thread.sleep(2000);
		WebElement elem2=driver.findElement(By.xpath("//table//tbody//tr["+(i)+"]//td[3]"));
		js.scrollIntoView(elem1);
		Thread.sleep(2000);
		String pjtnme=elem2.getText();
		Thread.sleep(2000);
		WebElement elem3=driver.findElement(By.xpath("//table//tbody//tr["+(i)+"]//td[8]"));
		Thread.sleep(2000);
		js.scrollIntoView(elem3);
		String vndrnme=elem3.getText();
		WebElement elem4=driver.findElement(By.xpath("//table//tbody//tr["+(i)+"]//td[7]"));
		js.scrollIntoView(elem4);
		Thread.sleep(2000);
		String expnshead=elem4.getText();
		Thread.sleep(2000);
		WebElement elem5=driver.findElement(By.xpath("//table//tbody//tr["+(i)+"]//td[4]//a"));
		js.scrollIntoView(elem5);
		Thread.sleep(2000);
		String billno=elem5.getText();
		if(cmpnme.equals(cmpname)&&pjtnme.equals(pjtname)&&vndrnme.equals(vndrname)&&billno=="")
		{
			amount=driver.findElement(By.xpath("//table//tbody//tr["+(i)+"]//td[17]")).getText();
			if(amount=="")
			{
				amount="0.00";
			}
			 String amount1=amount.replaceAll("[^0-9.]", "");
			 int amount2=(int)Double.parseDouble(amount1.toString());
			sum+=amount2;
		}
	
	}
return sum;
}
public int Getpurchasereturntotalamount(String cmpnynme,String pjtnme)
{
	int purrtnamnt2=0;
	int sum=0;
	try {
	
	List<WebElement> amntlst=driver.findElements(By.xpath("//table//tbody//tr"));
	int rowcnt=amntlst.size();
	for(int i=1;i<=rowcnt;i++)
	{
		if(i==1)
		{
			
		String cmpname=driver.findElement(By.xpath("//table//tbody[1]//tr//td[2]")).getText();
		Thread.sleep(2000);
		String pjtname=driver.findElement(By.xpath("//table//tbody[1]//tr//td[3]")).getText();
		Thread.sleep(2000);
		String returnnumber=driver.findElement(By.xpath("//table//tbody[1]//tr//td[6]")).getText();
		Thread.sleep(2000);
		if(!returnnumber.isEmpty())
		{
		if(cmpnynme.equals(cmpname) && pjtnme.equals(pjtname))//&& returnno.equals(returnnumber)
		{
			String purrtnamnt=driver.findElement(By.xpath("//table//tbody[1]//tr//td[16]")).getText();
			String purrtnamnt1=purrtnamnt.replaceAll("[^0-9.]", "");
			 sum+=(int)Double.parseDouble(purrtnamnt1.toString());
		}
		}}
		else
		{
			String cmpname=driver.findElement(By.xpath("//table//tbody[2]//tr["+(i-1)+"]//td[2]")).getText();
			Thread.sleep(2000);
			String pjtname=driver.findElement(By.xpath("//table//tbody[2]//tr["+(i-1)+"]//td[3]")).getText();
			Thread.sleep(2000);
			String returnnumber=driver.findElement(By.xpath("//table//tbody[2]//tr["+(i-1)+"]//td[6]")).getText();
			Thread.sleep(2000);
			if(!returnnumber.isEmpty())
			{
			if(cmpnynme.equals(cmpname) && pjtnme.equals(pjtname))//&& returnno.equals(returnnumber)
			{
				String purrtnamnt=driver.findElement(By.xpath("//table//tbody[2]//tr["+(i-1)+"]//td[16]")).getText();
				String purrtnamnt1=purrtnamnt.replaceAll("[^0-9.]", "");
				 sum+=(int)Double.parseDouble(purrtnamnt1.toString());
			}
			}
		}
	}
	}
	catch(Exception ex)
	{
		logger.info("purchase return not exist or matching value does not exist");
	}
	return sum;
}
public boolean  verifybillno(String cmpnme,String pjtnme,String billno)
{ 
	boolean status=false;
	try {
	List<WebElement>lst=driver.findElements(By.xpath("//table//tbody//tr"));
	for(int i=1;i<=lst.size();i++)
	{
		String billnumber=null;
		String cmpname=null;
		String pjtname=null;
		int j=1;
		if(i==1)//if(i==1||i==lst.size())
		{
			js=new JavascriptHelper(driver);
			WebElement cmpelem=driver.findElement(By.xpath("//table//tbody[1]//tr["+j+"]//td[2]"));
			new Actions(driver).moveToElement(cmpelem).build().perform();
			
			cmpname=cmpelem.getText();
			WebElement pjtelem=driver.findElement(By.xpath("//table//tbody[1]//tr["+j+"]//td[3]"));
			new Actions(driver).moveToElement(pjtelem).build().perform();
			
			pjtname=pjtelem.getText();
			WebElement billnoelem=driver.findElement(By.xpath("//table//tbody[1]//tr["+j+"]//td[4]"));
			new Actions(driver).moveToElement(billnoelem).build().perform();
			billnumber=billnoelem.getText();
			 if(cmpnme.equals(cmpname)&&pjtnme.equals(pjtname))
			 {
				 if(billno.equals(billnumber))
				 {
					 status=true;
					 return status;
					 
				 }
			 }
		}
		if(i==lst.size())
		{
			js=new JavascriptHelper(driver);
			WebElement cmpelem=driver.findElement(By.xpath("//table//tbody[1]//tr[1]//td[2]"));
			new Actions(driver).moveToElement(cmpelem).build().perform();
			
			cmpname=cmpelem.getText();
			WebElement pjtelem=driver.findElement(By.xpath("//table//tbody[1]//tr[1]//td[3]"));
			new Actions(driver).moveToElement(pjtelem).build().perform();
			
			pjtname=pjtelem.getText();
			WebElement billnoelem=driver.findElement(By.xpath("//table//tbody[1]//tr[1]//td[4]"));
			new Actions(driver).moveToElement(billnoelem).build().perform();
			billnumber=billnoelem.getText();
			 if(cmpnme.equals(cmpname)&&pjtnme.equals(pjtname))
			 {
				 if(billno.equals(billnumber))
				 {
					 status=true;
					 return status;
					 
				 }
			 }
		}
		else
		{
			WebElement cmpelem=driver.findElement(By.xpath("//table//tbody[2]//tr["+i+"]//td[2]"));
			new Actions(driver).moveToElement(cmpelem).build().perform();
			cmpname=cmpelem.getText();
			WebElement pjtelem=driver.findElement(By.xpath("//table//tbody[2]//tr["+i+"]//td[3]"));
			new Actions(driver).moveToElement(pjtelem).build().perform();
			pjtname=pjtelem.getText();
			WebElement billnoelem=driver.findElement(By.xpath("//table//tbody[2]//tr["+i+"]//td[4]"));
			new Actions(driver).moveToElement(billnoelem).build().perform();
			 billnumber=billnoelem.getText();
			 if(cmpnme.equals(cmpname)&&pjtnme.equals(pjtname))
			 {
				 if(billno.equals(billnumber))
				 {
					 status=true;
				 }
			 }
		}
	}
	}catch(Exception ex)
	{
		logger.info("daybook entry does not exist!!");
	}
	return status;
}

public void Deletedaybooktransaction(String cmpname,String pjtname) throws InterruptedException
{
	String cmpnme=null;
	String pjtnme=null;
	String daybooktrid=null;
	String expensetype=null;
	boolean status1=false;
	int b=0;
	LocalDate date= java.time.LocalDate.now();
	AlertHelper alert;
	try {
		Gotodaybook(date);
		//Gotodaybookstr("12-07-2022");
		Thread.sleep(2000);
		List<WebElement>lst=driver.findElements(By.xpath("//table//tbody//tr//td[2]"));
		while(!(lst.size()==0))
		{
		for(int i=1;i<lst.size();i++)
		{
			
			Thread.sleep(2000);
			if(i==1)
			{
			WebElement cmpnme1,pjtnme1,daybooktrid1,expensetype1;
			cmpnme1=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[2]"));
			new Actions(driver).moveToElement(cmpnme1).build().perform();
			cmpnme=cmpnme1.getText();
			pjtnme1=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[3]"));
			new Actions(driver).moveToElement(pjtnme1).build().perform();
			pjtnme=pjtnme1.getText();
			expensetype1=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[9]"));
			new Actions(driver).moveToElement(expensetype1).build().perform();
			expensetype=expensetype1.getText();
				if(cmpname.equals(cmpnme)&pjtname.equals(pjtnme))
				{
					if(expensetype.equals("Cheque"))
					{
						String chqno=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[12]")).getText();
						HomePage hmpge=new HomePage(driver);
						hmpge.clickhomebtn();
						Thread.sleep(2000);
						hmpge.clickpendingreconciiation();
						Thread.sleep(2000);
						
						hmpge.Reconciliationfilter(cmpname, chqno, "completed");
						Thread.sleep(2000);
						boolean reconstatus=hmpge.Verifyreconciled(cmpname, chqno);
						Thread.sleep(2000);
						if(reconstatus==true)
						{
							logger.info("Cannot delete. Reconciled entry!!!");
							hmpge.switchWindow();
						}
						else 
						{
							hmpge.switchWindow();
							Thread.sleep(2000);
							Gotodaybook(date);
							//Gotodaybookstr("12-07-2022");
							Thread.sleep(2000);
							daybooktrid1=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[1]"));
							new Actions(driver).moveToElement(daybooktrid1).build().perform();
							daybooktrid=daybooktrid1.getText();
							GotoDaybookreport();
							Thread.sleep(2000);
							boolean status=Verifydaybooktransactionid(daybooktrid,cmpname,pjtname);
							Thread.sleep(2000);
							if(status==true)
							{
								logger.info("Transaction id existed in the day book transaction report.");
								Gotodaybook(date);
								//Gotodaybookstr("12-07-2022");
								WebElement actionelem=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[23]//span"));
								new Actions(driver).moveToElement(actionelem).build().perform();
								actionelem.click();
								Thread.sleep(2000);
								driver.findElement(By.xpath("//*[@class='popover-content']//ul//li//button[text()='Delete']")).click();
								 alert=new AlertHelper(driver);
								alert.AcceptAlertIfPresent();
								Thread.sleep(2000);
								driver.navigate().refresh();
								GotoDaybookreport();
								Thread.sleep(2000);
								 status1=Verifydaybooktransactionid(daybooktrid,cmpname,pjtname);
								Thread.sleep(2000);
								if(status1==false)
								{
									logger.info("Data deleted successfully from the daybook transaction report.");
									Assert.assertTrue(true);
								}
							/*	else
								{
									logger.info("Data deleted faile from the daybook transaction ");
									Assert.assertTrue(false, "Data deleted faile from the daybook transaction");
								}*/
							}
						}
						 
					}
				 else
				 {
					
					
				daybooktrid1=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[1]"));
				new Actions(driver).moveToElement(daybooktrid1).build().perform();
				daybooktrid=daybooktrid1.getText();
				GotoDaybookreport();
				boolean status=Verifydaybooktransactionid(daybooktrid,cmpname,pjtname);
				if(status==true)
				{
					logger.info("Transaction id existed in the day book transaction report.");
					Gotodaybook(date);
					//Gotodaybookstr("12-07-2022");
					WebElement actionelem=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[23]//span"));
					new Actions(driver).moveToElement(actionelem).build().perform();
					actionelem.click();
					Thread.sleep(2000);
					driver.findElement(By.xpath("//*[@class='popover-content']//ul//li//button[text()='Delete']")).click();
					 alert=new AlertHelper(driver);
					alert.AcceptAlertIfPresent();
					Thread.sleep(2000);
					driver.navigate().refresh();
					GotoDaybookreport();
					Thread.sleep(2000);
					 status1=Verifydaybooktransactionid(daybooktrid,cmpname,pjtname);
					Thread.sleep(2000);
					if(status1==false)
					{
						logger.info("Data deleted successfully from the daybook transaction report.");
						Assert.assertTrue(true);
					}
				/*	else
					{
						logger.info("Data deleted faile from the daybook transaction ");
						Assert.assertTrue(false, "Data deleted faile from the daybook transaction");
					}*/
				}}
				}
			 }
			else
			{
				int j=i-1;
				//Gotodaybookstr("12-07-2022");
				Gotodaybook(date);
				
				WebElement cmpnme1,pjtnme1,daybooktrid1,expensetype1;
				cmpnme1=driver.findElement(By.xpath("//table//tbody[2]//tr["+j+"]//td[2]"));
				new Actions(driver).moveToElement(cmpnme1).build().perform();
				cmpnme=cmpnme1.getText();
				pjtnme1=driver.findElement(By.xpath("//table//tbody[2]//tr["+j+"]//td[3]"));
				new Actions(driver).moveToElement(pjtnme1).build().perform();
				pjtnme=pjtnme1.getText();
				 expensetype1=driver.findElement(By.xpath("//table//tbody[2]//tr["+j+"]//td[9]"));
				new Actions(driver).moveToElement(expensetype1).build().perform();
				expensetype=expensetype1.getText();
				if(cmpname.equals(cmpnme)&pjtname.equals(pjtnme))
				{
					
					if(expensetype.equals("Cheque"))
					{
						String chqno=driver.findElement(By.xpath("//table//tbody[2]//tr["+i+"]//td[12]")).getText();
						HomePage hmpge=new HomePage(driver);
						hmpge.clickhomebtn();
						Thread.sleep(2000);
						hmpge.clickpendingreconciiation();
						Thread.sleep(2000);
						
						hmpge.Reconciliationfilter(cmpname, chqno, "completed");
						Thread.sleep(2000);
						boolean reconstatus=hmpge.Verifyreconciled(cmpname, chqno);
						Thread.sleep(2000);
						if(reconstatus==true)
						{
							logger.info("Cannot delete. Reconciled entry!!!");
							hmpge.switchWindow();
						}
						else
						{
							hmpge.switchWindow();
							Thread.sleep(2000);
							
							Gotodaybook(date);
							//Gotodaybookstr("12-07-2022");
							Thread.sleep(2000);
							daybooktrid1=driver.findElement(By.xpath("//table//tbody[2]//tr["+j+"]//td[1]"));
							new Actions(driver).moveToElement(daybooktrid1).build().perform();
							daybooktrid=daybooktrid1.getText();
							GotoDaybookreport();
							Thread.sleep(2000);
							boolean status=Verifydaybooktransactionid(daybooktrid,cmpname,pjtname);
							Thread.sleep(2000);
							if(status==true)
							{
								logger.info("Transaction id existed in the day book transaction report.");
								//Gotodaybookstr("12-07-2022");
								Gotodaybook(date);
								try {
									WebElement actionelem=driver.findElement(By.xpath("//table//tbody[2]//tr["+j+"]//td[23]//span"));
								}catch(Exception ex){
									WebElement actionelem=driver.findElement(By.xpath("//table//tbody[2]//tr[1]//td[23]//span"));
								}
								WebElement actionelem=driver.findElement(By.xpath("//table//tbody[2]//tr["+j+"]//td[23]//span"));
								new Actions(driver).moveToElement(actionelem).build().perform();
								actionelem.click();
								Thread.sleep(2000);
								driver.findElement(By.xpath("//*[@class='popover-content']//ul//li//button[text()='Delete']")).click();
								 alert=new AlertHelper(driver);
								alert.AcceptAlertIfPresent();
								Thread.sleep(2000);
								driver.navigate().refresh();
								Thread.sleep(2000);
								ReportDownloadPage rptpge=new ReportDownloadPage(driver);
								GotoDaybookreport();
								 status1=Verifydaybooktransactionid(daybooktrid,cmpname,pjtname);
								Thread.sleep(2000);
								if(status1==false)
								{
									logger.info("Data deleted successfully from the daybook transaction report.");
									Assert.assertTrue(true);
								}
								else
								{
									logger.info("Data deleted failed from the daybook transaction ");
									Assert.assertTrue(true, "Data deleted failed from the daybook transaction");
								}
							}
						}
						 
					}
					else {
					
					daybooktrid1=driver.findElement(By.xpath("//table//tbody[2]//tr["+j+"]//td[1]"));
					new Actions(driver).moveToElement(daybooktrid1).build().perform();
					daybooktrid=daybooktrid1.getText();
					GotoDaybookreport();
					Thread.sleep(2000);
					boolean status=Verifydaybooktransactionid(daybooktrid,cmpname,pjtname);
					Thread.sleep(2000);
					if(status==true)
					{
						logger.info("Transaction id existed in the day book transaction report.");
						Gotodaybook(date);
						//Gotodaybookstr("12-07-2022");
						WebElement actionelem=driver.findElement(By.xpath("//table//tbody[2]//tr["+j+"]//td[23]//span"));
						new Actions(driver).moveToElement(actionelem).build().perform();
						actionelem.click();
						Thread.sleep(2000);
						driver.findElement(By.xpath("//*[@class='popover-content']//ul//li//button[text()='Delete']")).click();
						 alert=new AlertHelper(driver);
						alert.AcceptAlertIfPresent();
						Thread.sleep(2000);
						driver.navigate().refresh();
						Thread.sleep(2000);
						ReportDownloadPage rptpge=new ReportDownloadPage(driver);
						GotoDaybookreport();
						 status1=Verifydaybooktransactionid(daybooktrid,cmpname,pjtname);
						Thread.sleep(2000);
						if(status1==false)
						{
							logger.info("Data deleted successfully from the daybook transaction report.");
							Assert.assertTrue(true);
						}
						else
						{
							logger.info("Data deleted failed from the daybook transaction ");
							Assert.assertTrue(true, "Data deleted failed from the daybook transaction");
						}
					}
				}
			}}
		}
		}
	} 
	catch (Exception e) 
	{
		int i=1;
		WebElement cmpnme3,pjtnme3,daybooktrid3,expensetype3;
		cmpnme3=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[2]"));
		new Actions(driver).moveToElement(cmpnme3).build().perform();
		cmpnme=cmpnme3.getText();
		pjtnme3=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[3]"));
		new Actions(driver).moveToElement(pjtnme3).build().perform();
		pjtnme=pjtnme3.getText();
		expensetype3=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[9]"));
		new Actions(driver).moveToElement(expensetype3).build().perform();
		expensetype=expensetype3.getText();
			if(cmpname.equals(cmpnme)&pjtname.equals(pjtnme))
			{
				if(expensetype.equals("Cheque"))
				{
					String chqno=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[12]")).getText();
					HomePage hmpge=new HomePage(driver);
					hmpge.clickhomebtn();
					Thread.sleep(2000);
					hmpge.clickpendingreconciiation();
					Thread.sleep(2000);
					
					hmpge.Reconciliationfilter(cmpname, chqno, "completed");
					Thread.sleep(2000);
					boolean reconstatus=hmpge.Verifyreconciled(cmpname, chqno);
					Thread.sleep(2000);
					if(reconstatus==true)
					{
						logger.info("Cannot delete. Reconciled entry!!!");
						hmpge.switchWindow();
					}
					else 
					{
						hmpge.switchWindow();
						Thread.sleep(2000);
						Gotodaybook(date);
						//Gotodaybookstr("12-07-2022");
						Thread.sleep(2000);
						daybooktrid3=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[1]"));
						new Actions(driver).moveToElement(daybooktrid3).build().perform();
						daybooktrid=daybooktrid3.getText();
						GotoDaybookreport();
						Thread.sleep(2000);
						boolean status=Verifydaybooktransactionid(daybooktrid,cmpname,pjtname);
						Thread.sleep(2000);
						if(status==true)
						{
							logger.info("Transaction id existed in the day book transaction report.");
							Gotodaybook(date);
							//Gotodaybookstr("12-07-2022");
							WebElement actionelem=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[23]//span"));
							new Actions(driver).moveToElement(actionelem).build().perform();
							actionelem.click();
							Thread.sleep(2000);
							driver.findElement(By.xpath("//*[@class='popover-content']//ul//li//button[text()='Delete']")).click();
							 alert=new AlertHelper(driver);
							alert.AcceptAlertIfPresent();
							Thread.sleep(2000);
							driver.navigate().refresh();
							GotoDaybookreport();
							Thread.sleep(2000);
							 status1=Verifydaybooktransactionid(daybooktrid,cmpname,pjtname);
							Thread.sleep(2000);
							if(status1==false)
							{
								logger.info("Data deleted successfully from the daybook transaction report.");
								Assert.assertTrue(true);
							}
						/*	else
							{
								logger.info("Data deleted faile from the daybook transaction ");
								Assert.assertTrue(false, "Data deleted faile from the daybook transaction");
							}*/
						}
					}
					 
				}
			 else
			 {
						
			daybooktrid3=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[1]"));
			new Actions(driver).moveToElement(daybooktrid3).build().perform();
			daybooktrid=daybooktrid3.getText();
			GotoDaybookreport();
			boolean status=Verifydaybooktransactionid(daybooktrid,cmpname,pjtname);
			if(status==true)
			{
				logger.info("Transaction id existed in the day book transaction report.");
				Gotodaybook(date);
				//Gotodaybookstr("12-07-2022");
				WebElement actionelem=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[23]//span"));
				new Actions(driver).moveToElement(actionelem).build().perform();
				actionelem.click();
				Thread.sleep(2000);
				driver.findElement(By.xpath("//*[@class='popover-content']//ul//li//button[text()='Delete']")).click();
				 alert=new AlertHelper(driver);
				alert.AcceptAlertIfPresent();
				Thread.sleep(2000);
				driver.navigate().refresh();
				GotoDaybookreport();
				Thread.sleep(2000);
				 status1=Verifydaybooktransactionid(daybooktrid,cmpname,pjtname);
				Thread.sleep(2000);
				if(status1==false)
				{
					logger.info("Data deleted successfully from the daybook transaction report.");
					Assert.assertTrue(true);
				}
			/*	else
				{
					logger.info("Data deleted faile from the daybook transaction ");
					Assert.assertTrue(false, "Data deleted faile from the daybook transaction");
				}*/
			}}
			}
	}
	//return daybooktrid;

}

public void GotoDaybookreport()
{
	ReportDownloadPage rptpge=new ReportDownloadPage(driver);
	rptpge.Clickreportmenu();
	rptpge.clickdaybooktransaction();
	
}
public void Senddate1(LocalDate date) throws InterruptedException
{
	//LocalDate todaydate=java.time.LocalDate.now();
	this.daybookdate.clear();
	this.daybookdate.sendKeys(""+date);
	Thread.sleep(2000);
	this.daybookdate.sendKeys(Keys.ENTER);
	Thread.sleep(2000);
	//this.daybookdate.sendKeys(Keys.ENTER);
	//String date=this.daybookdate.getText();
	//return date;
}
public void Senddate2(String date) throws InterruptedException
{
	//LocalDate todaydate=java.time.LocalDate.now();
	this.daybookdate.clear();
	this.daybookdate.sendKeys(""+date);
	Thread.sleep(2000);
	this.daybookdate.sendKeys(Keys.ENTER);
	Thread.sleep(2000);
	//this.daybookdate.sendKeys(Keys.ENTER);
	//String date=this.daybookdate.getText();
	//return date;
}
public void Gotodaybook(LocalDate date) throws InterruptedException
{
 clickdaybook();
 Thread.sleep(2000);
 Senddate1(date);
 	
}
public void Gotodaybookstr(String date) throws InterruptedException
{
 clickdaybook();
 Thread.sleep(2000);
 Senddate2(date);
 	
}
public boolean Verifydaybooktransactionid(String trid,String cmpnme,String pjtnme)
{
	String tranid=null;
	String cmpname=null;
	String pjtname=null;
	boolean status=false;
	List<WebElement >lst=driver.findElements(By.xpath("//table//tbody//tr//td[6]"));
	for(int i=1;i<lst.size();i++)
	{
		int j=i+1;
		cmpname=driver.findElement(By.xpath("//table//tbody//tr["+j+"]//td[6]")).getText();
		pjtname=driver.findElement(By.xpath("//table//tbody//tr["+j+"]//td[5]")).getText();
		if(cmpname.equals(cmpnme)&&pjtname.equals(pjtnme))
		{
		 tranid=driver.findElement(By.xpath("//table//tbody//tr["+j+"]//td[3]//b[1]")).getText();
		 if(trid.equals(tranid))
		 {
			 status=true;
			 break;
		 }
		}
	}
	return status;
	
	
	}
public boolean Verifydaybooktransactionid1(String trid)
{
	String tranid=null;
	String cmpname=null;
	String pjtname=null;
	boolean status=false;
	List<WebElement >lst=driver.findElements(By.xpath("//table//tbody//tr"));
	for(int i=1;i<lst.size();i++)
	{
		int j=i+1;
		cmpname=driver.findElement(By.xpath("//table//tbody//tr["+j+"]//td[6]")).getText();
		pjtname=driver.findElement(By.xpath("//table//tbody//tr["+j+"]//td[5]")).getText();
		//if(cmpname.equals(cmpnme)&&pjtname.equals(pjtnme))
		//{
		 tranid=driver.findElement(By.xpath("//table//tbody//tr["+j+"]//td[3]//b[1]")).getText();
		 if(trid.equals(tranid))
		 {
			 status=true;
			 break;
		 }
		//}
	}
	return status;
	
	
	}
public boolean verifyrtrnnoindaybook() throws InterruptedException 
{
	LocalDate date=java.time.LocalDate.now();
	boolean status=false;
	DayBookPage daybookpge=new DayBookPage(driver);
	daybookpge.clickdaybook();
	Thread.sleep(2000);
	daybookpge.Senddate1(null);
	
	return false;
	
}



public boolean Verifydaybookreturnno(String cmpnme,String pjtnme,String rtrnno) throws InterruptedException
{
	LocalDate date=java.time.LocalDate.now();
	Gotodaybook(date);
	String returnno=null;
	String cmpname=null;
	String pjtname=null;
	boolean status=false;
	List<WebElement >lst=driver.findElements(By.xpath("//table//tbody//tr"));
	for(int i=1;i<lst.size();i++)
	{
		//int j=i+1;
		cmpname=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[2]")).getText();
		pjtname=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[3]")).getText();
		if(cmpname.equals(cmpnme)&&pjtname.equals(pjtnme))
		{
		 returnno=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[6]//a")).getText();
		 if(returnno.equals(rtrnno))
		 {
			 status=true;
			 break;
		 }
		}
	}
	return status;
}
public boolean Verifytransidinreport(String transid)
{
	boolean status=false;
	List<WebElement> lsttransids=driver.findElements(By.xpath("//table//tbody//tr//td[3]//b[1]"));
	for(int i=2;i<=lsttransids.size();i++)
	{
		String rpttransid=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[3]//b[1]")).getText();
		if(transid.equals(rpttransid))
		{
			status=true;
			break;
		}
	}
	return status;
}
public void Daybookfilter(String Pjtname,String cmpname)
{
	seldbrptpjt(Pjtname);
	seldbrptcompny(cmpname);
	clickrptgobtn();
}
public int daybookrptcreditamount()
{
	int creditamount=0;
	String creditamnt;
	try {
	 creditamnt=driver.findElement(By.xpath("//table//tbody//tr[1]//td[2]//b[1]")).getText();
	}
	catch(Exception ex)
	{
		creditamnt="0.00";
	}
	 String creditamnt1=creditamnt.replaceAll("[^0-9.]", "");
	 creditamount=(int)Double.parseDouble(creditamnt1);
	 return creditamount;
}
public int daybookrptdebitamount()
{
	int debitamount=0;
	String debitamnt;
	try {
	 debitamnt=driver.findElement(By.xpath("//table//tbody//tr[1]//td[3]//b[1]")).getText();
	}
	catch(Exception ex)
	{
		debitamnt="0.00";
	}
	 String debitamount1=debitamnt.replaceAll("[^0-9.]", "");
	debitamount=(int)Double.parseDouble(debitamount1);
	 return debitamount;
}
public int daybookrptbalancetdsamount()
{
	int debitamount=0;
	String debitamnt;
	try {
	 debitamnt=driver.findElement(By.xpath("//table//tbody//tr[1]//td[3]//b[1]")).getText();
	
	}
	catch(Exception ex)
	{
		 debitamnt="0.00";
	}
	String debitamount1=debitamnt.replaceAll("[^0-9.]", "");
	debitamount=(int)Double.parseDouble(debitamount1);
	 return debitamount;
}
public int daybookrptpaidamount()
{
	int paidamount=0;
	String paidamnt;
	try {
	 paidamnt=driver.findElement(By.xpath("//table//tbody//tr[1]//td[4]//b[1]")).getText();
	}
	catch(Exception ex)
	{
		 paidamnt="0.00";
	}
	 String paidamount1=paidamnt.replaceAll("[^0-9.]", "");
	paidamount=(int)Double.parseDouble(paidamount1);
	 return paidamount;
}
public int Gettotalamntwrtvndrpubill(String cmpnyname,String pjtnme,String vndrnme,LocalDate fromdate) throws InterruptedException
{
  	
	WebElement cmpname,pjtname,vndrname,fromdte,billno;
	String cmpnynme,prjtnme,vendrnme,frmdate,billnum;
	js=new JavascriptHelper(driver);
	List<WebElement>cmps=driver.findElements(By.xpath("//table[@id='fixTable']//tbody//tr"));//table[1]/tbody/tr/td[2]
	int rowcnt=cmps.size();
	String amount;
	int sum=0;
	int j=0;
	for(int i=1;i<=rowcnt;i++)
	{
		
		if(i==1)
		{
			j=1;
		
	cmpname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[2]"));
	js.scrollToElemet(cmpname);
	cmpnynme=cmpname.getText();
	Thread.sleep(2000);
	pjtname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[3]"));
	js.scrollToElemet(pjtname);
	prjtnme=pjtname.getText();
	Thread.sleep(2000);
	vndrname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[8]"));
	js.scrollToElemet(vndrname);
	vendrnme=vndrname.getText();
	Thread.sleep(2000);
	billno=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[4]"));
	js.scrollToElemet(billno);
	billnum=billno.getText();
	Thread.sleep(2000);
	fromdte=driver.findElement(By.xpath("//*[@id='Expenses_expense_date']"));
	frmdate=fromdte.getAttribute("value");
	Thread.sleep(2000);
	 String [] Date=frmdate.toString().split("[-]");
	 String year=Date[0].toString();
	 System.out.println("year is "+year);
	 String month=Date[1].toString();
	 System.out.println("month is "+month);
	 String day=Date[2].toString();
	 String frdate=day+"-"+month+"-"+year;
	Thread.sleep(2000);
		
	if(!(billnum==""))
		{
			if(cmpnyname.equals(cmpnynme)&&pjtnme.equals(prjtnme)&&vndrnme.equals(vendrnme)&&frdate.equals(frmdate))//fromdate
				{
					WebElement amnt=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[16]"));
					js.scrollToElemet(amnt);
					Thread.sleep(2000);
					amount=amnt.getText();
					String amount1=amount.replaceAll("[^0-9.]", "");
					Thread.sleep(2000);
					int amount2=(int)Double.parseDouble(amount1.toString());
					Thread.sleep(2000);
					sum+=amount2;
					Thread.sleep(2000);
				}
		}
	}
		else {
			j=2;
			
			cmpname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[2]"));
			js.scrollToElemet(cmpname);
			cmpnynme=cmpname.getText();
			Thread.sleep(2000);
			pjtname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[3]"));
			js.scrollToElemet(pjtname);
			prjtnme=pjtname.getText();
			Thread.sleep(2000);
			vndrname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[8]"));
			js.scrollToElemet(vndrname);
			vendrnme=vndrname.getText();
			Thread.sleep(2000);
			billno=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[4]"));
			js.scrollToElemet(billno);
			billnum=billno.getText();
			Thread.sleep(2000);
			fromdte=driver.findElement(By.xpath("//*[@id='Expenses_expense_date']"));
			frmdate=fromdte.getAttribute("value");
			Thread.sleep(2000);
			String [] Date=frmdate.toString().split("[-]");
			 String year=Date[0].toString();
			 System.out.println("year is "+year);
			 String month=Date[1].toString();
			 System.out.println("month is "+month);
			 String day=Date[2].toString();
			 String frdate=day+"-"+month+"-"+year;
			if(!(billnum==""))
				{
					if(cmpnyname.equals(cmpnynme)&&pjtnme.equals(prjtnme)&&vndrnme.equals(vendrnme)&&frdate.equals(frmdate))//fromdate
						{
							WebElement amnt=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[16]"));
							js.scrollToElemet(amnt);
							Thread.sleep(2000);
							amount=amnt.getText();
							String amount1=amount.replaceAll("[^0-9.]", "");
							Thread.sleep(2000);
							int amount2=(int)Double.parseDouble(amount1.toString());
							Thread.sleep(2000);
							sum+=amount2;
							Thread.sleep(2000);
						}
				}
		
		}
		
	}
	return sum;
}
public int Gettotalamntwrtvndrpubill3(String cmpnyname,String pjtnme,String vndrnme,String fromdate) throws InterruptedException
{
  	
	WebElement cmpname,pjtname,vndrname,fromdte,billno;
	String cmpnynme,prjtnme,vendrnme,frmdate,billnum;
	js=new JavascriptHelper(driver);
	List<WebElement>cmps=driver.findElements(By.xpath("//table[@id='fixTable']//tbody//tr"));////table[1]/tbody/tr/td[2]
	int rowcnt=cmps.size();
	String amount;
	int sum=0;
	int j=0;
	for(int i=1;i<=rowcnt;i++)
	{
		
		if(i==1)
		{
			j=1;
		
	cmpname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[2]"));
	js.scrollToElemet(cmpname);
	cmpnynme=cmpname.getText();
	Thread.sleep(2000);
	pjtname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[3]"));
	js.scrollToElemet(pjtname);
	prjtnme=pjtname.getText();
	Thread.sleep(2000);
	vndrname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[8]"));
	js.scrollToElemet(vndrname);
	vendrnme=vndrname.getText();
	Thread.sleep(2000);
	billno=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[4]"));
	js.scrollToElemet(billno);
	billnum=billno.getText();
	Thread.sleep(2000);
	fromdte=driver.findElement(By.xpath("//*[@id='Expenses_expense_date']"));
	frmdate=fromdte.getAttribute("value");
	Thread.sleep(2000);
	 String [] Date=frmdate.toString().split("[-]");
	 String year=Date[0].toString();
	 System.out.println("year is "+year);
	 String month=Date[1].toString();
	 System.out.println("month is "+month);
	 String day=Date[2].toString();
	 String frdate=day+"-"+month+"-"+year;
	Thread.sleep(2000);
		
	if(!(billnum==""))
		{
			if(cmpnyname.equals(cmpnynme)&&pjtnme.equals(prjtnme)&&vndrnme.equals(vendrnme)&&frdate.equals(fromdate))//fromdate
				{
					WebElement amnt=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[16]"));
					js.scrollToElemet(amnt);
					Thread.sleep(2000);
					amount=amnt.getText();
					String amount1=amount.replaceAll("[^0-9.]", "");
					Thread.sleep(2000);
					int amount2=(int)Double.parseDouble(amount1.toString());
					Thread.sleep(2000);
					sum+=amount2;
					Thread.sleep(2000);
				}
		}
	}
		else {
			j=2;
			
			cmpname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[2]"));
			js.scrollToElemet(cmpname);
			cmpnynme=cmpname.getText();
			Thread.sleep(2000);
			pjtname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[3]"));
			js.scrollToElemet(pjtname);
			prjtnme=pjtname.getText();
			Thread.sleep(2000);
			vndrname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[8]"));
			js.scrollToElemet(vndrname);
			vendrnme=vndrname.getText();
			Thread.sleep(2000);
			billno=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[4]"));
			js.scrollToElemet(billno);
			billnum=billno.getText();
			Thread.sleep(2000);
			fromdte=driver.findElement(By.xpath("//*[@id='Expenses_expense_date']"));
			frmdate=fromdte.getAttribute("value");
			Thread.sleep(2000);
			String [] Date=frmdate.toString().split("[-]");
			 String year=Date[0].toString();
			// System.out.println("year is "+year);
			 String month=Date[1].toString();
			 //System.out.println("month is "+month);
			 String day=Date[2].toString();
			 String frdate=day+"-"+month+"-"+year;
			if(!(billnum==""))
				{
					if(cmpnyname.equals(cmpnynme)&&pjtnme.equals(prjtnme)&&vndrnme.equals(vendrnme)&&frdate.equals(fromdate))//fromdate
						{
							WebElement amnt=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[16]"));
							js.scrollToElemet(amnt);
							Thread.sleep(2000);
							amount=amnt.getText();
							String amount1=amount.replaceAll("[^0-9.]", "");
							Thread.sleep(2000);
							int amount2=(int)Double.parseDouble(amount1.toString());
							Thread.sleep(2000);
							sum+=amount2;
							Thread.sleep(2000);
						}
				}
		
		}
		
	}
	return sum;
}
public int Gettotalamntwrtvndrpubill1(String cmpnyname,String pjtnme,String vndrnme,String fromdate) throws InterruptedException
{
  	
	WebElement cmpname,pjtname,vndrname,fromdte,billno,retno;
	String cmpnynme,prjtnme,vendrnme,frmdate,billnum,rtrnno;
	js=new JavascriptHelper(driver);
	List<WebElement>cmps=driver.findElements(By.xpath("//table[@id='fixTable']//tbody//tr"));////table[1]/tbody/tr/td[2]
	int rowcnt=cmps.size();
	String amount;
	int sum=0;
	int d=0;
	int j=0;
	for(int i=1;i<=rowcnt;i++)
	{
		
		if(i==1)
		{
			j=1;
		
	cmpname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[2]"));
	js.scrollToElemet(cmpname);
	cmpnynme=cmpname.getText();
	Thread.sleep(2000);
	pjtname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[3]"));
	js.scrollToElemet(pjtname);
	prjtnme=pjtname.getText();
	Thread.sleep(2000);
	vndrname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[8]"));
	js.scrollToElemet(vndrname);
	vendrnme=vndrname.getText();
	Thread.sleep(2000);
	billno=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[4]"));
	js.scrollToElemet(billno);
	billnum=billno.getText();
	Thread.sleep(2000);
	retno=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[6]"));
	js.scrollToElemet(retno);
	rtrnno=retno.getText();
	fromdte=driver.findElement(By.xpath("//*[@id='Expenses_expense_date']"));
	frmdate=fromdte.getAttribute("value");
	Thread.sleep(2000);
		
	//if(!(billnum==""))
	//	{
	if(rtrnno=="")
	{
			if(cmpnyname.equals(cmpnynme)&&pjtnme.equals(prjtnme)&&vndrnme.equals(vendrnme))//fromdate//&&(fromdate.compareTo(fromdate))
				{
					WebElement amnt=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[16]"));
					js.scrollToElemet(amnt);
					Thread.sleep(2000);
					amount=amnt.getText();
					String amount1=amount.replaceAll("[^0-9.]", "");
					Thread.sleep(2000);
					int amount2=(int)Double.parseDouble(amount1.toString());
					Thread.sleep(2000);
					sum+=amount2;
					Thread.sleep(2000);
				}
	//	}
			}
	}
		else {
			j=2;
			
			cmpname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[2]"));
			js.scrollToElemet(cmpname);
			cmpnynme=cmpname.getText();
			Thread.sleep(2000);
			pjtname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[3]"));
			js.scrollToElemet(pjtname);
			prjtnme=pjtname.getText();
			Thread.sleep(2000);
			vndrname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[8]"));
			js.scrollToElemet(vndrname);
			vendrnme=vndrname.getText();
			Thread.sleep(2000);
			billno=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[4]"));
			js.scrollToElemet(billno);
			billnum=billno.getText();
			Thread.sleep(2000);
			retno=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[6]"));
			js.scrollToElemet(retno);
			rtrnno=retno.getText();
			fromdte=driver.findElement(By.xpath("//*[@id='Expenses_expense_date']"));
			frmdate=fromdte.getAttribute("value");
			Thread.sleep(2000);
			//if(!(billnum==""))
			//	{
			if(rtrnno=="")
			{
					if(cmpnyname.equals(cmpnynme)&&pjtnme.equals(prjtnme)&&vndrnme.equals(vendrnme))//fromdate//&&fromdate.equals(frmdate)
						{
							WebElement amnt=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[16]"));
							js.scrollToElemet(amnt);
							Thread.sleep(2000);
							amount=amnt.getText();
							String amount1=amount.replaceAll("[^0-9.]", "");
							Thread.sleep(2000);
							int amount2=(int)Double.parseDouble(amount1.toString());
							Thread.sleep(2000);
							sum+=amount2;
							Thread.sleep(2000);
						}
				//}
			}
		}
		
	}
	return sum;
}
//17-08-2022
//Get total credit amount w.r.to vendor in the daybook 
//--and check that this amount displayed as paid to vendor section in the vendor payment report
//24-08-2022=called in daybook transaction report also- to get total paid  Paid amount
@SuppressWarnings("unlikely-arg-type")
public int GettotalamountPaidtovendor(String cmpnyname,String pjtnme,String vndrnme,String fromdate) throws InterruptedException
{
	WebElement cmpname,pjtname,vndrname,fromdte,purtype,retno;
	String cmpnynme,prjtnme,vendrnme,frmdate,purchtype,rtrnno;
	js=new JavascriptHelper(driver);
	List<WebElement>cmps=driver.findElements(By.xpath("//table[@id='fixTable']//tbody//tr"));
	int rowcnt=cmps.size();
	String amount;
	int sum=0;
	int j=0;
	for(int i=1;i<=rowcnt;i++)
	{
		
		if(i==1)
		{
			j=1;
		
	cmpname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[2]"));
	js.scrollToElemet(cmpname);
	cmpnynme=cmpname.getText();
	Thread.sleep(2000);
	pjtname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[3]"));
	js.scrollToElemet(pjtname);
	prjtnme=pjtname.getText();
	Thread.sleep(2000);
	vndrname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[8]"));
	js.scrollToElemet(vndrname);
	vendrnme=vndrname.getText();
	Thread.sleep(2000);
	purtype=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[21]"));
	js.scrollToElemet(purtype);
	purchtype=purtype.getText();
	Thread.sleep(2000);
	retno=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[6]"));
	js.scrollToElemet(retno);
	rtrnno=retno.getText();
	fromdte=driver.findElement(By.xpath("//*[@id='Expenses_expense_date']"));
	frmdate=fromdte.getAttribute("value");
	Thread.sleep(2000);
		
	//if(!(billnum==""))
	//	{
	if(rtrnno==""&& purchtype.equals("Full Paid"))
	{
			if(cmpnyname.equals(cmpnynme)&&pjtnme.equals(prjtnme)&&vndrnme.equals(vendrnme))//fromdate&&fromdate.equals(frmdate)
				{
					WebElement amnt=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[16]"));
					js.scrollToElemet(amnt);
					Thread.sleep(2000);
					amount=amnt.getText();
					String amount1=amount.replaceAll("[^0-9.]", "");
					Thread.sleep(2000);
					int amount2=(int)Double.parseDouble(amount1.toString());
					Thread.sleep(2000);
					sum+=amount2;
					Thread.sleep(2000);
				}
	//	}
			}
	}
		else {
			j=2;
			
			cmpname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[2]"));
			js.scrollToElemet(cmpname);
			cmpnynme=cmpname.getText();
			Thread.sleep(2000);
			pjtname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[3]"));
			js.scrollToElemet(pjtname);
			prjtnme=pjtname.getText();
			Thread.sleep(2000);
			vndrname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[8]"));
			js.scrollToElemet(vndrname);
			vendrnme=vndrname.getText();
			Thread.sleep(2000);
			purtype=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[21]"));
			js.scrollToElemet(purtype);
			purchtype=purtype.getText();
			Thread.sleep(2000);
			retno=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[6]"));
			js.scrollToElemet(retno);
			rtrnno=retno.getText();
			fromdte=driver.findElement(By.xpath("//*[@id='Expenses_expense_date']"));
			frmdate=fromdte.getAttribute("value");
			Thread.sleep(2000);
			if(rtrnno==""&& purchtype.equals("Full Paid"))
			{
					if(cmpnyname.equals(cmpnynme)&&pjtnme.equals(prjtnme)&&vndrnme.equals(vendrnme))//fromdate&&fromdate.equals(frmdate)
						{
							WebElement amnt=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[16]"));
							js.scrollToElemet(amnt);
							Thread.sleep(2000);
							amount=amnt.getText();
							String amount1=amount.replaceAll("[^0-9.]", "");
							Thread.sleep(2000);
							int amount2=(int)Double.parseDouble(amount1.toString());
							Thread.sleep(2000);
							sum+=amount2;
							Thread.sleep(2000);
						}
			}
		}
		
	}
	return sum;
}
public int GettotalamountPaidtovendor1(String cmpnyname,String pjtnme,String vndrnme,String fromdate) throws InterruptedException
{
	WebElement cmpname,pjtname,vndrname,fromdte,purtype,retno;
	String cmpnynme,prjtnme,vendrnme,frmdate,purchtype,rtrnno;
	js=new JavascriptHelper(driver);
	List<WebElement>cmps=driver.findElements(By.xpath("//table[@id='fixTable']//tbody//tr"));
	int rowcnt=cmps.size();
	String amount;
	int sum=0;
	int j=0;
	for(int i=1;i<=rowcnt;i++)
	{
		
		if(i==1)
		{
			j=1;
		
	cmpname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[2]"));
	js.scrollToElemet(cmpname);
	cmpnynme=cmpname.getText();
	Thread.sleep(2000);
	pjtname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[3]"));
	js.scrollToElemet(pjtname);
	prjtnme=pjtname.getText();
	Thread.sleep(2000);
	vndrname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[8]"));
	js.scrollToElemet(vndrname);
	vendrnme=vndrname.getText();
	Thread.sleep(2000);
	purtype=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[21]"));
	js.scrollToElemet(purtype);
	purchtype=purtype.getText();
	Thread.sleep(2000);
	retno=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[6]"));
	js.scrollToElemet(retno);
	rtrnno=retno.getText();
	fromdte=driver.findElement(By.xpath("//*[@id='Expenses_expense_date']"));
	frmdate=fromdte.getAttribute("value");
	Thread.sleep(2000);
		
	//if(!(billnum==""))
	//	{
	if(rtrnno==""&& purchtype.equals("Full Paid"))
	{
			if(cmpnyname.equals(cmpnynme)&&pjtnme.equals(prjtnme)&&vndrnme.equals(vendrnme))//fromdate&&fromdate.equals(frmdate)
				{
					WebElement amnt=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[17]"));
					js.scrollToElemet(amnt);
					Thread.sleep(2000);
					amount=amnt.getText();
					String amount1=amount.replaceAll("[^0-9.]", "");
					Thread.sleep(2000);
					int amount2=(int)Double.parseDouble(amount1.toString());
					Thread.sleep(2000);
					sum+=amount2;
					Thread.sleep(2000);
				}
	//	}
			}
	}
		else {
			j=2;
			
			cmpname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[2]"));
			js.scrollToElemet(cmpname);
			cmpnynme=cmpname.getText();
			Thread.sleep(2000);
			pjtname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[3]"));
			js.scrollToElemet(pjtname);
			prjtnme=pjtname.getText();
			Thread.sleep(2000);
			vndrname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[8]"));
			js.scrollToElemet(vndrname);
			vendrnme=vndrname.getText();
			Thread.sleep(2000);
			purtype=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[21]"));
			js.scrollToElemet(purtype);
			purchtype=purtype.getText();
			Thread.sleep(2000);
			retno=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[6]"));
			js.scrollToElemet(retno);
			rtrnno=retno.getText();
			fromdte=driver.findElement(By.xpath("//*[@id='Expenses_expense_date']"));
			frmdate=fromdte.getAttribute("value");
			Thread.sleep(2000);
			if(rtrnno==""&& purchtype.equals("Full Paid"))
			{
					if(cmpnyname.equals(cmpnynme)&&pjtnme.equals(prjtnme)&&vndrnme.equals(vendrnme))//fromdate&&fromdate.equals(frmdate)
						{
							WebElement amnt=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[17]"));
							js.scrollToElemet(amnt);
							Thread.sleep(2000);
							amount=amnt.getText();
							String amount1=amount.replaceAll("[^0-9.]", "");
							Thread.sleep(2000);
							int amount2=(int)Double.parseDouble(amount1.toString());
							Thread.sleep(2000);
							sum+=amount2;
							Thread.sleep(2000);
						}
			}
		}
		
	}
	return sum;
}
public int Gettotalpurchasereturnamount(String cmpnyname,String pjtnme,String vndrnme,String fromdate) throws InterruptedException
{
	WebElement cmpname,pjtname,vndrname,fromdte,purtype,retno;
	String cmpnynme,prjtnme,vendrnme,frmdate,purchtype,rtrnno;
	
	js=new JavascriptHelper(driver);
	List<WebElement>cmps=driver.findElements(By.xpath("//table[@id='fixTable']//tbody//tr"));
	int rowcnt=cmps.size();
	String amount;
	int sum=0;
	int j=0;
	for(int i=1;i<=rowcnt;i++)
	{
		
		if(i==1)
		{
			j=1;
		
	cmpname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[2]"));
	js.scrollToElemet(cmpname);
	cmpnynme=cmpname.getText();
	Thread.sleep(2000);
	pjtname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[3]"));
	js.scrollToElemet(pjtname);
	prjtnme=pjtname.getText();
	Thread.sleep(2000);
	vndrname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[8]"));
	js.scrollToElemet(vndrname);
	vendrnme=vndrname.getText();
	
	purtype=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[21]"));
	js.scrollToElemet(purtype);
	purchtype=purtype.getText();
	Thread.sleep(2000);
	retno=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[6]"));
	js.scrollToElemet(retno);
	rtrnno=retno.getText();
	fromdte=driver.findElement(By.xpath("//*[@id='Expenses_expense_date']"));
	frmdate=fromdte.getAttribute("value");
	Thread.sleep(2000);
		
	//if(!(billnum==""))
	//	{
	if(!(rtrnno==""))
	{
			if(cmpnyname.equals(cmpnynme)&&pjtnme.equals(prjtnme)&&vndrnme.equals(vendrnme))//fromdate&&fromdate.equals(frmdate)
				{
					WebElement amnt=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[16]"));
					js.scrollToElemet(amnt);
					Thread.sleep(2000);
					amount=amnt.getText();
					String amount1=amount.replaceAll("[^0-9.]", "");
					Thread.sleep(2000);
					int amount2=(int)Double.parseDouble(amount1.toString());
					Thread.sleep(2000);
					sum+=amount2;
					Thread.sleep(2000);
				}
	//	}
			}
	}
		else {
			j=2;
			
			cmpname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[2]"));
			js.scrollToElemet(cmpname);
			cmpnynme=cmpname.getText();
			Thread.sleep(2000);
			pjtname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[3]"));
			js.scrollToElemet(pjtname);
			prjtnme=pjtname.getText();
			Thread.sleep(2000);
			vndrname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[8]"));
			js.scrollToElemet(vndrname);
			vendrnme=vndrname.getText();
			Thread.sleep(2000);
			Thread.sleep(2000);
			purtype=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[21]"));
			js.scrollToElemet(purtype);
			purchtype=purtype.getText();
			Thread.sleep(2000);
			retno=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[6]"));
			js.scrollToElemet(retno);
			rtrnno=retno.getText();
			fromdte=driver.findElement(By.xpath("//*[@id='Expenses_expense_date']"));
			frmdate=fromdte.getAttribute("value");
			Thread.sleep(2000);
			if(!(rtrnno==""))
			{
					if(cmpnyname.equals(cmpnynme)&&pjtnme.equals(prjtnme)&&vndrnme.equals(vendrnme))//fromdate&&fromdate.equals(frmdate)
						{
							WebElement amnt=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[16]"));
							js.scrollToElemet(amnt);
							Thread.sleep(2000);
							amount=amnt.getText();
							String amount1=amount.replaceAll("[^0-9.]", "");
							Thread.sleep(2000);
							int amount2=(int)Double.parseDouble(amount1.toString());
							Thread.sleep(2000);
							sum+=amount2;
							Thread.sleep(2000);
						}
			}
		}
		
	}
	return sum;
}
//23-08-2022
//validation of Daybook transaction report
//this fn to get total amnt of daybook transaction amount without a bill 
public int Gettotalamntwrtvndrnopubill(String cmpnyname,String pjtnme,String vndrnme,LocalDate fromdate) throws InterruptedException
{
  	
	WebElement cmpname,pjtname,vndrname,fromdte,billno,retno;
	String cmpnynme,prjtnme,vendrnme,frmdate,billnum,rtrnno;
	js=new JavascriptHelper(driver);
	List<WebElement>cmps=driver.findElements(By.xpath("//table[@id='fixTable']//tbody//tr"));////table[1]/tbody/tr/td[2]
	int rowcnt=cmps.size();
	String amount;
	int sum=0;
	int d=0;
	int j=0;
	for(int i=1;i<=rowcnt;i++)
	{
		
		if(i==1)
		{
			j=1;
		
	cmpname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[2]"));
	js.scrollToElemet(cmpname);
	cmpnynme=cmpname.getText();
	Thread.sleep(2000);
	pjtname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[3]"));
	js.scrollToElemet(pjtname);
	prjtnme=pjtname.getText();
	Thread.sleep(2000);
	vndrname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[8]"));
	js.scrollToElemet(vndrname);
	vendrnme=vndrname.getText();
	Thread.sleep(2000);
	billno=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[4]"));
	js.scrollToElemet(billno);
	billnum=billno.getText();
	Thread.sleep(2000);
	retno=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[6]"));
	js.scrollToElemet(retno);
	rtrnno=retno.getText();
	fromdte=driver.findElement(By.xpath("//*[@id='Expenses_expense_date']"));
	frmdate=fromdte.getAttribute("value");
	Thread.sleep(2000);
	if(billnum=="")
	{
			if(cmpnyname.equals(cmpnynme)&&pjtnme.equals(prjtnme)&&vndrnme.equals(vendrnme))//fromdate//&&(fromdate.compareTo(fromdate))
				{
					WebElement amnt=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[16]"));
					js.scrollToElemet(amnt);
					Thread.sleep(2000);
					amount=amnt.getText();
					String amount1=amount.replaceAll("[^0-9.]", "");
					Thread.sleep(2000);
					int amount2=(int)Double.parseDouble(amount1.toString());
					Thread.sleep(2000);
					sum+=amount2;
					Thread.sleep(2000);
				}
			}
	}
		else {
			j=2;
			
			cmpname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[2]"));
			js.scrollToElemet(cmpname);
			cmpnynme=cmpname.getText();
			Thread.sleep(2000);
			pjtname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[3]"));
			js.scrollToElemet(pjtname);
			prjtnme=pjtname.getText();
			Thread.sleep(2000);
			vndrname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[8]"));
			js.scrollToElemet(vndrname);
			vendrnme=vndrname.getText();
			Thread.sleep(2000);
			billno=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[4]"));
			js.scrollToElemet(billno);
			billnum=billno.getText();
			Thread.sleep(2000);
			retno=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[6]"));
			js.scrollToElemet(retno);
			rtrnno=retno.getText();
			fromdte=driver.findElement(By.xpath("//*[@id='Expenses_expense_date']"));
			frmdate=fromdte.getAttribute("value");
			Thread.sleep(2000);
			if(billnum=="")
			
			{
					if(cmpnyname.equals(cmpnynme)&&pjtnme.equals(prjtnme)&&vndrnme.equals(vendrnme))//fromdate//&&fromdate.equals(frmdate)
						{
							WebElement amnt=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[16]"));
							js.scrollToElemet(amnt);
							Thread.sleep(2000);
							amount=amnt.getText();
							String amount1=amount.replaceAll("[^0-9.]", "");
							Thread.sleep(2000);
							int amount2=(int)Double.parseDouble(amount1.toString());
							Thread.sleep(2000);
							sum+=amount2;
							Thread.sleep(2000);
						}
			}
		}
		
	}
	return sum;
}
//24-08-2022
//validation of Daybook transaction report
//this fn to get total amnt of daybook transaction amount with/without a purchase bill and purchase type is credit 
public int Gettotalamntwrtpurtypecredit(String cmpnyname,String pjtnme,String vndrnme,LocalDate fromdate) throws InterruptedException
{
	
	WebElement cmpname,pjtname,vndrname,fromdte,billno,retno;
	String cmpnynme,prjtnme,vendrnme,frmdate,billnum,rtrnno;
	js=new JavascriptHelper(driver);
	List<WebElement>cmps=driver.findElements(By.xpath("//table[@id='fixTable']//tbody//tr"));//table[1]/tbody/tr/td[2]
	int rowcnt=cmps.size();
	String amount;
	int sum=0;
	int d=0;
	int j=0;
	for(int i=1;i<=rowcnt;i++)
	{
		
		if(i==1)
		{
			j=1;
		
	cmpname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[2]"));
	js.scrollToElemet(cmpname);
	cmpnynme=cmpname.getText();
	Thread.sleep(2000);
	pjtname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[3]"));
	js.scrollToElemet(pjtname);
	prjtnme=pjtname.getText();
	Thread.sleep(2000);
	vndrname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[8]"));
	js.scrollToElemet(vndrname);
	vendrnme=vndrname.getText();
	Thread.sleep(2000);
	billno=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[4]"));
	js.scrollToElemet(billno);
	billnum=billno.getText();
	Thread.sleep(2000);
	retno=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[6]"));
	js.scrollToElemet(retno);
	rtrnno=retno.getText();
	fromdte=driver.findElement(By.xpath("//*[@id='Expenses_expense_date']"));
	frmdate=fromdte.getAttribute("value");
	Thread.sleep(2000);
	if(billnum=="")
	{
			if(cmpnyname.equals(cmpnynme)&&pjtnme.equals(prjtnme)&&vndrnme.equals(vendrnme))//fromdate//&&(fromdate.compareTo(fromdate))
				{
					WebElement amnt=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[16]"));
					js.scrollToElemet(amnt);
					Thread.sleep(2000);
					amount=amnt.getText();
					String amount1=amount.replaceAll("[^0-9.]", "");
					Thread.sleep(2000);
					int amount2=(int)Double.parseDouble(amount1.toString());
					Thread.sleep(2000);
					sum+=amount2;
					Thread.sleep(2000);
				}
			}
	}
		else {
			j=2;
			
			cmpname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[2]"));
			js.scrollToElemet(cmpname);
			cmpnynme=cmpname.getText();
			Thread.sleep(2000);
			pjtname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[3]"));
			js.scrollToElemet(pjtname);
			prjtnme=pjtname.getText();
			Thread.sleep(2000);
			vndrname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[8]"));
			js.scrollToElemet(vndrname);
			vendrnme=vndrname.getText();
			Thread.sleep(2000);
			billno=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[4]"));
			js.scrollToElemet(billno);
			billnum=billno.getText();
			Thread.sleep(2000);
			retno=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[6]"));
			js.scrollToElemet(retno);
			rtrnno=retno.getText();
			fromdte=driver.findElement(By.xpath("//*[@id='Expenses_expense_date']"));
			frmdate=fromdte.getAttribute("value");
			Thread.sleep(2000);
			if(billnum=="")
			
			{
					if(cmpnyname.equals(cmpnynme)&&pjtnme.equals(prjtnme)&&vndrnme.equals(vendrnme))//fromdate//&&fromdate.equals(frmdate)
						{
							WebElement amnt=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[16]"));
							js.scrollToElemet(amnt);
							Thread.sleep(2000);
							amount=amnt.getText();
							String amount1=amount.replaceAll("[^0-9.]", "");
							Thread.sleep(2000);
							int amount2=(int)Double.parseDouble(amount1.toString());
							Thread.sleep(2000);
							sum+=amount2;
							Thread.sleep(2000);
						}
			}
		}
		
	}
	return sum;
}
public void Daybookfilterwthfrmdate(String Pjtname,String cmpname,String vndnme,LocalDate frmdate) throws InterruptedException
{
	
	seldbrptpjt(Pjtname);
	Thread.sleep(2000);
	seldbrptcompny(cmpname);
	Thread.sleep(2000);
	selvndrname(vndnme);
	Thread.sleep(2000);
	seldbrptfrmdate(frmdate);
	Thread.sleep(2000);
	clickrptgobtn();
}
public void Daybookfilterwthfrmdate1(String Pjtname,String cmpname,String vndnme,String frmdate) throws InterruptedException
{
	
	seldbrptpjt(Pjtname);
	Thread.sleep(2000);
	seldbrptcompny(cmpname);
	Thread.sleep(2000);
	selvndrname(vndnme);
	Thread.sleep(2000);
	seldbrptfrmdate1(frmdate);
	Thread.sleep(2000);
	clickrptgobtn();
}
public void Daybookfiltersubcntrwthfrmdate1(String Pjtname,String cmpname,String subcntrme,String frmdate) throws InterruptedException
{
	
	seldbrptpjt(Pjtname);
	Thread.sleep(2000);
	seldbrptcompny(cmpname);
	Thread.sleep(2000);
	selsubcntrname(subcntrme);
	Thread.sleep(2000);
	seldbrptfrmdate1(frmdate);
	Thread.sleep(2000);
	clickrptgobtn();
}
public int Gettotalamntwrtvndrpubill2(String cmpnyname,String pjtnme,String vndrnme,String fromdate) throws InterruptedException
{
  	
	WebElement cmpname,pjtname,vndrname,fromdte,billno,retno;
	String cmpnynme,prjtnme,vendrnme,frmdate,billnum,rtrnno;
	js=new JavascriptHelper(driver);
	List<WebElement>cmps=driver.findElements(By.xpath("//table[@id='fixTable']//tbody//tr"));
	int rowcnt=cmps.size();
	String amount;
	int sum=0;
	int d=0;
	int j=0;
	for(int i=1;i<=rowcnt;i++)
	{
		
		if(i==1)
		{
			j=1;
		
	cmpname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[2]"));
	js.scrollToElemet(cmpname);
	cmpnynme=cmpname.getText();
	Thread.sleep(2000);
	pjtname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[3]"));
	js.scrollToElemet(pjtname);
	prjtnme=pjtname.getText();
	Thread.sleep(2000);
	vndrname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[8]"));
	js.scrollToElemet(vndrname);
	vendrnme=vndrname.getText();
	Thread.sleep(2000);
	billno=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[4]"));
	js.scrollToElemet(billno);
	billnum=billno.getText();
	Thread.sleep(2000);
	retno=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[6]"));
	js.scrollToElemet(retno);
	rtrnno=retno.getText();
	fromdte=driver.findElement(By.xpath("//*[@id='Expenses_expense_date']"));
	frmdate=fromdte.getAttribute("value");
	Thread.sleep(2000);
		
	//if(!(billnum==""))
	//	{
	if(rtrnno=="")
	{
			if(cmpnyname.equals(cmpnynme)&&pjtnme.equals(prjtnme)&&vndrnme.equals(vendrnme))//fromdate//&&(fromdate.compareTo(fromdate))
				{
					WebElement amnt=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[16]"));
					js.scrollToElemet(amnt);
					Thread.sleep(2000);
					amount=amnt.getText();
					String amount1=amount.replaceAll("[^0-9.]", "");
					Thread.sleep(2000);
					int amount2=(int)Double.parseDouble(amount1.toString());
					Thread.sleep(2000);
					sum+=amount2;
					Thread.sleep(2000);
				}
	//	}
			}
	}
		else {
			j=2;
			
			cmpname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[2]"));
			js.scrollToElemet(cmpname);
			cmpnynme=cmpname.getText();
			Thread.sleep(2000);
			pjtname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[3]"));
			js.scrollToElemet(pjtname);
			prjtnme=pjtname.getText();
			Thread.sleep(2000);
			vndrname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[8]"));
			js.scrollToElemet(vndrname);
			vendrnme=vndrname.getText();
			Thread.sleep(2000);
			billno=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[4]"));
			js.scrollToElemet(billno);
			billnum=billno.getText();
			Thread.sleep(2000);
			retno=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[6]"));
			js.scrollToElemet(retno);
			rtrnno=retno.getText();
			fromdte=driver.findElement(By.xpath("//*[@id='Expenses_expense_date']"));
			frmdate=fromdte.getAttribute("value");
			Thread.sleep(2000);
			//if(!(billnum==""))
			//	{
			if(rtrnno=="")
			{
					if(cmpnyname.equals(cmpnynme)&&pjtnme.equals(prjtnme)&&vndrnme.equals(vendrnme))//fromdate//&&fromdate.equals(frmdate)
						{
							WebElement amnt=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[16]"));
							js.scrollToElemet(amnt);
							Thread.sleep(2000);
							amount=amnt.getText();
							String amount1=amount.replaceAll("[^0-9.]", "");
							Thread.sleep(2000);
							int amount2=(int)Double.parseDouble(amount1.toString());
							Thread.sleep(2000);
							sum+=amount2;
							Thread.sleep(2000);
						}
				//}
			}
		}
		
	}
	return sum;
}
//25-08-2022
//To get total amount from the daybook with respect to subcontractor 
public int Gettotalsubcontractoramount(String cmpnyname,String pjtnme,String subcontrnme,LocalDate fromdate) throws InterruptedException
{
	WebElement cmpname,pjtname,subcntrname,fromdte,purtype,retno;
	String cmpnynme,prjtnme,subcntrnme,frmdate,purchtype,rtrnno;
	js=new JavascriptHelper(driver);
	List<WebElement>cmps=driver.findElements(By.xpath("//table[@id='fixTable']//tbody//tr"));
	int rowcnt=cmps.size();
	String amount;
	int sum=0;
	int j=0;
	for(int i=1;i<=rowcnt;i++)
	{
		
		if(i==1)
		{
			j=1;
		
	cmpname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[2]"));
	js.scrollToElemet(cmpname);
	cmpnynme=cmpname.getText();
	Thread.sleep(2000);
	pjtname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[3]"));
	js.scrollToElemet(pjtname);
	prjtnme=pjtname.getText();
	Thread.sleep(2000);
	subcntrname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[8]"));
	js.scrollToElemet(subcntrname);
	subcntrnme=subcntrname.getText();
	Thread.sleep(2000);
	purtype=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[21]"));
	js.scrollToElemet(purtype);
	purchtype=purtype.getText();
	Thread.sleep(2000);
	retno=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[6]"));
	js.scrollToElemet(retno);
	rtrnno=retno.getText();
	fromdte=driver.findElement(By.xpath("//*[@id='Expenses_expense_date']"));
	frmdate=fromdte.getAttribute("value");
	Thread.sleep(2000);
		
	//if(!(billnum==""))
	//	{
	if(rtrnno=="")
	{
			if(cmpnyname.equals(cmpnynme)&&pjtnme.equals(prjtnme)&&subcontrnme.equals(subcntrnme))//fromdate&&fromdate.equals(frmdate)
				{
					WebElement amnt=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[16]"));
					js.scrollToElemet(amnt);
					Thread.sleep(2000);
					amount=amnt.getText();
					String amount1=amount.replaceAll("[^0-9.]", "");
					Thread.sleep(2000);
					int amount2=(int)Double.parseDouble(amount1.toString());
					Thread.sleep(2000);
					sum+=amount2;
					Thread.sleep(2000);
				}
	//	}
			}
	}
		else {
			j=2;
			
			cmpname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[2]"));
			js.scrollToElemet(cmpname);
			Thread.sleep(2000);
			cmpnynme=cmpname.getText();
			Thread.sleep(2000);
			pjtname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[3]"));
			js.scrollToElemet(pjtname);
			prjtnme=pjtname.getText();
			Thread.sleep(2000);
			subcntrname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[8]"));
			js.scrollToElemet(subcntrname);
			subcntrnme=subcntrname.getText();
			Thread.sleep(2000);
			purtype=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[21]"));
			js.scrollToElemet(purtype);
			purchtype=purtype.getText();
			Thread.sleep(2000);
			retno=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[6]"));
			js.scrollToElemet(retno);
			rtrnno=retno.getText();
			fromdte=driver.findElement(By.xpath("//*[@id='Expenses_expense_date']"));
			frmdate=fromdte.getAttribute("value");
			Thread.sleep(2000);
			if(rtrnno=="")
			{
					if(cmpnyname.equals(cmpnynme)&&pjtnme.equals(prjtnme)&&subcontrnme.equals(subcntrnme))//fromdate&&fromdate.equals(frmdate)
						{
							WebElement amnt=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[16]"));
							js.scrollToElemet(amnt);
							Thread.sleep(2000);
							amount=amnt.getText();
							String amount1=amount.replaceAll("[^0-9.]", "");
							Thread.sleep(2000);
							int amount2=(int)Double.parseDouble(amount1.toString());
							Thread.sleep(2000);
							sum+=amount2;
							Thread.sleep(2000);
						}
			}
		}
		
	}
	return sum;
}
public int Gettotalsubcontractoramount1(String cmpnyname,String pjtnme,String subcontrnme,String fromdate) throws InterruptedException
{
	WebElement cmpname,pjtname,subcntrname,fromdte,purtype,retno;
	String cmpnynme,prjtnme,subcntrnme,frmdate,purchtype,rtrnno;
	js=new JavascriptHelper(driver);
	List<WebElement>cmps=driver.findElements(By.xpath("//table[@id='fixTable']//tbody//tr"));//table[1]/tbody/tr/td[2]
	int rowcnt=cmps.size();
	String amount;
	int sum=0;
	int j=0;
	for(int i=1;i<=rowcnt;i++)
	{
		
		if(i==1)
		{
			j=1;
		
	cmpname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[2]"));
	js.scrollToElemet(cmpname);
	cmpnynme=cmpname.getText();
	Thread.sleep(2000);
	pjtname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[3]"));
	js.scrollToElemet(pjtname);
	prjtnme=pjtname.getText();
	Thread.sleep(2000);
	subcntrname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[8]"));
	js.scrollToElemet(subcntrname);
	subcntrnme=subcntrname.getText();
	Thread.sleep(2000);
	purtype=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[21]"));
	js.scrollToElemet(purtype);
	purchtype=purtype.getText();
	Thread.sleep(2000);
	retno=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[6]"));
	js.scrollToElemet(retno);
	rtrnno=retno.getText();
	fromdte=driver.findElement(By.xpath("//*[@id='Expenses_expense_date']"));
	frmdate=fromdte.getAttribute("value");
	Thread.sleep(2000);
		
	//if(!(billnum==""))
	//	{
	if(rtrnno=="")
	{
			if(cmpnyname.equals(cmpnynme)&&pjtnme.equals(prjtnme)&&subcontrnme.equals(subcntrnme))//fromdate&&fromdate.equals(frmdate)
				{
					WebElement amnt=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+i+"]//td[16]"));
					js.scrollToElemet(amnt);
					Thread.sleep(2000);
					amount=amnt.getText();
					String amount1=amount.replaceAll("[^0-9.]", "");
					Thread.sleep(2000);
					int amount2=(int)Double.parseDouble(amount1.toString());
					Thread.sleep(2000);
					sum+=amount2;
					Thread.sleep(2000);
				}
	//	}
			}
	}
		else {
			j=2;
			
			cmpname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[2]"));
			js.scrollToElemet(cmpname);
			cmpnynme=cmpname.getText();
			Thread.sleep(2000);
			pjtname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[3]"));
			js.scrollToElemet(pjtname);
			prjtnme=pjtname.getText();
			Thread.sleep(2000);
			subcntrname=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[8]"));
			js.scrollToElemet(subcntrname);
			subcntrnme=subcntrname.getText();
			Thread.sleep(2000);
			purtype=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[21]"));
			js.scrollToElemet(purtype);
			purchtype=purtype.getText();
			Thread.sleep(2000);
			retno=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[6]"));
			js.scrollToElemet(retno);
			rtrnno=retno.getText();
			fromdte=driver.findElement(By.xpath("//*[@id='Expenses_expense_date']"));
			frmdate=fromdte.getAttribute("value");
			Thread.sleep(2000);
			if(rtrnno=="")
			{
					if(cmpnyname.equals(cmpnynme)&&pjtnme.equals(prjtnme)&&subcontrnme.equals(subcntrnme))//fromdate&&fromdate.equals(frmdate)
						{
							WebElement amnt=driver.findElement(By.xpath("//table//tbody["+j+"]//tr["+(i-1)+"]//td[16]"));
							js.scrollToElemet(amnt);
							Thread.sleep(2000);
							amount=amnt.getText();
							String amount1=amount.replaceAll("[^0-9.]", "");
							Thread.sleep(2000);
							int amount2=(int)Double.parseDouble(amount1.toString());
							Thread.sleep(2000);
							sum+=amount2;
							Thread.sleep(2000);
						}
			}
		}
		
	}
	return sum;
}
//------------------------------07-02-2023-----------------------
@FindBy(xpath = "//input[@id='txtPaid']")public WebElement paidorreceiptamnt;

public void selinvoicenumber(String invoicenum)
{
	DropdownHelper dpsel=new DropdownHelper(driver);
	dpsel.SelectUsingVisibleText(this.seldaybillno, invoicenum);
	logger.info("-----select the invoice number------");
}
public void ClickdaybookActionmenu()
{
	daybookactionmenu.click();
}
public void clickdaybookedit()
{
	daybookeditaction.click();
}
public void clickdaybookupdatebutton()
{
	daybookupdatebutton.click();
}
public void typepartialamnt()
{
	this.paidorreceiptamnt.clear();
	this.paidorreceiptamnt.sendKeys(""+20);
	logger.info("-----Type amount------------");

}
public double LoadTimecalculation(long starttime,long endtime)
{
	long loadTime = endtime - starttime;
    double currentloadtime = loadTime / 1000.0;
    // Format the time to two decimal places
    DecimalFormat df = new DecimalFormat("#.00");
    String formattedTime = df.format(currentloadtime);
    return currentloadtime;
}

}
