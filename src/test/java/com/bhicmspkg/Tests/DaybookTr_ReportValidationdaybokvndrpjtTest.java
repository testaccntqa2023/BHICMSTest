package com.bhicmspkg.Tests;

import java.awt.AWTException;
import java.awt.Robot;
import java.io.IOException;
import java.time.LocalDate;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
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

public class DaybookTr_ReportValidationdaybokvndrpjtTest extends TestBase {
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
	 private static Logger logger=LoggerHelper.getLogger(DaybooktransactionReportValidationTest.class);
		
	 @BeforeMethod
	  public void Login() throws InterruptedException, IOException {
		  LoginPage bhilogin=new LoginPage(driver);
		  Config con=new Config(pr);
		  bhilogin.Login(con.Getusername(), con.Getpassword());
		  bhilogin.clickloginbtn();
		  impliciteWait(40);
		  logger.info("--------Login is doing------------");
		  logger.info("==============login is sucessful=========================");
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
	 /*This report validation actually check that after daybook cheque transaction 
	 and reconciliation done in the specified date, verify that it is reflected on the 
	 "Daybook Table" of the vendor payment report. And also verify that it is reflected on the 
	 Daybook transaction Report.
----In Vendor Payment Report, verified Total invoice/vendor amount,total paid amount and 
	 BAlance with TDS amount is correctly displayed in the Daybook Table of the vendor payment report.   
----In the Daybook transaction , verified debit amount,total paid amount and credit amount
    is correctly displayed in the daybook transaction report.	 
	 */
	 
	 @Test
	 public void VendorReportDaybookReportndclosingbalancendvalidationDaybook() throws InterruptedException, IOException, AWTException
	 {
		 //Previous amount details from vendor payment report
		// GetVendorReportwebpage();
		// impliciteWait(30);
		 mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 logger.info("----------user click settings-----------");
		 cmpnypge=new CompanyPage(driver);
		 cmpnypge.clickcompany();
		 logger.info("----------user click company-----------");
		 String cmpnyname=cmpnypge.getlastcmpnyname();
		 impliciteWait(30);
		 System.out.println("company name "+cmpnyname);
		 impliciteWait(30);
		 mstr.clicksettingsmenu();
		 pjtpge=new ProjectcreationPage(driver);
		 pjtpge.clicksettingspjt();
		 impliciteWait(30);
		 String pjtnme=pjtpge.getlastprojectname();
		 /*--
		 con=new Config(pr);
		 String cmpnyname=con.Getcompanyname();
		 impliciteWait(30);
		 String pjtnme=con.Getactionproject();
		 impliciteWait(30);--*/
		  vndrpage=new VendorPage(driver);
		  vndrpage.clickvendorsmenu();
		  impliciteWait(30);
		  vndrpage.clickvendorslist();
		  impliciteWait(30);
		  vndrpage.serchcompany(cmpnyname);
		  impliciteWait(30);
		  String vndrnme=vndrpage.getvendorname(cmpnyname); //Getvndrname();
		  impliciteWait(30);
		  LocalDate fromdate=java.time.LocalDate.now();
			 impliciteWait(30);
			 String [] Date=fromdate.toString().split("[-]");
			 String year=Date[0].toString();
			 System.out.println("year is "+year);
			 String month=Date[1].toString();
			 System.out.println("month is "+month);
			 String day=Date[2].toString();
			 String fromdte=day+"-"+month+"-"+year;
			 DayBookPage daybokpge=new DayBookPage(driver);
			 daybokpge.clickdaybook();
			 logger.info("Click daybook menu...");
			 impliciteWait(30);
			  int totalpurtrnamount=daybokpge.Gettotalpurchasereturnamount(cmpnyname,pjtnme,vndrnme,fromdte);
			impliciteWait(30);
			 logger.info("Getting total purchase return amount from the daybook transaction table "+totalpurtrnamount);
				 //
			int totalDebiamntexptpurtrn=daybokpge.Gettotalamntwrtvndrpubill2(cmpnyname,pjtnme,vndrnme,fromdte);
			impliciteWait(30);
			logger.info("Getting total Debit amount from the daybook transaction table "+totalDebiamntexptpurtrn);
				 //
			int totalPaidamntindybkrpt=daybokpge.GettotalamountPaidtovendor1(cmpnyname,pjtnme,vndrnme,fromdte);
			impliciteWait(30);			
			logger.info("Getting the total paid amount from the daybook transactions(returnno==null and purchase type=FullPaid) "+totalPaidamntindybkrpt);
		 rptdwnld=new ReportDownloadPage(driver);
		  rptdwnld.Clickreportmenu();
		  impliciteWait(30);
		  rptdwnld.clickvendrpaymntreport();
		  impliciteWait(30);
		  rptdwnld.Vendorpaymntfilterwithdate(vndrnme,cmpnyname,fromdte);
		  rptdwnld.clickvndrgobtn();
		 impliciteWait(30);
		 logger.info("-------user click go button-----------");
		  String vndrrptpredaybookamnt="0.00";
		  try {
		  vndrrptpredaybookamnt=driver.findElement(By.xpath("//table[3][@class='table vendor_table reconcil_table']//tbody[1]//tr[1]//th[5]")).getText();
		
		  }catch(Exception ex)
		  {
			  vndrrptpredaybookamnt="0.00";
		  }
		  System.out.println("------------------------------------------"+"\n");
			 logger.info("--Amount paid to vendor by day book transaction in the vendor payment report " +vndrrptpredaybookamnt);
			 System.out.println("--Amount paid to vendor by day book transaction in the vendor payment report "+vndrrptpredaybookamnt);
			 System.out.println("------------------------------------------"+"\n");
		 int prevndrdaybokpaidtoamnt=(int)Double.parseDouble(vndrrptpredaybookamnt.toString());
		 //invoice/vndramnt
		 String vndrrptpredaybookinvoiceamnt="0.00";
		 try {
		 vndrrptpredaybookinvoiceamnt=driver.findElement(By.xpath("//table[3][@class='table vendor_table reconcil_table']//tbody[1]//tr[1]//th[2]//b")).getText();
		 
		 }
		 catch(Exception ex)
		 {
			 vndrrptpredaybookinvoiceamnt="0.00";
		 }
		 System.out.println("------------------------------------------"+"\n");
		 logger.info("--Amount paid to vendor by day book transaction in the vendor payment report " +vndrrptpredaybookinvoiceamnt);
		 System.out.println("--Amount paid to vendor by day book transaction in the vendor payment report "+vndrrptpredaybookinvoiceamnt);
		 System.out.println("------------------------------------------"+"\n");
		 int prevndrdaybokinvoicedebittoamnt=(int)Double.parseDouble(vndrrptpredaybookinvoiceamnt.toString());
		 impliciteWait(30);
		  PurchaseTest purchtst=new PurchaseTest();
		 purchtst.PurchaseOrderCreation();
		 impliciteWait(30);
		 purchtst.PurchaseOrder_Approval();
		 impliciteWait(30);
		 purchtst.PurchaseOrder_Bill();
		 impliciteWait(30);
		  daybktest=new DaybookTest();
		 daybktest.Daybook_AddEntriesCheque();
		 impliciteWait(30);
		daybktest.Daybookbankreconciliation();//Checking closing balance here
		 impliciteWait(30);
		 impliciteWait(30);
		 DayBookPage daybookpge=new DayBookPage(driver);
		 daybookpge.clickdaybook();
		 impliciteWait(30);
		 String daybookchkamnt=daybookpge.Getdaybookchkamnt();//--
		 String daybookchkpaidamnt=daybookpge.Getdaybookchkamnt1();
		 impliciteWait(30);
		 int daybookchkamnt1=(int)Double.parseDouble(daybookchkamnt.toString());
		 int daybookchkpaidamnt1=(int)Double.parseDouble(daybookchkpaidamnt.toString());
		 System.out.println("------Day book cheque transaction amnt is   "+daybookchkamnt1); 
		 int rptdisplypaidtovndramnt=prevndrdaybokpaidtoamnt+daybookchkpaidamnt1;
		 impliciteWait(30);
		 System.out.println("Expected amount should display in the vendor payment report is  "+rptdisplypaidtovndramnt); 
		 int aftrdisplayrptinvoicevndramnt=prevndrdaybokinvoicedebittoamnt+daybookchkpaidamnt1;
		 impliciteWait(30);
		 logger.info("Expected amount should display as invoice/vendor amount in the vendor payment report is  "+aftrdisplayrptinvoicevndramnt); 
		 
	 //daybook 
		 int totalpaidamntindaybookrpt=daybookchkpaidamnt1+totalPaidamntindybkrpt;
		 logger.info("Total paid amount from the daybook transaction report before daybook cheque transacction "+totalpaidamntindaybookrpt);
	//Debit amnt
		 int totaldebitamnt= totalDebiamntexptpurtrn+daybookchkamnt1;//----
		// int totaldebitamnt= totalDebiamntexptpurtrn+daybookchkamnt;//--
//purchasebill amount of daybook transaction reflected on Project report		 
		// int totalamntwrtbillndvnr= daybookpge.Gettotalamntwrtvndrpubill3(cmpnyname, pjtnme, vndrnme,fromdte);
		 int totalamntwrtbillndvnr= daybookpge.Gettotalamntwrtvndrpubill1(cmpnyname,pjtnme,vndrnme,fromdte);
		 impliciteWait(30);
		 logger.info(totalamntwrtbillndvnr);
		 logger.info("Expecting the total purchase bill amount from the daybook   table  "+totalamntwrtbillndvnr);
		 impliciteWait(30); 
	 //Vendor Report 
		 GetVendorReportwebpage();
		 impliciteWait(30);
		 String aftrvndrrptdaybookamnt=driver.findElement(By.xpath("//table[3][@class='table vendor_table reconcil_table']//tbody[1]//tr[1]//th[5]")).getText();
		 impliciteWait(30);
		 int  aftrvndrrptdaybokamnt=(int)Double.parseDouble(aftrvndrrptdaybookamnt.toString());
		 
		if(rptdisplypaidtovndramnt==aftrvndrrptdaybokamnt)
		{
			System.out.println("------------------------------------------"+"\n");
			System.out.println("____________________________________________");
			System.out.println("-Before reconciliation paid to vendor by day book transaction"+vndrrptpredaybookamnt);
			 System.out.println("------------------------------------------"+"\n");
			 System.out.println("Day book cheque transaction amnt is "+daybookchkamnt1); 
			 System.out.println("------------------------------------------"+"\n");
			 System.out.println("Expected amount should display in the vendor payment report after Reconciliation "+rptdisplypaidtovndramnt); 
			 System.out.println("------------------------------------------"+"\n");
			 System.out.println("____________________________________________");
			 logger.info("--Day book cheque or online transaction amount added and displayed in the vendor report successfully!!! --");
			System.out.println("____________________________________________");
			 Assert.assertTrue(true);
		 }
		 else
		 {
			 captureScreen(driver, "--Daybook transaction report shows mismatch in the vendor payment --");
			 Assert.assertTrue(false, "--Daybook transaction report shows mismatch in the vendor payment --");
		 }
		 String aftrvndrrptdaybkinvoiceamnt=driver.findElement(By.xpath("//table[3][@class='table vendor_table reconcil_table']//tbody[1]//tr[1]//th[2]//b")).getText();
		 impliciteWait(30);
		 int  aftrvndrrptdaybokinvamnt=(int)Double.parseDouble(aftrvndrrptdaybkinvoiceamnt.toString());
	 //Balance with TDS - vendor payment report
		 int balancewithTDSvndrrpt=aftrvndrrptdaybokinvamnt-aftrvndrrptdaybokamnt;
		 
		 String aftrvndrrptdaybookbalanceamnt=driver.findElement(By.xpath("//table[3][@class='table vendor_table reconcil_table']//tbody[1]//tr[1]//th[6]//b")).getText();
		 impliciteWait(30);
		 int  aftrvndrrptdaybokbalanceTDSamnt=(int)Double.parseDouble(aftrvndrrptdaybookbalanceamnt.toString());
		 if(balancewithTDSvndrrpt==aftrvndrrptdaybokbalanceTDSamnt)
		 {
			 logger.info("Balance with TDS amount is displayed in the vendor payment report successfully.Balance amount is  "+balancewithTDSvndrrpt);
			 Assert.assertTrue(true);
		 }
// Go to  daybook Report totalpaidamntindaybookrpt
		daybokpge.GotoDaybookreport();
	    daybokpge.Daybookfilterwthfrmdate1(pjtnme, cmpnyname, vndrnme,fromdte);
	    SoftAssert assertion=new SoftAssert();
	    int Gettotalpaidamnt=daybokpge.daybookrptpaidamount();
		 logger.info("Getting the total paid amount from the daybook transaction Report after the daybook cheque transaction "+Gettotalpaidamnt);
		 if(totalpaidamntindaybookrpt==Gettotalpaidamnt)
		 {
			 logger.info("Total Paid amount from the daybook transaction table and daybook reports are equal. Paid Amount is  "+totalpaidamntindaybookrpt);
			 Assert.assertTrue(true);
		 }
		 else
		 {
			 logger.info("Total Paid amount from the daybook transaction table and daybook reports are equal. Paid Amount is  "+totalPaidamntindybkrpt);
			 Assert.assertTrue(false,"Total Paid amount from the daybook transaction table and daybook reports are equal. Paid Amount is  "+totalPaidamntindybkrpt);
		 }
		 
		 //daybook report debit amnt
		 int GettotalDebitamnt=daybokpge.daybookrptdebitamount();
		 impliciteWait(30);
		
		 if(totaldebitamnt ==GettotalDebitamnt)//totalDebiamntexptpurtrn
		 {
			 logger.info("Total debit amount from the daybook transactions is equal to the Debit amount in the daybook report "+GettotalDebitamnt);
			 assertion.assertTrue(true);
		 }
		 else
		 {
			 logger.info("Total debit amount from the daybook transactions is not equal to the Debit amount in the daybook report "+GettotalDebitamnt);
			 Assert.assertTrue(false,"Total debit amount from the daybook transactions is not equal to the Debit amount in the daybook report ");
		 }
		 int GettotalCreditamnt=daybokpge.daybookrptcreditamount();
		 impliciteWait(30);
		 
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
//Go To Project Report
		 ReportDownloadPage rptpge=new ReportDownloadPage(driver);
		 rptpge.GotoProjectreportPage();
		 impliciteWait(30);
		 rptpge.GetProjectreportFilter(cmpnyname,pjtnme,fromdte);
		 impliciteWait(30);
		 int pjtrptpubiltotalamnt=rptpge.Getpjtrptpubilltotalamnt();
		 logger.info("Actual total amount of daybook transaction w.r.to the purchase bill in the daybook  "+pjtrptpubiltotalamnt);
		 impliciteWait(30);
		 if(totalamntwrtbillndvnr==pjtrptpubiltotalamnt)
		 {
			 logger.info("Total amount of daybook transaction w.r.to Purchase bill is displayed successfully in project report!!");
			 Assert.assertTrue(true);
		 }
		 else
		 {
			 captureScreen(driver, "Purchase bill total amount is incorrectly displayed in project report!!");
			 logger.info("Purchase bill total amount is incorrectly displayed in project report!!");
			 Assert.assertTrue(false, "Purchase bill total amount is incorrectly displayed in project report!!");
		 }
	 }
	 public void GetVendorReportwebpage() throws InterruptedException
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
		 impliciteWait(30);
		 /*
		 con=new Config(pr);
		 String cmpnyname=con.Getcompanyname();
		 impliciteWait(30);
		 String pjtnme=con.Getactionproject();--*/
		  vndrpage=new VendorPage(driver);
		  vndrpage.clickvendorsmenu();
		  impliciteWait(30);
		  vndrpage.clickvendorslist();
		  impliciteWait(30);
		  vndrpage.serchcompany(cmpnyname);
		  impliciteWait(30);
		  String vndrnme=vndrpage.getvendorname(cmpnyname); //Getvndrname();
		  impliciteWait(30);
		  LocalDate fromdate=java.time.LocalDate.now();
			 impliciteWait(30);
			 String [] Date=fromdate.toString().split("[-]");
			 String year=Date[0].toString();
			 System.out.println("year is "+year);
			 String month=Date[1].toString();
			 System.out.println("month is "+month);
			 String day=Date[2].toString();
			 String fromdte=day+"-"+month+"-"+year;
		  rptdwnld=new ReportDownloadPage(driver);
		  rptdwnld.Clickreportmenu();
		  impliciteWait(30);
		 
		  impliciteWait(30);
		  rptdwnld.clickvendrpaymntreport();
		  impliciteWait(30);
		  rptdwnld.Vendorpaymntfilterwithdate(vndrnme,cmpnyname,fromdte);
		  rptdwnld.clickvndrgobtn();
		 impliciteWait(30);
		 logger.info("-------user click go button-----------");
		 //js=new JavascriptHelper(driver);
		// js.scrollDownVertically();
		// impliciteWait(30);
		// String vndrpaymnttxt1=driver.findElement(By.xpath("//table[@class='table vendor_table reconcil_table']//thead//tr//th[text()='Direct Vendor Payment']")).getText();
		/* String currentrptamntcredit;
		 int currentrptamount=0;
		 currentrptamntcredit=driver.findElement(By.xpath("//table[10][@class='table vendor_table reconcil_table']//tbody//th[4]//b[1]")).getText();
			  String currentrptamntrecredit=currentrptamntcredit.replaceAll("[^0-9.]", "");
			  currentrptamount=(int)Double.parseDouble(currentrptamntrecredit.toString());
			  impliciteWait(30);
			  System.out.println("____________________________________________");
			  System.out.println("Present vendor report amount is "+currentrptamount);
			  System.out.println("____________________________________________");
			  */
	 }
	// /*--
	 
