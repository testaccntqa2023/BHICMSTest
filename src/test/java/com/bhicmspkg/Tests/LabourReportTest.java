package com.bhicmspkg.Tests;

import java.awt.Robot;
import java.io.IOException;
import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.bhicmspkg.Config.Config;
import com.bhicmspkg.Helper.AlertHelper;
import com.bhicmspkg.Helper.GenericHelper;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Pages.CompanyPage;
import com.bhicmspkg.Pages.DailyExpensePage;
import com.bhicmspkg.Pages.LabourReportPage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.Pages.Masterpage;
import com.bhicmspkg.Pages.ProjectcreationPage;
import com.bhicmspkg.Pages.PurchasePage;
import com.bhicmspkg.Pages.SubcontractorPage;
import com.bhicmspkg.Pages.WarehousePage;
import com.bhicmspkg.TestBase.TestBase;

public class LabourReportTest extends TestBase{
	 CompanyPage cmpnypge;
	 Robot robo;
	 LogoutPage logout;
	 Config con;
	 JavascriptHelper js;
	 GenericHelper gh;
	 WarehousePage whse;
	 PurchasePage puchpge;
	 Masterpage mstr;
	 DailyExpensePage dexppge;
	 AlertHelper alert;
	private static Logger logger=LoggerHelper.getLogger(LabourReportTest.class);
	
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
	// /*-----------------(invocationCount = 3)
	 @Test
	 public void LabourreportCreate() throws InterruptedException
	 {
		 mstr=new Masterpage(driver);			
		 mstr.clicksettingsmenu();
		 logger.info("----------user click settings-----------");
		 cmpnypge=new CompanyPage(driver);
		 cmpnypge.clickcompany();
		 logger.info("----------user click company-----------");
		 String cmpnyname=cmpnypge.getlastcmpnyname();
		 impliciteWait(30);
		 System.out.println("company name "+cmpnyname);
		 mstr.clicksettingsmenu();
		 impliciteWait(30);
		 ProjectcreationPage pjtpge=new ProjectcreationPage(driver);
		 pjtpge.clicksettingspjt();
		 impliciteWait(30);
		 String pjtnme=pjtpge.Getlastprojectname(cmpnyname);
		 impliciteWait(30);
		SubcontractorPage subcntr=new SubcontractorPage(driver);
		subcntr.clicksubcntrmenu();
		 impliciteWait(30);
		subcntr.clicksubcntrlst();
		 impliciteWait(30);
		//String subcntrname=subcntr.Getsubcontrname();
		 String subcntrname=subcntr.Getsubcontrname1(cmpnyname);
		 impliciteWait(30);
		 LabourReportPage lbrrpt=new LabourReportPage(driver);
		 lbrrpt.clicklabourreportmenu();
		 impliciteWait(30);
		 lbrrpt.clickaddentriesbtn();
		 impliciteWait(30);
		 lbrrpt.sellbrcompany(cmpnyname);
		 impliciteWait(30);
		 lbrrpt.sellbrproject(pjtnme);
		 impliciteWait(30);
		 lbrrpt.selsubcntr(subcntrname);
		 impliciteWait(30);
		 lbrrpt.selexphead();
		 impliciteWait(30);
		 lbrrpt.typelbrdescription();
		 impliciteWait(30);
		 lbrrpt.typemason();
		 impliciteWait(30);
		 lbrrpt.typewagespersqfeet();
		 impliciteWait(30);
		 lbrrpt.typewagerate();
		 Thread.sleep(3000);
		 lbrrpt.clickaddbtn();
		 Thread.sleep(3000); 
	 }
	 
	///*------ when try to edit shows object error
	 @Test
	 public void LabourreportEdit() throws InterruptedException
	 {
		 LabourReportPage lbrrpt=new LabourReportPage(driver);
		 lbrrpt.clicklabourreportmenu();
		 impliciteWait(30);
		 lbrrpt.clickactionmenu();
		 impliciteWait(30);
		 lbrrpt.clickEdit();
		 impliciteWait(30);
		 lbrrpt.typelbrdescription();
		 impliciteWait(30);
		 
		 lbrrpt.clickupdatebtn();
		 impliciteWait(30);
	//	 AlertHelper alert=new AlertHelper(driver);
		// alert.AcceptAlertIfPresent();
		//Thread.sleep(3000);
		//driver.navigate().refresh();
	 }
	
	 
	 @AfterMethod
	 public void Logout() throws InterruptedException
	 {
	 	 
	 	  logout=new LogoutPage(driver);
	 	  logout.clickusericon();
	 	  logout.clickLogout();
	 	  impliciteWait(30);
	 }
}
