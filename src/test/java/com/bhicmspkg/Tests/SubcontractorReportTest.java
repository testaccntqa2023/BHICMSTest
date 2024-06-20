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
import com.bhicmspkg.Pages.ReportDownloadPage;
import com.bhicmspkg.Pages.SubcontractorPage;
import com.bhicmspkg.Pages.UserPage;
import com.bhicmspkg.Pages.WarehousePage;
import com.bhicmspkg.TestBase.TestBase;

public class SubcontractorReportTest extends TestBase{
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
	 ReportDownloadPage rptpge;
	private static Logger logger=LoggerHelper.getLogger(SubcontractorReportTest.class);
	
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
	
@SuppressWarnings({ "unused", "unused" })

@Test
public void SubcntrptcashpaymntagnstQuot() throws InterruptedException, AWTException, IOException
{
	//con=new Config(pr);
	//String subcntrname=con.Getsubcontractorname();
	
	cmpnypge=new CompanyPage(driver);
	String cmpnyname=cmpnypge.Getcompanyname();
	 impliciteWait(30);
	 System.out.println("company name "+cmpnyname);
	 impliciteWait(30);
	 pjtpge=new ProjectcreationPage(driver);
	 String pjtnme=pjtpge.Getprojectname();
	 impliciteWait(30);
	  subcntrpge=new SubcontractorPage(driver);
	 String subcontrname=subcntrpge.Getsubcontractorname1(cmpnyname); 
	// subcntrpge.Getsubcntrquotpge();
	 logger.info("Collect Previous total amount displayed in the subcontractor payment report  ");
	 subcntrpge.Getsubcontractorpaymntfilterreport(subcontrname,cmpnyname,pjtnme);
	 impliciteWait(30);
	 int currenttotalamntpaidsubcntrpt=0;
	  currenttotalamntpaidsubcntrpt=subcntrpge.Gettotalamntpaidsubcntrrpt();
	 impliciteWait(30);
	 logger.info("Previous total amount displayed in the subcontractor payment report is "+currenttotalamntpaidsubcntrpt);
	 int expbalanceamnttosubcntr=subcntrpge.Getbalanceamnttosubcntrrpt();
	 impliciteWait(30);
	 logger.info("Previous balance amount displayed in the subcontractor payment report is "+expbalanceamnttosubcntr);
	 SubcontractorTest subcntrtest=new SubcontractorTest();
	 subcntrtest.Subcontractor_cashpaymnt();
	 impliciteWait(30);
	 subcntrpge=new SubcontractorPage(driver);
	 subcntrpge.Gotosubcntrpaymentpge();
	 impliciteWait(30);
	 String subcntrpaymnttransid=subcntrpge.Getsubcntrpaymnttransid();
	 impliciteWait(30);
	 logger.info("Getting subcontractor payment transaction id from the payment entries"+subcntrpaymnttransid);
	 logger.info("____________________________________________________________________");
	 
	 int subcntrpaymntamnt=subcntrpge.Getsubcntrpaymntamnt();
	 impliciteWait(30);
	 logger.info("Getting subcontractor payment amount from the payment entries"+subcntrpaymntamnt);
	 logger.info("____________________________________________________________________");
	// String subcntrpaymntamnt1=subcntrpaymntamnt.replaceAll("[^0-9.]", "");
	 //int subcntrpaymntamnt2=(int)Double.parseDouble(subcntrpaymntamnt1.toString());
	 logger.info("____________________________________________________________________");
	 logger.info("Amount paid to subcontractor is "+subcntrpaymntamnt);
	 logger.info("____________________________________________________________________");
	 int Expextedtotalamounttodisplay=currenttotalamntpaidsubcntrpt+subcntrpaymntamnt;
	 logger.info("Expected amount should display in the subcontractor payment report"+Expextedtotalamounttodisplay);
	 logger.info("____________________________________________________________________");
	 int Expectedbalanceamnttosubcntr = 0;
	 if(expbalanceamnttosubcntr==0)
	 {
		 Expectedbalanceamnttosubcntr=-subcntrpaymntamnt;
		 logger.info("Expected balance amount should display in the subcontractor payment report"+Expectedbalanceamnttosubcntr);
		 logger.info("____________________________________________________________________");
		 
	 }
	 if(expbalanceamnttosubcntr<0)
	 {
		  Expectedbalanceamnttosubcntr=expbalanceamnttosubcntr-subcntrpaymntamnt;
		  //Expectedbalanceamnttosubcntr=expbalanceamnttosubcntr+subcntrpaymntamnt;
		 logger.info("Expected balance amount should display in the subcontractor payment report"+Expectedbalanceamnttosubcntr);
		 logger.info("____________________________________________________________________");
		 
	 }
	 if(expbalanceamnttosubcntr>0)
	 {
		// Expectedbalanceamnttosubcntr=subcntrpaymntamnt-currenttotalamntpaidsubcntrpt;
		 if(expbalanceamnttosubcntr>subcntrpaymntamnt)
		 {
			 Expectedbalanceamnttosubcntr=expbalanceamnttosubcntr-subcntrpaymntamnt;
			 logger.info("Expected balance amount should display in the subcontractor payment report"+Expectedbalanceamnttosubcntr);
			 logger.info("____________________________________________________________________");
			
		 }
		 else
		 {
		 Expectedbalanceamnttosubcntr=subcntrpaymntamnt-expbalanceamnttosubcntr;
		 logger.info("Expected balance amount should display in the subcontractor payment report"+Expectedbalanceamnttosubcntr);
		 logger.info("____________________________________________________________________");
		 }
	 }
	//go to subcntr reports and filtering
	 subcntrpge.Getsubcontractorpaymntfilterreport(subcontrname,cmpnyname,pjtnme);
	 impliciteWait(30);
	 int totalamntpaidsubcntrpt=subcntrpge.Gettotalamntpaidsubcntrrpt();
	 impliciteWait(30);
	// int amntwrttransid= subcntrpge.Getsubcntrrptamnt(subcntrpaymnttransid);
	// impliciteWait(30);
	 int Actualtotalamntpaidsubcntrpt=subcntrpge.Gettotalamntpaidsubcntrrpt();
	 impliciteWait(30);
	 int Actualbalanceamounttosubcntr=subcntrpge.Getbalanceamnttosubcntrrpt();
	 impliciteWait(30);
	 logger.info("Actual balance amount displayed in the subcontractor payment report is "+Actualbalanceamounttosubcntr);
	 impliciteWait(30);
	// boolean paymntamntstatus=subcntrpge.Chksubcntrrptamnt(cmpnyname,subcntrpaymntamnt);
	 boolean paymntamntstatus=subcntrpge.Chksubcntrrptamnt(subcntrpaymnttransid,subcntrpaymntamnt);
	 impliciteWait(30);
	 boolean status=subcntrpge.chktransidsubcntrrpt(subcntrpaymnttransid);
	 impliciteWait(30);
	 if(status==true&&paymntamntstatus==true)
	 {
		 js=new JavascriptHelper(driver);
		 js.scrollUpByPixel();
		 impliciteWait(30);
		 logger.info("subcontractor payment transaction id and payment amount is displayed in the subcontractor payment report");
		 if(Expextedtotalamounttodisplay==Actualtotalamntpaidsubcntrpt)
		 {
			 logger.info("Expected amount and actual amounts are equal, "+Actualtotalamntpaidsubcntrpt);
			 logger.info("After subcontractor cash payment ,Total amount is displayed correctly in the subcontractor payment report");
			 logger.info("____________________________________________________________________");
			 //Assert.assertTrue(true); 
		 }
		 else
		 {
			 captureScreen(driver, "Expected amount and actual amounts are not equal,");
			 logger.info("____________________________________________________________________");
			 logger.info("After subcontractor cash payment ,Total amount is displayed incorrectly in the subcontractor payment report");
			 Assert.assertTrue(false, "After subcontractor cash payment ,Total amount is displayed incorrectly in the subcontractor payment report");
		 }
		 if(Expectedbalanceamnttosubcntr==Actualbalanceamounttosubcntr)
		 {
			 logger.info("Expected balance amount and actual balance amounts are equal, "+Actualbalanceamounttosubcntr);
			 logger.info("After subcontractor cash payment ,Balance amount is displayed correctly in the subcontractor payment report");
			 logger.info("____________________________________________________________________");
			 Assert.assertTrue(true); 
		 }
		 else
		 {
			 captureScreen(driver, "Expected balance amount and actual balance amounts are not equal,");
			 logger.info("____________________________________________________________________");
			 logger.info("After subcontractor cash payment ,Balance amount is displayed incorrectly in the subcontractor payment report");
			 Assert.assertTrue(false,"After subcontractor cash payment ,Balance amount is displayed incorrectly in the subcontractor payment report");
		 }
	 }
	 else
	 {
		 logger.info("Subcontractor transaction id and payment amount is not displayed in the subcontractor report");
		 captureScreen(driver, "Subcontractor transaction id and payment amount is not displayed in the subcontractor report");
		 Assert.assertTrue(false, "Subcontractor transaction id and payment amount is not displayed in the subcontractor report");
	 }
		}
	//not want--207-213
	 /*subcntrpge.Subcontractorquotationfilter(cmpnyname,pjtnme,subcontrname);
	 impliciteWait(30);
	 String totalquotamnt=subcntrpge.Gettotalquotationamnt();
	 impliciteWait(30);
	 
	 int totalamntpaidtosubcntrrptafter=subcntrpge.Gettotalamntpaidsubcntrrpt();
	 impliciteWait(30);*/
	 

	

@Test
public void SubcntrptchequepaymntagnstQuot() throws InterruptedException, AWTException, IOException
{
	//con=new Config(pr);
	//String subcntrname=con.Getsubcontractorname();
	
	cmpnypge=new CompanyPage(driver);
	String cmpnyname=cmpnypge.Getcompanyname();
	 impliciteWait(30);
	 System.out.println("company name "+cmpnyname);
	 impliciteWait(30);
	 pjtpge=new ProjectcreationPage(driver);
	 String pjtnme=pjtpge.Getprojectname();
	 impliciteWait(30);
	  subcntrpge=new SubcontractorPage(driver);
	 String subcontrname=subcntrpge.Getsubcontractorname(); 
	// subcntrpge.Getsubcntrquotpge();
	 logger.info("Collect Previous total amount displayed in the subcontractor payment report");
	 subcntrpge.Getsubcontractorpaymntfilterreport(subcontrname,cmpnyname,pjtnme);
	 impliciteWait(30);
	 int currenttotalamntpaidsubcntrpt=0;
	 int currentbalanceamnttosubcntr=0;
	 int rowcnt=subcntrpge.Getsubcntrrptrowcount();
	 impliciteWait(30);
	 if(rowcnt==0)
	 {
		 currenttotalamntpaidsubcntrpt=0;
		 currentbalanceamnttosubcntr=0;
	 }
	 else {
		 currenttotalamntpaidsubcntrpt=subcntrpge.Gettotalamntpaidsubcntrrpt();
	 impliciteWait(30);
	 logger.info("Previous total amount displayed in the subcontractor payment report is "+currenttotalamntpaidsubcntrpt);
	 currentbalanceamnttosubcntr=subcntrpge.Getbalanceamnttosubcntrrpt();
	 impliciteWait(30);
	 }
	 
	 SubcontractorTest subcnttest=new SubcontractorTest();
	 subcnttest.Subcontractor_quotation_chequePayment();//-------------here project name is not loaded
	 impliciteWait(30);
	 logger.info("Current balance amount displayed in the subcontractor payment report is "+currentbalanceamnttosubcntr);
	 impliciteWait(30);
	 subcnttest.subcontractorpayment_Reconciliation();
	 impliciteWait(30);
	 subcntrpge=new SubcontractorPage(driver);
	 subcntrpge.Gotosubcntrpaymentpge();
	 impliciteWait(30);
	 String subcntrpaymnttransid=subcntrpge.Getsubcntrpaymnttransid();
	 impliciteWait(30);
	 logger.info("Getting subcontractor payment transaction id from the payment entries"+subcntrpaymnttransid);
	 logger.info("____________________________________________________________________");
	 
	 int subcntrpaymntamnt=subcntrpge.Getsubcntrpaymntamnt();
	 impliciteWait(30);
	 logger.info("Getting subcontractor payment amount from the payment entries"+subcntrpaymntamnt);
	 logger.info("____________________________________________________________________");
	 logger.info("____________________________________________________________________");
	 logger.info("Amount paid to subcontractor is "+subcntrpaymntamnt);
	 logger.info("____________________________________________________________________");
	 int Expextedtotalamounttodisplay=currenttotalamntpaidsubcntrpt+subcntrpaymntamnt;
	 logger.info("Expected amount should display in the subcontractor payment report"+Expextedtotalamounttodisplay);
	 logger.info("____________________________________________________________________");
	 int Expectedbalanceamnttosubcntr = 0;
	 if(currentbalanceamnttosubcntr==0)
	 {
		 Expectedbalanceamnttosubcntr=-subcntrpaymntamnt;
		 logger.info("Expected balance amount should display in the subcontractor payment report"+Expectedbalanceamnttosubcntr);
		 logger.info("____________________________________________________________________");
		 
	 }
	 if(currentbalanceamnttosubcntr<0)
	 {
		  Expectedbalanceamnttosubcntr=currentbalanceamnttosubcntr-subcntrpaymntamnt;
		 logger.info("Expected balance amount should display in the subcontractor payment report"+Expectedbalanceamnttosubcntr);
		 logger.info("____________________________________________________________________");
		 
	 }
	 if(currentbalanceamnttosubcntr>0)
	 {
		 if(currentbalanceamnttosubcntr>subcntrpaymntamnt)
		 {
			 Expectedbalanceamnttosubcntr=currentbalanceamnttosubcntr-subcntrpaymntamnt;
			 logger.info("Expected balance amount should display in the subcontractor payment report"+Expectedbalanceamnttosubcntr);
			 logger.info("____________________________________________________________________");
			
		 }
		 else {
 		 //Expectedbalanceamnttosubcntr=subcntrpaymntamnt-currenttotalamntpaidsubcntrpt;
		 Expectedbalanceamnttosubcntr=subcntrpaymntamnt-currentbalanceamnttosubcntr;
		 logger.info("Expected balance amount should display in the subcontractor payment report"+Expectedbalanceamnttosubcntr);
		 logger.info("____________________________________________________________________");
		 }
	 }
	//go to subcntr reports and filtering
	 subcntrpge.Getsubcontractorpaymntfilterreport(subcontrname,cmpnyname,pjtnme);
	 impliciteWait(30);
	 int totalamntpaidsubcntrpt=subcntrpge.Gettotalamntpaidsubcntrrpt();
	 impliciteWait(30);
	// int amntwrttransid= subcntrpge.Getsubcntrrptamnt(subcntrpaymnttransid);
	// impliciteWait(30);
	 int Actualtotalamntpaidsubcntrpt=subcntrpge.Gettotalamntpaidsubcntrrpt();
	 impliciteWait(30);
	 int Actualbalanceamounttosubcntr=subcntrpge.Getbalanceamnttosubcntrrpt();
	 
	 logger.info("Actual balance amount displayed in the subcontractor payment report is "+Actualbalanceamounttosubcntr);
	 
	// boolean paymntamntstatus=subcntrpge.Chksubcntrrptamnt(cmpnyname,subcntrpaymntamnt);
	 boolean paymntamntstatus=subcntrpge.Chksubcntrrptamnt(subcntrpaymnttransid,subcntrpaymntamnt);
	 impliciteWait(30);
	 boolean status=subcntrpge.chktransidsubcntrrpt(subcntrpaymnttransid);
	 impliciteWait(30);
	 if(status==true&&paymntamntstatus==true)
	 {
		 js=new JavascriptHelper(driver);
		 js.scrollUpByPixel();
		 impliciteWait(30);
		 logger.info("subcontractor cheque payment transaction id and payment amount is displayed in the subcontractor payment report");
		 if(Expextedtotalamounttodisplay==Actualtotalamntpaidsubcntrpt)
		 {
			 logger.info("Expected amount and actual amounts are equal, "+Actualtotalamntpaidsubcntrpt);
			 logger.info("After subcontractor cheque payment ,Total amount is displayed correctly in the subcontractor payment report");
			 logger.info("____________________________________________________________________");
			 //Assert.assertTrue(true); 
		 }
		 else
		 {
			 captureScreen(driver, "Expected amount and actual amounts are not equal,");
			 logger.info("____________________________________________________________________");
			 logger.info("After subcontractor cheque payment ,Total amount is displayed incorrectly in the subcontractor payment report");
			 Assert.assertTrue(false, "After subcontractor cheque payment ,Total amount is displayed incorrectly in the subcontractor payment report");
		 }
		 if(Expectedbalanceamnttosubcntr==Actualbalanceamounttosubcntr)
		 {
			 logger.info("Expected balance amount and actual balance amounts are equal, "+Actualbalanceamounttosubcntr);
			 logger.info("After subcontractor cheque payment ,Balance amount is displayed correctly in the subcontractor payment report");
			 logger.info("____________________________________________________________________");
			 Assert.assertTrue(true); 
		 }
		 else
		 {
			 captureScreen(driver, "Expected balance amount and actual balance amounts are not equal,");
			 logger.info("____________________________________________________________________");
			 logger.info("After subcontractor cheque payment ,Balance amount is displayed incorrectly in the subcontractor payment report");
			 Assert.assertTrue(false,"After subcontractor cheque payment ,Balance amount is displayed incorrectly in the subcontractor payment report");
		 }
	 }
	 else
	 {
		 logger.info("Subcontractor transaction id+"+subcntrpaymnttransid+"+ and payment amount is not displayed in the subcontractor report");
		 captureScreen(driver, "Subcontractor transaction id +"+subcntrpaymnttransid+"+and payment amount is not displayed in the subcontractor report");
		 Assert.assertTrue(false, "Subcontractor transaction id+"+subcntrpaymnttransid+"+ and payment amount is not displayed in the subcontractor report");
	 }
}

@Test
public void SubcntrptcreditpaymntagnstQuot() throws InterruptedException, AWTException, IOException
{
	//con=new Config(pr);
	//String subcntrname=con.Getsubcontractorname();
	
	cmpnypge=new CompanyPage(driver);
	String cmpnyname=cmpnypge.Getcompanyname();
	 impliciteWait(30);
	 System.out.println("company name "+cmpnyname);
	 impliciteWait(30);
	 pjtpge=new ProjectcreationPage(driver);
	 String pjtnme=pjtpge.Getprojectname();
	 impliciteWait(30);
	  subcntrpge=new SubcontractorPage(driver);
	 String subcontrname=subcntrpge.Getsubcontractorname1(cmpnyname); 
	 impliciteWait(30);
	// subcntrpge.Getsubcntrquotpge();
	 logger.info("Collect Previous total amount displayed in the subcontractor payment report  ");
	 subcntrpge.Getsubcontractorpaymntfilterreport(subcontrname,cmpnyname,pjtnme);
	 impliciteWait(30);
	 
	 int currenttotalamntpaidsubcntrpt=0;
	 int currentbalanceamnttosubcntr=0;
	 int rowcnt=subcntrpge.Getsubcntrrptrowcount();
	 impliciteWait(30);
	 if(rowcnt==0)
	 {
		 currenttotalamntpaidsubcntrpt=0;
		 currentbalanceamnttosubcntr=0;
	 }
	 else {
		 currenttotalamntpaidsubcntrpt=subcntrpge.Gettotalamntpaidsubcntrrpt();
	 impliciteWait(30);
	 logger.info("Previous total amount displayed in the subcontractor payment report is "+currenttotalamntpaidsubcntrpt);
	 currentbalanceamnttosubcntr=subcntrpge.Getbalanceamnttosubcntrrpt();
	 impliciteWait(30);
	 }
	 
	 
	 ////currenttotalamntpaidsubcntrpt=subcntrpge.Gettotalamntpaidsubcntrrpt();
	 impliciteWait(30);
	// logger.info("Previous total amount displayed in the subcontractor payment report is "+currenttotalamntpaidsubcntrpt);
	// int expbalanceamnttosubcntr=subcntrpge.Getbalanceamnttosubcntrrpt();
	// impliciteWait(30);
	
	 //logger.info("Previous balance amount displayed in the subcontractor payment report is "+expbalanceamnttosubcntr);
	 
	 SubcontractorTest subcntrtest=new SubcontractorTest();
	 subcntrtest.Subcontractor_creditpaymnt();
	 //subcntrtest.Subcontractor_cashpaymnt();//--------------------------credit
	 impliciteWait(30);
	 subcntrpge=new SubcontractorPage(driver);
	 subcntrpge.Gotosubcntrpaymentpge();
	 impliciteWait(30);
	 String subcntrpaymnttransid=subcntrpge.Getsubcntrpaymnttransid();
	 impliciteWait(30);
	 logger.info("Getting subcontractor payment transaction id from the payment entries"+subcntrpaymnttransid);
	 logger.info("____________________________________________________________________");
	 
	 int subcntrpaymntamnt=subcntrpge.Getsubcntrpaymntamnt();
	 impliciteWait(30);
	 logger.info("Getting subcontractor payment amount from the payment entries"+subcntrpaymntamnt);
	 logger.info("____________________________________________________________________");
	// String subcntrpaymntamnt1=subcntrpaymntamnt.replaceAll("[^0-9.]", "");
	 //int subcntrpaymntamnt2=(int)Double.parseDouble(subcntrpaymntamnt1.toString());
	 logger.info("____________________________________________________________________");
	 logger.info("Amount paid to subcontractor is "+subcntrpaymntamnt);
	 logger.info("____________________________________________________________________");
	 int Expextedtotalamounttodisplay=currenttotalamntpaidsubcntrpt+subcntrpaymntamnt;
	 logger.info("Expected amount should display in the subcontractor payment report="+Expextedtotalamounttodisplay);
	 logger.info("____________________________________________________________________");
	 int Expectedbalanceamnttosubcntr = 0;
	 if(currentbalanceamnttosubcntr==0)
	 {
		 Expectedbalanceamnttosubcntr=-subcntrpaymntamnt;
		 logger.info("Expected balance amount should display in the subcontractor payment report"+Expectedbalanceamnttosubcntr);
		 logger.info("____________________________________________________________________");
		 
	 }
	 if(currentbalanceamnttosubcntr<0)
	 {
		  Expectedbalanceamnttosubcntr=currentbalanceamnttosubcntr-subcntrpaymntamnt;
		 logger.info("Expected balance amount should display in the subcontractor payment report"+Expectedbalanceamnttosubcntr);
		 logger.info("____________________________________________________________________");
		 
	 }
	 if(currentbalanceamnttosubcntr>0)
	 {
		 if(currentbalanceamnttosubcntr>subcntrpaymntamnt)
		 {
		// Expectedbalanceamnttosubcntr=subcntrpaymntamnt-currenttotalamntpaidsubcntrpt;
		 Expectedbalanceamnttosubcntr=currentbalanceamnttosubcntr-subcntrpaymntamnt;
		 logger.info("Expected balance amount should display in the subcontractor payment report"+Expectedbalanceamnttosubcntr);
		 logger.info("____________________________________________________________________");
		 }
		 else
		 {
			 Expectedbalanceamnttosubcntr=subcntrpaymntamnt-currentbalanceamnttosubcntr;
			 logger.info("Expected balance amount should display in the subcontractor payment report"+Expectedbalanceamnttosubcntr);
			 logger.info("____________________________________________________________________");
		 }
	 }
	//go to subcntr reports and filtering
	 subcntrpge.Getsubcontractorpaymntfilterreport(subcontrname,cmpnyname,pjtnme);
	 impliciteWait(30);
	 int totalamntpaidsubcntrpt=subcntrpge.Gettotalamntpaidsubcntrrpt();
	 impliciteWait(30);
	// int amntwrttransid= subcntrpge.Getsubcntrrptamnt(subcntrpaymnttransid);
	// impliciteWait(30);
	 int Actualtotalamntpaidsubcntrpt=subcntrpge.Gettotalamntpaidsubcntrrpt();
	 impliciteWait(30);
	 int Actualbalanceamounttosubcntr=subcntrpge.Getbalanceamnttosubcntrrpt();
	 
	 logger.info("Actual balance amount displayed in the subcontractor payment report is "+Actualbalanceamounttosubcntr);
	 
	// boolean paymntamntstatus=subcntrpge.Chksubcntrrptamnt(cmpnyname,subcntrpaymntamnt);
	 boolean paymntamntstatus=subcntrpge.Chksubcntrrptamnt(subcntrpaymnttransid,subcntrpaymntamnt);
	 impliciteWait(30);
	 boolean status=subcntrpge.chktransidsubcntrrpt(subcntrpaymnttransid);
	 impliciteWait(30);
	 if(status==true&&paymntamntstatus==true)
	 {
		 js=new JavascriptHelper(driver);
		 js.scrollUpByPixel();
		 impliciteWait(30);
		 logger.info("subcontractor credit payment transaction id and payment amount is displayed in the subcontractor payment report");
		 if(Expextedtotalamounttodisplay==Actualtotalamntpaidsubcntrpt)
		 {
			 logger.info("Expected amount and actual amounts are equal, "+Actualtotalamntpaidsubcntrpt);
			 logger.info("After subcontractor credit payment ,Total amount is displayed correctly in the subcontractor payment report");
			 logger.info("____________________________________________________________________");
			 //Assert.assertTrue(true); 
		 }
		 else
		 {
			 captureScreen(driver, "Expected amount and actual amounts are not equal,");
			 logger.info("____________________________________________________________________");
			 logger.info("After subcontractor credit payment ,Total amount is displayed incorrectly in the subcontractor payment report");
			 Assert.assertTrue(false, "After subcontractor credit payment ,Total amount is displayed incorrectly in the subcontractor payment report");
		 }
		 if(Expectedbalanceamnttosubcntr==Actualbalanceamounttosubcntr)
		 {
			 logger.info("Expected balance amount and actual balance amounts are equal, "+Actualbalanceamounttosubcntr);
			 logger.info("After subcontractor credit payment ,Balance amount "+Actualbalanceamounttosubcntr+" is displayed correctly in the subcontractor payment report");
			 logger.info("____________________________________________________________________");
			 Assert.assertTrue(true); 
		 }
		 else
		 {
			 captureScreen(driver, "Expected balance amount and actual balance amounts are not equal,");
			 logger.info("____________________________________________________________________");
			 logger.info("After subcontractor credit payment ,Balance amount "+Actualbalanceamounttosubcntr+"is displayed incorrectly in the subcontractor payment report");
			 Assert.assertTrue(false,"After subcontractor credit payment ,Balance amount is displayed incorrectly in the subcontractor payment report");
		 }
	 }
	 else
	 {
		 logger.info("Subcontractor transaction id and payment amount is not displayed in the subcontractor report");
		 captureScreen(driver, "Subcontractor transaction id and payment amount is not displayed in the subcontractor report");
		 Assert.assertTrue(false, "Subcontractor transaction id and payment amount is not displayed in the subcontractor report");
	 }
	}
	

