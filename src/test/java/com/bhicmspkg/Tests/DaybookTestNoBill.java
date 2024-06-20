package com.bhicmspkg.Tests;

import java.awt.AWTException;
import java.io.IOException;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.bhicmspkg.Config.Config;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Pages.CashbalancePage;
import com.bhicmspkg.Pages.CompanyPage;
import com.bhicmspkg.Pages.DayBookPage;
import com.bhicmspkg.Pages.HomePage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.Pages.Masterpage;
import com.bhicmspkg.Pages.ProjectcreationPage;
import com.bhicmspkg.Pages.PurchasePage;
import com.bhicmspkg.Pages.SubcontractorPage;
import com.bhicmspkg.Pages.VendorPage;
import com.bhicmspkg.TestBase.TestBase;

public class DaybookTestNoBill extends TestBase{
	 Masterpage mstr;
	 DayBookPage daybookpge;
	 CompanyPage cmpnypge;
	 PurchasePage puchpge;
	 JavascriptHelper js;
	 VendorPage vndrpage;
	 SubcontractorPage subcntr;
	 ProjectcreationPage pjtpge;
		private static Logger logger=LoggerHelper.getLogger(DaybookTest.class);
		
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
public void DaybookCashtransaction() throws InterruptedException, IOException, AWTException
		 {
			 Daybook_AddEntriesNOpubill();
			 Thread.sleep(2000);
		 	 daybookpge.seldbtranshead("Cash");
		 	Thread.sleep(2000);
		 	daybookpge.typeamount();
		 	 daybookpge.typedaybookdescr();
		 	 Thread.sleep(2000);
		 	 daybookpge.seldbpurtype("Full Paid");
		 	Thread.sleep(2000);
		 	daybookpge.clickdbaddbtn();
		 	Thread.sleep(2000);
		 	logger.info("-------Daybook cash transaction done successfully!!-----------");
		 	
	 		//Assert.assertTrue(true);
		 }
@Test
public void DaybookCredittransaction() throws InterruptedException, IOException, AWTException
		 {
			 Daybook_AddEntriesNOpubill();
			 Thread.sleep(2000);
		 	 daybookpge.seldbtranshead("Credit");
		 	Thread.sleep(2000);
		 	daybookpge.typeamount();
		 	 daybookpge.typedaybookdescr();
		 	 Thread.sleep(2000);
		 	// daybookpge.seldbpurtype("Full Paid");
		 	//Thread.sleep(2000);
		 	daybookpge.clickdbaddbtn();
		 	Thread.sleep(3000);
		 	logger.info("-------Daybook cash transaction done successfully!!-----------");
		 	
	 		//Assert.assertTrue(true);
		 }
@Test
public void DaybookChequetransaction() throws InterruptedException, IOException, AWTException
		 {
			 Daybook_AddEntriesNOpubill();
			 Thread.sleep(2000);
		 	 daybookpge.seldbtranshead("Cheque/Online Payment");
		 	Thread.sleep(2000);
		 	daybookpge.typeamount();
		 	 daybookpge.typedaybookdescr();
		 	 Thread.sleep(2000);
		 	daybookpge.seldbpurtype("Full Paid");
		 	Thread.sleep(2000);
		 	daybookpge.seldbbank();
			Thread.sleep(2000);
			daybookpge.typechkno();
			Thread.sleep(2000);
			daybookpge.clickdbaddbtn();
			Thread.sleep(2000);
		 }
public void Daybook_AddEntriesNOpubill() throws InterruptedException, IOException
{
	/* puchpge=new PurchasePage(driver);
	 //String lastbillno=puchpge.Getpubillno1();
	Thread.sleep(2000);
	String lastbillvndr=puchpge.Getpubillvndrname();
	Thread.sleep(2000);*/
	cmpnypge=new CompanyPage(driver);
	 String cmpnyname=cmpnypge.Getcompanyname();
	 Thread.sleep(2000);
	 System.out.println("company name "+cmpnyname);
	 Thread.sleep(2000);
	 pjtpge=new ProjectcreationPage(driver);
	 String pjtnme=pjtpge.Getprojectname();
	 Thread.sleep(2000);
	 vndrpage=new VendorPage(driver);
	 vndrpage.clickvendorsmenu();
	  Thread.sleep(2000);
	  vndrpage.clickvendorslist();
	  Thread.sleep(2000);
	  String vndrnme=vndrpage.getvndorname(cmpnyname);
	  Thread.sleep(2000);
	  vndrpage.clickvendoredit(vndrnme);
	  Thread.sleep(2000);
	  js=new JavascriptHelper(driver);
	  js.scrollDownByPixel();
	  Thread.sleep(2000);
	  vndrpage.selcompany(cmpnyname);
	  Thread.sleep(2000);
	  vndrpage.clickvndrsavebtn();
	  Thread.sleep(2000);
	 Thread.sleep(2000);
	 daybookpge=new DayBookPage(driver);
	 daybookpge.clickdaybook();
	Thread.sleep(2000);
	daybookpge.clickdaybookadd();
	Thread.sleep(2000);
	daybookpge.clickdaybookselcmpny();
	Thread.sleep(2000);
	daybookpge.typevalue(cmpnyname);
	 Thread.sleep(2000);
	 daybookpge.seldayproject(pjtnme);
	 Thread.sleep(2000);
	 daybookpge.selexphead("ceiling");
	 Thread.sleep(2000);
	 daybookpge.selvndrname(vndrnme);
	 Thread.sleep(2000);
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