	 @Test
	 public void ValidationofsubcontractorPaymentREport() throws InterruptedException, IOException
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
		 impliciteWait(30);
		 mstr.clicksettingsmenu();
		 pjtpge=new ProjectcreationPage(driver);
		 pjtpge.clicksettingspjt();
		 impliciteWait(30);
		 String pjtnme=pjtpge.getlastprojectname();
		 impliciteWait(30);
		 /*--
		 con=new Config(pr);
		 String cmpnyname=con.Getcompanyname();
		 impliciteWait(30);
		 String pjtnme=con.Getactionproject();
		 impliciteWait(30);
		 --*/
	// /*--
		 LocalDate fromdate=java.time.LocalDate.now();
		 impliciteWait(30);
		 String [] Date=fromdate.toString().split("[-]");
		 String year=Date[0].toString();
		 System.out.println("year is "+year);
		 String month=Date[1].toString();
		 System.out.println("month is "+month);
		 String day=Date[2].toString();
		 String fromdte=day+"-"+month+"-"+year;
		 SubcontractorPage subcntrpge=new SubcontractorPage(driver);
		 subcntrpge.clicksubcntrmenu();
		 impliciteWait(30);
		 subcntrpge.clicksubcntrlst();
		 impliciteWait(30);
		 String subcontrname=subcntrpge.Getsubcontractorname1(cmpnyname); 
		 impliciteWait(30);
		 DayBookPage daybokpge=new DayBookPage(driver);
		 daybokpge.clickdaybook();
		 logger.info("Click daybook menu...");
		 impliciteWait(30);
		 int prevtotalsubcntrDebitamntamount=daybokpge.Gettotalsubcontractoramount(cmpnyname,pjtnme,subcontrname,fromdate);
		 impliciteWait(30);
		 logger.info("Getting total Debit amount w.r.to subcontractor from the daybook transaction table "+prevtotalsubcntrDebitamntamount);
		 SubcontractorTest subcntrtest=new SubcontractorTest();
		subcntrtest.Subcontractor_cashpaymnt();
		 impliciteWait(30);
			int subcntramnt=subcntrpge.Getsubcntrpaymntamnt();
			impliciteWait(30);
			int totalsubcntrdebitamnt=prevtotalsubcntrDebitamntamount+subcntramnt;
			daybokpge=new DayBookPage(driver);
			daybokpge.clickdaybook();
			impliciteWait(30);
			int aftrtotalsubcntrDebitamntamount=daybokpge.Gettotalsubcontractoramount1(cmpnyname,pjtnme,subcontrname,fromdte);
			 impliciteWait(30);
			 logger.info("Getting total Debit amount w.r.to subcontractor from the daybook transaction table "+aftrtotalsubcntrDebitamntamount);
			 SoftAssert assertion=new SoftAssert();
			 daybokpge.GotoDaybookreport();
			 daybokpge.Daybookfiltersubcntrwthfrmdate1(pjtnme,cmpnyname,subcontrname,fromdte);
			 impliciteWait(30);
			 int GettotalDebitamnt=daybokpge.daybookrptdebitamount();
			 impliciteWait(30);
			 if(aftrtotalsubcntrDebitamntamount==GettotalDebitamnt)
			 {
				 logger.info("Total debit amount from the daybook transactions w.r.to subcntr is equal to the Debit amount in the daybook report "+GettotalDebitamnt);
				 assertion.assertTrue(true);
			 }
			 else
			 {
				 captureScreen(driver, "Total debit amount from the daybook transactions  w.r.to subcntr is not equal to the Debit amount in the daybook report ");
				 logger.info("Total debit amount from the daybook transactions  w.r.to subcntr is not equal to the Debit amount in the daybook report "+GettotalDebitamnt);
				 Assert.assertTrue(false,"Total debit amount from the daybook transactions  w.r.to subcntr is not equal to the Debit amount in the daybook report ");
			 }
	 } 
			 
		 /*
		 SubcontractorPage subcntrpge=new SubcontractorPage(driver);
		 String subcontrname=subcntrpge.Getsubcontractorname1(cmpnyname); 
		 logger.info("Collect Previous total amount displayed in the subcontractor payment report  ");
		 subcntrpge.Getsubcontractorpaymntfilterreport(subcontrname,cmpnyname,pjtnme);
		 impliciteWait(30);
		 int currenttotalamntpaidsubcntrpt=0;
		  currenttotalamntpaidsubcntrpt=subcntrpge.Gettotalamntpaidsubcntrrpt();
		 impliciteWait(30);
		 logger.info("Previous total amount displayed in the subcontractor payment report is "+currenttotalamntpaidsubcntrpt);
		 int expbalanceamnttosubcntr=subcntrpge.Getbalanceamnttosubcntrrpt();
		 impliciteWait(30);
		 logger.info("Previous balance amount displayed in the subcontractor payment report is "+expbalanceamnttosubcntr);*/
		
		
	 
	 /*
	 @Test
	 public void validationofDaybooktransactionReport() throws InterruptedException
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
		 impliciteWait(30);
		 mstr.clicksettingsmenu();
		 impliciteWait(30);
		 pjtpge=new ProjectcreationPage(driver);
		 pjtpge.clicksettingspjt();
		 impliciteWait(30);
		 String pjtnme=pjtpge.getlastprojectname();
		 impliciteWait(30);
		  vndrpage=new VendorPage(driver);
		  vndrpage.clickvendorsmenu();
		  impliciteWait(30);
		  vndrpage.clickvendorslist();
		  impliciteWait(30);
		  vndrpage.serchcompany(cmpnyname);
		  impliciteWait(30);
		  String vndrnme=vndrpage.getvendorname(cmpnyname); //Getvndrname();
		  LocalDate fromdate=java.time.LocalDate.now();
			 impliciteWait(30);
			 String [] Date=fromdate.toString().split("[-]");
			 String year=Date[0].toString();
			 System.out.println("year is "+year);
			 String month=Date[1].toString();
			 System.out.println("month is "+month);
			 String day=Date[2].toString();
			 String fromdte=day+"-"+month+"-"+year;
		  impliciteWait(30);
		  DayBookPage daybokpge=new DayBookPage(driver);
		  int totalpurtrnamount=daybokpge.Gettotalpurchasereturnamount(cmpnyname,pjtnme,vndrnme,fromdte);
			 impliciteWait(30);
			 logger.info("Getting total purchase return amount from the daybook transaction table "+totalpurtrnamount);
			 //
			 int totalDebiamntexptpurtrn=daybokpge.Gettotalamntwrtvndrpubill2(cmpnyname,pjtnme,vndrnme,fromdte);
			 impliciteWait(30);
			 logger.info("Getting total Debit amount from the daybook transaction table "+totalDebiamntexptpurtrn);
			 //
			 int totalPaidamntindybkrpt=daybokpge.GettotalamountPaidtovendor(cmpnyname,pjtnme,vndrnme,fromdte);
				logger.info("Getting the total paid amount from the daybook transactions(returnno==null and purchase type=FullPaid) "+totalPaidamntindybkrpt);
				//
				daybokpge.GotoDaybookreport();
		    daybokpge.Daybookfilterwthfrmdate1(pjtnme, cmpnyname, vndrnme,fromdte);
		  
		 // int daybkrptpaidamnt=
	 }
	 */
	 @AfterMethod
	 public void Logout() throws InterruptedException
	 {
	 	  LogoutPage logout=new LogoutPage(driver);
	 	  logout.clickusericon();
	 	  logout.clickLogout();
	 	  impliciteWait(30);
	 }
}