	 @Test
	 public void VerifySubcontractorbulktransaction() throws InterruptedException, IOException
	 {
		 LocalDate todaydate=java.time.LocalDate.now();
		    cmpnypge=new CompanyPage(driver);
			String cmpnyname=cmpnypge.Getcompanyname();
			 impliciteWait(30);
			 System.out.println("company name "+cmpnyname);
			 impliciteWait(30);
			 pjtpge=new ProjectcreationPage(driver);
			 String pjtnme=pjtpge.Getlastprojectname(cmpnyname);
			 impliciteWait(30);
			  subcntrpge=new SubcontractorPage(driver);
			  subcntrpge.clicksubcntrmenu();
			  impliciteWait(30);
			  subcntrpge.clicksubcntrlst();
			  impliciteWait(30);
			 String subcontrname=subcntrpge.Getsubcontrnames1(cmpnyname);//Getsubcontractornamewrtcmppjt(cmpnyname,pjtnme); 
			 impliciteWait(30); 
			 subcntrpge.clicksubcntrmenu();
			  impliciteWait(30);
			  subcntrpge.clicksubcontractorquotation();
			  impliciteWait(30);
			  int quotamnt=subcntrpge.Getsubcontrquotationamnt1(cmpnyname,pjtnme,subcontrname);
			  logger.info("Quotation amount is "+quotamnt);
			  subcntrpge.clicksubcntrmenu();
			  impliciteWait(30);
			  subcntrpge.clicksubcntrpaymnt();
			  impliciteWait(30);
			  int totalamnt=subcntrpge.Gettotalamntsubcntrpaymnts(cmpnyname,subcontrname,pjtnme);
			  impliciteWait(30);
			  logger.info("Total amount of subcontractor payments "+totalamnt);
			  rptpge=new ReportDownloadPage(driver);
			  rptpge.GotoProjectreportPage();
			  impliciteWait(30);
			  rptpge.GetProjectreportFilterwithdateft(cmpnyname, pjtnme, todaydate);
			  impliciteWait(30);
			  int totsubcntralamntpjtrpt=rptpge.Getpjtrptsubcntrpaymnttotalamnt();
			  impliciteWait(30);
			  logger.info("Total subcontractor amount from the project report "+totsubcntralamntpjtrpt);
			  if(totalamnt==totsubcntralamntpjtrpt)
			  {
				  logger.info("Subcontractors payment amount is successfully displayed in the project report.");
				  Assert.assertTrue(true);
			  }
			  else
			  {
				  captureScreen(driver, "Subcontractors bulk payment amount is incorrectly displayed in the project report.");
				  logger.info("Subcontractors payment amount is incorrectly displayed in the project report.");
				  Assert.assertTrue(false,"Subcontractors payment amount is incorrectly displayed in the project report.");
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
