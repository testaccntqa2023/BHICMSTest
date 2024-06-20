package com.bhicmspkg.Pages;

import java.text.DecimalFormat;
import java.time.Duration;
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
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.bhicmspkg.Helper.AlertHelper;
import com.bhicmspkg.Helper.DropdownHelper;
import com.bhicmspkg.Helper.GenericHelper;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Helper.WaitHelper;
import com.bhicmspkg.TestBase.TestBase;

public class SubcontractorPage extends TestBase {

	WebDriver driver;
	Properties pr=new Properties();
	GenericHelper gh;
	JavascriptHelper js;
	SubcontractorPage subcntr;
	WaitHelper wh;
	private final Logger logger=LoggerHelper.getLogger(SubcontractorPage.class);
	public SubcontractorPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//li//a[text()='Sub Contractors']")public WebElement subcntrmenu;
	@FindBy(xpath="//li//a[text()='Sub Contractor list']")public WebElement subcntrlst;
	@FindBy(xpath="//div//button[text()='Add Sub Contractor']")public WebElement addsubcntrbtn;
	@FindBy(xpath="//form[@id='subcontractor-form']//input[@id='Subcontractor_subcontractor_name']")public WebElement subcntrnme;
	@FindBy(xpath="//input[@id='Subcontractor_subcontractor_phone']")public WebElement subcntrphone;
	@FindBy(xpath="//input[@id='Subcontractor_subcontractor_email']")public WebElement subcntremail;
	@FindBy(xpath="//*[@id='Subcontractor_subcontractor_description']")public WebElement subcntrdescr;
	@FindBy(xpath="//*[@id='select_alltype']")public WebElement subcntrexphead;
	@FindBy(xpath="//*[@id='Subcontractor_gst_no']")public WebElement subcntrgstno;
	@FindBy(xpath="//*[@value='Create']")public WebElement subcntrcreatebtn;
	 @FindBy(xpath="//table[@id='subcontable']//tbody//tr//td[7]//a")public WebElement subcntredit;
	 @FindBy(xpath="//*[@value='Save']")public WebElement subcntrsavebtn;
	  @FindBy(xpath="//li//a[text()='Sub Contractor Quotations']")public WebElement subcntrquotation;
	  @FindBy(xpath="//div//a[text()='Add Quotation']")public WebElement addquotationbtn;
	  @FindBy(xpath="//*[@id='Scquotation_company_id']")public WebElement selsubcntrcmpny;
	  @FindBy(xpath="//*[@id='Scquotation_project_id']")public WebElement selsubcntrpjt;
	  @FindBy(xpath="//*[@id='Scquotation_subcontractor_id']")public WebElement subcntrname;
	  @FindBy(xpath="//*[@id='Scquotation_scquotation_no']")public WebElement scquotationno;
	  @FindBy(xpath="//*[@id='Scquotation_expensehead_id']")public WebElement selexpensehead;
	  @FindBy(xpath="//*[@id='Scquotation_completion_date']")public WebElement subcntrcompletiondate;
	  @FindBy(xpath="//*[@id='Scquotation_scquotation_decription']")public WebElement subscrqtndescr;
	  @FindBy(xpath="//*[@id='ScquotationPaymentEntries_amount']")public WebElement  subcntramnt; 
	  @FindBy(xpath="//button[text()='Add New']")public WebElement addnewsubcontritm;
	  @FindBy(xpath="//input[@id='ScquotationPaymentEntries_payment_title']")public WebElement subcntrpaytitle;
	  @FindBy(xpath="//input[@value='Add']")public WebElement amntadd;
	  @FindBy(xpath="//*[@id='subqtntbl']//tbody//tr[1]//td[12]//span")public WebElement  subcntractionmenu;
	  @FindBy(xpath="//table//tbody//tr[1]//td[1]//span[@type='button']")public WebElement  subcntractmenu;
	  //@FindBy(xpath="//table//tbody//tr//td//div[@class='popover-content']//ul//li[1]//a[contains(text, Edit)]")public WebElement 
	   
	  //@FindBy(xpath="//a[text()='Sub Contractors']")public WebElement subcontractormenu;
	  @FindBy(xpath="//table[@id='subqtntbl']//tbody[1]//tr[1]//td[1]//div[1]//ul[1]//li[1]//a[contains(text,Edit)]")public WebElement subcntrquotedit;
	  @FindBy(xpath="//*[@id='ScQuotationItemCategory_main_title']")public WebElement subcntrctgry;
	  @FindBy(xpath="//*[@id='items_list']/div/div[3]/div[1]/div/div[2]/i")public WebElement subcntritmadd;
	  @FindBy(xpath=" //body/div[1]/div[1]/div[2]/div[1]/div[1]/div[4]/div[2]/div[1]/div[1]/div[1]/div[3]/div[1]/div[1]/div[2]/button[1]")public WebElement Addnewitembtn;
	 //stages
	  @FindBy(xpath="//*[@class='payment_stage form-control']")public WebElement stagename;
	  @FindBy(xpath="//*[@class='percentage form-control']")public WebElement stagepercentage;
	  @FindBy(css="div.page-wrapper:nth-child(1) div.page-body:nth-child(2) div.span-19 div.container:nth-child(3) div.panel.panel-default:nth-child(4) div.panel-body div.panel.panel-default:nth-child(12) div.panel-footer.text-right > button.btn.btn-primary.btn-sm.addstage:nth-child(1)")public WebElement  stagesavebtn;
	
	  @FindBy(xpath="//div[@id='cke_3_contents']//iframe[@class='cke_wysiwyg_frame cke_reset']")public WebElement itmdescr;
	  @FindBy(xpath="//*[@id='ScquotationItems_item_type']")public WebElement selsubcntritm;
	  @FindBy(xpath="//input[@id='ScquotationItems_item_quantity']")public WebElement itmquantity;
	  @FindBy(xpath="//input[@id='ScquotationItems_item_unit']")public WebElement itmunit;
	  @FindBy(xpath="//input[@id='ScquotationItems_item_rate']")public WebElement itmrate;
	  @FindBy(xpath="//input[@id='ScquotationItems_item_amount']")public WebElement itmamnt;
	  @FindBy(xpath="//body/div[1]/div[1]/div[2]/div[1]/div[1]/div[4]/div[2]/div[1]/div[1]/div[1]/div[3]/div[2]/div[1]/div[1]/div[2]/form[1]/div[2]/button[1]")public WebElement itemsavebtn;
	  @FindBy(xpath="//*[@id='item_table']//tbody//tr[1]//td[8]//span")public WebElement subcntritmactionmenu;
	  //Approve
	  @FindBy(xpath="//*[@id='total_sum']")public WebElement totalamnt;
	  @FindBy(xpath="//*[@id='item_table']//tbody//tr[1]//td[8]//div[@class='popover-content']//ul//li[3]") public WebElement subcntrapprovebtn;
	  @FindBy(xpath="//table[@id='subqtntbl']//tbody//tr[1]//td[1]//div[1]//div[2]//ul[1]//li[4]//a[contains(text,Approve)]")public WebElement subcntrquatapprovbtn;
	  
	  //Payment
	  @FindBy(xpath="//li//a[text()='Sub Contractor Payments']")public WebElement subcntrpaymnts; 
	  @FindBy(xpath="//*[@id='dailyformbutton']")public WebElement addentries;
	  @FindBy(xpath="//*[@id='SubcontractorPayment_company_id']")public WebElement selsubcntrpaymntcmpny;
	  @FindBy(xpath="//*[@id='SubcontractorPayment_subcontractor_id']")public WebElement subcntrpaymntname;
	  @FindBy(xpath="//*[@id='SubcontractorPayment_project_id1']")public WebElement selsubcntrpaymntpjt;
	  @FindBy(xpath="//*[@id='SubcontractorPayment_quotation_number1']")public WebElement subcntrquotno;
	  @FindBy(xpath="//*[@id='SubcontractorPayment_amount1']")public WebElement subcntrpamntamnt;
	  @FindBy(xpath="//*[@id='SubcontractorPayment_stage1']")public WebElement subcntrpaymntstagesel;
	
	  @FindBy(xpath="//*[@id='SubcontractorPayment_payment_type']")public WebElement subcntrpaymnttype;
	  @FindBy(xpath="//*[@id='SubcontractorPayment_bank']")public WebElement subcntrpamntbanknme;
	  @FindBy(xpath="//*[@id='SubcontractorPayment_cheque_no']")public WebElement subcntrpaymntchqno;
	  @FindBy(xpath="//*[@id='SubcontractorPayment_description']")public WebElement subcntrpaymntdescr;
	  @FindBy(xpath="/html[1]/body[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[3]/form[1]/div[3]/div[6]/div[1]/div[1]/button[1]")public WebElement subcntrpaymntaddbutton;
	  @FindBy(xpath="//button[text()='Approve']")public WebElement subcntrpaymntapprovebtn;
	  @FindBy(xpath="//li//a[text()='Sub Contractor Bill']")public WebElement subcntrbill;
	//subcntrbill
	  @FindBy(xpath="//div//button[contains(text(),'Add Items')]")public WebElement AddNewbtn;
	  @FindBy(xpath="//div//a[contains(text(),'Add New')]")public WebElement AddNewbillbtn;
	
	  @FindBy(xpath="//*[@id='Subcontractorbill_company_id']")public WebElement subcntrbillcompany;
	  @FindBy(xpath="//*[@id='project_id']")public WebElement selsubcntrbillpjt;
	  @FindBy(xpath="//*[@id='subcontractor_id']")public WebElement  selsubcntrbillcntrname;
	  @FindBy(xpath="//*[@id='Subcontractorbill_scquotation_id']")public WebElement  selsubcntrbillquotno;
	  @FindBy(xpath="//*[@id='Subcontractorbill_stage_id']")public WebElement selsubcntrbillstage;
	
