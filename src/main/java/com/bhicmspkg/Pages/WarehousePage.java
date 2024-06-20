package com.bhicmspkg.Pages;

import java.text.DecimalFormat;
import java.time.Duration;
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
import com.bhicmspkg.Helper.WaitHelper;

public class WarehousePage {

	WebDriver driver;
	Properties pr=new Properties();
	GenericHelper gh;
	JavascriptHelper js;
	WaitHelper wh;
	private final Logger logger=LoggerHelper.getLogger(WarehousePage.class);
	public WarehousePage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//li//a[text()='WAREHOUSE']")public WebElement warehousemenu;
	@FindBy(xpath="/html/body/div/nav/div/div[2]/ul/li[3]/ul/li[1]/a")public WebElement warehousecreatelink;
	@FindBy(xpath = "//*[@id='yw11']/li[3]/ul/li[1]//a[text()='Warehouse ']")public WebElement warehouseopt;
	@FindBy(xpath="//*[@id='myTable']//tbody//tr[1]//td[2]")public WebElement warehousename;
	@FindBy(xpath = "//*[@id='myTable']//tbody//tr[1]//td[8]//a")public WebElement wheditbtn;
	@FindBy(xpath = "//a[text()='Add Warehouse']")public WebElement addwarehouse;
	@FindBy(xpath = "//*[@id='Warehouse_warehouse_name']")public WebElement typewarehsename;
	@FindBy(xpath = "//*[@id='Warehouse_warehouse_place']")public WebElement warehseplace;
	@FindBy(xpath = "//*[@id='Warehouse_warehouse_incharge']")public WebElement seluser;
	@FindBy(xpath = "//*[@id='Warehouse_warehouse_incharge']//option")public WebElement inchrgeuser;
	@FindBy(xpath = "//*[@id='Warehouse_assigned_to']")public WebElement assgnto;
	@FindBy(xpath = "//*[@id='Warehouse_warehouse_address']")public WebElement whaddress;
	@FindBy(xpath = "//*[@class='panel-footer text-center btn_top save-btnHold']//input[@value='Create']")public WebElement createbtn;
	@FindBy(xpath = "//li//a[text()='Warehouse Receipt ']")public WebElement whsereceipt;
	@FindBy(xpath = "//div//a[text()='Add Receipt']")public WebElement addreceiptbtn;
	@FindBy(xpath = "//*[@id='select2-Warehousereceipt_warehousereceipt_warehouseid-container']")public WebElement whseldp;
	@FindBy(xpath = "//*[@class='select2-search__field']")public WebElement searchvalue;
	@FindBy(xpath = "//*[@id='purchase_bill_no']")public WebElement warepurchbill;
	
	//10-02-2022
	@FindBy(xpath = "//*[@id='select2-clerk-container']")public WebElement receiptclrk;
	@FindBy(xpath = "//*[@id='receipt_no']")public WebElement receiptno;
	@FindBy(xpath = "//*[@id='select2-transfer_type-container']")public WebElement transfertype;
	@FindBy(xpath = "//*[@id='select2-purchase_bill_no-container']")public WebElement clickpubll;
	 @FindBy(xpath = "//*[@id='vendor']")public WebElement whremarks;
	 @FindBy(xpath = "//table//tbody//tr[1]//td[7]//div//input")public WebElement whquantity;
	 @FindBy(xpath = "//li//a[text()='Warehouse Despatch']")public WebElement whdespatch;
	 @FindBy(xpath = "//a[text()='Add Despatch']")public WebElement adddespatchbtn;
	 @FindBy(xpath = "//*[@id='select2-warehouse-container']")public WebElement choosewarehouse;
	 @FindBy(xpath = "//*[@id='select2-warehouse_to-container']")public WebElement choosewarehouseto;
	 @FindBy(xpath = "//*[@id='despatch_no']")public WebElement despatchno;
	 @FindBy(xpath = "//*[@id='vendor']")public WebElement despatchrmks;
	 @FindBy(xpath = "//*[@id='select2-stock_item-container']")public WebElement despatchitm;
	 @FindBy(xpath = "//*[@id='quantity']")public WebElement whdesquantity;
	 @FindBy(xpath = "//*[@id='remark']")public WebElement whdesprmks;
	 @FindBy(xpath = "//*[@class='item_save']")public WebElement whdespsavebtn;
	 @FindBy(xpath = "//*[@id='select_div']//select[@id='stock_item']")public WebElement despatchitem;
	 @FindBy(xpath = "//*[@value='Save']")public WebElement whsavebtn;
	 @FindBy(xpath = "//table//tbody//tr[1]//td//*[@id='acceptedquantity_0']//input")public WebElement acceptedqunty;
	 @FindBy(xpath = "//table//tbody//tr[1]//td//*[@id='remark_data0']//textarea")public WebElement whrmks;
	 @FindBy(xpath = "//*[@id='buttonsubmit']")public WebElement createwhreceiptbtn;
	 @FindBy(xpath = "//*[@id='clerk']")public WebElement whreceiptclrk;
	 //------24-03-2023-------------------
	 @FindBy(xpath = "//a[text()='Warehouse ']")public WebElement warehouseoption;
	 @FindBy(xpath = "//table//tbody//tr[1]//td[8]//a[2]")public WebElement Deletebtnwarehouse;
	 @FindBy(xpath = "//li//a[contains(text(),'Warehouse Despatch')]")public WebElement warehousedespatch;
	 @FindBy(xpath = "//body/div[1]/nav[1]/div[1]/div[2]/ul[1]/li[3]/ul[1]/li[4]/a[1]")public WebElement whstockcorrection;
	 @FindBy(xpath = "//li//a[contains(text(),'Defect Return')]")public WebElement defectreturn;
	 @FindBy(xpath = "//li//a[contains(text(),'Consumption Request')]")public WebElement consmptionrequest;
	
	 
	 public void Clickwarehouseoption()
	 {
		 this.warehouseopt.click();
	 }
		
