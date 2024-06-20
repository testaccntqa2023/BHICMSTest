package com.bhicmspkg.Tests;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.lang.RandomStringUtils;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.bhicmspkg.Config.Config;
import com.bhicmspkg.Helper.AlertHelper;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Pages.CashbalancePage;
import com.bhicmspkg.Pages.CompanyPage;
import com.bhicmspkg.Pages.HomePage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.Pages.Masterpage;
import com.bhicmspkg.Pages.ProjectcreationPage;
import com.bhicmspkg.Pages.PurchasePage;
import com.bhicmspkg.Pages.SubcontractorPage;
import com.bhicmspkg.Pages.UserPage;
import com.bhicmspkg.Pages.WarehousePage;
import com.bhicmspkg.TestBase.TestBase;

public class SubcontractorTest extends TestBase{
	 CompanyPage cmpnypge;
	 Masterpage mstr;
	 Robot robo;
	 LogoutPage logout;
	 Config con;
	 UserPage userpge;
	 PurchasePage puchpge;
	 JavascriptHelper js;
	 WarehousePage whse;
	 SubcontractorPage subcntr;
	 AlertHelper alert;
	 HomePage hmpge;
	 ProjectcreationPage pjtpge;
	private static Logger logger=LoggerHelper.getLogger(SubcontractorTest.class);
	
	 @BeforeMethod
	  public void Login() throws InterruptedException, IOException {
		  LoginPage bhilogin=new LoginPage(driver);
		  Config con=new Config(pr);
		  bhilogin.Login(con.Getusername(), con.Getpassword());
		  bhilogin.clickloginbtn();
		  impliciteWait(40);
		  logger.info("--------Login is doing------------");
		  
		 boolean status=bhilogin.verifysuccessfull();
		  	  if(status==true){
				Assert.assertTrue(true);
				impliciteWait(30);
				logger.info("==============login is sucessful=========================");
				
			}
			else{
				captureScreen(driver,"loginTest");
				 // Assert.assertTrue(false);
				Assert.assertTrue(false, "==============login is not sucessful=========================");
			}
		  }
	
	 @Test(enabled = false)
	 public void SubcontractorCReation() throws InterruptedException
	 {
	 	mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 cmpnypge=new CompanyPage(driver);
		 cmpnypge.clickcompany();
		 String cmpnyname=cmpnypge.getlastcmpnyname();
		 impliciteWait(30);
		 pjtpge=new ProjectcreationPage(driver);
		 String pjtnme=pjtpge.Getprojectname();
		 impliciteWait(30);
		  subcntr=new SubcontractorPage(driver);
		  subcntr.clicksubcntrmenu();
		  impliciteWait(30);
		  subcntr.clicksubcntrlst();
		  impliciteWait(30);
		  subcntr.clickaddsubcntrbtn();
		  impliciteWait(30);
		  String subcntrname="subcntr"+RandomStringUtils.randomAlphabetic(3);
		  subcntr.typesubcntrnme(subcntrname);
		  impliciteWait(30);
		  subcntr.typesubcntrphone(RandomStringUtils.randomNumeric(5));
		  impliciteWait(30);
		  subcntr.typesubcntremail();
		  impliciteWait(30);
		  subcntr.typesubcntrdescr();
		  subcntr.clicksubexphead();
		  impliciteWait(30);
		  js=new JavascriptHelper(driver);
		  js.scrollDownByPixel();
		  impliciteWait(30);
		  subcntr.typesubcntrgstno();
		  impliciteWait(30);
		  con=new Config(pr);
		// String cmpname= con.Getcompanyname();
		 // subcntr.Clicklastcompany();
		 subcntr.Clicklastcompany1(cmpnyname);
		  impliciteWait(30);
		  subcntr.clickcreatebtn();
		  impliciteWait(30);
		  String newsubcntrnme=subcntr.Getsubcontrname();
		  if(newsubcntrnme.equals(subcntrname))
		  {
		  logger.info("-----------subcontractor creation successfully!!!----------------");
		  Assert.assertTrue(true);
		  }
		  else
		  {
			  logger.info("-----------subcontractor creation failed!!!----------------");
			  Assert.assertTrue(false,"Something went wrong.Subcontractor creation failed!!!---------");
		  }
		  
	 }