	  @FindBy(xpath="//*[@id='Subcontractorbill_bill_number']")public WebElement subcntrbillno;
	  @FindBy(xpath="//*[@id='Subcontractorbill_date']")public WebElement subcntrbilldate;
	  @FindBy(xpath="//*[@id='submitButton']")public WebElement  subcntrbillcreatebtn;
	  //subcontractor bill item
	
	  @FindBy(xpath="//*[@id='Subcontractorbillitem_quotationitem_id']")public WebElement subcntrbillitem;
	  @FindBy(xpath="//*[@id='description']")public WebElement subcntrbilldescr;
	  @FindBy(xpath="//*[@id='additem']")public WebElement subcntrbilladditm;
	  
	  //subcontractor quotation filter
	  @FindBy(xpath="//*[@id='Scquotation_company_id']")public WebElement subcntrquotcmpny;
	  @FindBy(xpath="//form[@id='yw0']//select[@id='Scquotation_project_id']")public WebElement subcntrquotpjt;
	  @FindBy(xpath="//form[@id='yw0']//select[@id='Scquotation_subcontractor_id']")public WebElement subcntrquotnme;
	  @FindBy(xpath="//*[@id='submitBotton']")public WebElement subcntrquotfiltergobtn;
	  @FindBy(xpath="//table[@id='subqtntbl']//tfoot//tr[1]//th[2]")public WebElement totalquotationamnt;
	  @FindBy(xpath="//li//a[text()='Reports']")public WebElement reportmenu;
	  @FindBy(xpath="//li//a[text()='Subcontractor Payment Report']")public WebElement subcntrpaymntrpt;
	 /* @FindBy(xpath="//form[@id='vendorform']//select[@id='subcontractor_id']")public WebElement selsubcntrnmepaymntrpt;
	  @FindBy(xpath="//form[@id='vendorform']//div[2]//select[@id='company_id']")public WebElement subcntrpaymntrptcmpny;
	  @FindBy(xpath="//form[@id='vendorform']//div[3]//select[@id='company_id']")public WebElement subcnrpaymntrptpjt;*/
	  @FindBy(xpath="//select[@id='subcontractor_id']")public WebElement selsubcntrnmepaymntrpt;
	  @FindBy(xpath="//div[2]//select[@id='company_id']")public WebElement subcntrpaymntrptcmpny;
	  @FindBy(xpath="//div[3]//select[@id='company_id']")public WebElement subcnrpaymntrptpjt;
	  @FindBy(xpath="//*[@id='btSubmit']")public WebElement subcntrpaymntrptgobtn;
	  @FindBy(xpath="//table[1][@class='table  table-bordered alt_bg_table']//tr[1]//td[11]")public WebElement totalamountpaidtosubcntr;
	  @FindBy(xpath="//table[1][@class='table  table-bordered alt_bg_table']//tr[1]//td[12]")public WebElement balanceamntofsubcntr;
	  // header amount total=//table[1][@class='table  table-bordered alt_bg_table']//tr[3]//td[2]
	  @FindBy(xpath="//*[@id='SubcontractorPayment_payment_quotation_status1']")public WebElement subcntrquotstatus;
	  @FindBy(xpath="//*[@id='SubcontractorPayment_project_id1']")public WebElement subcntrpaymntpjt;
	  @FindBy(xpath="//table//tbody//tr[1]//td[7]")public WebElement subcntrpaymntquotno;
	  @FindBy(xpath="//*[@id='SubcontractorPayment_quotation_number1']")public WebElement selsubcntrpaymntquotno;
	  @FindBy(xpath="//table//tbody//tr/td[15]")public WebElement subcntrpaymntamnt;
	  @FindBy(xpath="//table//tbody//tr[1]//td[1]")public WebElement subcntrpaymnttransid;
	  @FindBy(xpath="//body//div[@id='contenthtml']//div//div[2]//table[1]//tbody[1]//tr[1]//td[11]")public WebElement totallabouramntpaidtosubcntr;
	  @FindBy(xpath="//body//div[@id='contenthtml']//div//div[2]//table[1]//tbody[1]//tr[1]//td[12]")public WebElement balancelabouramount;
	  @FindBy(xpath="//table//tbody//tr[1]//td[7]")public WebElement lbramount;
	  @FindBy(xpath="//table//tfoot//tr[2]//th[3]")public WebElement totalsubcntrpaymntamnt;
	  @FindBy(xpath="//*[@id='SubcontractorPayment_date']")public WebElement subcntrpaymntdate;
	  @FindBy(xpath="//*[@id='previous']")public WebElement previouslink;
	  @FindBy(xpath="//*[@id='SubcontractorPayment_stage1']")public WebElement subcntrpaymntstge;
	  @FindBy(xpath="//table[@id='fixTable']//tbody//tr[1]//td[1]//span")public WebElement subcontrpaymenttableactionmenu;
	  @FindBy(xpath="//div[@class='popover-content']//ul//li[1]")public WebElement subcntracteditbutton;
	  @FindBy(xpath="//*[@id='SubcontractorPayment_date']")public WebElement subcntrpaymentdate;
	  @FindBy(xpath="//table//tbody//tr//td[2]")public WebElement subcntrpaymentid;
	  /*
	     @FindBy(xpath="")public WebElement
	 	  @FindBy(xpath="")public WebElement
	 	   @FindBy(xpath="")public WebElement
	 	  @FindBy(xpath="")public WebElement
	 	  @FindBy(xpath="")public WebElement
	 	  @FindBy(xpath="")public WebElement
	 	  *
	 	  */
	  
public void clicksubcntrmenu()
	{
		this.subcntrmenu.click();
	}
	public void clicksubcntrlst()
	{
		this.subcntrlst.click();
	}
	public void clickaddsubcntrbtn()
	{
		this.addsubcntrbtn.click();
	}
	public String Getsubcontrname()
	{
		List<WebElement>subcntrlst=driver.findElements(By.xpath("//table//tbody//tr//td[2]"));
		int subcntrlstcnt=subcntrlst.size();
		WebElement elem=driver.findElement(By.xpath("//table//tbody//tr["+subcntrlstcnt+"]//td[2]"));
		String subcntrname=elem.getText();
		return subcntrname;
	}
	public String Getsubcontrnames1(String cmpny)
	{
		
		String subcntrname=null;
		List<WebElement>subcntrlst=driver.findElements(By.xpath("//table//tbody//tr//td[2]"));
		for(int i=1;i<=subcntrlst.size();i++)
		{
			String cmptxt=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[3]")).getText();
		   int subcntrlstcnt=subcntrlst.size();
		   if(cmptxt.equals(cmpny))
		   {
		  WebElement elem=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[2]"));
		 subcntrname=elem.getText();
		 
		   }
		}
		return subcntrname;
	}
	public String  Getsubcontrnameswrtcmppjt(String cmpny,String Pjtnme)
	{
		String subcntrname=null;
		List<WebElement>subcntrlst=driver.findElements(By.xpath("//table//tbody//tr//td[2]"));
		for(int i=1;i<=subcntrlst.size();i++)
		{
			String cmptxt=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[3]")).getText();
			String projtnme=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[3]")).getText();
		   int subcntrlstcnt=subcntrlst.size();
		   if(cmptxt.equals(cmpny))
		   {
			   if(projtnme.equals(Pjtnme)) 
			   {
		         WebElement elem=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[2]"));
		  	     subcntrname=elem.getText();
			   }
		   }
		}
		return subcntrname;
	}
	public String Getsubcontrname1(String cmpny)
	{
		String subcntrnme=null;
		List<WebElement>cmpnmes=driver.findElements(By.xpath("//table//tbody//tr//td[3]"));
		//int subcntrlstcnt=subcntrlst.size();
		for (int i=1;i<=cmpnmes.size();i++)
		{
		WebElement elem=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[3]"));
		String cmpname=elem.getText();
		if(cmpname.equals(cmpny))
		{
			subcntrnme=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[2]")).getText();
			//break;
		}
		}
		return subcntrnme;
	}
	public void typesubcntrnme(String Subcntrname)
	{
		this.subcntrnme.clear();
		this.subcntrnme.sendKeys(Subcntrname);
	}
	public void typesubcntrphone( String subcntrphone)
	{
		this.subcntrphone.sendKeys(subcntrphone);
	}
	public void typesubcntremail()
	{
		this.subcntremail.sendKeys(RandomStringUtils.randomAlphabetic(4)+"@bhi.com");
	}
	public void typesubcntrdescr()
	{
		this.subcntrdescr.sendKeys("----subcntr description------------");
	}
 public void clicksubexphead()
 {
	 this.subcntrexphead.click();
 }
 public void typesubcntrgstno()
 {
	 this.subcntrgstno.sendKeys(RandomStringUtils.randomAlphanumeric(5));
 }
 public void Clicklastcompany()//To chk chkbox of last company
	{
		List<WebElement>cmpelm=driver.findElements(By.xpath("//*[@id='Subcontractor_company_id']//li//input"));
		int cmpelmcnt=cmpelm.size();
		WebElement cmpnme=driver.findElement(By.xpath("//*[@id='Subcontractor_company_id']//li["+cmpelmcnt+"]//input"));
		if(!cmpnme.isSelected())
		{
			cmpnme.click();
		}
				
	}
 public void Clicklastcompany1(String cmpnyname)//To chk chkbox of last company
	{
		List<WebElement>cmpelm=driver.findElements(By.xpath("//*[@id='Subcontractor_company_id']//li//input"));
		//int cmpelmcnt=cmpelm.size();
		for(int i=1;i<=cmpelm.size();i++)
		{
		String cmpnme=driver.findElement(By.xpath("//*[@id='Subcontractor_company_id']//li["+i+"]//label")).getText();
		if(cmpnme.equals(cmpnyname))
		{
			WebElement elem=driver.findElement(By.xpath("//*[@id='Subcontractor_company_id']//li["+i+"]//input"));
			if(!elem.isSelected())
			{
				elem.click();
			}
		}
		}
				
	}
 public void clickcreatebtn()
 {
	 WebElement elem=this.subcntrcreatebtn;
	 js=new JavascriptHelper(driver);
	 js.executeScript("arguments[0].click();",elem);
	 
 }
 public void clicksubcntredit() throws InterruptedException
 {
	 List<WebElement>subcntrlst=driver.findElements(By.xpath("//table[@id='subcontable']//tbody//tr//td[7]//a"));
		int subcntrlstcnt=subcntrlst.size();
		WebElement editelem=driver.findElement(By.xpath("//table[@id='subcontable']//tbody//tr["+subcntrlstcnt+"]//td[7]//a"));
		js=new JavascriptHelper(driver);
		js.scrollToElemet(editelem);
	    editelem.click();	
	 Thread.sleep(2000);
 }
 public void clicksavesubcntrbtn()
 {
	 WebElement elem=this.subcntrsavebtn;
	 js=new JavascriptHelper(driver);
	 js.executeScript("arguments[0].click();",elem);
	 
	 logger.info("-----save button is clicked-----------");
 }
 public void clicksubcontractorquotation()
 {
	 this.subcntrquotation.click();
 }
 public void clickaddquotation()
 {
	 this.addquotationbtn.click();
 }
 public void selsubcntrcmpny(String cmpny)
 {
	 DropdownHelper dpsel=new DropdownHelper(driver);
	 dpsel.SelectUsingVisibleText(this.selsubcntrcmpny, cmpny);
 }
 public void selsubcntrpjt(String pjt)
 {
	 DropdownHelper dpsel=new DropdownHelper(driver);
	 dpsel.SelectUsingVisibleText(this.selsubcntrpjt, pjt);
	
 }


public void selsubcntrname(String subcntrnme)
 {
	 DropdownHelper dpsel=new DropdownHelper(driver);
	 dpsel.SelectUsingVisibleText(this.subcntrname, subcntrnme);
 }
 public void typescquotationno(String scqno)
 {
	 this.scquotationno.sendKeys(scqno);
 }
 public void selsubcntrexphead()
 {
	
	 DropdownHelper dpsel=new DropdownHelper(driver);
	 dpsel.SelectUsingIndex(this.selexpensehead, 2);
	 
}
 
