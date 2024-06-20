package com.bhicmspkg.Tests;

import java.awt.Robot;
import java.io.IOException;
import java.time.LocalDate;

import org.apache.log4j.Logger;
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

public class ValidationTestVndrRptDaybookvndrpaymnt extends TestBase{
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
	 VendorPage vndrpge;
	private static Logger logger=LoggerHelper.getLogger(ValidationTestVndrRptDaybookvndrpaymnt.class);
	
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
	
	 @Test
	 public void VerifyDaybooktransactionAmntinVendorpaymentReport() throws InterruptedException, IOException
	 {
		 /*
		 mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 logger.info("----------user click settings-----------");
		 cmpnypge=new CompanyPage(driver);
		 cmpnypge.clickcompany();
		 logger.info("----------user click company-----------");
		 String cmpnyname=cmpnypge.getlastcmpnyname();
		 impliciteWait(30);
		 mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 impliciteWait(30);
		 pjtpge=new ProjectcreationPage(driver);
		 pjtpge.clicksettingspjt();
		 impliciteWait(30);
		 String pjtnme=pjtpge.getlastprojectname();
		 impliciteWait(30);
		 VendorPage vndrpge=new VendorPage(driver);
		 String vndrnme=vndrpge.getvndorname(cmpnyname);
		 */
		 Config  con=new Config(pr);
		 String cmpnyname= con.Getcompanyname();
		 String pjtnme=con.Getactionproject();
		 String vndrnme =con.Getvendorname();
		 LocalDate fromdate=java.time.LocalDate.now();
		 impliciteWait(30);
		 LocalDate todate=fromdate.plusMonths(1);
		 impliciteWait(30);
		 String [] Date=fromdate.toString().split("[-]");
		 String year=Date[0].toString();
		 System.out.println("year is "+year);
		 String month=Date[1].toString();
		 System.out.println("month is "+month);
		 String day=Date[2].toString();
		 String fromdte=day+"-"+month+"-"+year;
		 DayBookPage daybokpge=new DayBookPage(driver);
		 daybokpge.Gotodaybookstr(fromdte);
		 driver.navigate().refresh();
		 impliciteWait(30);
		int totalamntwrtbillndvnr= daybokpge.Gettotalamntwrtvndrpubill1(cmpnyname, pjtnme, vndrnme,fromdte);
		 impliciteWait(30);
		 logger.info(totalamntwrtbillndvnr);
		 logger.info("Expecting the total vendor amount from the daybook table  "+totalamntwrtbillndvnr);
		 impliciteWait(30);
		 
		 //17-08-2022(if(purchtype=full paid)==yes,total amount of these as displayed as paid to vendor amount)
		 int totalpaidtovndramntwrtvndr=daybokpge.GettotalamountPaidtovendor(cmpnyname, pjtnme, vndrnme,fromdte);
		 impliciteWait(30);
		 logger.info(totalpaidtovndramntwrtvndr);
		 logger.info("Expecting the paid to vendor amount in the Daybook reflected as paid to vendor amount in daybook summary of the vendor payment report "+totalpaidtovndramntwrtvndr);
		 impliciteWait(30);
		 
		 //17-08-2022----verify total purchase return amount is displayed in the purchase return table of the vendor payment report
		 
		 int totalpurchasertrnamnt=daybokpge.Gettotalpurchasereturnamount(cmpnyname, pjtnme, vndrnme, fromdte);
		 impliciteWait(30);
		 logger.info("Purchase return amount from the daybook transactions and it is reflected in the purchase return table of the vendor payment report"+totalpurchasertrnamnt);
		
		 
		 //Expecting balance with TDS amount
		 int ExpbalanceTDSamnt=totalamntwrtbillndvnr-totalpaidtovndramntwrtvndr;
		 
		vndrpge=new VendorPage(driver);
		 vndrpge.GetVendorpaymntReport();
		 impliciteWait(30);
		 vndrpge.Getvendorpaymentreportfilterdte(vndrnme,cmpnyname,todate);
		 impliciteWait(30);
		 logger.info("------------Daybook Summary Table--------------");
		 logger.info("Getting vendor/invoice amount in the daybook summary table from the vendor payment report");
		 int vedramnt=vndrpge.GetVendoramountfrmvndrrpt();
		 impliciteWait(30);
		 logger.info("Vendor/invoice amount in the daybook summary table from the vendor payment report"+vedramnt);
		 //17-08-2022 -paid  to vendor amount
		 int paidtovendramnt=vndrpge.GetPaidtoVendoramountfrmvndrrpt();
		 impliciteWait(30);
		 logger.info("Paid to vendor amount in the daybook summary from the  vendor payment report"+paidtovendramnt);
		 int ActualbalacewithTDSamnt_daybksummary=vndrpge.GetBalancewithTDSDaybooksummaryamountfrmvndrrpt();
		 logger.info("Actual balance with TDS amount in the daybook summary from the  vendor payment report"+ActualbalacewithTDSamnt_daybksummary);
		 
		 logger.info("------------Daybook Details Table--------------");
		 logger.info("Getting vendor/invoice amount in the daybook Details table from the vendor payment report");
		 int vedr_invoiceamnt_dbkdetails=vndrpge.GetVendoramount_daybookdetailsfrmvndrrpt();
		 impliciteWait(30);
		 logger.info("Vendor/invoice amount in the daybook details table from the vendor payment report"+vedr_invoiceamnt_dbkdetails);
		 int paidtovendramnt_dbkdetails=vndrpge.GetPaidtoVendoramount_dayboodetailsfrmvndrrpt();
		 impliciteWait(30);
		 logger.info("Paid to vendor amount in the daybook details from the  vendor payment report"+paidtovendramnt);
		 int ActualbalacewithTDSamnt_daybkdetails=vndrpge.GetBalancewithTDSDaybookdetailsamountfrmvndrrpt();
		 logger.info("Actual balance with TDS amount in the daybook details from the  vendor payment report"+ActualbalacewithTDSamnt_daybkdetails);
		 int ExpbalanceTDSamntdaybookdetails=vedr_invoiceamnt_dbkdetails-paidtovendramnt_dbkdetails;
		 logger.info("Expected balance with TDS amount in the daybook details from the vendor payment report"+ExpbalanceTDSamntdaybookdetails);
		 
		 logger.info("------------Purchase return Table--------------");
		 logger.info("Getting -Purchase return amount in the purchase return table of the vendor payment report");
		 int purchrtrnamnt_vndrrpt=vndrpge.Gettotalpurchrtrnamountfrmvndrrpt();
		 impliciteWait(30);
		 logger.info("Purchase return amount in the purchase return table of the vendor payment report"+purchrtrnamnt_vndrrpt);
		 
		 
		 //--------------
		 
		 SoftAssert assertion=new SoftAssert();
		 if(totalamntwrtbillndvnr==vedramnt)
		 {
			 logger.info(totalamntwrtbillndvnr);
			
			 logger.info("Expected the total Daybook amount from the daybook table  is reflected in the vendor paymentreport "+vedramnt);
			 impliciteWait(30);
			 assertion.assertTrue(true);
		 }
		 else
		 {
			 captureScreen(driver, "Expected the total Daybook amount w.r.to vendor from the daybook table is not reflected in the vendor paymentreport "+vedramnt);
			 logger.info(totalamntwrtbillndvnr);
			 logger.info("Expected the total Daybook amount w.r.to vendor from the daybook table is not reflected in the vendor paymentreport "+vedramnt);
			 impliciteWait(30);
			 assertion.assertTrue(false,"Total Daybook amount w.r.to vendor from the daybook table is not reflected in the vendor paymentreport"); 
		 }
		 if(totalpaidtovndramntwrtvndr==paidtovendramnt)
		 {
			 logger.info(totalpaidtovndramntwrtvndr +"Paid to vndr amnt"+paidtovendramnt);
			
			 logger.info("Paid to vendor amount from the daybook table  is reflected in the daybook summary paid to vendor columnvendor paymentreport  "+paidtovendramnt);
			 impliciteWait(30);
			 assertion.assertTrue(true);
		 }
		 else
		 {
			 captureScreen(driver, "Paid to vendor amount from the daybook table  is not reflected in the daybook summary paid to vendor columnvendor paymentreport "+paidtovendramnt);
			 logger.info(totalpaidtovndramntwrtvndr);
			 logger.info("Paid to vendor amount from the daybook table  is not reflected in the daybook summary paid to vendor columnvendor paymentreport "+paidtovendramnt);
			 impliciteWait(30);
			 assertion.assertTrue(false,"Paid to vendor amount from the daybook table  is not reflected in the daybook summary paid to vendor columnvendor paymentreport  "+paidtovendramnt);
		 }
		 if(ExpbalanceTDSamnt==ActualbalacewithTDSamnt_daybksummary)
		 {
			 logger.info("Balance with TDS amnt"+ExpbalanceTDSamnt);
				
			 logger.info("Balance with TDS amount is reflected in the daybook summary of the vendor payment report  "+ExpbalanceTDSamnt);
			 impliciteWait(30);
			 assertion.assertTrue(true);
		 }
		 else
		 {
			 captureScreen(driver, "Balance with TDS amount is not reflected in the daybook summary of the vendor payment report  "+ExpbalanceTDSamnt);
			 logger.info("Balance with TDS amnt is"+ExpbalanceTDSamnt);
			 logger.info("Balance with TDS amount is not reflected in the daybook summary of the vendor payment report "+ExpbalanceTDSamnt);
			 impliciteWait(30);
			 assertion.assertTrue(false,"Balance with TDS amount is not reflected in the daybook summary of the vendor payment report  "+ExpbalanceTDSamnt);
		 }
		 logger.info("Vendor/Invoice amnt, Paid to vendor amount and balance with TDS amount is successfully displayed in the vendor payment report based on the daybook transaction");
	
	 //Daybookdetails
		 if(totalamntwrtbillndvnr==vedr_invoiceamnt_dbkdetails)
		 {
			 logger.info(totalamntwrtbillndvnr);
			
			 logger.info("Total vendor/invoice amount from the daybook table is reflected in the daybook details of the vendor paymentreport "+vedr_invoiceamnt_dbkdetails);
			 impliciteWait(30);
			 assertion.assertTrue(true);
		 }
		 else
		 {
			 logger.info(totalamntwrtbillndvnr);
			 logger.info("Total Daybook amount w.r.to vendor from the daybook table is not reflected in the  daybook details of the vendor paymentreport "+vedramnt);
			 impliciteWait(30);
			 assertion.assertTrue(false,"Total Daybook amount w.r.to vendor from the daybook table is not reflected in the  daybook details of the vendor paymentreport"); 
		 }
		 if(totalpaidtovndramntwrtvndr==paidtovendramnt_dbkdetails)
		 {
			 logger.info(totalpaidtovndramntwrtvndr +"Paid to vndr amnt"+paidtovendramnt_dbkdetails);
			
			 logger.info("Paid to vendor amount from the daybook table  is reflected in the daybook details of  the vendor payment report paid to vendor column "+paidtovendramnt);
			 impliciteWait(30);
			 assertion.assertTrue(true);
		 }
		 else
		 {
			 logger.info(totalpaidtovndramntwrtvndr);
			 logger.info("Paid to vendor amount from the daybook table  is not reflected in the daybook details paid to vendor columnvendor paymentreport "+paidtovendramnt_dbkdetails);
			 impliciteWait(30);
			 assertion.assertTrue(false,"Paid to vendor amount from the daybook table  is not reflected in the daybook details of the vendor paymentreport  "+paidtovendramnt_dbkdetails);
		 }
		 if(ExpbalanceTDSamnt==ActualbalacewithTDSamnt_daybkdetails)
		 {
			 logger.info("Balance with TDS amnt"+ExpbalanceTDSamnt);
				
			 logger.info("Balance with TDS amount is reflected in the daybook details of the vendor payment report  "+ExpbalanceTDSamnt);
			 impliciteWait(30);
			 assertion.assertTrue(true);
		 }
		 else
		 {
			 logger.info("Balance with TDS amnt is"+ExpbalanceTDSamnt);
			 logger.info("Balance with TDS amount is not reflected in the daybook details of the vendor payment report "+ExpbalanceTDSamnt);
			 impliciteWait(30);
			 assertion.assertTrue(false,"Balance with TDS amount is not reflected in the daybook details of the vendor payment report  "+ExpbalanceTDSamnt);
		 }
		 
		 
		 
		 //purchase return table
		 if(totalpurchasertrnamnt==purchrtrnamnt_vndrrpt)
		 {
			 logger.info("Purchase returnamnt"+totalpurchasertrnamnt);
				
			 logger.info("Purchase return amount is reflected in the purchase return table of the vendor payment report  "+totalpurchasertrnamnt);
			 impliciteWait(30);
			 assertion.assertTrue(true);
		 }
		 else
		 {
			 logger.info("Purchase return amount is"+totalpurchasertrnamnt);
			 logger.info("Purchase return amount is reflected in the purchase return table of the vendor payment report "+totalpurchasertrnamnt);
			 impliciteWait(30);
			 assertion.assertTrue(false,"Purchase return amount is not reflected in the purchase return table of the vendor payment report "+totalpurchasertrnamnt);
		 } 
		 
		 
		 logger.info("Vendor/Invoice amnt, Paid to vendor amount and balance with TDS amount in daybook details table is successfully displayed in the vendor payment report based on the daybook transaction");
	 
	 }
	