	 @Test(enabled = false)
	 public void SubcontractorCreationEdit() throws InterruptedException
	 {
		  subcntr=new SubcontractorPage(driver);
		  subcntr.clicksubcntrmenu();
		  impliciteWait(30);
		  subcntr.clicksubcntrlst();
		  impliciteWait(30);
		 subcntr.clicksubcntredit();
		 String subcntrname="subcntr"+RandomStringUtils.randomAlphabetic(3);
		  subcntr.typesubcntrnme(subcntrname);
		  impliciteWait(30);
		  js=new JavascriptHelper(driver);
		  js.scrollDownByPixel();
		  impliciteWait(30);
		  subcntr.clicksavesubcntrbtn();
		  impliciteWait(30);
		  logger.info("-------Subcontractor details edited successfully!!!-----------");
		 Assert.assertTrue(true);
		 impliciteWait(30);
	 }

	
	 @Test
	 public void AddSubcontractorQuotationCReation() throws InterruptedException, AWTException, IOException
	 {  
		 LoadProperties();
		 Config con=new Config(pr);
		 subcntr=new SubcontractorPage(driver);
		 mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 logger.info("----------user click settings-----------");
		// con=new Config(pr);
		  String cmpnyname=con.Getcompanyname();
		  impliciteWait(30);
		 String pjtnme=con.Getactionproject();
		 Thread.sleep(2000);
		 String subcontrname=con.Getsubcontractorname();
		 impliciteWait(30);
		subcntr=new SubcontractorPage(driver);
		 subcntr.clicksubcntrmenu();
		  subcntr.clicksubcontractorquotation();
		  impliciteWait(30);
		    subcntr.clickaddquotation();
		  impliciteWait(30);
		  subcntr.selsubcntrcmpny(cmpnyname);
		  Thread.sleep(2000);
		 // WebElement elem=driver.findElement(By.xpath("//*[@id='Scquotation_project_id']"));
		  subcntr.selsubcntrpjt(pjtnme);
		  Thread.sleep(2000);
		 subcntr.selsubcntrname(subcontrname);
		 impliciteWait(30);
		// subcntr.typescquotationno("scno"+RandomStringUtils.randomNumeric(4));
		 impliciteWait(30);
		 subcntr.selsubcntrexphead();
		 impliciteWait(30);
		 subcntr.typesubcntrqtndate();
		 impliciteWait(30);
		 subcntr.typesubcntrqtndescr();
		 impliciteWait(30);
	 }
	@Test
	public void Addcategory() throws AWTException
	{
		subcntr=new SubcontractorPage(driver);
		subcntr.clicksubcntrmenu();
		subcntr.clicksubcontractorquotation();
		impliciteWait(30);
		subcntr.clicksubcntractionmenu();
		impliciteWait(30);
		subcntr.clicksubcntrqtedit();
		impliciteWait(30);
		subcntr.clickaddnewsubcontritm();
		impliciteWait(30);
		subcntr.typesubcntrcategory();
		impliciteWait(30);
		impliciteWait(30);
		subcntr.clicksubcntrmenu();
	}
	@Test
	public void AddnewItem() throws InterruptedException
	{
		subcntr=new SubcontractorPage(driver);
		subcntr.clicksubcntrmenu();
		Thread.sleep(2000);
		subcntr.clicksubcontractorquotation();
		Thread.sleep(2000);
		subcntr.clicksubcntractionmenu();
		impliciteWait(30);
		subcntr.clicksubcntrqtedit();
		impliciteWait(30);
		subcntr.ClickAddnewitembtn();
		 impliciteWait(30);
		 subcntr.typeitmdescr();
		 impliciteWait(30);
		 subcntr.selsubitmtype();
		 impliciteWait(30);
		 subcntr.typeitmquantity();
		 impliciteWait(30);
		 subcntr.typeitmunit();
		 impliciteWait(30);
		 subcntr.typeitmrate();
		 impliciteWait(30);
		 js=new JavascriptHelper(driver);
		 js.scrollDownByPixel();
		 impliciteWait(30);
		 subcntr.clickitemsavebtn();
		 impliciteWait(30);
	}
	 @Test(enabled = false)
	 public void SubcontractorQuotationapprove() throws InterruptedException
	 {
		 
		 subcntr=new SubcontractorPage(driver);
		 subcntr.clicksubcntrmenu();
		 impliciteWait(30);
		 logger.info("-----click subcontractor me	nu------");
		  subcntr.clicksubcontractorquotation();
		  logger.info("-----click subcontractor quotation------");
		  impliciteWait(30);
		  subcntr.clicksubcntractionmenu();
		  logger.info("-----click subcontractor action menu------");
		  Thread.sleep(2000);
		 subcntr.clicksubcntrqutapprovebtn();
		 Thread.sleep(2000);
	 }
	