 public void typesubcntrqtndate()
 {
	 LocalDate Today_date=java.time.LocalDate.now();
	 this.subcntrcompletiondate.sendKeys(Today_date.toString());
 }
 public void typesubcntrqtndescr() throws InterruptedException
 {
	 this.subscrqtndescr.sendKeys("---subcontractor quotation----");
	 this.subscrqtndescr.sendKeys(Keys.TAB);
	 Thread.sleep(2000);
 }
 public void typesubcntamnt()
 {
	 this.subcntramnt.sendKeys("2000");
 }
 public void clickaddnewsubcontritm()
 {
	 this.addnewsubcontritm.click();
 }
 public void clickaddamntbtn()
 {
	 this.amntadd.click();
 }
 public void clickpaymnttitle()
 {
	 this.subcntrpaytitle.sendKeys("subcntrpaymnttitle"+RandomStringUtils.randomAlphabetic(2));
 }
 public void clicksubcntractmenu()
 {
	 this.subcntractionmenu.click();
 }
 public void clicksubcntractionmenu()
 {
	 wh=new WaitHelper(driver);
	 wh.waitForElementvisible(driver, subcntractmenu, Duration.ofSeconds(30));
	 this.subcntractmenu.click();
 }
 public void clicksubcntrqtedit()
 {
	 this.subcntrquotedit.click();
 }
 public void clicksubcntrquotedit(String quotano)
 {
	 List<WebElement>listquots=driver.findElements(By.xpath("//table//tbody//tr//td[9]"));
	 for(int i=1;i<listquots.size();i++)
	 {
		 String quotno=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[9]")).getText();
		 if(quotano.equals(quotno)) 
		 {
			 driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[1]//span[@type='button']")).click();
			 driver.findElement(By.xpath("//table[@id='subqtntbl']//tbody[1]//tr["+i+"]//td[1]//div[1]//ul[1]//li[1]//a[contains(text,Edit)]")).click();
			 break;
		 }
	 }
	 
 }
 public void Typestagename()
 {
	 JavascriptHelper js=new JavascriptHelper(driver);
	 js.scrollToElemet(stagename);
	 this.stagename.sendKeys("stage1");
 }
 public void Typestagepercentage()
 {
	 JavascriptHelper js=new JavascriptHelper(driver);
	 js.scrollToElemet(stagepercentage);
	 this.stagepercentage.sendKeys("20");
 }
 public void clickstagesavebtn()
 {
	// JavascriptHelper js=new JavascriptHelper(driver);
	 //js.scrollToElemet(stagesavebtn);
	 this.stagesavebtn.click();
 }
 
 public void typesubcntrcategory()
 {
	 this.subcntrctgry.sendKeys("ctgry"+RandomStringUtils.randomAlphabetic(2));
	 this.subcntrctgry.sendKeys(Keys.TAB);
	
 }
 public void clicksubcntritemadd()
 {
	// this.subcntrctgry.sendKeys(Keys.TAB);
	 this.subcntritmadd.click();
 }
 public void typeitmdescr()
 {
	 driver.switchTo().frame(2);
	 logger.info("------------switching to meeting frame----------------------");
	 WebElement el  =  driver.switchTo().activeElement();
	 new Actions(driver).moveToElement(el).perform();
	 driver.findElement(By.xpath("/html/body")).sendKeys("SS Stand");
	 driver.switchTo().defaultContent();
	 
	// driver.switchTo().frame(3);
	 //this.itmdescr.sendKeys("SS stand");
 }
 public void selsubitmtype()
 {
	 DropdownHelper dpsel=new DropdownHelper(driver);
	 dpsel.SelectUsingVisibleText(this.selsubcntritm, "Qty*rate");
 }
 public void typeitmquantity()
 {
	 this.itmquantity.sendKeys("1");
 }
 public void typeitmunit()
 {
	 this.itmunit.sendKeys("nos");
	 
 }
 public void typeitmrate()
 {
	 this.itmrate.sendKeys("200");
	 this.itmunit.click();
 }
 public void typeitmamnt()
 {
	 this.itmamnt.clear();
	 this.itmamnt.sendKeys(""+"3000");
 }
 public void clickitemsavebtn()
 {
	 js=new JavascriptHelper(driver);
	 js.executeScript("arguments[0].click();", this.itemsavebtn);
	// this.savebtn.click();
 }
 public void clicktotalamnt()
 {
	 this.totalamnt.click();
 }
 public void clicksubcntritmactmnu()
 {
	 WebElement elem=this.subcntritmactionmenu;
	 js=new JavascriptHelper(driver);
	 js.executeScript("arguments[0].click();",elem);
	// this.subcntritmactionmenu.click();
 }
 public void clicksubcntritmapprbtn()
 {
	 this.subcntrapprovebtn.click();
 }
 public void clicksubcntrqutapprovebtn()
 {
	 this.subcntrquatapprovbtn.click();
 }
 public void clicksubcntrpaymnt()
 {
	 this.subcntrpaymnts.click();
 }
 public void clickaddentries()
 {
	 this.addentries.click();
 }
 public void selsubcntrpaycmpny(String company)
 {
	 DropdownHelper dpsel=new DropdownHelper(driver);
	 dpsel.SelectUsingVisibleText(selsubcntrpaymntcmpny, company);
 }
 public void selsubcntrpaymntnme(String subcntrname)
 {
	 DropdownHelper dpsel=new DropdownHelper(driver);
	 dpsel.SelectUsingVisibleText(this.subcntrpaymntname, subcntrname);
 }
 public void selsubcntrpaymntnmeindx()
 {
	 this.subcntrpaymntname.click();
	 DropdownHelper dpsel=new DropdownHelper(driver);
	 dpsel.SelectUsingIndex(this.subcntrpaymntname, 1);
 }
 public void selsubcntrpaymntpjtnme(String pjtnme)
 {
	 DropdownHelper dpsel=new DropdownHelper(driver);
	 dpsel.SelectUsingVisibleText(this.selsubcntrpaymntpjt, pjtnme);
 }
 public String Getsubcontrquotationno()
	{
		WebElement elem=driver.findElement(By.xpath("//table//tbody//tr[1]//td[9]"));
		String subcntrquotno=elem.getText();
		return subcntrquotno;
	}
 public String Getsubcontrquotationnonew(String cmpname,String pjtname,String subcntrname)
	{
	 String subcntrquotno=null;
	 String cmpnme=null;
	 String pjtnme=null;
	 String subcntrnme=null;
	 try 
	 {
		  List<WebElement> elem=driver.findElements(By.xpath("//table//tbody//tr//td[7]"));
		  for(int i=1;i<=elem.size();i++)
		 {
			 js=new JavascriptHelper(driver);
			  WebElement cmpelem,pjtelem,subcntrelem;
			  cmpelem=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[3]"));
		  js.scrollToElemet(cmpelem);
		  cmpnme=cmpelem.getText();
		  pjtelem=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[5]"));
		  js.scrollToElemet(cmpelem);
		  pjtnme=pjtelem.getText();
		  subcntrelem=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[4]"));
		  js.scrollToElemet(subcntrelem);
		  subcntrnme=subcntrelem.getText();
		  if((cmpname.equals(cmpnme))&&(pjtname.equals(pjtnme))&&(subcntrname.equals(subcntrnme)))
		  {
			  WebElement scquotno=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[9]"));
			  js.scrollToElemet(scquotno);
			  subcntrquotno=scquotno.getText();
			break;
		  }
		 }
		
	 }
	 catch (Exception e)
	 {
		logger.info("Qoutqtion  number not qvqilqble.");
		 
	}
		
		return subcntrquotno;
	}
 public String Getsubcontrquotationamnt()
	{
		WebElement elem=driver.findElement(By.xpath("//table//tbody//tr[1]//td[10]"));
		String subcntrquotno=elem.getText();
		return subcntrquotno;
	}
 public String Getsubcontrquotationamntnew()
	{
		WebElement elem=driver.findElement(By.xpath("//table//tbody//tr[1]//td[10]"));
		String subcntrquotno=elem.getText();
		return subcntrquotno;
	}
 //getquotamount from the subcontractor payment table
 public int Getsubcontrquotationamnt1(String cmpname,String pjtnme,String subcntrname) throws InterruptedException
	{
	 int subcntrquotnamnt=0;
	 String cmpname1=null;
	 String subcntrname1=null;
	 String pjtname1=null;
	 String quotamnt1=null;
	   List<WebElement>lstcmpnms=driver.findElements(By.xpath("//table//tbody//tr//td[2]"));
	   for(int i=1;i<=lstcmpnms.size();i++)
	   {
		   cmpname1=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[3]")).getText();
		   Thread.sleep(2000);
		   subcntrname1=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[4]")).getText();
		   Thread.sleep(2000);
		   pjtname1=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[5]")).getText();
		   Thread.sleep(2000);
		   if(cmpname.equals(cmpname1)&&subcntrname.equals(subcntrname1)&&pjtnme.equals(pjtname1))
		   {
			    WebElement elem=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[7]"));
			    quotamnt1=elem.getText();
			    String quotamnt2=quotamnt1.replaceAll("[^0-9.]", "");
			    subcntrquotnamnt=(int)Double.parseDouble(quotamnt2.toString());
			    break;
		   }
	   }
	 return subcntrquotnamnt;
	}
 //22-08-2022
 //chk balance amnt displayed  in subcntrpaymntrpt
 public boolean Getbalanceamntsubcntrpaymntrpt(int balanceamnt)
 { 
	 boolean status=false;
	 String quotamnt=driver.findElement(By.xpath("//div[@id='project']//div[1]//table[1]//thead[1]//tr[3]//td[3]")).getText();
	 String amnt1=quotamnt.replaceAll("[^0-9.]", "");
	 int quotamnt1=(int)Double.parseDouble(amnt1.toString());
	 if(quotamnt1==balanceamnt)
	 {
		 status=true;
	 }
	 return true;
 }
 //22-08-2022
 
