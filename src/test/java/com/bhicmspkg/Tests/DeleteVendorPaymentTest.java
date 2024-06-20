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
import com.bhicmspkg.Pages.DayBookPage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.Pages.Masterpage;
import com.bhicmspkg.Pages.ProjectcreationPage;
import com.bhicmspkg.Pages.PurchasePage;
import com.bhicmspkg.Pages.SubcontractorPage;
import com.bhicmspkg.Pages.VendorPage;
import com.bhicmspkg.TestBase.TestBase;

public class DeleteVendorPaymentTest extends TestBase{
	 Masterpage mstr;
	 VendorPage vndrpge;
	 CompanyPage cmpnypge;
	 PurchasePage puchpge;
	 JavascriptHelper js;
	 
	 SubcontractorPage subcntr;
	 ProjectcreationPage pjtpge;
	 Robot robo;
		private static Logger logger=LoggerHelper.getLogger(DeleteVendorPaymentTest.class);
		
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
		 public void DeleteVendorpaymententries() throws InterruptedException
		 {
			 LocalDate date= java.time.LocalDate.now();
			/* cmpnypge=new CompanyPage(driver);
			 String cmpnyname=cmpnypge.Getcompanyname();
			 Thread.sleep(2000);
			 System.out.println("company name "+cmpnyname);
			 Thread.sleep(2000);
			 pjtpge=new ProjectcreationPage(driver);
			 String pjtnme=pjtpge.Getprojectname();
			 Thread.sleep(2000);*/
			  vndrpge=new VendorPage(driver);
			 vndrpge.Gotovendorpayments();
			 Thread.sleep(2000);
			// vndrpge.typedate();
			 //Thread.sleep(2000);
			 vndrpge.DeleteVendorPaymentsEntriesnew();
			// vndrpge.DeleteVendorPaymentsEntries1();
			 //vndrpge.DeleteVendorPaymentsEntries();
			 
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