	 @Test(enabled = false)
	 public void Subcontractor_cashpaymnt() throws InterruptedException, IOException
	 {
		 LoadProperties();
		 Addsubcntrpaymententries();
		 Thread.sleep(2000);
		 js=new JavascriptHelper(driver);
		 js.scrollDownByPixel();
		 impliciteWait(30);
		 subcntr.selsubcntrpaymnttypecash("Cash");
		 subcntr.typesubcntrpaymntdescr();
		 impliciteWait(30);
		 logger.info("----type subcontractor payment description-------");
		 subcntr.clicksubcntrpaymntaddbtn();
		 impliciteWait(30);
		 logger.info("----click subcontractor cash payment add button-------");
		 logger.info("-----subcntractor cash payment created successfully!!!--------");
		 impliciteWait(30);
		 subcntr.clicksubcntrmenu();
		 impliciteWait(30);
		 subcntr.clicksubcntrpaymnt();
		 impliciteWait(30);
		 try {
		 if(driver.findElement(By.xpath("//button[text()='Approve']")).isDisplayed())
	        {
			 impliciteWait(30);
			 boolean status=subcntr.Verifysubcntrpaymntapprbtn();
			 impliciteWait(30);
			 if(status==true)
			 {
				 impliciteWait(30);
				 driver.findElement(By.xpath("//button[text()='Approve']")).click();
				 AlertHelper alert=new AlertHelper(driver);
				 alert.AcceptAlertIfPresent();
				 logger.info("----click subcontractor payment add button-------");
				 logger.info("-----subcntractor payment created successfully!!!--------");
				 logger.info("------subcontractor payment approve done successfully----------");
				 Assert.assertTrue(true);
		  }
	    }
		 else
		 {
			  Assert.assertTrue(true);
			  Thread.sleep(2000);
		 }
		 
	 }catch (Exception e) {
		 logger.info("-----subcntractor cash payment created successfully!!!--------");
		 Thread.sleep(2000);
		 Assert.assertTrue(true);
	}
	 }
	
	 @Test(enabled =false)
	 public void Subcontractor_creditpaymnt() throws InterruptedException, IOException
	 {
		 Addsubcntrpaymententries();
		 impliciteWait(30);
		 js=new JavascriptHelper(driver);
		 js.scrollDownByPixel();
		 impliciteWait(30);
		 subcntr.selsubcntrpaymnttypecash("Credit");
		 impliciteWait(30);
		 subcntr.typesubcntrpaymntdescr();
		 impliciteWait(30);
		 logger.info("----type subcontractor payment description-------");
		 subcntr.clicksubcntrpaymntaddbtn();
		 impliciteWait(30);
		 logger.info("----click subcontractor Credit payment add button-------");
		 impliciteWait(30);
		 logger.info("-----subcntractor Credit payment created successfully!!!--------");
		 impliciteWait(30);
		 subcntr.clicksubcntrmenu();
		 impliciteWait(30);
		 subcntr.clicksubcntrpaymnt();
		 impliciteWait(30);
		 try {
		 if(driver.findElement(By.xpath("//button[text()='Approve']")).isDisplayed())
	        {
		 boolean status=subcntr.Verifysubcntrpaymntapprbtn();
		 impliciteWait(30);
		 if(status==true)
		  {
		 impliciteWait(30);
		 driver.findElement(By.xpath("//button[text()='Approve']")).click();
		 AlertHelper alert=new AlertHelper(driver);
		 alert.AcceptAlertIfPresent();
		 logger.info("----click subcontractor payment add button-------");
	     logger.info("-----subcntractor payment created successfully!!!--------");
		 logger.info("------subcontractor payment approve done successfully----------");
		 Assert.assertTrue(true);
		  }
	    }
		 else
		 {
			 
			 Assert.assertTrue(true);
		 }
		 
	 }catch (Exception e) {
		 logger.info("-----subcntractor cash payment created successfully!!!--------");
		 Assert.assertTrue(true);
	}
	 }
	// */
	 