 public boolean Getbalanceamntsubcntrpaymntnoquotrpt(int balanceamnt)
 { 
	 boolean status=false;
	 String quotamnt=driver.findElement(By.xpath("//body//div[@id='contenthtml']//div//div[2]//table[1]//thead[1]//tr[3]//td[3]")).getText();
	 String amnt1=quotamnt.replaceAll("[^0-9.]", "");
	 int quotamnt1=(int)Double.parseDouble(amnt1.toString());
	 if(quotamnt1==balanceamnt)
	 {
		 status=true;
	 }
	 return status;
 }
//chk total subcontractor amnt is displayed  in subcntrpaymntrpt
public boolean Gettotatlamntsubcntrpaymntrpt(int balanceamnt)
{ 
	 boolean status=false;
	 String quotamnt=driver.findElement(By.xpath("//div[@id='project']//div[1]//table[1]//thead[1]//tr[3]//td[2]")).getText();
	 String amnt1=quotamnt.replaceAll("[^0-9.]", "");
	 int quotamnt1=(int)Double.parseDouble(amnt1.toString());
	 if(quotamnt1==balanceamnt)
	 {
		 status=true;
	 }
	 return true;
}
 public void selsubcntrquotno(String subcntrquotno)
 {
	 DropdownHelper dpsel=new DropdownHelper(driver);
	 dpsel.SelectUsingVisibleText(this.subcntrquotno, subcntrquotno);
 }
 public void selsubcntrpaymntstageorbill()
 {
	 DropdownHelper dpsel=new DropdownHelper(driver);
	 dpsel.SelectUsingIndex(subcntrpaymntstagesel, 1);
 }
 public void typesubcntrpaymntlbramnt(int amnt)
 {
	 this.subcntrpamntamnt.sendKeys(""+amnt);
 }
 public void typesubcntrpaymntamnt(String amnt)
 {
	 this.subcntrpamntamnt.sendKeys(amnt);
 }
 public void selsubcntrpaymnttype()
 {
	 DropdownHelper dpsel=new DropdownHelper(driver);
	 dpsel.SelectUsingIndex(this.subcntrpaymnttype, 1);
 }
 public void selsubcntrpaymnttypecash(String Cash)
 {
	 DropdownHelper dpsel=new DropdownHelper(driver);
	 dpsel.SelectUsingVisibleText(this.subcntrpaymnttype, Cash);
 }
 public void selsubcntrpaymnttypecredit(String Credit)
 {
	 DropdownHelper dpsel=new DropdownHelper(driver);
	 dpsel.SelectUsingVisibleText(this.subcntrpaymnttype, Credit);
 }
 public void selsubcntrpaymntbnknme(String bnknme)
 {
	 DropdownHelper dpsel=new DropdownHelper(driver);
	 dpsel.SelectUsingVisibleText(this.subcntrpamntbanknme, bnknme);
 }
 public void typesubcntrchqno()
 {
	 this.subcntrpaymntchqno.sendKeys("chqno"+RandomStringUtils.randomNumeric(3));
 }
 public void typesubcntrpaymntdescr()
 {
	 this.subcntrpaymntdescr.sendKeys("-------payment description------------");
 }
 public void clicksubcntrpaymntaddbtn()
 {
	 WebElement addbutton= this.subcntrpaymntaddbutton;
		/* 
	 *  WebDriverWait w = new WebDriverWait(driver, 30);
	 WebElement element = w.until(ExpectedConditions.elementToBeClickable(this.subcntrpaymntaddbutton));
	 element.click();
	 WebElement button= this.subcntrpaymntaddbutton;
	 Actions actions = new Actions(driver);
	 actions.moveToElement(button);
	 actions.perform();*/
	 JavascriptHelper js = new JavascriptHelper(driver);
	js.executeScript("arguments[0].click();", addbutton);
	// this.subcntrpaymntaddbutton.click();
 }
 public void clicksubcntrpaymntapprbtn()
 {
	 this.subcntrpaymntapprovebtn.click();
 }
 public boolean Verifysubcntrpaymntapprbtn()
 {
	 String txt=null;
	 boolean status=false;
	 try {
		  txt=this.subcntrpaymntapprovebtn.getText();
		 if(txt.equals("Approve"))
		 {
			 status=true;
		 }
	 }catch(Exception ex)
	 {
		 status=false;
	 }
	 return true;
 }
 public void clicksubcntrbill()
 {
	 this.subcntrbill.click();
 }
 public void clickaddnew()
 {
	 this.AddNewbtn.click();
 }
 public void clickaddnewbillbutton()
 {
	 this.AddNewbillbtn.click();
 }
 public void selsubcntrbillcmpny(String cmpny)
 {
	 DropdownHelper dpsel=new DropdownHelper(driver);
	 dpsel.SelectUsingVisibleText(this.subcntrbillcompany, cmpny);
 }
 public void selsubcntrbillpjt(String pjtname)
 {
	 DropdownHelper dpsel=new DropdownHelper(driver);
	 dpsel.SelectUsingVisibleText(this.selsubcntrbillpjt, pjtname);
 }
 public void selsubcntrbillcntrname(String subcntrname)
 {
	 DropdownHelper dpsel=new DropdownHelper(driver);
	 dpsel.SelectUsingVisibleText(this.selsubcntrbillcntrname, subcntrname);
 }
 public void selsubcntrbillquotno(String scquotno)
 {
	 DropdownHelper dpsel=new DropdownHelper(driver);
	 dpsel.SelectUsingVisibleText(this.selsubcntrbillquotno, scquotno);
 }
 public void selsubcntrbillstage()
 {
	 DropdownHelper dpsel=new DropdownHelper(driver);
	 dpsel.SelectUsingIndex(this.selsubcntrbillstage, 1);
 }
 
