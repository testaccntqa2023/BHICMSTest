package com.bhicmspkg.Tests;

import java.awt.Robot;
import java.io.IOException;
import java.time.LocalDate;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.bhicmspkg.Config.Config;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Pages.CompanyPage;
import com.bhicmspkg.Pages.HomePage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.Pages.Masterpage;
import com.bhicmspkg.Pages.ProjectcreationPage;
import com.bhicmspkg.Pages.PurchasePage;
import com.bhicmspkg.Pages.SubcontractorPage;
import com.bhicmspkg.Pages.VendorPage;
import com.bhicmspkg.TestBase.TestBase;

public class DeleteSubcontractorPaymentTest extends TestBase{
	 Masterpage mstr;
	 VendorPage vndrpge;
	 CompanyPage cmpnypge;
	 PurchasePage puchpge;
	 JavascriptHelper js;
	 
	 SubcontractorPage subcntr;
	 ProjectcreationPage pjtpge;
	 Robot robo;
		private static Logger logger=LoggerHelper.getLogger(DeleteSubcontractorPaymentTest.class);
		
		 @BeforeMethod
		  public void Login() throws InterruptedException, IOException {
			  LoginPage bhilogin=new LoginPage(driver);
			  Config con=new Config(pr);
			  bhilogin.Login(con.Getusername(), con.Getpassword());
			  bhilogin.clickloginbtn();
			  Thread.sleep(4000);
			  logger.info("--------Login is doing------------");
			  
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
		 
		 
@Test
public void Allunreconciliation() throws InterruptedException
{
	 Config con=new Config(pr);
	 String cmpnyname=con.Getcompanyname();
	 LocalDate date= java.time.LocalDate.now();
	 cmpnypge=new CompanyPage(driver);
	// String cmpnyname=cmpnypge.Getcompanyname();
	 Thread.sleep(2000);
	 System.out.println("company name "+cmpnyname);
	 Thread.sleep(2000);
	 pjtpge=new ProjectcreationPage(driver);
	 String pjtnme=pjtpge.Getprojectname();
	 Thread.sleep(2000);
	 Masterpage mstr=new Masterpage(driver);
	 mstr.clicksettingsmenu();
	 mstr.clickbnkreconciliation();
	 Thread.sleep(2000);
	 HomePage hmpge=new HomePage(driver);
	// //hmpge.clickhomebtn();
	 Thread.sleep(2000);
	// hmpge.clickpendingreconciiation();
	 Thread.sleep(2000);
	// hmpge.Reconciliationfilterwhcmpstatus(cmpnyname, "completed");
	 hmpge.Reconciliationfilterwhcmpstatus1("completed");
	  Thread.sleep(2000);
	 hmpge.Clickchangestatus();
	 
}
  @Test
  public void DeleteSubcontractorpayments() throws InterruptedException
  {
     LocalDate date= java.time.LocalDate.now();
     subcntr=new SubcontractorPage(driver);
	 subcntr.Gotosubcntrpaymentpge();
	 Thread.sleep(2000);
	 subcntr.DeleteSubcontractorPaymentsEntries1();
	 Thread.sleep(2000);
	/* cmpnypge=new CompanyPage(driver);
	 String cmpnyname=cmpnypge.Getcompanyname();
	 Thread.sleep(2000);
	 System.out.println("company name "+cmpnyname);
	 Thread.sleep(2000);
	 pjtpge=new ProjectcreationPage(driver);
	 String pjtnme=pjtpge.Getprojectname();
	 Thread.sleep(2000);*/
	 
	// subcntr.typedate();
	// Thread.sleep(2000);
	 //subcntr.DeleteSubcontractorPaymentsEntries();
	 
  }
  
	 @AfterMethod
	 public void Logout() throws InterruptedException
	 {
	 	  LogoutPage logout=new LogoutPage(driver);
	 	  logout.clickusericon();
	 	  logout.clickLogout();
	 	  Thread.sleep(2000);
	 }
}
