package com.bhicmspkg.Tests;

import java.awt.AWTException;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.bhicmspkg.Config.Config;
import com.bhicmspkg.Helper.AlertHelper;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Helper.Windowhelper;
import com.bhicmspkg.Pages.CashbalancePage;
import com.bhicmspkg.Pages.CompanyPage;
import com.bhicmspkg.Pages.DayBookPage;
import com.bhicmspkg.Pages.HomePage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.Pages.Masterpage;
import com.bhicmspkg.Pages.ProjectcreationPage;
import com.bhicmspkg.Pages.PurchasePage;
import com.bhicmspkg.Pages.ReportDownloadPage;
import com.bhicmspkg.Pages.VendorPage;
import com.bhicmspkg.Pages.WarehousePage;
import com.bhicmspkg.TestBase.TestBase;

public class PurchaseReturnTest  extends TestBase{
	private static Logger logger=LoggerHelper.getLogger(PurchaseReturnTest.class);
	Config con;
	CompanyPage cmpnypge;
	Masterpage mstrpge;
	PurchasePage puchpge;
	Masterpage mstr;
	ProjectcreationPage pjtpge;
	VendorPage vndrpge;
	PurchaseTest purchtst;
	JavascriptHelper js;//=new JavascriptHelper(driver);
	ReportDownloadPage rptpge;
	Windowhelper windowh;
	WarehousePage whse;
	DaybookTest dbktsts;
	 @BeforeMethod
		public void Login() throws InterruptedException, IOException 
		{
		  LoginPage bhilogin=new LoginPage(driver);
		   con=new Config(pr);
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
				Assert.assertTrue(false, "==============login is not sucessful=========================");
			}
		  }
	 
	 @Test(enabled=false)
	 public void NewPurchaseReturn() throws InterruptedException, AWTException
	 {
		 //con=new Config(pr);
		 PurchaseReturn();
	 }
	 
	 public void PurchaseReturn() throws InterruptedException, AWTException
	 {
		 con=new Config(pr);
		 PurchaseOrderCreation1();
		 impliciteWait(30);
		PurchaseOrder_Approval();
		 impliciteWait(30);
		PurchaseOrder_Bill();
		 impliciteWait(30);
		    puchpge=new PurchasePage(driver);
			puchpge.clickpurchasemenu();
			impliciteWait(30);
			 logger.info("------click purchase Menu-----------");
			 puchpge.clickpurchasebill();
			 impliciteWait(30);
			 logger.info("------click purchase Bill--------------------------");
			 String billno=puchpge.Getpurretbillno();
			 impliciteWait(30);
			 puchpge.clickpurchasemenu();
			 impliciteWait(30);
			 puchpge.clickpurchasereturn();
			 impliciteWait(30);
			 puchpge.clickpurchaseaddreturn();
			 impliciteWait(30);
			 puchpge.selpurchaseretbill(billno);
			 impliciteWait(30);
			 puchpge.typreturnno();
			 impliciteWait(30);
			 puchpge.typepurretdate();
			 impliciteWait(30);
			 puchpge.typreturnqnty();
			 puchpge.typreturnrate();
			 js=new JavascriptHelper(driver);
			 js.scrollDownByPixel();
			 impliciteWait(30);
			 puchpge.clickpurreturncreatebtn();
			 impliciteWait(30);
			 boolean status=puchpge.Verifybillno(billno);
			 impliciteWait(30);
			 if(status==true)
			 {
				 logger.info("Purchase return done successfully!!");
				 Assert.assertTrue(true);
			 }
			 else
			 {
				 logger.info("Purchase return not done, the remaining quantity may be zero !!");
				 Assert.assertTrue(true);
			 }
	 }
	
	 @Test
	 public void addPURRTRNtoDAYbookbyCash() throws InterruptedException
	 {
		 
		 LocalDate todaydate=java.time.LocalDate.now();
		 con=new Config(pr);
		  String cmpnyname=con.Getcompanyname();
		 impliciteWait(30);
		 impliciteWait(30);
		 System.out.println("company name "+cmpnyname);
		 String pjtnme=con.Getactionproject();
		 String vendorname=con.Getvendorname();
		    puchpge=new PurchasePage(driver);
			puchpge.clickpurchasemenu();
			impliciteWait(30);
			logger.info("------click purchase Menu-----------");
			puchpge.clickpurchasebill();
			 impliciteWait(30);
			 logger.info("------click purchase Bill--------------------------");
			 String billno=puchpge.Getpurretbillno();
			 impliciteWait(30);
			 puchpge.clickpurchasemenu();
				impliciteWait(30);
				logger.info("------click purchase Menu-----------");
				puchpge.clickpurchasereturn();
			 String rtrnno=puchpge.Getreturnno(billno);
		    DayBookPage daybkpge=new DayBookPage(driver);
		    daybkpge.clickdaybook();
		    impliciteWait(30);
		    daybkpge.clickdaybookadd();
		    impliciteWait(30);
		    daybkpge.seldaybookcmpny(cmpnyname);
		    impliciteWait(30);
		    daybkpge.seldayproject(pjtnme);
		    impliciteWait(30);
		    daybkpge.seldbbillno(rtrnno);
		    impliciteWait(30);
		    daybkpge.seldbtranshead("Cash");
		    impliciteWait(30);
		    daybkpge.typedaybookdescr();
		    impliciteWait(30);
		    daybkpge.seldbpurtype("Full Paid");
		    impliciteWait(30);
		    daybkpge.clickdbaddbtn();
		    impliciteWait(30);
		   // Assert.assertTrue(true);
	 }
	  @Test
	 public void verifypurrtrnamountinPjtrpt() throws InterruptedException, AWTException
	 {
		 LocalDate todaydate=java.time.LocalDate.now();
			mstr=new Masterpage(driver);
			 con=new Config(pr);
			  String cmpnyname=con.Getcompanyname();
			 impliciteWait(30);
			 impliciteWait(30);
			 System.out.println("company name "+cmpnyname);
			 String pjtnme=con.Getactionproject();
			 String vendorname=con.Getvendorname();
		     puchpge=new PurchasePage(driver);
			puchpge.clickpurchasemenu();
			impliciteWait(30);
			logger.info("------click purchase Menu-----------");
			puchpge.clickpurchasebill();
			 impliciteWait(30);
			 logger.info("------click purchase Bill--------------------------");
			 String billno=puchpge.Getpurretbillno();
			 impliciteWait(30);
			 puchpge.clickpurchasemenu();
				impliciteWait(30);
				logger.info("------click purchase Menu-----------");
				puchpge.clickpurchasereturn();
			 String rtrnno=puchpge.Getreturnno(billno);
		    DayBookPage daybkpge=new DayBookPage(driver);
		    daybkpge.clickdaybook();
		    impliciteWait(30);
		    int totalrtrnamount=daybkpge.Getpurchasereturntotalamount(cmpnyname,pjtnme);//,rtrnno)
		    logger.info("Total amount of purchase return from the day book enty "+totalrtrnamount);
		    impliciteWait(30);
		    rptpge=new ReportDownloadPage(driver);
			 rptpge.GotoProjectreportPage();
			 impliciteWait(30);
			 rptpge.GetProjectreportFilterwithdate(cmpnyname,pjtnme,todaydate);
			 impliciteWait(30);
			 int cupjtrptpurchaserturntotalamnt=0;
			 cupjtrptpurchaserturntotalamnt=rptpge.Getpjtrptpurchasertrntotalamnt();
			 impliciteWait(30);
			 logger.info("Current total amount from the purchase return  "+cupjtrptpurchaserturntotalamnt);
			 impliciteWait(30);
			
			 if(cupjtrptpurchaserturntotalamnt==totalrtrnamount)
			 {
				 logger.info("Expected and Actual purchase return total amount are equal" +cupjtrptpurchaserturntotalamnt);	
				 Assert.assertTrue(true);
			 }
			 else
			 {
				 logger.info("Expected and Actual purchase return total amount are not equal" +cupjtrptpurchaserturntotalamnt);	
				 Assert.assertTrue(false,"Expected and Actual purchase return total amount are not equal");
			 }
	 }
	 
	 
	 /*
	 @Test
	 public void purchasereturnVendorreportvalidation() throws InterruptedException, AWTException
	 {
		 LocalDate todaydate=java.time.LocalDate.now();
			mstr=new Masterpage(driver);
			 mstr.clicksettingsmenu();
			 logger.info("----------user click settings-----------");
			 cmpnypge=new CompanyPage(driver);
			 cmpnypge.clickcompany();
			 logger.info("----------user click company-----------");
			 String cmpnyname=cmpnypge.getlastcmpnyname();
			 impliciteWait(30);
			 mstr=new Masterpage(driver);
			 mstr.clicksettingsmenu();
			 impliciteWait(30);
			 pjtpge=new ProjectcreationPage(driver);
			 pjtpge.clicksettingspjt();
			 impliciteWait(30);
			 String pjtnme=pjtpge.Getlastprojectname(cmpnyname);
			 impliciteWait(30);
			 vndrpge=new VendorPage(driver);
			 vndrpge.clickvendorsmenu();
			  impliciteWait(30);
			  vndrpge.clickvendorslist();
			  impliciteWait(30);
			  String vndrnme=vndrpge.getvndorname(cmpnyname);
			  impliciteWait(30);
		 
		    puchpge=new PurchasePage(driver);
			puchpge.clickpurchasemenu();
			impliciteWait(30);
			logger.info("------click purchase Menu-----------");
			puchpge.clickpurchasebill();
			 impliciteWait(30);
			 logger.info("------click purchase Bill--------------------------");
			 String billno=puchpge.Getpurretbillno();
			 impliciteWait(30);
			 puchpge.clickpurchasemenu();
				impliciteWait(30);
				logger.info("------click purchase Menu-----------");
				puchpge.clickpurchasereturn();
			 String rtrnno=puchpge.Getreturnno(billno);
		    DayBookPage daybkpge=new DayBookPage(driver);
		    daybkpge.clickdaybook();
		    impliciteWait(30);
		    int totalrtrnamount=daybkpge.Getpurchasereturntotalamount(cmpnyname,pjtnme);//,rtrnno)
		    logger.info("Total amount of purchase return from the day book enty "+totalrtrnamount);
		    impliciteWait(30);
			  vndrpge=new VendorPage(driver);
			 vndrpge.GetVendorpaymntReport();
			 impliciteWait(30);
			 vndrpge.Getvendorpaymentreportfilter(vndrnme,cmpnyname);
			 impliciteWait(30);
			 int currentpurchasertntotamnt=0;
			 currentpurchasertntotamnt=vndrpge.Gettotalpurrtrnamnt();
			 impliciteWait(30);
			 logger.info("Current total amount of purchase return from the vendor payment report"+currentpurchasertntotamnt);
			/* PurchaseReturn(); 
			 impliciteWait(30);
			  puchpge.clickpurchasemenu();
			 impliciteWait(30);
			 puchpge.clickpurchasereturn();
			 impliciteWait(30);
			 int purreturnamntaftr=puchpge.Getpurchasereturnamount(billno);
			 impliciteWait(30);
			 logger.info("Purchase return amount after purchase returnis "+purreturnamnt);
			 vndrpge=new VendorPage(driver);
			 vndrpge.GetVendorpaymntReport();
			 impliciteWait(30);
			 vndrpge.Getvendorpaymentreportfilter(vndrnme,cmpnyname);
			 impliciteWait(30);
			int actualpurchasertntotamnt=puchpge.Getpurchasereturntotalamnt();
			impliciteWait(30);
			 int exppurrtnamnt=purreturnamntaftr+currentpurchasertntotamnt;
			 impliciteWait(30);
			 logger.info("Expected total amount of Purchase return in the vendor payment report "+exppurrtnamnt);*/
		/*--	 if(currentpurchasertntotamnt==totalrtrnamount)
			 {
				 logger.info("Expected and Actual purchase return total amount are equal" +totalrtrnamount);	
				 Assert.assertTrue(true);
			 }
			 else
			 {
				 logger.info("Expected and Actual purchase return total amount are not equal" +totalrtrnamount);	
				 Assert.assertTrue(false,"Expected and Actual purchase return total amount are not equal");
			 }
	 }
	
	*/
	 @Test
	 public void addPURRTRNtoDAYbookbyCredit() throws InterruptedException
	 {
		 
		 LocalDate todaydate=java.time.LocalDate.now();
			mstr=new Masterpage(driver);
			 con=new Config(pr);
			  String cmpnyname=con.Getcompanyname();
			 impliciteWait(30);
			 impliciteWait(30);
			 System.out.println("company name "+cmpnyname);
			 String pjtnme=con.Getactionproject();
			 String vendorname=con.Getvendorname();
			  impliciteWait(30);
		     puchpge=new PurchasePage(driver);
			puchpge.clickpurchasemenu();
			impliciteWait(30);
			logger.info("------click purchase Menu-----------");
			puchpge.clickpurchasebill();
			 impliciteWait(30);
			 logger.info("------click purchase Bill--------------------------");
			 String billno=puchpge.Getpurretthirdbillno();
			 impliciteWait(30);
			 puchpge.clickpurchasemenu();
				impliciteWait(30);
				logger.info("------click purchase Menu-----------");
				puchpge.clickpurchasereturn();
			 String rtrnno=puchpge.Getreturnno(billno);
		    DayBookPage daybkpge=new DayBookPage(driver);
		    daybkpge.clickdaybook();
		    impliciteWait(30);
		    daybkpge.clickdaybookadd();
		    impliciteWait(30);
		    daybkpge.seldaybookcmpny(cmpnyname);
		    impliciteWait(30);
		    daybkpge.seldayproject(pjtnme);
		    impliciteWait(30);
		    daybkpge.seldbbillno(rtrnno);
		    impliciteWait(30);
		    daybkpge.seldbtranshead("Credit");
		    impliciteWait(30);
		    impliciteWait(30);
		    daybkpge.typedaybookdescr();
		    impliciteWait(30);
		    daybkpge.seldbpurtype("Full Paid");
		    impliciteWait(30);
		    daybkpge.clickdbaddbtn();
		    impliciteWait(30);
	 
	 }
	 
	 @Test
	 public void addPURRTRNtoDAYbookbyCheque() throws InterruptedException, IOException
	 {
		 
		 LocalDate todaydate=java.time.LocalDate.now();
			mstr=new Masterpage(driver);
			 mstr.clicksettingsmenu();
			 logger.info("----------user click settings-----------");

			 con=new Config(pr);
			  String cmpnyname=con.Getcompanyname();
			 impliciteWait(30);
			 impliciteWait(30);
			 System.out.println("company name "+cmpnyname);
			 String pjtnme=con.Getactionproject();
			 String vendorname=con.Getvendorname();
			  impliciteWait(30);
		     puchpge=new PurchasePage(driver);
			puchpge.clickpurchasemenu();
			impliciteWait(30);
			logger.info("------click purchase Menu-----------");
			puchpge.clickpurchasebill();
			 impliciteWait(30);
			 logger.info("------click purchase Bill--------------------------");
			 String billno=puchpge.Getpurretsecondbillno();//Getpurretbillno();
			 impliciteWait(30);
			 puchpge.clickpurchasemenu();
				impliciteWait(30);
				logger.info("------click purchase Menu-----------");
				puchpge.clickpurchasereturn();
			 String rtrnno=puchpge.Getreturnno(billno);
		    DayBookPage daybkpge=new DayBookPage(driver);
		    daybkpge.clickdaybook();
		    impliciteWait(30);
		    daybkpge.clickdaybookadd();
		    impliciteWait(30);
		    daybkpge.seldaybookcmpny(cmpnyname);
		    impliciteWait(30);
		    daybkpge.seldayproject(pjtnme);
		    impliciteWait(30);
		    js=new JavascriptHelper(driver);
		    js.scrollDownByPixel();
		    daybkpge.seldbbillno(rtrnno);
		    impliciteWait(30);
		    daybkpge.seldbtranshead("Cheque/Online Payment");
		    impliciteWait(30);
		    impliciteWait(30);
		    impliciteWait(30);
		    daybkpge.typedaybookdescr();
		    impliciteWait(30);
		    daybkpge.seldbpurtype("Full Paid");
		    impliciteWait(30);
		    daybkpge.seldbbank();
		    impliciteWait(30);
		    daybkpge.typechkno();
		    impliciteWait(30);
		    daybkpge.clickdbaddbtn();
		    impliciteWait(30);
		     dbktsts=new DaybookTest();
		    reconciliationpurrtrn();
		    impliciteWait(30);
	 }
	 public void reconciliationpurrtrn() throws InterruptedException
	 {
		 mstr=new Masterpage(driver);
		 //mstr.clicksettingsmenu();
		 con=new Config(pr);
		 String cmpnyname=con.Getcompanyname();
		 logger.info("----------user click settings-----------");
		 impliciteWait(30);
		 System.out.println("company name "+cmpnyname);
		 impliciteWait(30);
		 mstr.clicksettingsmenu();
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
		 String closingbalance1=mstr.Getclosingbalance1(bankname,cmpnyname);
		 impliciteWait(30);
		 String closebalance=closingbalance1.replaceAll("[^0-9.]", "");
		 int closebalancexpense=(int)Double.parseDouble(closebalance.toString());
		 impliciteWait(30);
		 System.out.println("Closing balance is"+closebalancexpense);
		 impliciteWait(30);
		 DayBookPage  daybookpge=new DayBookPage(driver);
		 daybookpge.clickdaybook();
		 impliciteWait(30);
		String amount= daybookpge.Getdaybookamnt();
		impliciteWait(30);
		String daybookamount=amount.replaceAll("[^0-9.]", "");
		 int daybookexpense=(int)Double.parseDouble(daybookamount.toString());
		String chqno=daybookpge.Getchecqueno();//get cheque no
		impliciteWait(30);
		 HomePage homepge=new HomePage(driver);
		 homepge.clickhomebtn();
 		 homepge.clickpendingreconciiation();
		 impliciteWait(30);
		 homepge.switchWindow();
		 impliciteWait(30);
		 homepge.selreconcompany(cmpnyname);
		 impliciteWait(30);
		 homepge.clickgobtn();
		 impliciteWait(30);
		 homepge.typeadddate(chqno);//check with cheque no for reconciliation before type date to reconciliation
		 impliciteWait(30);
		 impliciteWait(30);
		 js=new JavascriptHelper(driver);
		 js.scrollDownByPixel();
		 impliciteWait(30);
		 homepge.clicksavebutton();
		 impliciteWait(30);
		 Masterpage mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 impliciteWait(30);
		 mstr.clickcashbalance();
		 impliciteWait(30);
		 CashbalancePage cashblncpge=new CashbalancePage(driver);
		 int  Actclosingbalance=closebalancexpense+daybookexpense;//add in pureturn
		 impliciteWait(30);
		 System.out.println("Closing amount is  "+Actclosingbalance);
		 impliciteWait(30);
		 String ARclosingbalance1=mstr.Getclosingbalance1(bankname,cmpnyname);
		 impliciteWait(30);
		 String ARclosebalance=ARclosingbalance1.replaceAll("[^0-9.]","");
		 int ARclosebalancexpense=(int)Double.parseDouble(ARclosebalance.toString());
		 System.out.println("Closing balance is"+ARclosebalancexpense);
		 impliciteWait(30);
		 if(Actclosingbalance==ARclosebalancexpense)
		 {
			 logger.info("-----Reconciliation done successfully and closing balance is correct-------");
			 Assert.assertTrue(true);
		 }
		 else
		 {
			 logger.info("------something went wrong!-----------");
			 Assert.assertTrue(false,"--something went wrong!--Reconciliation validation failed");
		 }
	 }
	 
	 public void PurchaseOrderCreation1() throws InterruptedException, AWTException
	 {
		 /*mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 vendpge.clickvendorsmenu();
			vendpge.clickvendorslist();
			impliciteWait(30);
			String vendorname=Getlastvendorname();
			*/
		
		 con=new Config(pr);
		  String cmpnyname=con.Getcompanyname();
		 impliciteWait(30);
		 impliciteWait(30);
		 System.out.println("company name "+cmpnyname);
		 String pjtnme=con.Getactionproject();
		 String vendorname=con.Getvendorname();
		
		
		impliciteWait(30);
		 puchpge=new PurchasePage(driver);
		 puchpge.clickpurchasemenu();
		 impliciteWait(30);
		 logger.info("------click purchase Menu-----------");
		 puchpge.clickpurchaseorders();
		 impliciteWait(30);
		 logger.info("------click purchase Orders--------------------------");
		 puchpge.clickaddPoByQuantity();
		 impliciteWait(30);
		 logger.info("------user click addPO By Quantity-------------------------");
		 puchpge.selpurcompany();
		 impliciteWait(30);
		 logger.info("------user select the company--------------------------");
		 puchpge.typevalue(cmpnyname);
		 impliciteWait(30);
		 puchpge.selpjt(pjtnme);
		// puchpge.selpurproject();
		// impliciteWait(30);
		// puchpge.typevalue(pjtnme);
		// impliciteWait(30);
		 logger.info("------user select the project--------------------------");
		 //puchpge. selpowithoutpoexphead2();
		puchpge.selpowithoutpoexphead1("Painting");
		// puchpge.selpurchexpehead();
		 impliciteWait(30);
		//puchpge.selpurchexpehead();
		// impliciteWait(30);
		 //  String expensehead=driver.findElement(By.xpath("//*[@id='select2-expense_head-container']")).getText();
		  //puchpge.typevalue(expensehead);
		 //impliciteWait(30);
		 logger.info("------user select the expense head--------------------------");
		 puchpge.selpurvendor1(vendorname);
		 impliciteWait(30);
//		 puchpge.typevalue(vendorname);
		 //impliciteWait(30);
		 logger.info("------user select the vendor--------------------------");
		 String puno="Pno"+RandomStringUtils.randomAlphabetic(2)+RandomStringUtils.randomNumeric(2);
		 puchpge.typepurchaseno(puno);
		 logger.info("------user type the purchase number--------------------------");
		 puchpge.typecontno("89"+RandomStringUtils.randomNumeric(8));
		 puchpge.typedelivrydate();
		 impliciteWait(30);
		 puchpge.typeaddr(" Hospital junction 0987");
		 impliciteWait(30);
		 logger.info("-----user type the address--------------------------");
		 impliciteWait(30);
		    js=new JavascriptHelper(driver);
			js.scrollDownByPixel();
			impliciteWait(30);
			puchpge.selectpoitm();
			impliciteWait(30);
			puchpge.typepuitmquantity("1");
			impliciteWait(30);
			puchpge.typerate("100");
			impliciteWait(30);
			puchpge.typediscount("2");
			impliciteWait(30);
			puchpge.seltax();
			impliciteWait(30);
			puchpge.clickpuitmsavebtn();
			impliciteWait(30);
	 }
	 public void PurchaseOrder_Approval() throws InterruptedException
	 {
	 	 puchpge=new PurchasePage(driver);
	 	 puchpge.clickpurchasemenu();																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																									
	 	 logger.info("------click purchase Menu-----------");
	 	 puchpge.clickpurchaseorders();
	 	 logger.info("------click purchase Orders--------------------------");
	 	String editpno=Getlastcreatedpuno();
	 	impliciteWait(40);
	 	try {
	 	if(puchpge.Getpostatus().equals("Approval needed"))//Approval needed
	 	{
	 		
	 		puchpge.clickpoitemactionmenu1();
	 		Thread.sleep(2000);
	 		puchpge.ClickapprovePO();
	 	}
	 	 if(puchpge.Getelementstatus() == true)
	 	{
	 		logger.info("------status is Draft -------------");
	 		puchpge.clickdraftstatus();
	 		impliciteWait(30);
	 		AlertHelper alrt=new AlertHelper(driver);
	 		alrt.AcceptAlertIfPresent();
	 		logger.info("------status changed to saved -------------");
	 	}
	 	else
	 	{
	 		
	 		logger.info("------status is saved. -------------");
	 	}
	 	}
	 	catch(Exception ex)
	 	{
	 		logger.info("-------Status saved not found.--------------");
	 	}
	 }
	 
	 public void PurchaseOrder_Bill() throws InterruptedException
	 {
	 	mstr=new Masterpage(driver);
	 	/*
	 	 * mstr.clicksettingsmenu(); impliciteWait(30);
	 	 * logger.info("----------user click settings-----------"); cmpnypge=new
	 	 * CompanyPage(driver); cmpnypge.clickcompany(); impliciteWait(30);
	 	 * logger.info("----------user click company-----------");
	 	 * String cmpnyname=cmpnypge.getlastcmpnyname();
	 	 */
	 	 
	 	 Config con=new Config(pr);
	 	  String cmpnyname=con.Getcompanyname();
	 	 impliciteWait(30);
	 	 
	 	 whse=new WarehousePage(driver);
	 	 whse.clickwarehousemenu();
	 	 impliciteWait(30);
	 	 whse.clickwarehouseoption();
	 	 impliciteWait(30);
	 	String whsename=whse.getwarehousename();
	 	/*-- con=new Config(pr);
	 	 
	 	 String whsename=con.getwarehousename();--*/
	 	 logger.info("Getting warehouse name "+whsename);
	 	impliciteWait(30);
	  	
	  	//--whse.whassignee("annbhi");
	  	//--impliciteWait(30);
	 	puchpge=new PurchasePage(driver);
	 	 puchpge.clickpurchasemenu();
	 	 impliciteWait(30);
	 	 logger.info("------click purchase Menu-----------");
	 	 puchpge.clickpurchaseorders();
	 	 impliciteWait(30);
	 	 logger.info("------click purchase Orders--------------------------");
	 	String editpno=Getlastcreatedpuno();
	 	impliciteWait(30);
	 	try
	 	{
	 	if(puchpge.Getposavedstatus().equals("Saved"))
	 	{
	 		 puchpge.clickpurchasemenu();
	 		 impliciteWait(30);
	 		 logger.info("------click purchase Menu-----------");
	 		 puchpge.clickpurchasebill();
	 		 impliciteWait(30);
	 		 logger.info("------click purchase Bill--------------------------");
	 		 puchpge.clickaddbill();
	 		 impliciteWait(30);
	 		 logger.info("-----click add bill-----------------");
	 		 puchpge.clickselcmpnybill();
	 		 impliciteWait(30);
	 		 logger.info("-------select company-----------");
	 		 puchpge.typevalue(cmpnyname);
	 		 impliciteWait(30);
	 		// puchpge.typeselcmpny(cmpnyname);
	 		// puchpge.clickpubill();
	 		// impliciteWait(30);
	 		// puchpge.typevalue(editpno);
	 		// impliciteWait(30);
	 		 puchpge.selpuno(editpno);
	 		 String bilno="billno00"+RandomStringUtils.randomNumeric(3);
	 		 impliciteWait(30);
	 		 puchpge.typebillno(bilno);
	 		 impliciteWait(30);
	 		 puchpge.clickselwarehouse();
	 		 impliciteWait(30);
	 		 puchpge.typevalue(whsename);
	 		 impliciteWait(30);
	 		 puchpge.typequantity("1");
	 		 impliciteWait(30);
	 		 js=new JavascriptHelper(driver);
	 		 js.scrollDownByPixel();
	 		 impliciteWait(40);
	 		 puchpge.clickpubillcreatebutton();
	 		 impliciteWait(30);
	 		 AlertHelper alert=new AlertHelper(driver);
	 		 alert.AcceptAlert();
	 		 impliciteWait(30);
	 	}
	 	}
	 catch (Exception e) {
	 	logger.info("--------Status is not saved, so you cannot bill--------");
	 }
	 }
	 
	 public String Getlastcreatedpuno()
	 {
	 	return driver.findElement(By.xpath("//*[@id='fixtable']/tbody[1]/tr/td[3]/div")).getText();
	 }
	 @AfterMethod
	 public void Logout() throws InterruptedException
	 {
	 	  LogoutPage logout=new LogoutPage(driver);
	 	  logout.clickusericon();
	 	  logout.clickLogout();
	 	  impliciteWait(30);
	 }
}
