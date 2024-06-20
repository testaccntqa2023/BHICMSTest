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
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Pages.CompanyPage;
import com.bhicmspkg.Pages.HomePage;
import com.bhicmspkg.Pages.LabourReportPage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.Pages.Masterpage;
import com.bhicmspkg.Pages.ProjectcreationPage;
import com.bhicmspkg.Pages.PurchasePage;
import com.bhicmspkg.Pages.SubcontractorPage;
import com.bhicmspkg.Pages.UserPage;
import com.bhicmspkg.Pages.WarehousePage;
import com.bhicmspkg.TestBase.TestBase;

public class SubcontractorLabourReportTest extends TestBase{
		 CompanyPage cmpnypge;
		 Masterpage mstr;
		 Robot robo;
		 LogoutPage logout;
		 Config con;
		 UserPage userpge;
		 PurchasePage puchpge;
		 JavascriptHelper js;
		 WarehousePage whse;
		 SubcontractorPage subcntr;
		 AlertHelper alert;
		 HomePage hmpge;
		 ProjectcreationPage pjtpge;
		 SubcontractorPage subcntrpge;
		 LabourReportPage lbrpge;
		private static Logger logger=LoggerHelper.getLogger(SubcontractorLabourReportTest.class);
		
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
public void SubcontractorLAbourCashpayment() throws InterruptedException
	{
	cmpnypge=new CompanyPage(driver);
	String cmpnyname=cmpnypge.Getcompanyname();
	 Thread.sleep(2000);
	 System.out.println("company name "+cmpnyname);
	 Thread.sleep(2000);
	 pjtpge=new ProjectcreationPage(driver);
	 String pjtnme=pjtpge.Getlastprojectname(cmpnyname);
	 Thread.sleep(2000);
	 //SubcontractorTest subcntrtest=new SubcontractorTest();
	 //subcntrtest.SubcontractorCReation();
	 //Thread.sleep(2000);
	 LabourReportTest lbrtest=new LabourReportTest();
	 lbrtest.LabourreportCreate();
	 Thread.sleep(2000);
	 //Creating labour entry
	 logger.info("Creating labour entry...........");
	
	 logger.info("Labour entry created..........");	
	 Thread.sleep(2000);
	 
	 subcntrpge=new SubcontractorPage(driver);
	 int labouramount=subcntrpge.Getlbramount();
	 Thread.sleep(2000);
     logger.info("Getting labour amount.........");	
	 subcntrpge=new SubcontractorPage(driver);
	 String subcontrname=subcntrpge.Getsubcontractorname(); 
	 Thread.sleep(2000);
	 
	 subcntrpge.Getsubcontractorpaymntfilterreport(subcontrname,cmpnyname,pjtnme);
	 Thread.sleep(2000);
	 js=new JavascriptHelper(driver);
	 js.scrollDownByPixel();
	 int currenttotallbramntpaidsubcntrpt=0;
	 int currentbalancelbramnttosubcntr=0;
	 int rowcnt=subcntrpge.Getlbrrptrowcount();
	 if(rowcnt==0)
	 {
		 currenttotallbramntpaidsubcntrpt=0;
		 currentbalancelbramnttosubcntr=0;
	 }
	 else {
	  currenttotallbramntpaidsubcntrpt=subcntrpge.Gettotallbramntpaidsubcntrrpt();
	 Thread.sleep(2000);
	 logger.info("Previous total labour amount displayed in the subcontractor payment report is "+currenttotallbramntpaidsubcntrpt);
	 currentbalancelbramnttosubcntr=subcntrpge.Getbalancelbramnttosubcntrrpt();
	 }
	 Thread.sleep(2000);
	 logger.info("Current balance amount displayed in the subcontractor payment report is "+currentbalancelbramnttosubcntr);
	 logger.info("Creating labour cash payment entries....");
	 SubcontractorlbrTest subcntrlbrtst=new SubcontractorlbrTest();
	 subcntrlbrtst.SubcontractorlbrCashpaymnt();
	 Thread.sleep(3000);
	 int lbramntsubpaymnt=subcntrpge.Getsubcntrpaymntamnt();
     logger.info("After subcontractor payment without a quotation labour amount is  "+lbramntsubpaymnt);
     int expbalance=0;
     int exptotallbramntpaidsubcntrpt=0;
	 if(currentbalancelbramnttosubcntr==0)//&&lbramntsubpaymnt>=labouramount)
	 {
		 expbalance =lbramntsubpaymnt-labouramount;
		 logger.info("Expecting balance amount for the first labour payment "+expbalance);
		  exptotallbramntpaidsubcntrpt=currenttotallbramntpaidsubcntrpt+lbramntsubpaymnt;
	 }
	 if(currentbalancelbramnttosubcntr==0&&lbramntsubpaymnt<labouramount)
	 {
		 expbalance =labouramount-lbramntsubpaymnt;
		 logger.info("Expecting balance amount for the first labour payment "+expbalance);
		  exptotallbramntpaidsubcntrpt=currenttotallbramntpaidsubcntrpt+lbramntsubpaymnt;
	 }
	 if(currentbalancelbramnttosubcntr<0)//labouramount>lbramntsubpaymnt
	 {
		// expbalance=labouramount-lbramntsubpaymnt;
		 expbalance=currentbalancelbramnttosubcntr+lbramntsubpaymnt;
		 logger.info("Expecting balance amount for the first labour payment "+expbalance);
		  exptotallbramntpaidsubcntrpt=currenttotallbramntpaidsubcntrpt+lbramntsubpaymnt;
	 }
	 if(currentbalancelbramnttosubcntr>0)
	 {
		 expbalance=currentbalancelbramnttosubcntr+lbramntsubpaymnt;
		 logger.info("Expecting balance amount for the first labour payment "+expbalance);
		 exptotallbramntpaidsubcntrpt=currenttotallbramntpaidsubcntrpt+lbramntsubpaymnt;
	 }
	    
     subcntrpge.Getsubcontractorpaymntfilterreport(subcontrname,cmpnyname,pjtnme);
 	Thread.sleep(2000);
 	 js=new JavascriptHelper(driver);
 	 js.scrollDownByPixel();
	 int actualtotallbramntpaidsubcntrpt=subcntrpge.Gettotallbramntpaidsubcntrrpt();
	 Thread.sleep(2000);
	 logger.info("Previous total labour amount displayed in the subcontractor payment report is "+currenttotallbramntpaidsubcntrpt);
	 
	 if(exptotallbramntpaidsubcntrpt==actualtotallbramntpaidsubcntrpt)
	 {
		 logger.info("Expected total lbr amount in the report "+exptotallbramntpaidsubcntrpt);
		 logger.info("Actual total lbr amount in the report "+actualtotallbramntpaidsubcntrpt);
		 logger.info("Expected and actual total labour amount is displayed correctly in the subcontractor payment reportreport");
		 Assert.assertTrue(true);
	 }
	int actualbalancelbramnttosubcntr=subcntrpge.Getbalancelbramnttosubcntrrpt();
	 Thread.sleep(2000);
	
	 logger.info("Current balance amount displayed in the subcontractor payment report is "+currentbalancelbramnttosubcntr);
	 if(expbalance==actualbalancelbramnttosubcntr)
	 {
		 logger.info("Expected balance lbr amount in the report "+expbalance);
		 logger.info("Actual balance lbr amount in the report "+actualbalancelbramnttosubcntr);
		 logger.info("Expected and actual balance labour amount is displayed correctly in the subcontractor payment reportreport");
		 Assert.assertTrue(true);
	 }
	}

@Test
public void SubcontractorLAbourChequepayment() throws InterruptedException
	{
	cmpnypge=new CompanyPage(driver);
	String cmpnyname=cmpnypge.Getcompanyname();
	 Thread.sleep(2000);
	 System.out.println("company name "+cmpnyname);
	 Thread.sleep(2000);
	 pjtpge=new ProjectcreationPage(driver);
	 String pjtnme=pjtpge.Getlastprojectname(cmpnyname);
	 Thread.sleep(2000);
	 //SubcontractorTest subcntrtest=new SubcontractorTest();
	 //subcntrtest.SubcontractorCreation();
	// Thread.sleep(2000);
	 LabourReportTest lbrtest=new LabourReportTest();
	 lbrtest.LabourreportCreate();
	 Thread.sleep(2000);
	 //Creating labour entry
	 logger.info("Creating labour entry...........");
	
	 logger.info("Labour entry created..........");	
	 Thread.sleep(2000);
	 
	 subcntrpge=new SubcontractorPage(driver);
	 int labouramount=subcntrpge.Getlbramount();
	 Thread.sleep(2000);
     logger.info("Getting labour amount.........");	
	 subcntrpge=new SubcontractorPage(driver);
	 String subcontrname=subcntrpge.Getsubcontractorname1(cmpnyname); 
	 Thread.sleep(2000);
	 
	 subcntrpge.Getsubcontractorpaymntfilterreport(subcontrname,cmpnyname,pjtnme);
	 Thread.sleep(2000);
	 js=new JavascriptHelper(driver);
	 js.scrollDownByPixel();
	 int currenttotallbramntpaidsubcntrpt=0;
	 int currentbalancelbramnttosubcntr=0;
	 int rowcnt=subcntrpge.Getlbrrptrowcount();
	 if(rowcnt==0)
	 {
		 currenttotallbramntpaidsubcntrpt=0;
		 currentbalancelbramnttosubcntr=0;
	 }
	 else {
	  currenttotallbramntpaidsubcntrpt=subcntrpge.Gettotallbramntpaidsubcntrrpt();
	 Thread.sleep(2000);
	 logger.info("Previous total labour amount displayed in the subcontractor payment report is "+currenttotallbramntpaidsubcntrpt);
	 currentbalancelbramnttosubcntr=subcntrpge.Getbalancelbramnttosubcntrrpt();
	 }
	 Thread.sleep(2000);
	 logger.info("Current balance amount displayed in the subcontractor payment report is "+currentbalancelbramnttosubcntr);
	 logger.info("Creating labour cash payment entries....");
	 SubcontractorlbrTest subcntrlbrtst=new SubcontractorlbrTest();
	 subcntrlbrtst.SubcontractorlbrChequepaymnt();
	 Thread.sleep(3000);
	 subcntrpge=new SubcontractorPage(driver);
	 subcntrpge.clicksubcntrmenu();
	 Thread.sleep(2000);
	 subcntrpge.clicksubcntrpaymnt();
	 Thread.sleep(2000);
	 int lbramntsubpaymnt=subcntrpge.Getsubcntrpaymntamnt();
     logger.info("After subcontractor payment without a quotation labour amount is  "+lbramntsubpaymnt);
     int expbalance=0;
     int exptotallbramntpaidsubcntrpt=0;
	 if(currentbalancelbramnttosubcntr==0)//&&lbramntsubpaymnt>=labouramount)
	 {
		 expbalance =lbramntsubpaymnt-labouramount;
		 logger.info("Expecting balance amount for the first labour payment "+expbalance);
		  exptotallbramntpaidsubcntrpt=currenttotallbramntpaidsubcntrpt+lbramntsubpaymnt;
	 }
	 if(currentbalancelbramnttosubcntr==0&&lbramntsubpaymnt<labouramount)
	 {
		 expbalance =labouramount-lbramntsubpaymnt;
		 logger.info("Expecting balance amount for the first labour payment "+expbalance);
		  exptotallbramntpaidsubcntrpt=currenttotallbramntpaidsubcntrpt+lbramntsubpaymnt;
	 }
	 if(currentbalancelbramnttosubcntr<0)//labouramount>lbramntsubpaymnt
	 {
		// expbalance=labouramount-lbramntsubpaymnt;
		 expbalance=currentbalancelbramnttosubcntr+lbramntsubpaymnt;
		 logger.info("Expecting balance amount for the first labour payment "+expbalance);
		  exptotallbramntpaidsubcntrpt=currenttotallbramntpaidsubcntrpt+lbramntsubpaymnt;
	 }
	 if(currentbalancelbramnttosubcntr>0)
	 {
		 expbalance=currentbalancelbramnttosubcntr+lbramntsubpaymnt;
		 logger.info("Expecting balance amount for the first labour payment "+expbalance);
		 exptotallbramntpaidsubcntrpt=currenttotallbramntpaidsubcntrpt+lbramntsubpaymnt;
	 }
	    
     subcntrpge.Getsubcontractorpaymntfilterreport(subcontrname,cmpnyname,pjtnme);
 	Thread.sleep(2000);
 	 js=new JavascriptHelper(driver);
 	 js.scrollDownByPixel();
	 int actualtotallbramntpaidsubcntrpt=subcntrpge.Gettotallbramntpaidsubcntrrpt();
	 Thread.sleep(2000);
	 logger.info("Previous total labour amount displayed in the subcontractor payment report is "+currenttotallbramntpaidsubcntrpt);
	 
	 if(exptotallbramntpaidsubcntrpt==actualtotallbramntpaidsubcntrpt)
	 {
		 logger.info("Expected total lbr amount in the report "+exptotallbramntpaidsubcntrpt);
		 logger.info("Actual total lbr amount in the report "+actualtotallbramntpaidsubcntrpt);
		 logger.info("Expected and actual total labour amount is displayed correctly in the subcontractor payment reportreport");
		 Assert.assertTrue(true);
	 }
	int actualbalancelbramnttosubcntr=subcntrpge.Getbalancelbramnttosubcntrrpt();
	 Thread.sleep(2000);
	
	 logger.info("Current balance amount displayed in the subcontractor payment report is "+currentbalancelbramnttosubcntr);
	 if(expbalance==actualbalancelbramnttosubcntr)
	 {
		 logger.info("Expected balance lbr amount in the report "+expbalance);
		 logger.info("Actual balance lbr amount in the report "+actualbalancelbramnttosubcntr);
		 logger.info("Expected and actual balance labour amount is displayed correctly in the subcontractor payment reportreport");
		 Assert.assertTrue(true);
	 }
	}

@Test
public void SubcontractorLAbourCreditpayment() throws InterruptedException
	{
	cmpnypge=new CompanyPage(driver);
	String cmpnyname=cmpnypge.Getcompanyname();
	 Thread.sleep(2000);
	 System.out.println("company name "+cmpnyname);
	 Thread.sleep(2000);
	 pjtpge=new ProjectcreationPage(driver);
	 String pjtnme=pjtpge.Getlastprojectname(cmpnyname);
	 Thread.sleep(2000);
	// SubcontractorTest subcntrtest=new SubcontractorTest();
	// subcntrtest.SubcontractorCreation();
	 //Thread.sleep(2000);
	 LabourReportTest lbrtest=new LabourReportTest();
	 lbrtest.LabourreportCreate();
	 //Creating labour entry
	 logger.info("Creating labour entry...........");
	 logger.info("Labour entry created..........");	
	 Thread.sleep(2000);
	  subcntrpge=new SubcontractorPage(driver);
	/* subcntrpge.clicksubcntrmenu();
	 Thread.sleep(2000);
	 subcntrpge.clicksubcntrpaymnt();
	 Thread.sleep(2000);*/


	 int labouramount=subcntrpge.Getlbramount();
	 Thread.sleep(2000);
     logger.info("Getting labour amount.........");	
	// subcntrpge=new SubcontractorPage(driver);
	 String subcontrname=subcntrpge.Getsubcontractorname(); 
	 Thread.sleep(2000);
	 
	 subcntrpge.Getsubcontractorpaymntfilterreport(subcontrname,cmpnyname,pjtnme);
	 Thread.sleep(2000);
	 js=new JavascriptHelper(driver);
	 js.scrollDownByPixel();
	 int currenttotallbramntpaidsubcntrpt;
	 int currentbalancelbramnttosubcntr;
	 int rowcnt=subcntrpge.Getlbrrptrowcount();
	 if(rowcnt==0)
	 {
		 currenttotallbramntpaidsubcntrpt=0;
		 currentbalancelbramnttosubcntr=0;
	 }
	 else {
	  currenttotallbramntpaidsubcntrpt=subcntrpge.Gettotallbramntpaidsubcntrrpt();
	 Thread.sleep(2000);
	 logger.info("Previous total labour amount displayed in the subcontractor payment report is "+currenttotallbramntpaidsubcntrpt);
	 currentbalancelbramnttosubcntr=subcntrpge.Getbalancelbramnttosubcntrrpt();
	 }
	 Thread.sleep(2000);
	 logger.info("Current balance amount displayed in the subcontractor payment report is "+currentbalancelbramnttosubcntr);
	 logger.info("Creating labour cash payment entries....");
	 SubcontractorlbrTest subcntrlbrtst=new SubcontractorlbrTest();
	 subcntrlbrtst.SubcontractorlbrCreditpaymnt();
	 Thread.sleep(2000);
	 subcntrpge=new SubcontractorPage(driver);
	 subcntrpge.clicksubcntrmenu();
	 Thread.sleep(2000);
	 subcntrpge.clicksubcntrpaymnt();
	 Thread.sleep(2000);
	 int lbramntsubpaymnt=subcntrpge.Getsubcntrpaymntamnt();
     logger.info("After subcontractor payment without a quotation labour amount is  "+lbramntsubpaymnt);
     int expbalance=0;
     int exptotallbramntpaidsubcntrpt=0;
	 if(currentbalancelbramnttosubcntr==0)//&&lbramntsubpaymnt>=labouramount)
	 {
		 expbalance =lbramntsubpaymnt-labouramount;
		 logger.info("Expecting balance amount for the first labour payment "+expbalance);
		 exptotallbramntpaidsubcntrpt=currenttotallbramntpaidsubcntrpt+lbramntsubpaymnt;
	 }
	 if(currentbalancelbramnttosubcntr==0&&lbramntsubpaymnt<labouramount)
	 {
		 expbalance =labouramount-lbramntsubpaymnt;
		 logger.info("Expecting balance amount for the first labour payment "+expbalance);
		  exptotallbramntpaidsubcntrpt=currenttotallbramntpaidsubcntrpt+lbramntsubpaymnt;
	 }
	 if(currentbalancelbramnttosubcntr<0)//labouramount>lbramntsubpaymnt
	 {
		// expbalance=labouramount-lbramntsubpaymnt;
		 expbalance=currentbalancelbramnttosubcntr+lbramntsubpaymnt;
		 logger.info("Expecting balance amount for the first labour payment "+expbalance);
		  exptotallbramntpaidsubcntrpt=currenttotallbramntpaidsubcntrpt+lbramntsubpaymnt;
	 }
	 if(currentbalancelbramnttosubcntr>0)
	 {
		 expbalance=currentbalancelbramnttosubcntr+lbramntsubpaymnt;
		 logger.info("Expecting balance amount for the first labour payment "+expbalance);
		 exptotallbramntpaidsubcntrpt=currenttotallbramntpaidsubcntrpt+lbramntsubpaymnt;
	 }
	    
     subcntrpge.Getsubcontractorpaymntfilterreport(subcontrname,cmpnyname,pjtnme);
 	Thread.sleep(2000);
 	 js=new JavascriptHelper(driver);
 	 js.scrollDownByPixel();
	 int actualtotallbramntpaidsubcntrpt=subcntrpge.Gettotallbramntpaidsubcntrrpt();
	 Thread.sleep(2000);
	 logger.info("Previous total labour amount displayed in the subcontractor payment report is "+currenttotallbramntpaidsubcntrpt);
	 
	 if(exptotallbramntpaidsubcntrpt==actualtotallbramntpaidsubcntrpt)
	 {
		 logger.info("Expected total lbr amount in the report "+exptotallbramntpaidsubcntrpt);
		 logger.info("Actual total lbr amount in the report "+actualtotallbramntpaidsubcntrpt);
		 logger.info("Expected and actual total labour amount is displayed correctly in the subcontractor payment reportreport");
		 Assert.assertTrue(true);
	 }
	int actualbalancelbramnttosubcntr=subcntrpge.Getbalancelbramnttosubcntrrpt();
	 Thread.sleep(2000);
	
	 logger.info("Current balance amount displayed in the subcontractor payment report is "+actualbalancelbramnttosubcntr);
	 if(expbalance==actualbalancelbramnttosubcntr)
	 {
		 logger.info("Expected balance lbr amount in the report "+expbalance);
		 logger.info("Actual balance lbr amount in the report "+actualbalancelbramnttosubcntr);
		 logger.info("Expected and actual balance labour amount is displayed correctly in the subcontractor payment reportreport");
		 Assert.assertTrue(true);
	 }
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
