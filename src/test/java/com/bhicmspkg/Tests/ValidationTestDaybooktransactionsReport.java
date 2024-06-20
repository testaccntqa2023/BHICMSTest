package com.bhicmspkg.Tests;

import java.awt.Robot;
import java.io.IOException;
import java.time.LocalDate;

import org.apache.commons.lang.RandomStringUtils;
import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;
import org.testng.asserts.SoftAssert;

import com.bhicmspkg.Config.Config;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Pages.CompanyPage;
import com.bhicmspkg.Pages.DayBookPage;
import com.bhicmspkg.Pages.HomePage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.Pages.Masterpage;
import com.bhicmspkg.Pages.ProjectcreationPage;
import com.bhicmspkg.Pages.PurchaseItemMasterPage;
import com.bhicmspkg.Pages.PurchasePage;
import com.bhicmspkg.Pages.ReportDownloadPage;
import com.bhicmspkg.Pages.SubcontractorPage;
import com.bhicmspkg.Pages.UserPage;
import com.bhicmspkg.Pages.VendorPage;
import com.bhicmspkg.TestBase.TestBase;

public class ValidationTestDaybooktransactionsReport extends TestBase{
	PurchaseItemMasterPage purchasemstr;
	CompanyPage cmppge;
	 Robot robo;
	 LogoutPage logout;
	 Config con;
	 UserPage userpge;
	 Masterpage mstr;
	 ReportDownloadPage rptdwnld;
	 SubcontractorPage subcntr;
	 VendorPage vndrpage;
	 CompanyPage cmpnypge;
	 HomePage homepge;
	 JavascriptHelper js;
	 String vndrpaymnttranid;
	 String vndrchqno;
	 String transactiontype;
	 VendorTest vndrtst;
	 PurchasePage puchpge;
	 DaybookTest daybktest;
	 ProjectcreationPage pjtpge;
	private static Logger logger=LoggerHelper.getLogger(ValidationTestDaybooktransactionsReport.class);
	