	 @Test
	 public void VerifyDirectvndrpaymntinvndrrpt() throws InterruptedException
	 {
		 /*
		 mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 logger.info("----------user click settings-----------");
		 cmpnypge=new CompanyPage(driver);
		 cmpnypge.clickcompany();
		 logger.info("----------user click company-----------");
		 String cmpnyname=cmpnypge.getlastcmpnyname();
		 impliciteWait(30);
		 mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 impliciteWait(30);
		 pjtpge=new ProjectcreationPage(driver);
		 pjtpge.clicksettingspjt();
		 impliciteWait(30);
		 String pjtnme=pjtpge.getlastprojectname();
		 impliciteWait(30);
		 VendorPage vndrpge=new VendorPage(driver);
		 String vndrnme=vndrpge.getvndorname(cmpnyname);
		 */
		 Config  con=new Config(pr);
		 String cmpnyname= con.Getcompanyname();
		 String pjtnme=con.Getactionproject();
		 String vndrnme =con.Getvendorname();
		 LocalDate fromdate=java.time.LocalDate.now();
		 impliciteWait(30);
		 LocalDate todate=fromdate.plusMonths(1);
		 impliciteWait(30);
		  vndrpge=new VendorPage(driver);
		  vndrpge.Gotovendorpayments();
		  vndrpge.Senddate1(fromdate);
		  int totalvendorpaymntamnttable=vndrpge.Gettotalamntvndrpaymntamnt(cmpnyname, pjtnme, vndrnme, fromdate);
		  logger.info("Total amount of direct vendor payment w.r.t vendor and specified date from the vendor payment table"+totalvendorpaymntamnttable);
		  
		  vndrpge.GetVendorpaymntReport();
			 impliciteWait(30);
			 vndrpge.Getvendorpaymentreportfilterdte(vndrnme,cmpnyname,todate);
			 logger.info("Filter the vendor payment report with specific vendor,company and date");
			 impliciteWait(30);
			 int totalvndrpaymntamntfrmrpt=vndrpge.Gettotalvndrpaymentamntfrmvndrrpt();
			 logger.info("Total amount of direct vendor payment w.r.t vendor,company and specified date from the vendor payment Report"+totalvndrpaymntamntfrmrpt);
			SoftAssert assertion=new SoftAssert();
			
			 if(totalvendorpaymntamnttable==totalvndrpaymntamntfrmrpt)
			 {
				 
				 logger.info("Vendor paymnt amnt from the  vendor payment table is successfully displayed in the vendor payment report");
				 assertion.assertTrue(true);
			 }
			 else
			 {
				 logger.info("Vendor paymnt amnt from the vendor payment table is incorrectly displayed in the vendor payment report");
				 assertion.assertTrue(false,"Vendor paymnt amnt from the vendor payment table is incorrectly displayed in the vendor payment report");
			 }
	 }
	  
