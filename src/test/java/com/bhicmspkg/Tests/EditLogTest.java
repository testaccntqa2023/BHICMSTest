package com.bhicmspkg.Tests;

import java.awt.AWTException;
import java.awt.Robot;
import java.io.IOException;

import org.apache.commons.lang.RandomStringUtils;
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

public class EditLogTest extends TestBase{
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
@Test(priority = 2)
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
@Test(priority=3)
public void VerifyEditLogof_Vendorpaymentedit() throws InterruptedException, IOException
{
	
	vndrpage=new VendorPage(driver);
	  vndrpage.clickvendorsmenu();
	  Thread.sleep(2000);
	  vndrpage.clickvndrpayment();
	  Thread.sleep(2000);
	  int vendoramount=vndrpage.Getvendoramount();
	  String editdata="Vendor Payment";
	  String vendorpaymentdate=vndrpage.Getvendorpaymentdate();
	  int vndrpaymntid=vndrpage.Getvendorpaymentid();
	  vndrpage.Editvendorpayment();
	  Thread.sleep(2000);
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
 	  homepge.Approveeditrequest(vendorpaymentdate,editdata);
 	  
 	  Masterpage mstr=new Masterpage(driver);
	  mstr.clicksettingsmenu();
	  mstr.clickupdatedeletelog();
	 con=new Config(pr);
	 String subcntrpaymentdate=con.GetVendorpaymentdate();
	 String updatedeleteuer=con.Getusername();
	 String dayfrom=con.Getdayfrom();
	 String dayto=con.Getdayto();
	 String month=con.GetMonth();
	 String Year=con.GetYear();
	  updelpge=new UpdateDeletePage(driver);
	  updelpge.clickfromdate();
	  dateselect=new Dateselectionhelper(driver);
	  dateselect.selectDatewpr(dayfrom,month,Year);
	  updelpge=new UpdateDeletePage(driver);
	  updelpge.clicktodate();
	  dateselect=new Dateselectionhelper(driver);
	  dateselect.selectDatewpr(dayto,month,Year);
	  updelpge=new UpdateDeletePage(driver);
	  updelpge.selectuser(updatedeleteuer);
	  updelpge.clickgobutton();
	  boolean status=updelpge.Verifypaymentid(vndrpaymntid);//vndrpaymntid--------------change
	 Thread.sleep(2000);
	  if(status==true)
	  {
		  logger.info("---the edited log contains edited vendorpayment data!!!---");
		  Assert.assertTrue(true);
	  }
	  else
	  {
		  logger.info("---the edited log contains edited vendorpayment data!!!---");
		  Assert.assertTrue(false);
	  }
}
@Test(priority = 4)
public void SubcontractorQuotationCreation() throws InterruptedException, AWTException, IOException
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
@Test(priority = 5)
public void Subcontractorquotationstagecreation() throws IOException, InterruptedException
{
	LoadProperties();
	 Config con=new Config(pr);
	 subcntr=new SubcontractorPage(driver);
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
	  String subcntrquotno=subcntr.Getsubcontrquotationno();
	  subcntr.clicksubcntrmenu();
	  subcntr.clicksubcntrquotedit(subcntrquotno);
	  subcntr.Typestagename();
	  subcntr.Typestagepercentage();
	  subcntr.clickstagesavebtn();
}
@Test(priority = 6)
public void SubcontractorBillCreation() throws IOException, InterruptedException
{
	LoadProperties();
	 Config con=new Config(pr);
	 subcntr=new SubcontractorPage(driver);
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
	  String subcntrquotno=subcntr.Getsubcontrquotationno();
	  subcntr.clicksubcntrmenu();
	  subcntr.clicksubcntrbill();
	  subcntr.clickaddnewbillbutton();
	  subcntr.selsubcntrbillcmpny(cmpnyname);
		 impliciteWait(30);
		 subcntr.selsubcntrbillpjt(pjtnme);
		 impliciteWait(30);
		 subcntr.selsubcntrbillcntrname(subcontrname);
		 logger.info("--------select sub contractor name------");
		 subcntr.selsubcntrbillquotno(subcntrquotno);
		 logger.info("--------select sub contractor bill quot no------");
		// subcntr.typesubcntrbillno(subcntrbillno);
		 subcntr.selsubcntrbillstage();
		 subcntr.typesubcntrbillno(RandomStringUtils.randomNumeric(5));
		 impliciteWait(30);
		 logger.info("--------type the subcontractor bill number------");
		 subcntr.typesubcntrbilldate();
		 logger.info("--------type the subcontractor bill date------");
		 subcntr.clicksubcntrbillcreatebtn();
		 logger.info("--------click subcontractor save button-----");
		 logger.info("-----Subcontractor bill created successfully!!-------------");
}
@Test(priority = 7)
public void SubcontractorpaymentCash() throws InterruptedException, IOException
{
	subcntrpge=new SubcontractorPage(driver);
	subcnttest=new SubcontractorTest();
	subcnttest.Subcontractor_cashpaymnt();
	Thread.sleep(2000);

}
@Test(priority = 8)
public void VerifySubcontractorpayment_Editlog() throws InterruptedException
{
	subcntrpge=new SubcontractorPage(driver);
	subcntrpge.clicksubcntractmenu();
	  Thread.sleep(2000);
	  subcntrpge.clicksubcntrpaymnt();
	  Thread.sleep(2000);
	  int subcntramount=subcntrpge.Getsubcntrpaymntamnt();
	  String editdata="Subcontractor Payment";
	  String subcntrpaymentdate=subcntrpge.Getsubcntrpaymentdate();
	  int subcntrpaymntid=subcntrpge.Getsubcntrpaymentid();
	  subcntrpge.editsubontractorpayment();
	  Thread.sleep(2000);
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
	  homepge.Approveeditrequest(subcntrpaymentdate,editdata);
	  
	  Masterpage mstr=new Masterpage(driver);
	  mstr.clicksettingsmenu();
	  mstr.clickupdatedeletelog();
	 con=new Config(pr);
	 subcntrpaymentdate=con.Getpaymentdate();
	 String updatedeleteuer=con.Getusername();
	 String dayfrom=con.Getdayfrom();
	 String dayto=con.Getdayto();
	 String month=con.GetMonth();
	 String Year=con.GetYear();
	  updelpge=new UpdateDeletePage(driver);
	  updelpge.clickfromdate();
	  dateselect=new Dateselectionhelper(driver);
	  dateselect.selectDatewpr(dayfrom,month,Year);
	  updelpge=new UpdateDeletePage(driver);
	  updelpge.clicktodate();
	  dateselect=new Dateselectionhelper(driver);
	  dateselect.selectDatewpr(dayto,month,Year);
	  updelpge=new UpdateDeletePage(driver);
	  updelpge.selectuser(updatedeleteuer);
	  updelpge.clickgobutton();
	  boolean status=updelpge.Verifypaymentid(subcntrpaymntid);//subcntrpaymntid--------------change
	 Thread.sleep(2000);
	  if(status==true)
	  {
		  logger.info("---the edited log contains edited subcontratorpayment data!!!---");
		  Assert.assertTrue(true);
	  }
	  else
	  {
		  logger.info("---the edited log contains edited subcontratorpayment data!!!---");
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