	public void clickwarehousemenu()
	{
		this.warehousemenu.click();
	}
	public void waitwarehouseelement()
	{
		WaitHelper wh=new WaitHelper(driver);
		wh.waitForElement(driver, Duration.ofSeconds(20), warehousemenu);
	}
	public void clickwarehouseoption()
	{
		this.warehousecreatelink.click();
	}
	public String getwarehousename() throws InterruptedException
	{
		wh=new WaitHelper(driver);
		wh.waitForElementvisible(driver, warehousename, Duration.ofSeconds(40));
		String whname=this.warehousename.getText();
		Thread.sleep(2000);
		 return whname;
		
	}
	public void whassignee(String whuser) throws InterruptedException
	{
		
		this.wheditbtn.click();
		Thread.sleep(2000);
		List<WebElement>users=driver.findElements(By.xpath("//*[@id='Warehouse_assigned_to']//li//label"));
		for(int i=1;i<=users.size();i++)
		{
			String actualusername=driver.findElement(By.xpath("//*[@id='Warehouse_assigned_to']//li["+i+"]//label")).getText();
			if(actualusername.equals(whuser))
			{
				WebElement elem=driver.findElement(By.xpath("//*[@id='Warehouse_assigned_to']//li["+i+"]//input"));
				if(!elem.isSelected())
				{
				driver.findElement(By.xpath("//*[@id='Warehouse_assigned_to']//li["+i+"]//label")).click();
				}
			}
		}
		Thread.sleep(2000);
	}
	public void clickaddwarehouse()
	{
		this.addwarehouse.click();
	}
	public void typewarehousename(String whnme)
	{
		this.typewarehsename.sendKeys(whnme);
	}
	public void typewarehouseplace(String whplace)
	{
		this.warehseplace.sendKeys(whplace);
	}
	public void selwarehouseinchrge(String username)
	{
		//this.seluser.click();
		DropdownHelper dpselwh=new DropdownHelper(driver);
		dpselwh.SelectUsingVisibleText(this.seluser, username);
	}
	public void typewhaddr()
	{
		this.whaddress.sendKeys("wh Nagar");
	}
	public void clickcrestebtn()
	{
		js=new JavascriptHelper(driver);
		js.executeScript("arguments[0].click();",this.createbtn);
		//this.createbtn.click();
	}
	//warehouse receipt
	public void clickwhreceipt()
	{
		this.whsereceipt.click();
	}
	public void clickaddreceipt()
	{
	this.addreceiptbtn.click();	
	}
	public void clickselwh()
	{
		this.whseldp.click();
	}
	public void typwhname(String whname) throws InterruptedException
	{
		GenericHelper gh=new GenericHelper();
		gh.typevalueinsearch(this.searchvalue, whname);
	}
	//10-02-2022
	public void clickreceiptclrk()
	{
		this.receiptclrk.click();
	}
	public void typclrkname(String clrkname) throws InterruptedException
	{
		GenericHelper gh=new GenericHelper();
		gh.typevalueinsearch(searchvalue, clrkname);
	}
	public void selwhrecptclrk(String clrk)
	{
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(this.whreceiptclrk, clrk);
	}
	public void typereceiptno(String receiptno)
	{
		this.receiptno.sendKeys(receiptno);
	}
	public void clicktransfertype()
	{
		this.transfertype.click();
	}
	public void typetransfertype(String transfertype) throws InterruptedException
	{
		GenericHelper gh=new GenericHelper();
		gh.typevalueinsearch(searchvalue, transfertype);
	}
	public void clickpubill()
	{
		this.clickpubll.click();
	}
	public void typepubill(String pubill) throws InterruptedException
	{
		GenericHelper gh=new GenericHelper();
		gh.typevalueinsearch(searchvalue, pubill);
	}
	public void selwarepurchbill(String billno)
	{
		DropdownHelper dpsel=new DropdownHelper(driver);
		dpsel.SelectUsingVisibleText(this.warepurchbill, billno);
	}
	
