package com.bhicmspkg.Tests;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.IOException;

import org.apache.commons.lang.RandomStringUtils;
import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.bhicmspkg.Config.Config;
import com.bhicmspkg.Helper.AlertHelper;
import com.bhicmspkg.Helper.Dateselectionhelper;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Pages.CompanyPage;
import com.bhicmspkg.Pages.DayBookPage;
import com.bhicmspkg.Pages.HomePage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.Pages.Masterpage;
import com.bhicmspkg.Pages.ProjectcreationPage;
import com.bhicmspkg.Pages.PurchasePage;
import com.bhicmspkg.Pages.SubcontractorPage;
import com.bhicmspkg.Pages.UpdateDeletePage;
import com.bhicmspkg.Pages.VendorPage;
import com.bhicmspkg.TestBase.TestBase;

public class DeleteTest_Update_EditLog extends TestBase{
	 Masterpage mstr;
	 DayBookPage daybookpge;
	 CompanyPage cmpnypge;
	 PurchasePage puchpge;
	 JavascriptHelper js;
	 VendorPage vndrpage;
	 SubcontractorPage subcntr;
	 ProjectcreationPage pjtpge;
	 WharehouseTest_pmwbwrwd whtst;
	 Robot robo;
	Config con;
	 PurchaseTest puchtest;
	 UpdateDeletePage updelpge;
	 Dateselectionhelper dateselect;
	 VendorTest vndertest;
		private static Logger logger=LoggerHelper.getLogger(DeleteTest_Update_EditLog.class);
		
		
		 @BeforeMethod
		  public void Login() throws InterruptedException, IOException {
			  LoginPage bhilogin=new LoginPage(driver);
			  Config con=new Config(pr);
			  bhilogin.Login(con.GetNormalusername(), con.GetNormaluserpassword());
			  bhilogin.clickloginbtn();
			  Thread.sleep(4000);
			  logger.info("--------Login is doing------------");
			  boolean status=bhilogin.verifysuccessfull();
			  	  if(status==true){
			  		logger.info("==============login is sucessful=========================");
					Assert.assertTrue(true);
					Thread.sleep(2000);
					logger.info("Title is "+driver.getTitle());
					
				}
				else{
					captureScreen(driver,"loginTest");
					 // Assert.assertTrue(false);
					Assert.assertTrue(false, "==============login is not sucessful=========================");
				}
			  	//con.Geturl();
			 }
/*		 
		 
		 @Test
		 public void DaybookCashtransaction() throws InterruptedException, IOException, AWTException
		 {		
						
			 Daybook_AddEntries();
			 impliciteWait(30);
		 	 daybookpge.seldbtranshead("Cash");
		 	impliciteWait(50);
		 	 daybookpge.typedaybookdescr();
		 	 impliciteWait(50);
		 	 daybookpge.seldbpurtype("Full Paid");
		 	impliciteWait(90);
		 	daybookpge.clickdbaddbtn();
		 	impliciteWait(50);
		 	logger.info("-------Daybook cash transaction done successfully!!-----------");
		 	
	 		//Assert.assertTrue(true);
		 }
		 public void Daybook_AddEntries() throws InterruptedException, IOException, AWTException
		 {
			Config  con=new Config(pr);
			 String cmpnyname= con.Getcompanyname();
			 String pjtname=con.Getactionproject();
			 String vndrname =con.Getvendorname();
			 robo=new Robot();
			 robo.keyPress(KeyEvent.VK_CONTROL);
			 robo.keyPress(KeyEvent.VK_MINUS);
			 impliciteWait(30);
			 robo.keyRelease(KeyEvent.VK_CONTROL);
			 impliciteWait(30);
			 robo.keyRelease(KeyEvent.VK_MINUS);
			 impliciteWait(30);
			 puchpge=new PurchasePage(driver);
			 String lastbillno=puchpge.Getpubillno1();
			impliciteWait(30);
			String lastbillvndr=puchpge.Getpubillvndrname();
			impliciteWait(30);
			 daybookpge=new DayBookPage(driver);
		 	 daybookpge.clickdaybook();
		 	impliciteWait(30);
		 	daybookpge.clickdaybookadd();
		 	impliciteWait(30);
		 	daybookpge.clickdaybookselcmpny();
		 	Thread.sleep(2000);
		 	impliciteWait(30);
		 	daybookpge.typevalue(cmpnyname);
		 	Thread.sleep(2000);
		 	 daybookpge.seldayproject(pjtname);
		 	Thread.sleep(2000);
		 	daybookpge.seldbbillno(lastbillno);
		 	Thread.sleep(2000);
		 	// daybookpge.seldbbillno();
		 	impliciteWait(30);
		 	 js=new JavascriptHelper(driver);
			 js.scrollDownByPixel();
			 Thread.sleep(2000);
			
			 
		 }
		 
		 @Test
		 public void VerifyEditRequestdaybook_HomeDashboard() throws AWTException
		 {
			 Config  con=new Config(pr);
			 String cmpnyname= con.Getcompanyname();
			 String pjtname=con.Getactionproject();
			 String vndrname =con.Getvendorname();
			 robo=new Robot();
			 robo.keyPress(KeyEvent.VK_CONTROL);
			 robo.keyPress(KeyEvent.VK_MINUS);
			 impliciteWait(30);
			 robo.keyRelease(KeyEvent.VK_CONTROL);
			 impliciteWait(30);
			 robo.keyRelease(KeyEvent.VK_MINUS);
			 impliciteWait(30);
			 HomePage hmpge=new HomePage(driver);
			 String editreqcount=hmpge.Geteditrequestcount();
			 logger.info("----Edit request current count---"+editreqcount);
			 daybookpge=new DayBookPage(driver);
		 	 daybookpge.clickdaybook();
		 	 impliciteWait(30);
		 	 daybookpge.ClickdaybookActionmenu();
		 	 daybookpge.clickdaybookedit();
		 	 
			 
		 }
		*/ 
		 @Test(priority = 1,enabled = false)
		 public void CreateVendorPayment_cash() throws InterruptedException
		 {
			 VendorTest vndrtest=new VendorTest();
			 vndrtest.VendorPaymentCash();
		 }
		 @Test(priority = 2,enabled = false)
		 public void EditRequest_VendorEdit() throws InterruptedException
		 {
			 HomePage hmepge=new HomePage(driver);
			 int editreqoldcnt=hmepge.Geteditrequestcount();
			 //int editreqoldcnt=Integer.parseInt(editreqcnt);
			 logger.info("-------editreqoldcnt----------------"+editreqoldcnt);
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
			   hmepge=new HomePage(driver);
			   int editreqnewcnt=hmepge.Geteditrequestcount();
			 //=Integer.parseInt(editreqcntnew);
			  if(editreqnewcnt>editreqoldcnt)
			  {
				  logger.info("---Edit request count is increased as per the vendor details edited by user successfully!!---");
				 
				  Assert.assertTrue(true);
			  }
			  else
			  {
				  logger.info("---Edit request count is increased as per the vendor details edited by user----");
				  Assert.assertTrue(false);
			  }
		 }	
		 
@Test(priority = 3,enabled = false)
public void Declineeditrequest()
{
	HomePage hmepge=new HomePage(driver);
	hmepge.DeclineEditRequest();
}
@Test(priority = 4,enabled = false)
public void Deleterequest_Vendorpayment() throws InterruptedException
{
	 HomePage hmepge=new HomePage(driver);
	 int deletereqoldcnt=hmepge.Getdeleterequestcount();
	 //int deletereqoldcnt=Integer.parseInt(deletereqcnt);
	 logger.info("-------editreqoldcnt----------------"+deletereqoldcnt);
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
	   hmepge=new HomePage(driver);
	   int deletereqnewcnt=hmepge.Getdeleterequestcount();
		//int deletereqnewcnt=Integer.parseInt(deletereqcntnew);
		 if(deletereqnewcnt>deletereqoldcnt)
		  {
			  logger.info("---Delete request count is increased as per the vendor details deleted by user successfully----");
			  Assert.assertTrue(true);
		  }
		 else
		 {
			 logger.info("---Delete request count is increased as per the vendor details deleted by user failed----");
			 Assert.assertTrue(false);
		 }
	  
}

public void DeleterequestApproveByAdmin_Vendorpayment() throws InterruptedException, IOException
{
	LogoutPage logout=new LogoutPage(driver);
	  logout.clickusericon();
	  logout.clickLogout();
	  impliciteWait(30);
	  LoginPage bhilogin=new LoginPage(driver);
	  Config con=new Config(pr);
	  bhilogin.Login(con.Getusername(), con.Getpassword());
	  bhilogin.clickloginbtn();
	  vndrpage=new VendorPage(driver);
	  vndrpage.clickvendorsmenu();
	  Thread.sleep(2000);
	  vndrpage.clickvndrpayment();
	  Thread.sleep(2000);
	  int vendoramount=vndrpage.Getvendoramount();
	  String vendorpaymentdate=vndrpage.Getvendorpaymentdate();
	  HomePage homepge=new HomePage(driver);
	  homepge.clickhomebtn();
	  homepge.Approvedeleterequest(vendorpaymentdate,vendoramount);
}

@Test(priority = 6)
public void VerifyVendor_paymentdeleteLog() throws InterruptedException, IOException
{
Config con=new Config(pr);
	
	String vndrpaymentdate=con.GetVendorpaymentdate();
	String updatedeleteuer=con.Getusername();
	String dayfrom=con.Getdayfrom();
	String dayto=con.Getdayto();
	String month=con.GetMonth();
	String Year=con.GetYear();
	 vndertest=new VendorTest();
	  vndertest.VendorPaymentCash();
	
	 vndrpage=new VendorPage(driver);
	 vndrpage.clickvendorsmenu();
	  Thread.sleep(2000);
	  vndrpage.clickvndrpayment();
	  Thread.sleep(2000);
	  vndrpage.typedesireddate(vndrpaymentdate);
	  
	  int vndrpaymntid=vndrpage.Getvendorpaymentid();
	  DeleterequestApproveByAdmin_Vendorpayment();
	  Masterpage mstr=new Masterpage(driver);
	  mstr.clicksettingsmenu();
	  mstr.clickupdatedeletelog();
	
	   updelpge=new UpdateDeletePage(driver);
	  updelpge.clickfromdate();
	   dateselect=new Dateselectionhelper(driver);
	  dateselect.selectDatewpr("26","February","2024");
	  updelpge.clicktodate();
	  dateselect.selectDatewpr("27","February","2024");
	  updelpge=new UpdateDeletePage(driver);
	  updelpge.selectuser(updatedeleteuer);
	  updelpge.clickgobutton();
	  boolean status=updelpge.Verifypaymentid(vndrpaymntid);
	  if(status==true)
	  {
		  logger.info("---the deleted log contains deleted vendorpayment data!!!---");
		  Assert.assertTrue(true);
	  }
	  else
	  {
		  logger.info("---the deleted log contains deleted vendorpayment data!!!---");
		  Assert.assertTrue(false);
	  }
	  
	  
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
