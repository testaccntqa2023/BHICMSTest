package com.bhicmspkg.Tests;

import java.awt.AWTException;
import java.awt.Robot;
import java.io.IOException;
import java.time.LocalDate;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.bhicmspkg.Config.Config;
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
import com.bhicmspkg.Tests.DeleteSubcontractorPaymentTest;
import com.bhicmspkg.Tests.DeleteTest_Update_EditLog;
import com.bhicmspkg.Tests.PurchaseTest;
import com.bhicmspkg.Tests.SubcontractorTest;
import com.bhicmspkg.Tests.VendorTest;
import com.bhicmspkg.Tests.WharehouseTest_pmwbwrwd;

public class DeleteLogTest  extends TestBase{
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
	 SubcontractorTest subcnttest;
	 SubcontractorPage subcntrpge;
	private static Logger logger=LoggerHelper.getLogger(DeleteLogTest.class);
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
	///*	---- 
		 
 @Test(priority = 3)
	public void SubcontractorQuotaioncreation() throws InterruptedException, AWTException, IOException
	{
	 subcntrpge=new SubcontractorPage(driver);
	 subcnttest=new SubcontractorTest();
	 subcnttest.AddSubcontractorQuotationCReation();
	 Thread.sleep(2000);
	 subcnttest.Addcategory();
	 Thread.sleep(2000);
	 subcnttest.AddnewItem();
	 Thread.sleep(2000);
	 subcnttest.SubcontractorQuotationapprove();
	 Thread.sleep(2000);
	}
 
@Test(priority = 4)
public void SubcontractorpaymentCash() throws InterruptedException, AWTException, IOException
	{
	subcntrpge=new SubcontractorPage(driver);
	subcnttest=new SubcontractorTest();
	subcnttest.Subcontractor_cashpaymnt();
	Thread.sleep(2000);
	}
	@Test(priority = 5)
	public void VerifyDeletelogof_Subcontractorpaymentdelete() throws InterruptedException
	{
		
		subcntrpge=new SubcontractorPage(driver);
		 subcntrpge.Gotosubcntrpaymentpge();
		 impliciteWait(30);
		 String subcntrpaymnttransid1=subcntrpge.Getsubcntrpaymnttransid();
		  int subcntrpaymnttransid=subcntrpge.Getsubcntrpaymentid();
		 impliciteWait(30);
		 logger.info("Getting subcontractor payment transaction id from the payment entries"+subcntrpaymnttransid);
		 logger.info("____________________________________________________________________");
		 
		 int subcntrpaymntamnt=subcntrpge.Getsubcntrpaymntamnt();
		 impliciteWait(30);
		 logger.info("Getting subcontractor payment amount from the payment entries"+subcntrpaymntamnt);
		 String subcntrpaymntdate=subcntrpge.Getsubcntrpaymentdate();
		 logger.info("------Get subcontractor payment date-------");
		 DeleteSubcontractorPaymentTest delsubcntrpaymnt=new DeleteSubcontractorPaymentTest();
		 delsubcntrpaymnt.DeleteSubcontractorpayments();
		 LogoutPage logout=new LogoutPage(driver);
	 	  logout.clickusericon();
	 	  logout.clickLogout();
	 	  impliciteWait(30);
	 	  LoginPage bhilogin=new LoginPage(driver);
	 	  Config con=new Config(pr);
	 	  bhilogin.Login(con.Getusername(), con.Getpassword());
	 	  bhilogin.clickloginbtn();
	 	  HomePage homepge=new HomePage(driver);
	 	  homepge.clickhomebtn();
	 	 homepge.Approvedeleterequest(subcntrpaymntdate,subcntrpaymntamnt);
	 	   Masterpage mstr=new Masterpage(driver);
	 	  mstr.clicksettingsmenu();
	 	  mstr.clickupdatedeletelog();
	 	 con=new Config(pr);
		 String updatedeleteuer=con.Getusername();
		 String dayfrom=con.Getdayfrom();
		 String dayto=con.Getdayto();
		 String month=con.GetMonth();
		 String Year=con.GetYear();
		 updelpge=new UpdateDeletePage(driver);
	 	 updelpge.clickfromdate();
	 	 dateselect=new Dateselectionhelper(driver);
	 	 dateselect.selectDatewpr(dayfrom,month,Year);
	 	 // updelpge.clicktodate();
	 	  //dateselect.selectDatewpr(dayto,month,Year);
	 	  updelpge=new UpdateDeletePage(driver);
	 	  updelpge.selectuser(updatedeleteuer);
	 	  updelpge.clickgobutton();
	 	 Thread.sleep(2000);
	 	 boolean status=updelpge.Verifypaymentid(subcntrpaymnttransid);
	 	Thread.sleep(2000);//subcntrpaymnttransid--------------change
	 	  if(status==true)
	 	  {
	 		  logger.info("---the deleted log contains deleted subcntrpayment data!!!---");
	 		  Assert.assertTrue(true);
	 	  }
	 	  else
	 	  {
	 		  logger.info("---the deleted log contains deleted subcntrpayment data!!!---");
	 		  Assert.assertTrue(false);
	 	  }
	}
		 @Test(priority = 1)
		 public void VendorPaymentCash() throws InterruptedException
		 {
			
			 Config  con=new Config(pr);
			 String cmpnyname= con.Getcompanyname();
			 String pjtname=con.Getactionproject();
			 String vndrname =con.Getvendorname();
			 vndrpage=new VendorPage(driver);
			 vndrpage.clickvendorsmenu();
			  Thread.sleep(2000);
			  vndrpage.clickvndrpayment();
			  Thread.sleep(2000);
			  vndrpage.clickaddentries();
			  Thread.sleep(2000); 
			  vndrpage.selvndrcmpny(cmpnyname);
			  Thread.sleep(2000);
			  vndrpage.selvndrpjt(pjtname);
			  Thread.sleep(2000);
			  vndrpage.selvndrname(vndrname);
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
			 
		 }
		 
	
		 