	 //18-02-2022
	 /* Verify the calculation of overall summary
	  * Balance with TDS in overall summary=Total invoice/vendor amount- Total PAid to vendor amount
	  */
	 @Test
	 public void VerifyOverallSummary() throws InterruptedException
	 {
		 /*
		 mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 logger.info("----------user click settings-----------");
		 cmpnypge=new CompanyPage(driver);
		 cmpnypge.clickcompany();
		 logger.info("----------user click company-----------");
		 String cmpnyname=cmpnypge.getlastcmpnyname();
		 impliciteWait(30);
		 mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 impliciteWait(30);
		 pjtpge=new ProjectcreationPage(driver);
		 pjtpge.clicksettingspjt();
		 impliciteWait(30);
		 String pjtnme=pjtpge.getlastprojectname();
		 impliciteWait(30);
		 VendorPage vndrpge=new VendorPage(driver);
		 String vndrnme=vndrpge.getvndorname(cmpnyname);
		 */
		 Config  con=new Config(pr);
		 String cmpnyname= con.Getcompanyname();
		 String pjtnme=con.Getactionproject();
		 String vndrnme =con.Getvendorname();
		 LocalDate fromdate=java.time.LocalDate.now();
		 impliciteWait(30);
		 LocalDate todate=fromdate.plusMonths(1);
		 impliciteWait(30);
		 String [] Date=fromdate.toString().split("[-]");
		 String year=Date[0].toString();
		 System.out.println("year is "+year);
		 String month=Date[1].toString();
		 System.out.println("month is "+month);
		 String day=Date[2].toString();
		 String fromdte=day+"-"+month+"-"+year;
		 DayBookPage daybokpge=new DayBookPage(driver);
		 daybokpge.Gotodaybookstr(fromdte);
		 impliciteWait(30);
		 driver.navigate().refresh();
		 impliciteWait(30);
		int totalamntwrtbillndvnr= daybokpge.Gettotalamntwrtvndrpubill1(cmpnyname, pjtnme, vndrnme,fromdte);
		 impliciteWait(30);
		 logger.info(totalamntwrtbillndvnr);
		 logger.info("Expecting the total vendor amount from the daybook table  "+totalamntwrtbillndvnr);
		 impliciteWait(30);
		 
		 //17-08-2022(if(purchtype=full paid)==yes,total amount of these as displayed as paid to vendor amount)
		 int totalpaidtovndramntwrtvndr=daybokpge.GettotalamountPaidtovendor(cmpnyname, pjtnme, vndrnme,fromdte);
		 impliciteWait(30);
		 logger.info(totalpaidtovndramntwrtvndr);
		 logger.info("Expecting the paid to vendor amount in the Daybook reflected as paid to vendor amount in daybook summary of the vendor payment report "+totalpaidtovndramntwrtvndr);
		 impliciteWait(30);
		 
		 //17-08-2022----verify total purchase return amount is displayed in the purchase return table of the vendor payment report
		 
		 int totalpurchasertrnamnt=daybokpge.Gettotalpurchasereturnamount(cmpnyname, pjtnme, vndrnme, fromdte);
		 impliciteWait(30);
		 logger.info("Purchase return amount from the daybook transactions and it is reflected in the purchase return table of the vendor payment report"+totalpurchasertrnamnt);
		 vndrpge=new VendorPage(driver);
		  vndrpge.Gotovendorpayments();
		  impliciteWait(30);
		  vndrpge.Senddate2(fromdte);
		  driver.navigate().refresh();
		  int totalvendorpaymntamnttable=vndrpge.Gettotalamntvndrpaymntamnt(cmpnyname, pjtnme, vndrnme, fromdate);
		  logger.info("Total amount of direct vendor payment w.r.t vendor and specified date from the vendor payment table"+totalvendorpaymntamnttable);
		   vndrpge.GetVendorpaymntReport();
			 impliciteWait(30);
			 vndrpge.Getvendorpaymentreportfilterdte(vndrnme,cmpnyname,todate);
			 logger.info("Filter the vendor payment report with specific vendor,company and date");
			 impliciteWait(30);
			 //direct vendor payment table
			 
			 int totalvndrpaymntamntfrmrpt=vndrpge.Gettotalvndrpaymentamntfrmvndrrpt();
			 logger.info("Total amount of direct vendor payment w.r.t vendor,company and specified date from the vendor payment Report"+totalvndrpaymntamntfrmrpt);
			 SoftAssert assertion=new SoftAssert();
			//verify with Direct vendor payment table
			 if(totalvendorpaymntamnttable==totalvndrpaymntamntfrmrpt)
			 {
				 
				 logger.info("Vendor paymnt amnt from the  vendor payment table is successfully displayed in the Direct vendor payment table of the vendor payment report");
				 assertion.assertTrue(true);
			 }
			 else
			 {
				 logger.info("Vendor paymnt amnt from the vendor payment table is incorrectly displayed in the vendor payment report");
				 assertion.assertTrue(false,"Vendor paymnt amnt from the vendor payment table is incorrectly displayed in the vendor payment report");
			 }
			 
			 //Daybook details table
			 int vedr_invoiceamnt_dbkdetails=vndrpge.GetVendoramount_daybookdetailsfrmvndrrpt();
			 impliciteWait(30);
			 logger.info("Vendor/invoice amount in the daybook details table from the vendor payment report"+vedr_invoiceamnt_dbkdetails);
			 int paidtovendramnt_dbkdetails=vndrpge.GetPaidtoVendoramount_dayboodetailsfrmvndrrpt();
			 impliciteWait(30);
			 logger.info("Paid to vendor amount in the daybook details from the  vendor payment report"+paidtovendramnt_dbkdetails);
//================	verify with Overall summary table===============================================
	 //here verify total amnt of direct vndr paymnt table is displayed in the overall summary
			 int directvndramnt_overallsummarytbl=vndrpge.Gettotalvndrpaymentamntfrmvndrrptoverallsummary();
			 if(totalvndrpaymntamntfrmrpt==directvndramnt_overallsummarytbl)
			 {
				 logger.info("Direct Vendor paymnt amnt from the direct vendor payment table is successfully displayed in the overall summary table of the vendor payment report");
				 assertion.assertTrue(true);
			 }
			 else
			 {
				 logger.info("Direct Vendor paymnt amnt from the direct vendor payment table is incorrectly displayed in the overall summary table of the vendor payment report");
				 assertion.assertTrue(false,"Direct Vendor paymnt amnt from the direct vendor payment table is incorrectly displayed in the overall summary table of the vendor payment report");
			 }
//here verify total amnt of daybook transaction amnt w.r.t vndr from the daybook table is displayed in the overall summary
			 int daybookinvoiceamnt_overallsummarytbl=vndrpge.Gettotaldaybokinvoiceamntfrmvndrrpt_overallsummary();
			 if(daybookinvoiceamnt_overallsummarytbl==vedr_invoiceamnt_dbkdetails)
			 {
				 logger.info("invoice/vendor amount from the daybook details table is successfully displayed as invoice amnt in the overall summary");
				 assertion.assertTrue(true);
			 }
			 else
			 {
				 logger.info("invoice/vendor amount from the daybook details table is incorrectly displayed as invoice amnt in the overall summary");
				 assertion.assertTrue(false,"invoice/vendor amount from the daybook details table is incorrectly displayed as invoice amnt in the overall summary");
			 }
	 //purchase return table
			 logger.info("------------Purchase return Table--------------");
			 logger.info("Getting -Purchase return amount in the purchase return table of the vendor payment report");
			 int purchrtrnamnt_vndrrpt=vndrpge.Gettotalpurchrtrnamountfrmvndrrpt();
			 impliciteWait(30);
			 logger.info("Purchase return amount in the purchase return table of the vendor payment report"+purchrtrnamnt_vndrrpt);
			 //verify with Overall summary table
 //here verify purchase return amount from the purchase return table frm vndrpymnt rpt is displayed in the overall summary
			 int purchasertrnvndramnt_overallsummarytbl=vndrpge.Gettotalpurrtrnamntfrmvndrrpt_overallsummary();//Gettotalpurrtrnamntfrmvndrrpt_overallsummary
			 if(purchrtrnamnt_vndrrpt==purchasertrnvndramnt_overallsummarytbl)
			 {
				 logger.info("purchase return amnt in the purchase rtrn table is successfully displayed as purchase return amnt in the overall summay table");
				 assertion.assertTrue(true);
			 }
			 else
			 {
				 logger.info("purchase return amnt in the purchase rtrn table is incorrectly displayed as purchase return amnt in the overall summay table");
				 assertion.assertTrue(false,"purchase return amnt in the purchase rtrn table is incorrectly displayed as purchase return amnt in the overall summay table"); 
			 }
//verify paid to vendor amount from the day book details table with overall summary
			 int daybookpaidtovndramnt_overallsummarytbl=vndrpge.Getpaidtovndramntfrmvndrrpt_overallsummary();
			 if(daybookpaidtovndramnt_overallsummarytbl==paidtovendramnt_dbkdetails)
			 {
				 logger.info("Paid to vendor amount from the daybook details table is successfully displayed as paid to vndr amnt in the overall summary");
				 assertion.assertTrue(true);
			 }
			 else
			 {
				 logger.info("Paid to vendor amount from the daybook details table is incorrectly displayed as paid to vndr amnt in the overall summary");
				 assertion.assertTrue(false,"Paid to vendor amount from the daybook details table is incorrectly displayed as paid to vndr amnt in the overall summary");
			 }
			 
			 
			 
			 int totalinvoicevndramnt_overallsummary=daybookinvoiceamnt_overallsummarytbl-purchasertrnvndramnt_overallsummarytbl;
			 logger.info("Total invoice/vendor amount in the overall summary table"+totalinvoicevndramnt_overallsummary);
			 int totalpaidtovndramnt_overallsummarytbl=daybookpaidtovndramnt_overallsummarytbl+directvndramnt_overallsummarytbl;
			 logger.info("Total paid to vndr amount in the overall summary table "+totalpaidtovndramnt_overallsummarytbl);
			 int balanceamnt_overallsummary=totalinvoicevndramnt_overallsummary-totalpaidtovndramnt_overallsummarytbl;
			 logger.info("Balance amount of overall summary "+balanceamnt_overallsummary);
			 int actualbalanceamnt_overallsummary=vndrpge.Getactualbalance_overallsummary();
			 if(balanceamnt_overallsummary==actualbalanceamnt_overallsummary)
			 {
				 logger.info("Balance amount in the overall summayr table is successfully displayed in the vendor payment report"+balanceamnt_overallsummary);
				 Assert.assertTrue(true);
			 }
			 else
			 {
				 logger.info("Balance amount in the overall summayr table is successfully displayed in the vendor payment report");
				 Assert.assertTrue(false,"Balance amount in the overall summayr table is successfully displayed in the vendor payment report");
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