	public void typermks(String rmks)
	{
		this.whremarks.sendKeys(rmks);
	}
	public void typewhquantity() throws InterruptedException
	{
		this.whquantity.clear();
		this.whquantity.sendKeys("1");
		Thread.sleep(2000);
	}
	public void clickaddespatch()
	{
		this.whdespatch.click();
	}
	public void clickaddespatchbtn()
	{
		this.adddespatchbtn.click();
	}
	public void clickchoosewh()
	{
		this.choosewarehouse.click();
	}
	public void searchwh(String whname) throws InterruptedException
	{
		gh=new GenericHelper();
		gh.typevalueinsearch(this.searchvalue, whname);
	}
	public void clickchoosewhto()
	{
		this.choosewarehouseto.click();
	}
	public void searchwhto(String whname) throws InterruptedException
	{
		gh=new GenericHelper();
		gh.typevalueinsearch(this.searchvalue, whname);
	}
	public void clickclrkreceipt()
	{
		this.receiptclrk.click();
	}
	public void searchclerk(String whname) throws InterruptedException
	{
		gh=new GenericHelper();
		gh.typevalueinsearch(this.searchvalue, whname);
	}
	public void typedespatchno(String despano)
	{
		this.despatchno.sendKeys(despano);
	}
	public void typedespatchrmks(String dsprmks)
	{
		this.despatchrmks.sendKeys(dsprmks);
	}
	
public void seldespatchitm()
{
	DropdownHelper dpselpoitm=new DropdownHelper(driver);
	dpselpoitm.SelectUsingIndex(despatchitem, 1);
	
}
	public void clickdespatchitm()
	{
		this.despatchitm.click();
		//this.despatchitm.sendKeys(Keys.ARROW_DOWN);
	}
	public void searchdespatchitm(String despatchitm) throws InterruptedException
	{
		
		gh=new GenericHelper();
		gh.typevalueinsearch(searchvalue, despatchitm);
		//this.searchvalue.sendKeys(Keys.ARROW_DOWN);
		//this.searchvalue.sendKeys(Keys.ENTER);

	}
	public void typedesquantity(String whdespqnty)
	{
		this.whdesquantity.sendKeys(whdespqnty);
	}
	public void typedesrmks(String whdesprmks)
	{
		this.whdesprmks.sendKeys(whdesprmks);
	}
	public void clickwhdespatchsavebtn() throws InterruptedException
	{
		this.whdespsavebtn.click();
		Thread.sleep(2000);
	}
	public void clickwhsavebtn()
	{
		this.whsavebtn.click();
	}
	public void typewhacceptedquantity() throws InterruptedException
	{
		this.acceptedqunty.clear();
		Thread.sleep(2000);
		this.acceptedqunty.sendKeys("1");
		Thread.sleep(2000);
	}
	public void typewhrmks()
	{
		this.whrmks.sendKeys("warehouse recipt created ");
		this.whrmks.sendKeys(Keys.TAB);
	}
	public void clickcreatewhrbtn()
	{
		this.createwhreceiptbtn.click();
	}
	public boolean  verifywhbillno(String billno)
	{ 
		boolean status=false;
		try {
		List<WebElement>lst=driver.findElements(By.xpath("//table//tbody//tr"));
		for(int i=1;i<=lst.size();i++)
		{
			String billnumber=null;
			WebElement billnoelem=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[5]"));
			billnumber=billnoelem.getText();
			if(billno.equals(billnumber))
			{
			 status=true;
			 return status;
			}
	 
			}
		}
		catch(Exception ex)
			{
				logger.info("daybook entry does not exist!!");
			}
		return status;
	}
	
