package com.bhicmspkg.Tests;

import java.awt.Robot;
import java.io.IOException;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.bhicmspkg.Config.Config;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Pages.CompanyPage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.Pages.Masterpage;
import com.bhicmspkg.Pages.ProjectcreationPage;
import com.bhicmspkg.Pages.PurchasePage;
import com.bhicmspkg.Pages.SalesPage;
import com.bhicmspkg.Pages.SubcontractorPage;
import com.bhicmspkg.Pages.VendorPage;
import com.bhicmspkg.TestBase.TestBase;

public class DeleteSalesInvoiceTest extends TestBase{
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
		 public void DeleteSalesInvoiceTest() throws InterruptedException
		 {
			 Config con=new Config(pr);
			 String cmpnyname=con.Getcompanyname();
			 logger.info("----------Company name is ----"+cmpnyname);
			 Thread.sleep(2000);
			 mstr=new Masterpage(driver);
			 mstr.clicksettingsmenu();
			 Thread.sleep(2000);
			 pjtpge=new ProjectcreationPage(driver);
			 pjtpge.clicksettingspjt();
			 Thread.sleep(2000);
			 String pjtnme=pjtpge.getlastprojectname();
			 Thread.sleep(2000);
			 SalesPage salespge=new SalesPage(driver);
			 salespge.clickSalesmenu();
			 Thread.sleep(2000);
			 salespge.clicksalessalesmenu();
			 Thread.sleep(2000);
			salespge.ClicksalesDelete(cmpnyname, pjtnme);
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