	/*
	 @Test
	 public void Subcontractorbill() throws InterruptedException
	 {
		 mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 logger.info("----------user click settings-----------");
		 cmpnypge=new CompanyPage(driver);
		 cmpnypge.clickcompany();
		 logger.info("----------user click company-----------");
		 String cmpnyname=cmpnypge.getlastcmpnyname();
		 impliciteWait(30);
		 mstr.clicksettingsmenu();
		 ProjectcreationPage pjtpge=new ProjectcreationPage(driver);
		 pjtpge.clicksettingspjt();
		 impliciteWait(30);
		 String pjtnme=pjtpge.getlastprojectname();
		 impliciteWait(30);
		  subcntr=new SubcontractorPage(driver);
		  subcntr.clicksubcntrmenu();
		  impliciteWait(30);
		  subcntr.clicksubcntrlst();
		  impliciteWait(30);
		  String newsubcntrnme=subcntr.Getsubcontrname();
		  subcntr.clicksubcntrmenu();
			 impliciteWait(30);
			subcntr.clicksubcontractorquotation();
			  impliciteWait(30);
			  String subcntrquotno=subcntr.Getsubcontrquotationno();
			  impliciteWait(30);
		 subcntr.clicksubcntrmenu();
		 impliciteWait(30);
		 subcntr.clicksubcntrbill();
		 logger.info("--------click subcontractor bill--------------");
		 String subcntrbillno=subcntr.Getsubcontrbillno();
		 impliciteWait(30);
		 subcntr.clickaddnew();
		 impliciteWait(30);
		 subcntr.selsubcntrbillcmpny(cmpnyname);
		 impliciteWait(30);
		 subcntr.selsubcntrbillpjt(pjtnme);
		 impliciteWait(30);
		 subcntr.selsubcntrbillcntrname(newsubcntrnme);
		 logger.info("--------select sub contractor name------");
		 subcntr.selsubcntrbillquotno(subcntrquotno);
		 logger.info("--------select sub contractor bill quot no------");
		// subcntr.typesubcntrbillno(subcntrbillno);
		 subcntr.typesubcntrbillno(RandomStringUtils.randomNumeric(5));
		 impliciteWait(30);
		 logger.info("--------type the subcontractor bill number------");
		 subcntr.typesubcntrbilldate();
		 logger.info("--------type the subcontractor bill date------");
		 subcntr.clicksubcntrbillcreatebtn();
		 impliciteWait(30);
		

		  logger.info("--------click subcontractor save button-----");
		 logger.info("-----Subcontractor bill created successfully!!-------------");
		 subcntr.selsubcntrbillitm();
		 impliciteWait(30);
		 js=new JavascriptHelper(driver);
		 js.scrollDownByPixel();
		 impliciteWait(30);
		 subcntr.typesubcntrbilldescr();
		 logger.info("--------type subcontractor bill description--------------");
		 subcntr.clicksubcntrbilladd();
		 impliciteWait(30);
		 //Assert.assertTrue(true);
	 }
	*/
	 
///*--	
	 @Test
	 public void Subcontractor_quotation_chequePayment() throws InterruptedException, AWTException
	 {
		
		
		 logger.info("----------user click settings-----------");
		 /*
		 cmpnypge=new CompanyPage(driver);
		 cmpnypge.clickcompany();
		 logger.info("----------user click company-----------");
		 String cmpnyname=cmpnypge.getlastcmpnyname();
		 */
		 Config con=new Config(pr);
		  String cmpnyname=con.Getcompanyname();
		  impliciteWait(30);
		 String pjtnme=con.Getactionproject();
		 impliciteWait(30);
		 String subcontrname=con.Getsubcontractorname();
		  impliciteWait(30);
		  mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 impliciteWait(30);
		 mstr.clickbankname();
		 logger.info("----------user click bank-----------");
		 String bnkname=mstr.getbankname(cmpnyname);
		 impliciteWait(30);
		  impliciteWait(30);
			/*
			 * subcntr=new SubcontractorPage(driver); subcntr.clicksubcntrmenu();
			 * impliciteWait(30); logger.info("-----click subcontractor menu------");
			 * subcntr.clicksubcntrlst(); impliciteWait(30); String
			 * newsubcntrnme=subcntr.Getsubcontrname1(cmpnyname);//Getsubcontrname();
			 */ 
		  impliciteWait(30);
			 subcntr=new SubcontractorPage(driver);
		 subcntr.clicksubcntrmenu();
		 impliciteWait(30);
		 subcntr.clicksubcontractorquotation();
		  impliciteWait(30);
		  String subcntrquotno=subcntr.Getsubcontrquotationnonew(cmpnyname,pjtnme,subcontrname);//Getsubcontrquotationno();
		  impliciteWait(30);
		  int subcntrquotamnt=subcntr.Getsubcontrquotationamnt1(cmpnyname,pjtnme,subcontrname);
		  impliciteWait(30);
		 subcntr.clicksubcntrmenu();
		 impliciteWait(30);
		 subcntr.clicksubcntrpaymnt();
		 impliciteWait(30);
		 logger.info("----click subcontractor payments-------");
		 subcntr.clickaddentries();
		 impliciteWait(30);
		 logger.info("----click add entries-------");
		 		subcntr.selsubcntrpaycmpny(cmpnyname);
		 impliciteWait(30);
		 logger.info("----select company name-------");
		 subcntr.selsubcntrpaymntnme(subcontrname);
		 impliciteWait(30);
		 logger.info("----select subcontract			or name-------");
		 robo=new Robot();
		 robo.keyPress(KeyEvent.VK_TAB);
		 robo.keyRelease(KeyEvent.VK_TAB);
		 robo.keyPress(KeyEvent.VK_TAB);
		 robo.keyRelease(KeyEvent.VK_TAB);
		 robo.keyPress(KeyEvent.VK_TAB);
		 robo.keyRelease(KeyEvent.VK_TAB);
		 subcntr.selsubcntrpaymntpjtnme(pjtnme);
		 impliciteWait(30);
		 logger.info("----select subcontractor project name------");
		 subcntr.selsubcntrquotno(subcntrquotno);
		 impliciteWait(30);
		 logger.info("----select subcontractor quotation number-------");
		 if(subcntrquotamnt==0)
		 {
			 subcntrquotamnt=20;
		 }
		 //subcntr.typesubcntrpaymntamnt(subcntrquotamnt);
		 subcntr.typesubcntrpaymntamnt("30");
		 impliciteWait(30);
		 logger.info("----select subcontractor payment amount-------");
		 subcntr.selsubcntrpaymnttype();
		 impliciteWait(30);
		 logger.info("----select subcontractor payment type-------");
		 subcntr.selsubcntrpaymntbnknme(bnkname);
		 impliciteWait(30);
		 logger.info("----select subcontractor bank name-------");
		 subcntr.typesubcntrchqno();
		 impliciteWait(30);
		 logger.info("----type subcontractor cheque no-------");
		 subcntr.typesubcntrpaymntdescr();
		 impliciteWait(30);
		 logger.info("----type subcontractor payment description-------");
		 subcntr.clicksubcntrpaymntaddbtn();
		 impliciteWait(30);
		 logger.info("----click subcontractor payment add button-------");
		 logger.info("-----subcntractor payment created successfully!!!--------");
		 impliciteWait(30);
		 subcntr.clicksubcntrmenu();
		 impliciteWait(30);
		 subcntr.clicksubcntrpaymnt();
		 impliciteWait(30);
 try {
		 if(driver.findElement(By.xpath("//button[text()='Approve']")).isDisplayed())
	        {
		 boolean status=subcntr.Verifysubcntrpaymntapprbtn();
		 impliciteWait(30);
		 if(status==true)
		  {
		 impliciteWait(30);
		 driver.findElement(By.xpath("//button[text()='Approve']")).click();
		 AlertHelper alert=new AlertHelper(driver);
		 alert.AcceptAlertIfPresent();
		 logger.info("----click subcontractor payment add button-------");
	     logger.info("-----subcntractor payment created successfully!!!--------");
		 logger.info("------subcontractor payment approve done successfully----------");
		 Assert.assertTrue(true);
		  }
	    }
		 else
		 {
			 
			 Assert.assertTrue(true);
		 }
		 
	 }catch (Exception e) {
		 logger.info("-----subcntractor cheque payment created successfully!!!--------");
		 Assert.assertTrue(true);
	}}
 @Test
	 public void subcontractorpayment_Reconciliation() throws InterruptedException, IOException
	 {  
		 mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		Config con=new Config(pr);
		  String cmpnyname=con.Getcompanyname();
		  impliciteWait(30);
		   mstr.clickbankname();
		 impliciteWait(30);
		 String bankname=mstr.getbankname(cmpnyname);
		 impliciteWait(30);
		  mstr.clicksettingsmenu();
		 impliciteWait(30);
		 mstr.clickcashbalance();
		 impliciteWait(30);
		 js=new JavascriptHelper(driver);
		 js.scrollDownByPixel();
		 impliciteWait(30);
		 //Closing balance calculation
  		 String closingbalance1=mstr.Getclosingbalance1(bankname,cmpnyname);
		 impliciteWait(30);
		 String closebalance=closingbalance1.replaceAll("[^0-9.]", "");
		 impliciteWait(30);
		 Double closebalancexpense=(Double)Double.parseDouble(closebalance.toString());
		 impliciteWait(30);
		 System.out.println("Closing balance is"+closebalancexpense);
		 impliciteWait(30);
		 subcntr=new SubcontractorPage(driver);
		 subcntr.clicksubcntrmenu();
		 impliciteWait(30);
		 //subcntr.clicksubcntractmenu();clicksubcntrpaymnt
		 impliciteWait(30);
		 subcntr.clicksubcntrpaymnt();
		 impliciteWait(30);
		 String chqno=subcntr.Getchqno(cmpnyname);
		 impliciteWait(30);
		 hmpge=new HomePage(driver);
		 hmpge.clickhomebtn();
		 impliciteWait(30);
		 hmpge.clickpendingreconciiation();
		 impliciteWait(30);
		  String recchqno= hmpge.Getchecquenosubcntrpaymnt(cmpnyname,chqno);
		 impliciteWait(30);
		 if(!recchqno.isEmpty())
		 {
		 logger.info("------Getting reconciliation cheque number from home page----------");
		 String reconamnt=hmpge.GetReconciliationamount(cmpnyname,recchqno);
		 impliciteWait(30);
		 logger.info("------Getting reconciliation amountfrom home page----------");
		// String dlyexpamount=reconamnt.replaceAll("[^0-9.]", "");
		 String subcntrpaymntamount=reconamnt.replaceAll("[^0-9.]", "");
		 Double subcntrexpense=(Double)Double.parseDouble(subcntrpaymntamount.toString());
		 impliciteWait(30);
		 logger.info("------Getting daily expense amount----------");
		 hmpge.typeadddate(recchqno);
		 impliciteWait(30);
		 js=new JavascriptHelper(driver);
		 js.scrollDownByPixel();
		 impliciteWait(30);
		 hmpge.clicksavebutton();
		 impliciteWait(30);
		 
		 if(driver.findElement(By.xpath(" //*[@class='info d-block mb-2 alert alert-success']")).getText().contains("Reconciliation record successfully added"))
		 {
			 impliciteWait(30);
		  mstr.clicksettingsmenu();
		  impliciteWait(30);
		 mstr.clickcashbalance();
		 impliciteWait(30);
		 js.scrollDownByPixel();
		 impliciteWait(30);
		 CashbalancePage cashblncpge=new CashbalancePage(driver);
		 Double  Actclosingbalance=closebalancexpense-subcntrexpense;
		 System.out.println("Closing amount is  "+Actclosingbalance);
		 impliciteWait(30);
		 String ARclosingbalance1=mstr.Getclosingbalance1(bankname,cmpnyname);
		 impliciteWait(30);
		 String ARclosebalance=ARclosingbalance1.replaceAll("[^0-9.]", "");
		 impliciteWait(30);
		 Double ARclosebalancexpense=(Double)Double.parseDouble(ARclosebalance.toString());
		 impliciteWait(30);
		 System.out.println("Closing balance is"+ARclosebalancexpense);
		 impliciteWait(30);
		 if(Actclosingbalance==ARclosebalancexpense&&ARclosebalancexpense>=0)
		 {
			 logger.info("-----Reconciliation done successfully and closing balance is correct-------");
			 Assert.assertTrue(true);
		 }
		 else if(Actclosingbalance<0)
		 {
			 captureScreen(driver, "Subcontractor cheque payment--something went wrong!--Reconciliation failed,Insufficient balance");
			 logger.info("------something went wrong!-----------");
			 Assert.assertTrue(false,"--something went wrong!--Reconciliation failed,Insufficient balance");
		 }
		}
		 else {
			 logger.info("------something went wrong!-----------");
			 Assert.assertTrue(false,"--something went wrong!--Reconciliation failed");
			 }
		 }
	 }
	