 public void typesubcntrbillno(String subcntrbillno)
 {
	 this.subcntrbillno.sendKeys(subcntrbillno);
 }
 public String Getsubcontrbillno()
	{
		WebElement elem=driver.findElement(By.xpath("//table//tbody//tr[1]//td[6]"));
		String subcntrbillno=elem.getText();
		return subcntrbillno;
	}
 public void typesubcntrbilldate()
 {
	 LocalDate Today_date=java.time.LocalDate.now();
	 this.subcntrbilldate.sendKeys(""+Today_date);
 }
 public void clicksubcntrbillcreatebtn()
 {
	 this.subcntrbillcreatebtn.click();
 }
 public void selsubcntrbillitm()
 {
	 DropdownHelper dpsel=new DropdownHelper(driver);
	 dpsel.SelectUsingIndex(this.subcntrbillitem, 1);
 }
 public void typesubcntrbilldescr()
 {
	 this.subcntrbilldescr.sendKeys("--sub cntr bill descr---");
 }
 public void clicksubcntrbilladd()
 {
	 this.subcntrbilladditm.click();
 }
 //reconciliation
 public String Getchqno(String expcmpname)
	{
		String chqno=null;
		List<WebElement> cmpnames=driver.findElements(By.xpath("//table//tbody//tr//td[3]"));
		for(int i=1;i<=cmpnames.size();i++)
		{
			String cmpnme=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[3]")).getText();
			if(expcmpname.equals(cmpnme))
			{
				chqno=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[14]")).getText();
				 if(!(chqno.isEmpty()))
				 {
					 break;
				 }
			}
			
		}
		return chqno;
	}
 public String Getsubcontractorname() throws InterruptedException
 {
	 subcntr=new SubcontractorPage(driver);
	  subcntr.clicksubcntrmenu();
	  Thread.sleep(2000);
	  subcntr.clicksubcntrlst();
	  Thread.sleep(2000);
	  String subcntranme=Getsubcontrname();
	  return subcntranme;
	 
 }
 public String Getsubcontractorname1(String cmpny) throws InterruptedException
 {
	 subcntr=new SubcontractorPage(driver);
	  subcntr.clicksubcntrmenu();
	  Thread.sleep(2000);
	  subcntr.clicksubcntrlst();
	  Thread.sleep(2000);
	  String subcntranme=Getsubcontrnames1(cmpny);
	  Thread.sleep(2000);
	  return subcntranme;
	 
 }
 public String Getsubcontractornamewrtcmppjt(String cmpny,String Pjtnme) throws InterruptedException
 {
	 subcntr=new SubcontractorPage(driver);
	  subcntr.clicksubcntrmenu();
	  Thread.sleep(2000);
	  subcntr.clicksubcntrlst();
	  Thread.sleep(2000);
	  String subcntranme=Getsubcontrnameswrtcmppjt(cmpny,Pjtnme);
	  Thread.sleep(2000);
	  return subcntranme;
	 
 }
 public void selsubcntrquotcmpny(String cmpny)
 {
	 DropdownHelper dpsel=new DropdownHelper(driver);
	 dpsel.SelectUsingVisibleText(this.subcntrquotcmpny, cmpny);
 }
 public void selsubcntrquotpjt(String pjt)
 {
	 DropdownHelper dpsel=new DropdownHelper(driver);
	 dpsel.SelectUsingVisibleText(this.subcntrquotpjt, pjt);
 }
 public void selsubcntrquotname(String subcntrname)
 {
	 DropdownHelper dpsel=new DropdownHelper(driver);
	 dpsel.SelectUsingVisibleText(this.subcntrquotnme, subcntrname);
 }
 public void Subcontractorquotationfilter(String cmpname,String pjtname,String subcntrnme) throws InterruptedException
 {
	 this.selsubcntrquotcmpny(cmpname);
	 Thread.sleep(2000);
	 this.selsubcntrquotpjt(pjtname);
	 Thread.sleep(2000);
	 this.selsubcntrquotname(subcntrnme);
	 Thread.sleep(2000);
	 this.subcntrquotfiltergobtn.click();
	
 }
 public void Gotosubcntrquotpge()
 {
	 this.subcntrmenu.click();
	 this.subcntrquotation.click();
 }
 public void Gotosubcntrpaymentpge()
 {
	 this.subcntrmenu.click();
	 this.subcntrpaymnts.click();
 }
 public void typedate() throws InterruptedException
	{
		
		LocalDate date=java.time.LocalDate.now();
		this.subcntrpaymntdate.clear();
		this.subcntrpaymntdate.sendKeys(""+date);
		Thread.sleep(2000);
		this.subcntrpaymntdate.sendKeys(Keys.ENTER);
		Thread.sleep(2000);
		
	}
 public void Gotosubcntrpaymentrptpge()
 {
	 this.subcntrmenu.click();
	 this.subcntrpaymnts.click();
 }
 
 public String Gettotalquotationamnt()//w.r.to subcntr
 {
	 String totalquotationamnt=this.totalquotationamnt.getText();
	 return totalquotationamnt;
 }
 public void selsubcntrquotnamerpt(String subcntrname)
 {
	 DropdownHelper dpsel=new DropdownHelper(driver);
	 dpsel.SelectUsingVisibleText(this.selsubcntrnmepaymntrpt, subcntrname);
 }
 public void selsubcntrquotcmprpt(String cmpny)
 {
	 DropdownHelper dpsel=new DropdownHelper(driver);
	 dpsel.SelectUsingVisibleText(this.subcntrpaymntrptcmpny, cmpny);
 }
 public void selsubcntrquotpjtrpt(String pjt)
 {
	 DropdownHelper dpsel=new DropdownHelper(driver);
	 dpsel.SelectUsingVisibleText(this.subcnrpaymntrptpjt, pjt);
 }
 public void Getsubcontractorpaymntfilterreport(String subcntrnme,String cmpny,String pjt) throws InterruptedException
 {
	 this.reportmenu.click();
	 this.subcntrpaymntrpt.click();
	 Thread.sleep(2000);
	 selsubcntrquotnamerpt(subcntrnme);
	 Thread.sleep(2000);
	 selsubcntrquotcmprpt(cmpny);
	 Thread.sleep(2000);
	 selsubcntrquotpjtrpt(pjt);
	 Thread.sleep(2000);
	 this.subcntrpaymntrptgobtn.click();
 }
 public int Gettotalamntpaidsubcntrrpt()//last edited-17-06-2022
 {
	 int totalamntpaidsubcntr2=0;
	 try {
	 String totalamntpaidsubcntr=this.totalamountpaidtosubcntr.getText();
	 String totalamntpaidsubcntr1=totalamntpaidsubcntr.replaceAll("[^0-9.]", "");
	  totalamntpaidsubcntr2=(int)Double.parseDouble(totalamntpaidsubcntr1.toString());
	 return totalamntpaidsubcntr2;
	 }catch(Exception ex)
	 {
		 return totalamntpaidsubcntr2;
	 }
	 
 }
 public int Gettotallbramntpaidsubcntrrpt()
 {
	 String totallbramntpaidsubcntr=this.totallabouramntpaidtosubcntr.getText();
	 String totallbramntpaidsubcntr1=totallbramntpaidsubcntr.replaceAll("[^0-9.]", "");
	 int totallbramntpaidsubcntr2=(int)Double.parseDouble(totallbramntpaidsubcntr1.toString());
	 return totallbramntpaidsubcntr2;
 }
 public int Getlbrrptrowcount()
 {
	 //List<WebElement>rows=
	 int rowcnt=0;
	 String rowtxt=driver.findElement(By.xpath("//body//div[@id='contenthtml']//div//div[2]//table[1]//tbody")).getText();
	 if(rowtxt.equals(""))
	 {
		rowcnt =0;
	 }
	 else
	 {
		 rowcnt=1;
	 }
	 return rowcnt;
 }
 public int Getsubcntrrptrowcount()
 {
	 //List<WebElement>rows=
	 int rowcnt=0;
	 int rowcount=driver.findElements(By.xpath("//table[1][@class='table  table-bordered alt_bg_table']//tr")).size();
	 if(rowcount>3)
	 {
		rowcnt =1;
	 }
	 else if(rowcount<=3)
	 {
		 rowcnt=0;
	 }
	 return rowcnt;
 }
 public int Getbalancelbramnttosubcntrrpt() throws InterruptedException
 {
	 js=new JavascriptHelper(driver);
	 js.scrollToElemet(this.balancelabouramount);
	 Thread.sleep(2000);
	 String balancelabouramount=this.balancelabouramount.getText();
	 Thread.sleep(2000);
	 String balancelabouramount1=balancelabouramount.replaceAll("[^0-9.-]", "");
	 int balancelabouramount2=(int)Double.parseDouble(balancelabouramount1.toString());
	 Thread.sleep(2000);
	 return balancelabouramount2;
 }
 
 public int Getbalanceamnttosubcntrrpt() throws InterruptedException
 {
	 js=new JavascriptHelper(driver);
	 js.scrollToElemet(this.balanceamntofsubcntr);
	 Thread.sleep(2000);
	 String balanceamnttosubcntr=this.balanceamntofsubcntr.getText();
	 Thread.sleep(2000);
	 String balanceamnttosubcntr1=balanceamnttosubcntr.replaceAll("[^0-9.-]", "");
	 int balanceamnttosubcntr2=(int)Double.parseDouble(balanceamnttosubcntr1.toString());
	 Thread.sleep(2000);
	 return balanceamnttosubcntr2;
 }
 //balanceamntofsubcntr
 public void selsubcntrquotstatus(String quotstatus)
 {
	
	 DropdownHelper dpsel=new DropdownHelper(driver);
	 dpsel.SelectUsingVisibleText(this.subcntrquotstatus, quotstatus);
 }
 public void selsubcntrpaymntpjt(String pjt) throws InterruptedException
 {	
	 DropdownHelper dpsel=new DropdownHelper(driver);
	 dpsel.SelectUsingVisibleText(this.subcntrpaymntpjt, pjt);
	 Thread.sleep(2000);
 }
 public void selsubcntrpaymntquotno(String quotno)
 {
	 DropdownHelper dpsel=new DropdownHelper(driver);
	 dpsel.SelectUsingVisibleText(this.selsubcntrpaymntquotno, quotno);
 }
 public void selsubcntrpaymntstage()
 {
	 DropdownHelper dpsel=new DropdownHelper(driver);
	 dpsel.SelectUsingIndex(this.subcntrpaymntstge, 1);
 }

