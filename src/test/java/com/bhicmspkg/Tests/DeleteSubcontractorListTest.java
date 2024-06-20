package com.bhicmspkg.Tests;

import java.awt.Robot;
import java.io.IOException;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.bhicmspkg.Config.Config;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Pages.CompanyPage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.Pages.Masterpage;
import com.bhicmspkg.Pages.PurchaseItemMasterPage;
import com.bhicmspkg.Pages.PurchasePage;
import com.bhicmspkg.Pages.SubcontractorPage;
import com.bhicmspkg.Pages.UserPage;
import com.bhicmspkg.Pages.VendorPage;
import com.bhicmspkg.Pages.WarehousePage;
import com.bhicmspkg.TestBase.TestBase;

public class DeleteSubcontractorListTest extends TestBase{
	PurchaseItemMasterPage purchasemstr;
	 CompanyPage cmpnypge;
	 Masterpage mstr;
	 Robot robo;
	 LogoutPage logout;
	 Config con;
	 UserPage userpge;
	 PurchasePage puchpge;
	 JavascriptHelper js;
	 WarehousePage whse;
	 SubcontractorPage subcntrpge;
	 LoginPage bhilogin;
	 WarehousePage wh;
	private static Logger logger=LoggerHelper.getLogger(DeleteSubcontractorListTest.class);
	
	 @BeforeMethod
	  public void Login() throws InterruptedException, IOException {
		   bhilogin=new LoginPage(driver);
		  Config con=new Config(pr);
		  bhilogin.Login(con.Getusername(), con.Getpassword());
		  bhilogin.clickloginbtn();
		  Thread.sleep(4000);
		  logger.info("--------Login is doing------------");
		  
		 boolean status=bhilogin.verifysuccessfull();
		  	  if(status==true){
				
				Thread.sleep(2000);
				logger.info("==============login is sucessful=========================");
				Assert.assertTrue(true);
			}
			else{
				captureScreen(driver,"loginTest");
				 // Assert.assertTrue(false);
				Assert.assertTrue(false, "==============login is not sucessful=========================");
			}
		  	  
		  }
	 
	 @Test
	 public void DeleteSubcontractorList() throws InterruptedException
	 {
		 subcntrpge=new SubcontractorPage(driver);
		 subcntrpge.clicksubcntrmenu();
		 Thread.sleep(2000);
		 subcntrpge.clicksubcntrlst();
		 Thread.sleep(2000);
		 subcntrpge.DeleteSucontractorList();
		 Thread.sleep(2000);
			 
			 
	 }
	 @Test
	 public void DeleteSubcontractorQuotation() throws InterruptedException
	 {
		 subcntrpge=new SubcontractorPage(driver);
		 subcntrpge.clicksubcntrmenu();
		 Thread.sleep(2000);
		 subcntrpge.clicksubcontractorquotation();
		 Thread.sleep(2000);
		 subcntrpge.clicksubcntractionmenu();
		 impliciteWait(30);
		 subcntrpge.DeleteSucontractorList();
		 Thread.sleep(2000);
			 
			 
	 }
}