		 @Test(priority=2)
		 public void VerifyDeleteLogof_Vendorpaymentdelete() throws InterruptedException, IOException
		 {
			  vndrpage=new VendorPage(driver);
		 	  vndrpage.clickvendorsmenu();
		 	  Thread.sleep(2000);
		 	  vndrpage.clickvndrpayment();
		 	  Thread.sleep(2000);
		 	  int vendoramount=vndrpage.Getvendoramount();
		 	  String vendorpaymentdate=vndrpage.Getvendorpaymentdate();
		 	 int vndrpaymntid=vndrpage.Getvendorpaymentid();
		 	 vndrpage.DeleteVendorPaymentsEntriesnew();
			 
			 	  LogoutPage logout=new LogoutPage(driver);
			 	  logout.clickusericon();
			 	  logout.clickLogout();
			 	  impliciteWait(30);
			 	  LoginPage bhilogin=new LoginPage(driver);
			 	  Config con=new Config(pr);
			 	  bhilogin.Login(con.Getusername(), con.Getpassword());
			 	  bhilogin.clickloginbtn();
			 	  HomePage homepge=new HomePage(driver);
			 	  homepge.clickhomebtn();
			 	  homepge.Approvedeleterequest(vendorpaymentdate,vendoramount);
			 	  Masterpage mstr=new Masterpage(driver);
			 	  mstr.clicksettingsmenu();
			 	  mstr.clickupdatedeletelog();
			 	 con=new Config(pr);
				 String vndrpaymentdate=con.GetVendorpaymentdate();
				 String updatedeleteuer=con.Getusername();
				 String dayfrom=con.Getdayfrom();
				 String dayto=con.Getdayto();
				 String month=con.GetMonth();
				 String Year=con.GetYear();
				  updelpge=new UpdateDeletePage(driver);
			 	  updelpge.clickfromdate();
			 	  dateselect=new Dateselectionhelper(driver);
			 	  dateselect.selectDatewpr(dayfrom,month,Year);
			 	  //updelpge.clicktodate();
			 	  //dateselect.selectDatewpr(dayto,month,Year);
			 	  updelpge=new UpdateDeletePage(driver);
			 	  updelpge.selectuser(updatedeleteuer);
			 	  updelpge.clickgobutton();
			 	  boolean status=updelpge.Verifypaymentid(vndrpaymntid);//vndrpaymntid--------------change
			 	 Thread.sleep(2000);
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
			 //LocalDate date= java.time.LocalDate.now();
			 //vndrpage=new VendorPage(driver);
			 // vndrpage.Gotovendorpayments();
			 //Thread.sleep(2000);
			
		 	  
		 	  
		 	/*
		 	 vndrpage=new VendorPage(driver);
		 	 vndrpage.clickvendorsmenu();
		 	  Thread.sleep(2000);
		 	  vndrpage.clickvndrpayment();
		 	  Thread.sleep(2000);
		 	  vndrpage.typedesireddate(vndrpaymentdate);
		 	  */
		 	  
		 	  //DeleterequestApproveByAdmin_Vendorpayment();
		 	
		 }
		 @Test(priority = 2,enabled = false)
		 public void Deletevendorpayment() throws InterruptedException
		 {
			
				 LocalDate date= java.time.LocalDate.now();
				 vndrpage=new VendorPage(driver);
				  vndrpage.Gotovendorpayments();
				 Thread.sleep(2000);
				 vndrpage.DeleteVendorPaymentsEntriesnew();
		
		 }
		 //----*/
		 @AfterMethod
		 public void Logout() throws InterruptedException
		 {
		 	  LogoutPage logout=new LogoutPage(driver);
		 	  logout.clickusericon();
		 	  logout.clickLogout();
		 	  impliciteWait(30);
		 }
}