 public int Getsubcntrpaymntamnt()
 {
	
	 String subcntrpaymntamnt=this.subcntrpaymntamnt.getText();
	 String subcntrpaymntamnt1=subcntrpaymntamnt.replaceAll("[^0-9.]", "");
	 int subcntrpaymntamnt2=(int)Double.parseDouble(subcntrpaymntamnt1.toString());
	 	 return subcntrpaymntamnt2;
 }
 public String Getsubcntrpaymnttransid()
 {
	 String subcntrpaymnttransid=this.subcntrpaymnttransid.getText();
	 return subcntrpaymnttransid;
 }
 public boolean chktransidsubcntrrpt(String transid) throws InterruptedException
 {
	 String transidtxt=null;
	 boolean status=false;
	 js=new JavascriptHelper(driver);
		js.scrollDownByPixel();
		Thread.sleep(2000);
		List<WebElement>lstrows;
	List<WebElement>lstrowscnt=driver.findElements(By.xpath("//table//tbody//tr//td//table//tbody//tr[1]//td[contains(text() ,('#'))]"));
	int totalids=lstrowscnt.size();
	for(int j=1;j<=totalids;j++)
	{
		try {
	 if(j==1)
	 {
	   lstrows=driver.findElements(By.xpath("//table//tbody//tr[1]//td//table//tbody//tr//td[contains(text() ,('#'))]"));
		 for(int i=1;i<=lstrows.size();i++)
		   	{
	   	//	transidtxt=driver.findElement(By.xpath("//table//tbody//tr[1]//td[7]//table//tbody//tr["+i+"]//td[1]")).getText();
			WebElement elem=driver.findElement(By.xpath("//table//tbody//tr[1]//td//table//tbody//tr["+i+"]//td[contains(text() ,('#'))]"));
			js.scrollToElemet(elem);
		 transidtxt=elem.getText();
		 if(transid.equals(transidtxt))
			{
			status=true;
			break;
			}
		 }
	 }
	 else
		 {
		 lstrows=driver.findElements(By.xpath("//table//tbody//tr[2]//td//table//tbody//tr//td[contains(text() ,('#'))]"));
		 for(int i=1;i<=lstrows.size();i++)
		   	{
			 WebElement elem1=driver.findElement(By.xpath("//table//tbody//tr[2]//td//table//tbody//tr["+i+"]//td[contains(text() ,('#'))]"));
			 js.scrollToElemet(elem1);
			 transidtxt=driver.findElement(By.xpath("//table//tbody//tr[2]//td//table//tbody//tr["+i+"]//td[contains(text() ,('#'))]")).getText(); 
		 }
	   	 if(transid.equals(transidtxt))
	   			{
	   			status=true;
	   			break;
	   			}
	   		
	   	}
		}
		catch(Exception ex)
		{
			logger.info("Element couldn't find");
		}
	}
	 
	 return status;
 }
 public boolean chktransidsubcntrrpt1(String transid) throws InterruptedException
 {
	 String transidtxt=null;
	 boolean status=false;
	 js=new JavascriptHelper(driver);
		js.scrollDownByPixel();
		Thread.sleep(2000);
	 List<WebElement>lsttransid=driver.findElements(By.xpath("//table//tbody//tr[1]//td[7]//table//tbody//tr//td"));
	 
	 for(int i=1;i<=lsttransid.size();i++)
	 {
		 
		 transidtxt=driver.findElement(By.xpath("//table//tbody//tr[1]//td[7]//table//tbody//tr["+i+"]//td[1]")).getText();
		
		 if(transid.equals(transidtxt))
		 {
			 status=true;
		 }
	 }
	 return status;
 }
/* public int Getsubcntrrptamnt(String transid)
 {
	 int amnttxt2;
	 String transidtxt=null;
	 List<WebElement>lsttransid=driver.findElements(By.xpath("//table//tbody//tr[1]//td[7]//table//tbody//tr//td"));
	 
	 for(int i=1;i<lsttransid.size();i++)
	 {
		 amnttxt2=0;
		 transidtxt=driver.findElement(By.xpath("//table//tbody//tr[1]//td[7]//table//tbody//tr["+i+"]//td[1]")).getText();
		 if(transid.equals(transidtxt))
		 {
			 String amnttxt=driver.findElement(By.xpath("//table//tbody//tr[1]//td[10]//table//tbody//tr["+i+"]//td[1]")).getText();
			 String amnttxt1=amnttxt.replaceAll("[^0-9.]", "");
			 amnttxt2=(int)Double.parseDouble(amnttxt1.toString());
		 }
		 return amnttxt2;
	 }
	 
 }*/
 
 public boolean Chksubcntrrptamnt(String transid,int subcntrpaymntamnt2) throws InterruptedException//chkexisttransidandcorreamnt
 {
	 int amnttxt2=0;
	 String transidtxt=null;
	 js=new JavascriptHelper(driver);
	 js.scrollDownByPixel();
	// List<WebElement>lsttransid=driver.findElements(By.xpath("//table//tbody//tr[1]//td[7]//table//tbody//tr//td[1]"));
	 boolean status=false;
	 List<WebElement>lstrows;
		List<WebElement>lstrowscnt=driver.findElements(By.xpath("//table//tbody//tr//td//table//tbody//tr//td[contains(text() ,('#'))]"));
		int totalids=lstrowscnt.size();
		for(int j=1;j<=totalids;j++)
		{
			try {
		 if(j==1)
		 {
		   lstrows=driver.findElements(By.xpath("//table//tbody//tr//td//table//tbody//tr//td[contains(text() ,('#'))]"));
			 for(int i=1;i<=lstrows.size();i++)
			   	{
		   	//	transidtxt=driver.findElement(By.xpath("//table//tbody//tr[1]//td[7]//table//tbody//tr["+i+"]//td[1]")).getText();
				WebElement elem=driver.findElement(By.xpath("//table//tbody//tr//td//table//tbody//tr["+i+"]//td[contains(text() ,('#'))]"));
				js.scrollToElemet(elem);
			 transidtxt=elem.getText();
			 if(transid.equals(transidtxt))
			 {
				
				 Thread.sleep(2000);
				 String amnttxt=driver.findElement(By.xpath("//table//tbody//tr[1]//td[10]//table//tbody//tr["+i+"]//td[1]")).getText();
				 String amnttxt1=amnttxt.replaceAll("[^0-9.]", "");
				 amnttxt2=(int)Double.parseDouble(amnttxt1.toString());
				 if(subcntrpaymntamnt2==amnttxt2)
				 {
					 status=true;
					 break;
				 }
			 }
			 }
		 }
		 else
			 {
			 lstrows=driver.findElements(By.xpath("//table//tbody//tr//td//table//tbody//tr//td[contains(text() ,('#'))]"));
			 for(int i=1;i<=lstrows.size();i++)
			   	{
				 WebElement elem1=driver.findElement(By.xpath("//table//tbody//tr//td//table//tbody//tr["+i+"]//td[contains(text() ,('#'))]"));
				 js.scrollToElemet(elem1);
				 transidtxt=driver.findElement(By.xpath("//table//tbody//tr//td//table//tbody//tr["+i+"]//td[contains(text() ,('#'))]")).getText(); 
			 
			 if(transid.equals(transidtxt))
			 {
				
				 Thread.sleep(2000);
				 String amnttxt=driver.findElement(By.xpath("//table//tbody//tr//td[10]//table//tbody//tr["+i+"]//td[1]")).getText();
				 String amnttxt1=amnttxt.replaceAll("[^0-9.]", "");
				 amnttxt2=(int)Double.parseDouble(amnttxt1.toString());
				 if(subcntrpaymntamnt2==amnttxt2)
				 {
					 status=true;
					 break;
				 }
			 }
		   		
		   	}
			 }}
			catch(Exception ex)
			{
				logger.info("Element couldn't find");
			}
		}
		 
		 return status;
		
	 
 }
 public boolean Chksubcntrrptamnt1(String transid,int subcntrpaymntamnt2) throws InterruptedException//chkexisttransidandcorreamnt
 {
	 int amnttxt2=0;
	 String transidtxt=null;
	 js=new JavascriptHelper(driver);
	 js.scrollDownByPixel();
	 List<WebElement>lsttransid=driver.findElements(By.xpath("//table//tbody//tr[1]//td[7]//table//tbody//tr//td[1]"));
	 boolean status=false;
	 List<WebElement>lstrows=driver.findElements(By.xpath("//table//tbody//tr//td//table//tbody//tr//td[contains(text() ,('#'))]"));
	 for(int j=1;j<=lstrows.size();j++)
	 {
	 for(int i=1;i<=lsttransid.size();i++)
	 {
		 //js=new JavascriptHelper(driver);
		 //js.scrollDownByPixel();
		 transidtxt=driver.findElement(By.xpath("//table//tbody//tr[1]//td[7]//table//tbody//tr["+i+"]//td[1]")).getText();
		 if(transid.equals(transidtxt))
		 {
			
			 Thread.sleep(2000);
			 String amnttxt=driver.findElement(By.xpath("//table//tbody//tr[1]//td[10]//table//tbody//tr["+i+"]//td[1]")).getText();
			 String amnttxt1=amnttxt.replaceAll("[^0-9.]", "");
			 amnttxt2=(int)Double.parseDouble(amnttxt1.toString());
			 if(subcntrpaymntamnt2==amnttxt2)
			 {
				 status=true;
			 }
		 }
	 }
	 }
	 return status;
 }
 //labour - without quotation
 public int Gettotalamntpaidsubcntrlbrrpt()
 {
	 String totalamntpaidsubcntr=this.totalamountpaidtosubcntr.getText();
	 String totalamntpaidsubcntr1=totalamntpaidsubcntr.replaceAll("[^0-9.]", "");
	 int totalamntpaidsubcntr2=(int)Double.parseDouble(totalamntpaidsubcntr1.toString());
	 return totalamntpaidsubcntr2;
 }
 public int Getlbramount()
 {
	 String labouramnt=this.lbramount.getText();
	 String labouramnt1=labouramnt.replaceAll("[^0-9.]", "");
	 int labouramnt2=(int)Double.parseDouble(labouramnt1.toString());
	 return labouramnt2;
 }
 public int Gettotalamountofsubcontractorpayment(String cmpname) throws InterruptedException
 { 
	 int totalsubcntrpaymntamnt2=0;
	clicksubcntrmenu();
	Thread.sleep(2000);
	clicksubcntrpaymnt();
	Thread.sleep(2000);
	int sum=0;
	List<WebElement>cmpelem=driver.findElements(By.xpath("//table//tbody//tr//td[2]"));
	for(int i=1;i<=cmpelem.size();i++)
	{
		String actcmpname=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[2]")).getText();
		String subcntrname=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[3]")).getText();
		String paymentstatus=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[5]")).getText();
		 Thread.sleep(2000);
		String amount=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[15]")).getText();
		if(cmpname.equals(actcmpname)&&paymentstatus.equals("Yes"))
		{
		String amount1=amount.replaceAll("[^0-9.]", "");
		int total=(int)Double.parseDouble(amount1.toString());
		sum+=total;
		String totalsubcntrpaymntamnt=this.totalsubcntrpaymntamnt.getText();
		String totalsubcntrpaymntamnt1=totalsubcntrpaymntamnt.replaceAll("[^0-9.]", "");
		totalsubcntrpaymntamnt2=(int)Double.parseDouble(totalsubcntrpaymntamnt1.toString());			
			
		}
		
	}
	return  sum;
 }
 public String Getsubcntrpaymntdate()
 {
	String date=this.subcntrpaymntdate.getAttribute("value").toString();
	 return date;
 }
 public int Gettotalamntsubcntrpaymnts(String cmpnynme,String subcntrnme,String pjtname) throws InterruptedException
	{
	  int sum1=0;
	  WebElement elem= this.previouslink;
		//for(int i=1;i<=5;i++)
		//{
			
			 sum1+=Gettotalamountofsubcntrpayments1(cmpnynme,subcntrnme,pjtname);
			 Thread.sleep(2000);
			 logger.info("Total subcontractor payment amount is "+sum1);
			 Thread.sleep(2000);
			/* if(!elem.isSelected())
			 {
			
			  js=new JavascriptHelper(driver);
			  js.scrollUpVertically();
			  Thread.sleep(2000);
			 }
			 
			 elem.click();
			 Thread.sleep(2000);*/
		//}
		return sum1;
		
	}
 
 
 public int Gettotallabouramntnoquot(String cmpname,String pjtname,String subcntrnme) throws InterruptedException
 {
	   int sum=0;
	   String actcmpname=null;
		String subcntrname=null;
		String actpjtnme=null;
		String amount=null;
		String paymentstatus=null;
		List<WebElement>cmpelem=driver.findElements(By.xpath("//table//tbody//tr//td[2]"));
		for(int i=1;i<=cmpelem.size();i++)
		{
			
			//if(i==1)
			//{
			 actcmpname=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[2]")).getText();
			 Thread.sleep(2000);
			 subcntrname=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[3]")).getText();
			 Thread.sleep(2000);
			 actpjtnme=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[4]")).getText();
			 Thread.sleep(2000);
			 paymentstatus=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[5]")).getText();
			 Thread.sleep(2000);
			 amount=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[15]")).getText();
			 Thread.sleep(2000);
			 
			 //if(cmpname.equals(actcmpname)&&subcntrname.equals(subcntrnme)&&actpjtnme.equals(pjtname))
				 if(cmpname.equals(actcmpname)&&actpjtnme.equals(pjtname)&&paymentstatus.equals("No"))
				{
					{
						String amount1=amount.replaceAll("[^0-9.]", "");
						int total=(int)Double.parseDouble(amount1.toString());
						Thread.sleep(2000);
						sum+=total;
					}
				
				}
					
			}
	   return sum;
 }
 
 
 
