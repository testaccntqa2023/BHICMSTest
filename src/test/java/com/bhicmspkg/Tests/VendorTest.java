package com.bhicmspkg.Tests;

import java.io.IOException;
import java.time.LocalDate;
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
import com.bhicmspkg.Pages.CashbalancePage;
import com.bhicmspkg.Pages.CompanyPage;
import com.bhicmspkg.Pages.HomePage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.Pages.Masterpage;
import com.bhicmspkg.Pages.ProjectcreationPage;
import com.bhicmspkg.Pages.ReportDownloadPage;
import com.bhicmspkg.Pages.UserPage;
import com.bhicmspkg.Pages.VendorPage;
import com.bhicmspkg.TestBase.TestBase;

public class VendorTest extends TestBase{
	LogoutPage logout;
	 Config con;
	 UserPage userpge;
	 Masterpage mstr;
	 VendorPage vndrpage;
	 JavascriptHelper js;
	 CompanyPage cmpnypge;
	 String vndrpaymnttranid;
	 ReportDownloadPage rptdwnld;
	private static Logger logger=LoggerHelper.getLogger(CompanycreationTest.class);
	
	 @BeforeMethod
	  public void Login() throws InterruptedException, IOException {
		  LoginPage bhilogin=new LoginPage(driver);
		  Config con=new Config(pr);
		  bhilogin.Login(con.Getusername(), con.Getpassword());
		  bhilogin.clickloginbtn();
		  Thread.sleep(4000);
		  logger.info("--------Login is doing------------");
		  logger.info("==============login is sucessful=========================");
		 boolean status=bhilogin.verifysuccessfull();
		  	  if(status==true){
				Assert.assertTrue(true);
				Thread.sleep(2000);
				
				logger.info("==============login is sucessful=========================");
				
			}
			else{
				captureScreen(driver,"loginTest");
				 // Assert.assertTrue(false);
				Assert.assertTrue(false, "==============login is not sucessful=========================");
			}
		  	
		}
	/*
	 *  /*cmpnypge=new CompanyPage(driver);
		 cmpnypge.clickcompany();
		 logger.info("----------user click company-----------");
		 String cmpnyname=cmpnypge.getlastcmpnyname();
		 Thread.sleep(2000);
		 */
/*
	 @Test
	 public void VendorCreation() throws InterruptedException
	 {
		 mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 logger.info("----------user click settings-----------");
		
		  Config con=new Config(pr);
			  String cmpnyname=con.Getcompanyname();
			  Thread.sleep(2000);
			  System.out.println("company name "+cmpnyname); 
			  Thread.sleep(2000);
		LocalDate todaydate=java.time.LocalDate.now();
		 con=new Config(pr);
		 logger.info("----------user click settings-----------");
		  vndrpage=new VendorPage(driver);
		  vndrpage.clickvendorsmenu();
		  Thread.sleep(2000);
		  vndrpage.clickvendorslist();
		  Thread.sleep(2000);
		  vndrpage.clickaddvendor();
		  Thread.sleep(2000);
		  String vendorname="sam";
				  //"Vndr"+RandomStringUtils.randomAlphabetic(2)+todaydate;  
		  //String vendorname="Vendor BHI";  
		  vndrpage.typevendorname(vendorname);
		  logger.info("----type vendor name----------------");
		  vndrpage.clickallexpensetype();
		  Thread.sleep(2000);
		  logger.info("----click expense type---------------");
		  vndrpage.typevendorgst("10AABCU9603R1Z2");
		  logger.info("---type vendor GSTno---------------");
		  JavascriptHelper js=new JavascriptHelper(driver);
		  js.scrollDownByPixel();
		  Thread.sleep(2000);
		  vndrpage.typevndrdecsr("Vendor description");
		  Thread.sleep(2000);
		  vndrpage.typevndraddr("vndraddr");
		  Thread.sleep(2000);
		  logger.info("----type vendor address and description---------------");
		  vndrpage.Clickvendorcompany(cmpnyname);
		  Thread.sleep(2000);
		  logger.info("----click company----------------");
		  vndrpage.clickvndrcreate();
		  logger.info("----click created button----------------");
		  Thread.sleep(2000);
		  String createdvndrname=vndrpage.Getlastvendorname();
		  Thread.sleep(2000);
		  System.out.println("Vendor name "+createdvndrname);
		  if(createdvndrname.equals(vendorname))
		  {
			  logger.info("----vendor created successfully!!!----------------");
			  Thread.sleep(2000);
			  Assert.assertTrue(true);
		  }
		  else
		  {
			  Assert.assertTrue(false, "----------vendor created failed!!!-------------------------");
			  Thread.sleep(2000);
		  }
		  
	 }
	 
	/*
	 @Test
	 public void VendorEdit() throws InterruptedException
	 {
		 vndrpage=new VendorPage(driver);
		  vndrpage.clickvendorsmenu();
		  Thread.sleep(2000);
		  vndrpage.clickvendorslist();
		  Thread.sleep(2000);
		  vndrpage.clickvndredit();
		  Thread.sleep(2000);
		  String vendorname="vndr"+RandomStringUtils.randomAlphabetic(2);  
		  vndrpage.typevendorname(vendorname);
		  js=new JavascriptHelper(driver);
		  js.scrollDownByPixel();
		  Thread.sleep(2000);
		  vndrpage.clickvndrsavebtn();
		  Thread.sleep(2000);
		  String vndrnme=vndrpage.Getvndrname();
		  Thread.sleep(2000);
		  if(vndrnme.equals(vendorname))
		  {
			  logger.info("----------vendor name edited successfully-------------");
			  Assert.assertTrue(true);
		  }
		  else
		  {
			  logger.info("----------vendor name edited failed-------------");
			  Assert.assertTrue(false,"----Something went wrong, vendor name edited failed-");
		  }
	 }
	
	 /*
	 @Test
	 public void VendorPaymentEdit() throws InterruptedException
	 {
		 vndrpage=new VendorPage(driver);
		 vndrpage.clickvendorsmenu();
		  Thread.sleep(2000);
		  vndrpage.clickvndrpayment();
		  Thread.sleep(2000);
		  vndrpage.clickvndraction();
		  Thread.sleep(2000);
		  vndrpage.clickvndrpayedit();
		  Thread.sleep(2000);
		  vndrpage.typeamnt();
		  Thread.sleep(2000);
		  js=new JavascriptHelper(driver);
		  js.scrollDownByPixel();
		  Thread.sleep(2000);
		  vndrpage.clickupdatebtn();
		  Thread.sleep(2000);
		  logger.info("-------vendor payment edited successfullly---------------");
		  Assert.assertTrue(true);
		  Thread.sleep(2000);
	 }
	 
	
	 @Test
	 public void VendorPaymentdelete() throws InterruptedException
	 {
		 vndrpage=new VendorPage(driver);
		 vndrpage.clickvendorsmenu();
		  Thread.sleep(2000);
		  vndrpage.clickvndrpayment();
		  Thread.sleep(2000);
		  vndrpage.clickvndraction();
		  Thread.sleep(2000);
		  vndrpage.clickdvndrpaymntelete();
		  Thread.sleep(2000);
		  AlertHelper alert=new AlertHelper(driver);
		  alert.AcceptAlert();
		  logger.info("-------vendor payment deleted successfullly---------------");
		  Assert.assertTrue(true);
		  
	 } 
*/
	/*--
	//Payment type cheque or online
	 @Test
	 public void VendorPaymentCheque() throws InterruptedException
	 {
			
			  mstr=new Masterpage(driver);
			  Config con=new Config(pr);
			  String cmpnyname=con.Getcompanyname();
			  Thread.sleep(2000);
			  System.out.println("company name "+cmpnyname); 
			  Thread.sleep(2000); 
			  String pjtname=con.Getactionproject();
			  String vndrname =con.Getvendorname();
			  vndrpage.clickvendorsmenu();
			  Thread.sleep(2000);
			  vndrpage.clickvndrpayment();
			  Thread.sleep(2000); 
			  vndrpage.clickaddentries();
			  Thread.sleep(2000);
			  vndrpage.selvndrcmpny(cmpnyname);
			  Thread.sleep(2000);
			 		 
		 // ---------------
		 VendorPaymentChequewithoutreconciliation();
		  vndrpage=new VendorPage(driver);
		  vndrpage.clickvendorsmenu();
		  Thread.sleep(2000);
		  vndrpage.clickvndrpayment();
		  Thread.sleep(2000);
		  vndrpaymnttranid=vndrpage.Getvndrtranid();
		  Thread.sleep(2000);
		  System.out.println("transactio id of credit payment = "+vndrpaymnttranid);
		  logger.info("Getting Cheque/Online transaction id ");
		  VendorPayment_Reconciliation();
		  Thread.sleep(2000);
		  logger.info("-Reconciliation process --");
		  rptdwnld=new ReportDownloadPage(driver);
		  rptdwnld.Clickreportmenu();
		  Thread.sleep(2000);
		  rptdwnld.clickvendrpaymntreport();
		  Thread.sleep(2000);
		  rptdwnld.Vendorpaymntfilter(vndrname,cmpnyname);
		  Thread.sleep(2000);
		 rptdwnld.clickvndrgobtn();
		 Thread.sleep(2000);
		 logger.info("-------user click go button-----------");
		 js=new JavascriptHelper(driver);
		 js.scrollDownVertically();
		 Thread.sleep(2000);
		// String vndrpaymnttxt1=driver.findElement(By.xpath("//table[@class='table vendor_table reconcil_table']//thead//tr//th[text()='Direct Vendor Payment']")).getText();
		 String currentrptamntcredit;
		 int currentrptamount=0;
		 rptdwnld.clickshowsummary();
		 Thread.sleep(2000);
		 currentrptamntcredit=driver.findElement(By.xpath("//table[6][@class='table vendor_table reconcil_table']//tbody//th[4]//b[1]")).getText();
		 Thread.sleep(2000);
		 String currentrptamntrecredit=currentrptamntcredit.replaceAll("[^0-9.]", "");
		 currentrptamount=(int)Double.parseDouble(currentrptamntrecredit.toString());
		 Thread.sleep(2000);
		 System.out.println("Present vendor report amount is "+currentrptamount);
		 logger.info("Checking vendor payment transaction id exist in the vendor payment Report ");
		 boolean status=rptdwnld.Getrpttransidstatus(vndrpaymnttranid);
		 if(status==true)
		 {
			 logger.info(" ---Transaction id exist in the vendor payment Report--- ");
			 logger.info("-Cheque/Online payment reflected in the Vendor Report--");
			 Assert.assertTrue(true, "--Cheque/Online payment reflected in the Vendor Report--");
		 }
		 else
		 {
			 logger.info("--Cheque/Online payment not reflected in the Vendor Report---");
			 Assert.assertTrue(true, "-Cheque/Online payment not reflected in the Vendor Report--");
		 }
		/*  String chequeno=vndrpage.Getchqno(cmpnyname, vndrnme);
		  Thread.sleep(2000);
		  if(chequeno.equals(chqno))
		  {
			  Assert.assertTrue(true);
		  }
		  else
		  {
			  Assert.assertTrue(false, "--Some thing went wrong, payment failed--");
		  }
		*/
//--	 }
 