	public void clickdeletewarehouseReceipt() throws InterruptedException
	{
		js=new JavascriptHelper(driver);
		List<WebElement>paginateelem=driver.findElements(By.xpath("//*[@id='yw2']//li"));
		for(int j=3;j<=paginateelem.size();j++)
		{
			WebElement navigelem=driver.findElement(By.xpath("//*[@id='yw2']//li["+j+"]"));
			js.scrollToElemet(navigelem);
			Thread.sleep(2000);
			navigelem.click();
			Thread.sleep(2000);
		List<WebElement>lstelem=driver.findElements(By.xpath("//table//tbody//tr"));
		for(int i=1;i<=lstelem.size();i++)
			
		{
			 WebElement deleteelem=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[3]"));
			  String delettxt=deleteelem.getText();
			  Thread.sleep(2000);
			  if(!(delettxt.equals("(Deleted)")))
			  {
				  js=new JavascriptHelper(driver);
				   WebElement warehsreceiptactelem= driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[1]//span"));
				  js.scrollToElemet(warehsreceiptactelem);
				  warehsreceiptactelem.click();
					Thread.sleep(2000);
					WebElement deletebtn=driver.findElement(By.xpath("//tbody/tr//td[1]/div[1]/div[2]/ul[1]/li[3]/a[1]"));
					js.scrollToElemet(deleteelem);
					deletebtn.click();
					Thread.sleep(2000);
					AlertHelper alert=new AlertHelper(driver);
					alert.AcceptAlertIfPresent();  
					Thread.sleep(3000);
					 navigelem=driver.findElement(By.xpath("//*[@id='yw2']//li["+j+"]"));
					js.scrollToElemet(navigelem);
					Thread.sleep(2000);
					navigelem.click();
					Thread.sleep(3000);
			  }
			
			
		}
		
	  }
		
	}


public void deletewarehouses() throws InterruptedException
{
	List<WebElement>deletelst=driver.findElements(By.xpath("//table//tbody//tr"));
	for(int i=1;i<=deletelst.size();i++)
	{
		WebElement elem=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[8]//a[2]"));
		JavascriptHelper js=new JavascriptHelper(driver);
		js.scrollToElemet(elem);
		Thread.sleep(2000);
		elem.click();
		Thread.sleep(2000);
		AlertHelper alert=new AlertHelper(driver);
		alert.AcceptAlertIfPresent();
		Thread.sleep(3000);
		/*
		String actualtext=driver.findElement(By.xpath("//html[1]/body[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[3][@id='msg']")).getText();
		Thread.sleep(2000);
		String expectedText ="Cannot Delete! This record already in use.";
		if(actualtext.contains(expectedText))
		{
			i=i;
		}
		else
		{
			i=i-1;
		}
		*/
	}
}

public void deletewarehousereceipt() throws InterruptedException
{
	List<WebElement>warehsereceiptlst=driver.findElements(By.xpath("//table//tbody//tr"));
	for(int i=1;i<=warehsereceiptlst.size();i++)
	{
		WebElement actionelm=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr["+i+"]//td[1]//span"));
		JavascriptHelper js=new JavascriptHelper(driver);
		js.executeScript("arguments[0].click();",actionelm);
		WebElement deletebtn=driver.findElement(By.xpath("//table[@id='fixtable']//tbody//tr["+i+"]//div//ul[1]//li[3]//a[text()='Delete']"));
		deletebtn.click();
		Thread.sleep(2000);
		AlertHelper alert=new AlertHelper(driver);
		alert.AcceptAlertIfPresent();
		Thread.sleep(2000);
	   if(i==warehsereceiptlst.size())
	   {
		   WebElement nextelem=driver.findElement(By.xpath("//a[contains(text(),'Next')]"));
		   if(nextelem.isDisplayed())
		   {
			   nextelem.click();
		   }
	   }
		
	}
}
public void Clickwarehousedespatch()
{
	warehousedespatch.click();
}
public void Clickwhstockcorrection()
{
	whstockcorrection.click();
}
public void Clickdefectreturn()
{
	defectreturn.click();
}
public void Clickconsumptionrequest()
{
	consmptionrequest.click();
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
					 