 public int Gettotalamountofsubcntrpayments1(String cmpname,String subcntrnme,String pjtname) throws InterruptedException
 { 
	
	int sum=0;
	String actcmpname=null;
	String subcntrname=null;
	String actpjtnme=null;
	String amount=null;
	
	List<WebElement>cmpelem=driver.findElements(By.xpath("//table//tbody//tr//td[2]"));
	for(int i=1;i<=cmpelem.size();i++)
	{
		
		//if(i==1)
		//{
		 actcmpname=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[2]")).getText();
		 Thread.sleep(2000);
		 subcntrname=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[3]")).getText();
		 Thread.sleep(2000);
		 actpjtnme=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[4]")).getText();
		 Thread.sleep(2000);
		 amount=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[15]")).getText();
		 Thread.sleep(2000);
		 //if(cmpname.equals(actcmpname)&&subcntrname.equals(subcntrnme)&&actpjtnme.equals(pjtname))
			 if(cmpname.equals(actcmpname)&&actpjtnme.equals(pjtname))
			{
				{
					String amount1=amount.replaceAll("[^0-9.]", "");
					int total=(int)Double.parseDouble(amount1.toString());
					Thread.sleep(2000);
					sum+=total;
				}
			
			}
				
		}
		
		return  sum;
	 }
 //22-08-2022
 //gettting total subcontractor payment against quotation
 public int Gettotalsubcntrpaymntamnt(String cmpname,String subcntrnme,String pjtname) throws InterruptedException
 { 
	int sum=0;
	String actcmpname=null;
	String subcntrname=null;
	String actpjtnme=null;
	String amount=null;
	String agnstquot=null;
	List<WebElement>cmpelem=driver.findElements(By.xpath("//table//tbody//tr//td[2]"));
	for(int i=1;i<=cmpelem.size();i++)
	{
		 actcmpname=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[2]")).getText();
		 Thread.sleep(2000);
		 subcntrname=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[3]")).getText();
		 Thread.sleep(2000);
		 actpjtnme=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[4]")).getText();
		 Thread.sleep(2000);
		 amount=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[15]")).getText();
		 Thread.sleep(2000);
		 agnstquot=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[5]")).getText();
		 Thread.sleep(2000);
		 //if(cmpname.equals(actcmpname)&&subcntrname.equals(subcntrnme)&&actpjtnme.equals(pjtname))
		 if(agnstquot.equals("Yes")&&!amount.equals(""))
		 {
			 if(cmpname.equals(actcmpname)&&actpjtnme.equals(pjtname)&&subcntrname.equals(subcntrnme))
			{
				{
					String amount1=amount.replaceAll("[^0-9.]", "");
					int total=(int)Double.parseDouble(amount1.toString());
					Thread.sleep(2000);
					sum+=total;
				}
			
			}
				
		}}
		
		return  sum;
	 }
 //22-08-2022
 //Getting subcontractor payment amount without a quotation
 public int Gettotalsubcntrpaymntamntnoquot(String cmpname,String subcntrnme,String pjtname) throws InterruptedException
 { 
	int sum=0;
	String actcmpname=null;
	String subcntrname=null;
	String actpjtnme=null;
	String amount=null;
	String agnstquot=null;
	List<WebElement>cmpelem=driver.findElements(By.xpath("//table//tbody//tr//td[2]"));
	for(int i=1;i<=cmpelem.size();i++)
	{
		 actcmpname=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[2]")).getText();
		 Thread.sleep(2000);
		 subcntrname=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[3]")).getText();
		 Thread.sleep(2000);
		 actpjtnme=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[4]")).getText();
		 Thread.sleep(2000);
		 amount=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[15]")).getText();
		 Thread.sleep(2000);
		 agnstquot=driver.findElement(By.xpath("//table//tbody[1]//tr["+i+"]//td[5]")).getText();
		 Thread.sleep(2000);
		 //if(cmpname.equals(actcmpname)&&subcntrname.equals(subcntrnme)&&actpjtnme.equals(pjtname))
		 if(agnstquot.equals("No")&&!amount.equals(""))
		 {
			 if(cmpname.equals(actcmpname)&&actpjtnme.equals(pjtname)&&subcntrname.equals(subcntrnme))
			{
				{
					String amount1=amount.replaceAll("[^0-9.]", "");
					int total=(int)Double.parseDouble(amount1.toString());
					Thread.sleep(2000);
					sum+=total;
				}
			
			}
				
		}}
		
		return  sum;
	 }
 public void DeleteSubcontractorPaymentsEntries1()
 {
 	AlertHelper alert;
 	try 
 	{
 		
 		List<WebElement>lstsubcntrpaymnt=driver.findElements(By.xpath("//table[@id='fixTable']//tbody//tr"));
 		int cnt=lstsubcntrpaymnt.size();
 		for(int i=1;i<=cnt;i++)
 		{
 			
 				
 					WebElement actionelem=driver.findElement(By.xpath("//table[@id='fixTable']//tbody//tr["+i+"]//td[1]//span"));
 					js=new JavascriptHelper(driver);
 					js.executeScript("arguments[0].click();",actionelem);
 					Thread.sleep(2000);
 					WebElement deleteelem=driver.findElement(By.xpath("//*[@class='popover-content']//ul//li//button[text()='Delete']"));
 					js=new JavascriptHelper(driver);
 					js.executeScript("arguments[0].click();",deleteelem);
 					Thread.sleep(2000);
 					
 					alert=new AlertHelper(driver);
 					 String alerttxt=alert.getAlertText();
 					 if(alerttxt.equals("Can't delete !Reconciled Entry"))
 					 {
 						 alert.AcceptAlertIfPresent();
 						 driver.navigate().refresh();
 						 
 					 }
 					 else 
 					 {
 						 alert.AcceptAlertIfPresent();
 						Thread.sleep(2000);
 						 driver.navigate().refresh();
 						Thread.sleep(2000);
 						 i=i-1;
 						 cnt=cnt-1;
 					 }
 			
 		}}
 				catch(Exception ex)
 			 	{
 			 		logger.info("Something went wrong .deletion is not possible");
 			 	}
 	}
 	public void editsubontractorpayment()
 	{
 		subcontrpaymenttableactionmenu.click();
 		subcntracteditbutton.click();
 		
 		
 	}
 			 