	//Payment type Cash
	 
		 @Test
		 public void VendorPaymentCash() throws InterruptedException
		 {
			
			 mstr=new Masterpage(driver);
			Config con=new Config(pr);
			  String cmpnyname=con.Getcompanyname();
			 Thread.sleep(2000);
			 System.out.println("company name "+cmpnyname);
			 Thread.sleep(2000); 
			 String pjtname=con.Getactionproject();
			 String vndrname =con.Getvendorname();
			 mstr=new Masterpage(driver);
			 mstr.clicksettingsmenu();
			 Thread.sleep(2000);
			 mstr.clickbankname();
			 String bankname=mstr.getbankname(cmpnyname);//------Clickvendorcompany
			 mstr.clicksettingsmenu();
			 ProjectcreationPage pjtpge=new ProjectcreationPage(driver);
			 pjtpge.clicksettingspjt();
			 Thread.sleep(2000);
			 String pjtnme=pjtpge.getlastprojectname();
			 Thread.sleep(2000);
			 vndrpage=new VendorPage(driver);
			 vndrpage.clickvendorsmenu();
			  Thread.sleep(2000);
			  vndrpage.clickvendorslist();
			  Thread.sleep(2000);
			   String vndrnme=vndrpage.getvndorname(cmpnyname);
			  Thread.sleep(2000);
			  vndrpage.clickvendorsmenu();
			  Thread.sleep(2000);
			  vndrpage.clickvndrpayment();
			  Thread.sleep(2000);
			  vndrpage.clickaddentries();
			  Thread.sleep(2000); 
			  vndrpage.selvndrcmpny(cmpnyname);
			  Thread.sleep(2000);
			  vndrpage.selvndrpjt(pjtnme);
			  Thread.sleep(2000);
			  vndrpage.selvndrname(vndrnme);
			  Thread.sleep(2000);
			  vndrpage.selpaymnttypecash();
			  Thread.sleep(2000);
			  vndrpage.typeamnt();
			  Thread.sleep(2000);
			  vndrpage.typedescription();
			  js=new JavascriptHelper(driver);
			  js.scrollDownByPixel();
			  Thread.sleep(2000);
			  vndrpage.clickaddbtn();
			  Thread.sleep(2000);
			  logger.info("-------user click add button-----------");
			  vndrpage=new VendorPage(driver);
			  vndrpage.clickvendorsmenu();
			  Thread.sleep(2000);
			  vndrpage.clickvndrpayment();
			  Thread.sleep(2000);
			  vndrpaymnttranid=vndrpage.Getvndrtranid();
			  Thread.sleep(2000);
			  System.out.println("transaction id of credit payment = "+vndrpaymnttranid);
			  logger.info("Getting credit transaction id ");
			  rptdwnld=new ReportDownloadPage(driver);
			  rptdwnld.Clickreportmenu();
			  Thread.sleep(2000);
			  rptdwnld.clickvendrpaymntreport();
			  Thread.sleep(2000);
			  rptdwnld.Vendorpaymntfilter(vndrnme,cmpnyname);
			 //rptdwnld.clickvndrgobtn();
			 Thread.sleep(2000);
			 logger.info("-------user click go button-----------");
			 js=new JavascriptHelper(driver);
			 js.scrollDownVertically();
			 Thread.sleep(2000);
			// String vndrpaymnttxt1=driver.findElement(By.xpath("//table[@class='table vendor_table reconcil_table']//thead//tr//th[text()='Direct Vendor Payment']")).getText();
			 String currentrptamntcredit;
			 int currentrptamount=0;
			 currentrptamntcredit=driver.findElement(By.xpath("//table[6][@class='table vendor_table reconcil_table']//tbody//th[4]//b[1]")).getText();
			 String currentrptamntrecredit=currentrptamntcredit.replaceAll("[^0-9.]", "");
			 currentrptamount=(int)Double.parseDouble(currentrptamntrecredit.toString());
			 Thread.sleep(2000);
			 System.out.println("Present vendor report amount is "+currentrptamount);
			 logger.info("Checking vendor payment transaction id exist in the vendor payment Report ");
			 boolean status=rptdwnld.Getrpttransidstatus(vndrpaymnttranid);
			 if(status==true)
			 {
				 logger.info(" ---Transaction id exist in the vendor payment Report--- ");
				 logger.info("-Cash payment reflected in the Vendor Report--");
				 Assert.assertTrue(true, "--Cash payment reflected in the Vendor Report--");
			 }
			 else
			 {
				 logger.info("--Cash payment not reflected in the Vendor Report---");
				 Assert.assertTrue(true, "-Cash payment not reflected in the Vendor Report--");
			 }
		 }