	 @BeforeMethod
	  public void Login() throws InterruptedException, IOException {
		  LoginPage bhilogin=new LoginPage(driver);
		  Config con=new Config(pr);
		  bhilogin.Login(con.Getusername(), con.Getpassword());
		  bhilogin.clickloginbtn();
		  Thread.sleep(4000);
		  logger.info("--------Login is doing------------");
		  logger.info("==============login is sucessful=========================");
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
	 public void VerifyDaybooktransactionAmntwrtvndrinDaybooktransactionReport() throws InterruptedException
	 {
		 
		 mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 logger.info("----------user click settings-----------");
		 cmpnypge=new CompanyPage(driver);
		 cmpnypge.clickcompany();
		 logger.info("----------user click company-----------");
		 String cmpnyname=cmpnypge.getlastcmpnyname();
		 Thread.sleep(2000);
		 mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 Thread.sleep(2000);
		 pjtpge=new ProjectcreationPage(driver);
		 pjtpge.clicksettingspjt();
		 Thread.sleep(2000);
		 String pjtnme=pjtpge.getlastprojectname();
		 Thread.sleep(2000);
		 VendorPage vndrpge=new VendorPage(driver);
		 String vndrnme=vndrpge.getvndorname(cmpnyname);
		 LocalDate fromdate=java.time.LocalDate.now();
		 Thread.sleep(2000);
		 String [] Date=fromdate.toString().split("[-]");
		 String year=Date[0].toString();
		 System.out.println("year is "+year);
		 String month=Date[1].toString();
		 System.out.println("month is "+month);
		 String day=Date[2].toString();
		 String fromdte=day+"-"+month+"-"+year;
		 LocalDate todate=fromdate.plusMonths(1);
		 Thread.sleep(2000);
		 DayBookPage daybokpge=new DayBookPage(driver);
		 daybokpge.Gotodaybookstr(fromdte);
		 Thread.sleep(2000);
		 driver.navigate().refresh();
		 Thread.sleep(2000);
		 int totalpurtrnamount=daybokpge.Gettotalpurchasereturnamount(cmpnyname,pjtnme,vndrnme,fromdte);
		 Thread.sleep(2000);
		 logger.info("Getting total purchase return amount from the daybook transaction table "+totalpurtrnamount);
		 //
		 int totalDebiamntexptpurtrn=daybokpge.Gettotalamntwrtvndrpubill2(cmpnyname,pjtnme,vndrnme,fromdte);
		 Thread.sleep(2000);
		 logger.info("Getting total Debit amount from the daybook transaction table "+totalDebiamntexptpurtrn);
		 //
		 int totalPaidamntindybkrpt=daybokpge.GettotalamountPaidtovendor(cmpnyname,pjtnme,vndrnme,fromdte);
			logger.info("Getting the total paid amount from the daybook transactions(returnno==null and purchase type=FullPaid) "+totalPaidamntindybkrpt);
			//
			SoftAssert assertion=new SoftAssert();
		 daybokpge.GotoDaybookreport();
		 daybokpge.Daybookfilterwthfrmdate1(pjtnme,cmpnyname,vndrnme,fromdte);
		 Thread.sleep(2000);
		 //
		 int Gettotalpaidamnt=daybokpge.daybookrptpaidamount();
		 logger.info("Getting the total paid amount from the daybook transaction Report "+Gettotalpaidamnt);
		 if(totalPaidamntindybkrpt==Gettotalpaidamnt)
		 {
			 logger.info("Total Paid amount from the daybook transaction table and daybook reports are equal. Paid Amount is  "+totalPaidamntindybkrpt);
			 assertion.assertTrue(true);
		 }
		 else
		 {
			 logger.info("Total Paid amount from the daybook transaction table and daybook reports are equal. Paid Amount is  "+totalPaidamntindybkrpt);
			 assertion.assertTrue(false,"Total Paid amount from the daybook transaction table and daybook reports are equal. Paid Amount is  "+totalPaidamntindybkrpt);
		 }
		 //
		 int GettotalDebitamnt=daybokpge.daybookrptdebitamount();
		 Thread.sleep(2000);
		
		 if(totalDebiamntexptpurtrn==GettotalDebitamnt)
		 {
			 logger.info("Total debit amount from the daybook transactions is equal to the Debit amount in the daybook report "+GettotalDebitamnt);
			 assertion.assertTrue(true);
		 }
		 else
		 {
			 logger.info("Total debit amount from the daybook transactions is not equal to the Debit amount in the daybook report "+GettotalDebitamnt);
			 Assert.assertTrue(false,"Total debit amount from the daybook transactions is not equal to the Debit amount in the daybook report ");
		 }
		 //
		 int GettotalCreditamnt=daybokpge.daybookrptcreditamount();
		 Thread.sleep(2000);
		 
		 if(totalpurtrnamount==GettotalCreditamnt)
		 {
			 logger.info("Total credit amount from the daybook transactions is equal to the credit amount in the daybook report "+GettotalCreditamnt);
			 assertion.assertTrue(true);
		 }
		 else
		 {
			 logger.info("Total credit amount from the daybook transactions is not equal to the credit amount in the daybook report "+GettotalCreditamnt);
			 Assert.assertTrue(false,"Total credit amount from the daybook transactions is not equal to the credit amount in the daybook report ");
		 }
		
	 }
	
	 @Test
	 public void VerifyDaybooktransactionAmntwrtsubcntrinDaybooktransactionReport() throws InterruptedException
	 {
		 
		 mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 logger.info("----------user click settings-----------");
		 cmpnypge=new CompanyPage(driver);
		 cmpnypge.clickcompany();
		 logger.info("----------user click company-----------");
		 String cmpnyname=cmpnypge.getlastcmpnyname();
		 Thread.sleep(2000);
		 mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 Thread.sleep(2000);
		 pjtpge=new ProjectcreationPage(driver);
		 pjtpge.clicksettingspjt();
		 Thread.sleep(2000);
		 String pjtnme=pjtpge.getlastprojectname();
		 Thread.sleep(2000);
		 subcntr=new SubcontractorPage(driver);
		  subcntr.clicksubcntrmenu();
		  Thread.sleep(2000);
		  subcntr.clicksubcntrlst();
		  Thread.sleep(2000);
		 String newsubcntrnme=subcntr.Getsubcontrname();
		 subcntr.clicksubcntrmenu();
		 Thread.sleep(2000);
		 subcntr.clicksubcntrpaymnt();
		 Thread.sleep(2000);
		 LocalDate fromdate=java.time.LocalDate.now();
		 Thread.sleep(2000);
		 String [] Date=fromdate.toString().split("[-]");
		 String year=Date[0].toString();
		 System.out.println("year is "+year);
		 String month=Date[1].toString();
		 System.out.println("month is "+month);
		 String day=Date[2].toString();
		 String fromdte=day+"-"+month+"-"+year;
		 LocalDate todate=fromdate.plusMonths(1);
		 Thread.sleep(2000);
		 DayBookPage daybokpge=new DayBookPage(driver);
		 daybokpge.Gotodaybookstr(fromdte);
		 Thread.sleep(2000);
		 driver.navigate().refresh();
		 Thread.sleep(2000);
		 int totalsubcntrDebitamntamount=daybokpge.Gettotalsubcontractoramount(cmpnyname,pjtnme,newsubcntrnme,fromdate);
		 Thread.sleep(2000);
		 logger.info("Getting total Debit amount w.r.to subcontractor from the daybook transaction table "+totalsubcntrDebitamntamount);
		 SoftAssert assertion=new SoftAssert();
		 daybokpge.GotoDaybookreport();
		 daybokpge.Daybookfiltersubcntrwthfrmdate1(pjtnme,cmpnyname,newsubcntrnme,fromdte);
		 Thread.sleep(2000);
		 int GettotalDebitamnt=daybokpge.daybookrptdebitamount();
		 Thread.sleep(2000);
		 if(totalsubcntrDebitamntamount==GettotalDebitamnt)
		 {
			 logger.info("Total debit amount from the daybook transactions w.r.to subcntr is equal to the Debit amount in the daybook report "+GettotalDebitamnt);
			 assertion.assertTrue(true);
		 }
		 else
		 {
			 logger.info("Total debit amount from the daybook transactions  w.r.to subcntr is not equal to the Debit amount in the daybook report "+GettotalDebitamnt);
			 Assert.assertTrue(false,"Total debit amount from the daybook transactions  w.r.to subcntr is not equal to the Debit amount in the daybook report ");
		 }
		 int Gettotalpaidamnt=daybokpge.daybookrptpaidamount();
		 logger.info("Getting the total paid amount from the daybook transaction Report "+Gettotalpaidamnt);
		 if(GettotalDebitamnt==Gettotalpaidamnt)
		 {
			 logger.info("Total Paid amount from the daybook transaction table  w.r.to subcntr and daybook reports are equal. Paid Amount is  "+Gettotalpaidamnt);
			 assertion.assertTrue(true);
		 }
		 else
		 {
			 logger.info("Total Paid amount from the daybook transaction table  w.r.to subcntr and daybook reports are equal. Paid Amount is  "+Gettotalpaidamnt);
			 assertion.assertTrue(false,"Total Paid amount from the daybook transaction table w.r.to subcntr and daybook reports are equal. Paid Amount is  "+Gettotalpaidamnt);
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