 				/*catch(Exception ex)
 				{
 					for(int j=1;j<=cnt;j++)
 					{
 						boolean status=false;
 						try {
 							WebElement actionelem1=driver.findElement(By.xpath("//table[@id='fixTable']//tbody[1]//tr["+i+"]//td[15]//span"));
 							js=new JavascriptHelper(driver);
 							
 							js.scrollToElemetAndClick(actionelem1);
 							Thread.sleep(2000);
 							status=true;
 							if(status==true)
 							{
 								break;
 							}
 						}
 						catch (Exception e) {
 							WebElement actionelem2=driver.findElement(By.xpath("//table[@id='fixTable']//tbody[1]//tr["+j+"]//td[15]//span"));
 							js=new JavascriptHelper(driver);
 							js.scrollToElemetAndClick(actionelem2);
 							Thread.sleep(2000);
 							status=true;
 							if(status==true)
 							{
 								break;
 							}
 						}
 					}
 				
 				WebElement deleteelem=driver.findElement(By.xpath("//*[@class='popover-content']//ul//li//button[text()='Delete']"));
 				js=new JavascriptHelper(driver);
 				js.scrollToElemet(deleteelem);
 				Thread.sleep(2000);
 				deleteelem.click();
 				alert=new AlertHelper(driver);
 				 String alerttxt=alert.getAlertText();
 				 if(alerttxt.equals("Can't delete !Reconciled Entry"))
 				 {
 					// logger.info("cannot delete. it is reconciled entry!!");
 					// HomePage hmpge=new HomePage(driver);
 					// hmpge.clickhomebtn();
 					// hmpge.clickpendingreconciiation();
 					// hmpge.Reconciliationfilter(alerttxt, alerttxt, alerttxt);
 					 alert.AcceptAlertIfPresent();
 					 driver.navigate().refresh();
 				 }
 				 else 
 				 {
 					 alert.AcceptAlertIfPresent();
 					 driver.navigate().refresh();
 				 }
 			} 
 			}
 			else
 			{
 				int j=i-1;
 				try {
 					driver.findElement(By.xpath("//table[@id='fixTable']//tbody[1]//tr["+i+"]//td[15]//span")).click();
 				}
 				catch(Exception ex)
 				{
 					driver.findElement(By.xpath("//table[@id='fixTable']//tbody[1]//tr[1]//td[15]//span")).click();
 				}
 				/*try
 				{
 					
 						driver.findElement(By.xpath("//table[@id='fixTable']//tbody[2]//tr["+i+"]//td[15]//span")).click();
 					
 				}
 				catch(Exception ex)
 				{
 					driver.findElement(By.xpath("//table[@id='fixTable']//tbody[2]//tr[1]//td[15]//span")).click();
 				}*/
 			/*--	driver.findElement(By.xpath("//*[@class='popover-content']//ul//li//button[text()='Delete']")).click();
 				 alert=new AlertHelper(driver);
 				 String alerttxt=alert.getAlertText();
 				 if(alerttxt.equals("Can't delete !Reconciled Entry"))
 				 {
 					 logger.info("cannot delete. it is reconciled entry!!");
 					 alert.AcceptAlertIfPresent();
 					 driver.navigate().refresh();
 				 }
 				 else 
 				 {
 					 alert.AcceptAlertIfPresent();
 					 driver.navigate().refresh();
 				 }
 				
 			}
 		}
 	}*/
 	
	
public void DeleteSubcontractorPaymentsEntries()
{
	AlertHelper alert;
	try 
	{
		
		List<WebElement>lstsubcntrpaymnt=driver.findElements(By.xpath("//table[@id='fixTable']//tbody//tr"));
		int cnt=lstsubcntrpaymnt.size();
		for(int i=1;i<=lstsubcntrpaymnt.size();i++)
		{
				if(i==1||i==lstsubcntrpaymnt.size())
			{
				try {
					WebElement actionelem=driver.findElement(By.xpath("//table[@id='fixTable']//tbody//tr["+i+"]//td[15]//span"));
					js=new JavascriptHelper(driver);
					js.scrollToElemetAndClick(actionelem);
					Thread.sleep(2000);
					WebElement deleteelem=driver.findElement(By.xpath("//*[@class='popover-content']//ul//li//button[text()='Delete']"));
					js=new JavascriptHelper(driver);
					js.scrollToElemet(deleteelem);
					Thread.sleep(2000);
					deleteelem.click();
					alert=new AlertHelper(driver);
					 String alerttxt=alert.getAlertText();
					 if(alerttxt.equals("Can't delete !Reconciled Entry"))
					 {
						// logger.info("cannot delete. it is reconciled entry!!");
						// HomePage hmpge=new HomePage(driver);
						// hmpge.clickhomebtn();
						// hmpge.clickpendingreconciiation();
						// hmpge.Reconciliationfilter(alerttxt, alerttxt, alerttxt);
						 alert.AcceptAlertIfPresent();
						 driver.navigate().refresh();
						 
					 }
					 else 
					 {
						 alert.AcceptAlertIfPresent();
						 driver.navigate().refresh();
					 }
				}
				catch(Exception ex)
				{
					for(int j=1;j<=cnt;j++)
					{
						boolean status=false;
						try {
							WebElement actionelem1=driver.findElement(By.xpath("//table[@id='fixTable']//tbody[1]//tr["+i+"]//td[15]//span"));
							js=new JavascriptHelper(driver);
							
							js.scrollToElemetAndClick(actionelem1);
							Thread.sleep(2000);
							status=true;
							if(status==true)
							{
								break;
							}
						}
						catch (Exception e) {
							WebElement actionelem2=driver.findElement(By.xpath("//table[@id='fixTable']//tbody[1]//tr["+j+"]//td[15]//span"));
							js=new JavascriptHelper(driver);
							js.scrollToElemetAndClick(actionelem2);
							Thread.sleep(2000);
							status=true;
							if(status==true)
							{
								break;
							}
						}
					}
				
				WebElement deleteelem=driver.findElement(By.xpath("//*[@class='popover-content']//ul//li//button[text()='Delete']"));
				js=new JavascriptHelper(driver);
				js.scrollToElemet(deleteelem);
				Thread.sleep(2000);
				deleteelem.click();
				alert=new AlertHelper(driver);
				 String alerttxt=alert.getAlertText();
				 if(alerttxt.equals("Can't delete !Reconciled Entry"))
				 {
					// logger.info("cannot delete. it is reconciled entry!!");
					// HomePage hmpge=new HomePage(driver);
					// hmpge.clickhomebtn();
					// hmpge.clickpendingreconciiation();
					// hmpge.Reconciliationfilter(alerttxt, alerttxt, alerttxt);
					 alert.AcceptAlertIfPresent();
					 driver.navigate().refresh();
				 }
				 else 
				 {
					 alert.AcceptAlertIfPresent();
					 driver.navigate().refresh();
				 }
			} 
			}
			else
			{
				int j=i-1;
				try {
					driver.findElement(By.xpath("//table[@id='fixTable']//tbody[1]//tr["+i+"]//td[15]//span")).click();
				}
				catch(Exception ex)
				{
					driver.findElement(By.xpath("//table[@id='fixTable']//tbody[1]//tr[1]//td[15]//span")).click();
				}
				/*try
				{
					
						driver.findElement(By.xpath("//table[@id='fixTable']//tbody[2]//tr["+i+"]//td[15]//span")).click();
					
				}
				catch(Exception ex)
				{
					driver.findElement(By.xpath("//table[@id='fixTable']//tbody[2]//tr[1]//td[15]//span")).click();
				}*/
				driver.findElement(By.xpath("//*[@class='popover-content']//ul//li//button[text()='Delete']")).click();
				 alert=new AlertHelper(driver);
				 String alerttxt=alert.getAlertText();
				 if(alerttxt.equals("Can't delete !Reconciled Entry"))
				 {
					 logger.info("cannot delete. it is reconciled entry!!");
					 alert.AcceptAlertIfPresent();
					 driver.navigate().refresh();
				 }
				 else 
				 {
					 alert.AcceptAlertIfPresent();
					 driver.navigate().refresh();
				 }
				
			}
		}
	}
	catch(Exception ex)
	{
		logger.info("Something went wrong .deletion is not possible");
		}
	}

public boolean Gettotallbramntsubcntrrptnoquot( int totallbramnt) {
	 boolean status=false;
	 String quotamnt=driver.findElement(By.xpath("//body//div[@id='contenthtml']//div//div[2]//table[1]//thead[1]//tr[3]//td[2]")).getText();
	 String amnt1=quotamnt.replaceAll("[^0-9.]", "");
	 int quotamnt1=(int)Double.parseDouble(amnt1.toString());
	 if(quotamnt1==totallbramnt)
	 {
		 status=true;
	 }
	 return status;
	
}	
public void DeleteSucontractorList() throws InterruptedException
{
	List<WebElement>deletelst=driver.findElements(By.xpath("//table//tbody//tr"));
	for(int i=1;i<=deletelst.size();i++)
	{
		WebElement elem=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[7]//a[2]"));
		JavascriptHelper js=new JavascriptHelper(driver);
		js.scrollToElemet(elem);
		Thread.sleep(2000);
		elem.click();
		Thread.sleep(2000);
		AlertHelper alert=new AlertHelper(driver);
		alert.AcceptAlertIfPresent();
		Thread.sleep(3000);
		
	}
}
public void DeleteSucontractorQuotation() throws InterruptedException
{
	List<WebElement>deletelst=driver.findElements(By.xpath("//table//tbody//tr"));
	for(int i=1;i<=deletelst.size();i++)
	{
		WebElement elem=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[7]//a[2]"));
		JavascriptHelper js=new JavascriptHelper(driver);
		js.scrollToElemet(elem);
		Thread.sleep(2000);
		elem.click();
		Thread.sleep(2000);
		AlertHelper alert=new AlertHelper(driver);
		alert.AcceptAlertIfPresent();
		Thread.sleep(3000);
		
	}
}
public void ClickAddnewitembtn()
{
	//JavascriptHelper js=new JavascriptHelper(driver);
	//js.scrollIntoView(AddNewbtn);
	this.AddNewbtn.click();
}
public String Getsubcntrpaymentdate()
{
	String vendortabledate=null;
	try 
	{
		
		 vendortabledate=subcntrpaymentdate.getAttribute("value").toString();
				// .getText();
	}
	catch(Exception e)
	{
		logger.info("Payment daoes not exist, so vendor table date is not available..");
	}
    return vendortabledate;
}
public int Getsubcntrpaymentid()
{
	int subcntrpaymntid=0;
	try 
	{
		
		String subcntrpaymentidn=subcntrpaymentid.getText();
		String[] subcntrpaymntid1= subcntrpaymentidn.toString().split("[#]");
		String actsubcntrpaymntid=subcntrpaymntid1[1].toString();
		subcntrpaymntid=Integer.parseInt(actsubcntrpaymntid);
		return subcntrpaymntid;
	}
	catch(Exception e)
	{
		logger.info("----Vendor payment currently not exist!!!----");
		return subcntrpaymntid;
	}
	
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