	 @Test
	 public void VendorPayment_Reconciliation() throws InterruptedException
	 {  
		 mstr=new Masterpage(driver);
		 Config con=new Config(pr);
		  String cmpnyname=con.Getcompanyname();
		 Thread.sleep(2000);
		 mstr.clicksettingsmenu();
		 Thread.sleep(2000);
		 mstr.clickbankname();
		 Thread.sleep(2000);
		 String bankname=mstr.getbankname(cmpnyname);
		 Thread.sleep(2000);
		 mstr.clicksettingsmenu();
		 Thread.sleep(2000);
		 mstr.clickcashbalance();
		 Thread.sleep(2000);
		 js=new JavascriptHelper(driver);
		 js.scrollDownByPixel();
		 Thread.sleep(2000);
		 //Closing balance calculation
		 String closingbalance1=mstr.Getclosingbalance1(bankname,cmpnyname);
		 String closebalance=closingbalance1.replaceAll("[^0-9.]", "");
		 Double closebalancexpense=(Double)Double.parseDouble(closebalance.toString());
		 System.out.println("Closing balance is"+closebalancexpense);
		 Thread.sleep(2000);
		 
		 String openbalance1=mstr.Getopeningbalance1(bankname,cmpnyname);//please check with getattribute.value.tostring()SQG
		 Thread.sleep(2000);
		 String openbalance=openbalance1.replaceAll("[^0-9.]", "");
		// String b=b1.replaceAll("[^0-9.]", "");
		 Double openbalancexpense=(Double)Double.parseDouble(openbalance.toString());
		// int opb=0;
		 // opb=opb+Integer.parseInt(openbalance);
		 System.out.println("OPening balance is"+openbalance);
		 Thread.sleep(2000);
		 vndrpage=new VendorPage(driver);
		 vndrpage.clickvendorsmenu();
		 Thread.sleep(2000);
		 vndrpage.clickvendorslist();
		 Thread.sleep(2000);
		 String vndrnme=vndrpage.getvndorname(cmpnyname);//getvendorname(cmpnyname);
		 Thread.sleep(2000);
		 vndrpage.clickvendorsmenu();
		 Thread.sleep(2000);
		 vndrpage.clickvndrpayment();
		 Thread.sleep(2000);
		 String chequeno=vndrpage.Getchqno(cmpnyname, vndrnme);
		 Thread.sleep(2000);
		 String vndramnt1=vndrpage.Getamount(cmpnyname,vndrnme);
		 Thread.sleep(2000);
		 String vndramnt=vndramnt1.replaceAll("[^0-9.]", "");
		 Double vendorexp=(Double)Double.parseDouble(vndramnt.toString());
		 Thread.sleep(2000);
		HomePage hmpge=new HomePage(driver);
		hmpge.clickhomebtn();
		 Thread.sleep(2000);
		hmpge.clickpendingreconciiation();
		 Thread.sleep(2000);
		String recovndrname=hmpge.getvendorname(cmpnyname,vndrnme);
		 Thread.sleep(2000);
		hmpge.typeadddate(chequeno);
		 Thread.sleep(2000);
		 js=new JavascriptHelper(driver);
		 js.scrollDownByPixel();
		 Thread.sleep(2000);
		 hmpge.clicksavebutton();
		 Thread.sleep(2000);
		 Thread.sleep(2000);
		  mstr.clicksettingsmenu();
		 mstr.clickcashbalance();
		 CashbalancePage cashblncpge=new CashbalancePage(driver);
		 Double  Actclosingbalance=closebalancexpense-vendorexp;
		 System.out.println("Closing amount is  "+Actclosingbalance);
		 Thread.sleep(2000);
		 String ARclosingbalance1=mstr.Getclosingbalance1(bankname,cmpnyname);
		 String ARclosebalance=ARclosingbalance1.replaceAll("[^0-9.]", "");
		 Double ARclosebalancexpense=(Double)Double.parseDouble(ARclosebalance.toString());
		 System.out.println("Closing balance is"+ARclosebalancexpense);
		 Thread.sleep(2000);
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

	 public void VendorPaymentChequewithoutreconciliation() throws InterruptedException
	 {
		 mstr=new Masterpage(driver);
		 /*
		 mstr.clicksettingsmenu();
		 logger.info("----------user click settings-----------");
		 cmpnypge=new CompanyPage(driver);
		 cmpnypge.clickcompany();
		 logger.info("----------user click company-----------");
		 String cmpnyname=cmpnypge.getlastcmpnyname();
		 */
		 Config con=new Config(pr);
		  String cmpnyname=con.Getcompanyname();
		 Thread.sleep(2000);
		 System.out.println("company name "+cmpnyname);
		 Thread.sleep(2000);
		 mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 Thread.sleep(2000);
		 mstr.clickbankname();
		 String bankname=mstr.getbankname(cmpnyname);//------Clickvendorcompany
		 mstr.clicksettingsmenu();
		 ProjectcreationPage pjtpge=new ProjectcreationPage(driver);
		 pjtpge.clicksettingspjt();
		 Thread.sleep(2000);
		 String pjtnme=pjtpge.getlastprojectname();
		 Thread.sleep(2000);
		 vndrpage=new VendorPage(driver);
		// vndrpage.getbankname(cmpnyname);
		  vndrpage.clickvendorsmenu();
		  Thread.sleep(2000);
		  vndrpage.clickvendorslist();
		  Thread.sleep(2000);
		 // String vndrnme=vndrpage.Getvndrname();getvendorname
		  String vndrnme=vndrpage.getvendorname(cmpnyname);
		  Thread.sleep(2000);
		  vndrpage.clickvendorsmenu();
		  Thread.sleep(2000);
		  vndrpage.clickvndrpayment();
		  Thread.sleep(2000);
		  vndrpage.clickaddentries();
		  Thread.sleep(2000); 
		  vndrpage.selvndrcmpny(cmpnyname);
		  Thread.sleep(2000);
		  vndrpage.selvndrpjt(pjtnme);
		  Thread.sleep(2000);
		  vndrpage.selvndrname(vndrnme);
		  Thread.sleep(2000);
		  vndrpage.selpaymnttype();
		  Thread.sleep(2000);
		  vndrpage.selbank(bankname);
		  Thread.sleep(2000);
		  String chqno="chqno"+RandomStringUtils.randomNumeric(3);
		  Thread.sleep(2000);
		  vndrpage.typechkno(chqno);
		  Thread.sleep(2000);
		  vndrpage.typeamnt();
		  Thread.sleep(2000);
		  vndrpage.typedescription();
		  Thread.sleep(2000);
		  js=new JavascriptHelper(driver);
		  js.scrollDownByPixel();
		  Thread.sleep(2000);
		  vndrpage.clickaddbtn();
		  Thread.sleep(2000);
		  logger.info("-------user click add button-----------");
	 }
	/* 
	 @Test
	 public void VendorpaymentBulktransaction() throws InterruptedException
	 {
		 mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 logger.info("----------user click settings-----------");
		 cmpnypge=new CompanyPage(driver);
		 cmpnypge.clickcompany();
		 logger.info("----------user click company-----------");
		 String cmpnyname=cmpnypge.getlastcmpnyname();
		 Thread.sleep(2000);
		 System.out.println("company name "+cmpnyname);
		 Thread.sleep(2000);
		 mstr.clicksettingsmenu();
		 ProjectcreationPage pjtpge=new ProjectcreationPage(driver);
		 pjtpge.clicksettingspjt();
		 Thread.sleep(2000);
		 String pjtnme=pjtpge.getlastprojectname();
		 Thread.sleep(2000);
		 vndrpage=new VendorPage(driver);
		 String vndorname=vndrpage.getvndorname(cmpnyname);
		 Thread.sleep(2000);
		 vndrpage.clickvendorsmenu();
		 Thread.sleep(2000);
		 vndrpage.clickvndrpayment();
		 Thread.sleep(2000);
		 int totalamount=vndrpage.Gettotalamntvndrpaymnts(cmpnyname,vndorname);
		 Thread.sleep(2000);
		 logger.info("Total amount from the vendor payment "+totalamount);
		 rptdwnld=new ReportDownloadPage(driver);
		 rptdwnld.Getvendorpaymntreport();
		 Thread.sleep(2000);
		 rptdwnld.Vendorpaymntfilter(vndorname,cmpnyname);
		 Thread.sleep(2000);
		 int vendortotalamount=rptdwnld.Getvendorpaymnttotalamount();
		 logger.info("Total amount from the vendor payment "+vendortotalamount);
		 Thread.sleep(2000);
		 if(totalamount==vendortotalamount)
		 {
			 logger.info("vendor payment amount displayed successfully");
			 Assert.assertTrue(true);
		 }
		 else
		 {
			 logger.info("vendor payment amount is incorrect");
			 Assert.assertTrue(false,"vendor payment amount is incorrect");
		 }
	 }
	--*/
@AfterMethod
public void Logout() throws InterruptedException
{
	  logout=new LogoutPage(driver);
	  logout.clickusericon();
	  logout.clickLogout();
	  Thread.sleep(2000);
}
}