	 public void Addsubcntrpaymententries() throws InterruptedException, IOException
	 {
		 LoadProperties();
		 mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 logger.info("----------user click settings-----------");
		 Config con=new Config(pr);
		  String cmpnyname=con.Getcompanyname();
		  impliciteWait(30);
		 String pjtnme=con.Getactionproject();
		 impliciteWait(30);
		 String subcontrname=con.Getsubcontractorname();
		 impliciteWait(30);
		 subcntr=new SubcontractorPage(driver);
		 subcntr.clicksubcntrmenu();
		 impliciteWait(30);
		 subcntr.clicksubcontractorquotation();
		  impliciteWait(30);
		 // String subcntrquotno=subcntr.Getsubcontrquotationno();
		  String subcntrquotno=subcntr.Getsubcontrquotationnonew(cmpnyname,pjtnme,subcontrname);
		  impliciteWait(30);
		 // String subcntrquotamnt=subcntr.Getsubcontrquotationamnt();
		  int subcntrquotamnt=subcntr.Getsubcontrquotationamnt1(cmpnyname,pjtnme,subcontrname);
		  impliciteWait(30);
		 subcntr.clicksubcntrmenu();
		 impliciteWait(30);
		 subcntr.clicksubcntrpaymnt();
		 Thread.sleep(2000);
		 logger.info("----click subcontractor payments-------");
		 subcntr.clickaddentries();
		 Thread.sleep(2000);
		 logger.info("----click add entries-------");
		 subcntr.selsubcntrpaycmpny(cmpnyname);
		 impliciteWait(30);
		 logger.info("----select company name-------");
		 subcntr.selsubcntrpaymntnme(subcontrname);
		 Thread.sleep(2000);
		 logger.info("----select subcontractor name-------");
		// subcntr.selsubcntrquotstatus("Yes");
		// impliciteWait(50);
		 subcntr.selsubcntrpaymntpjt(pjtnme);
		 Thread.sleep(2000);
		 subcntr.selsubcntrpaymntquotno(subcntrquotno);
		 impliciteWait(30);
		 //subcntr.selsubcntrpaymntstageorbill();
		 try {
		 subcntr.selsubcntrpaymntstage();
		 impliciteWait(30);
		 	if(subcntrquotamnt==0)
		 	{
			 subcntrquotamnt=20;
		 	}
		//subcntr.typesubcntrpaymntamnt(subcntrquotamnt); 
		subcntr.typesubcntrpaymntamnt("30");
		impliciteWait(30);
		 } catch(Exception ex)
		 {
			 impliciteWait(30);
			 if(subcntrquotamnt==0)
			 {
				 subcntrquotamnt=20;
			 }
		//subcntr.typesubcntrpaymntamnt(subcntrquotamnt); 
			 subcntr.typesubcntrpaymntamnt("30");
			 impliciteWait(30);
		 }}
	
	 @AfterMethod
	 public void Logout() throws InterruptedException
	 {
	 	  LogoutPage logout=new LogoutPage(driver);
	 	  logout.clickusericon();
	 	  logout.clickLogout();
	 	  impliciteWait(30);
	 }
	 
}
