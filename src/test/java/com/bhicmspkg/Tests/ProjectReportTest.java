package com.bhicmspkg.Tests;

import java.awt.AWTException;
import java.awt.Robot;
import java.io.IOException;
import java.text.ParseException;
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
import com.bhicmspkg.Pages.ClientPage;
import com.bhicmspkg.Pages.CompanyPage;
import com.bhicmspkg.Pages.DayBookPage;
import com.bhicmspkg.Pages.HomePage;
import com.bhicmspkg.Pages.LabourReportPage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.Pages.Masterpage;
import com.bhicmspkg.Pages.ProjectcreationPage;
import com.bhicmspkg.Pages.PurchasePage;
import com.bhicmspkg.Pages.ReportDownloadPage;
import com.bhicmspkg.Pages.SalesPage;
import com.bhicmspkg.Pages.SubcontractorPage;
import com.bhicmspkg.Pages.UserPage;
import com.bhicmspkg.Pages.VendorPage;
import com.bhicmspkg.Pages.WarehousePage;
import com.bhicmspkg.TestBase.TestBase;

public class ProjectReportTest extends TestBase{
	 CompanyPage cmpnypge;
	 Masterpage mstr;
	 Robot robo;
	 LogoutPage logout;
	 Config con;
	 UserPage userpge;
	 PurchasePage puchpge;
	 JavascriptHelper js;
	 AlertHelper alert;
	 HomePage hmpge;
	 ProjectcreationPage pjtpge;
	 DayBookPage daybookpge;
	 ReportDownloadPage rptpge;
	 SubcontractorPage subcntrpge;
	 VendorPage vndrpage;
	private static Logger logger=LoggerHelper.getLogger(ProjectReportTest.class);
	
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
	 public void VerifyLabourAmntInPjtrpt() throws InterruptedException, IOException
	 {
		 LocalDate date=java.time.LocalDate.now();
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
		 subcntrpge=new SubcontractorPage(driver);
		 String subcntrnme=subcntrpge.Getsubcontractorname();
		 logger.info("sub contractor name "+subcntrnme);
		 SubcontractorPage subcntrpge=new SubcontractorPage(driver);
		 subcntrpge.Gotosubcntrpaymentpge();
		 //int totalamntofsubnoquot=subcntrpge.Gettotallabouramntnoquot(cmpnyname,pjtnme,subcntrnme);
		 LabourReportPage lbrpge=new LabourReportPage(driver);
		// lbrpge.clicklabourreportmenu();
		 //Thread.sleep(2000);
		 int lbramnt=lbrpge.Gettotalamountoflabour(cmpnyname,subcntrnme);
		 Thread.sleep(2000);
		// String date=lbrpge.Getlabourdate();
		 ReportDownloadPage rptpge=new ReportDownloadPage(driver);
		 rptpge.GotoProjectreportPage();
		 Thread.sleep(2000);
		 rptpge.GetProjectreportFilterwithdate(cmpnyname,pjtnme,date);
		 Thread.sleep(2000);
		 logger.info("Expected payment amount from the labour report "+lbramnt);
		 int pjtrptlbrrpttotalamnt=rptpge.Getpjtrptlbrrpttotalamnt();
		 Thread.sleep(2000);
		 logger.info("Actual labour amount from the project report "+pjtrptlbrrpttotalamnt);
		 Thread.sleep(2000);
		 if(lbramnt==pjtrptlbrrpttotalamnt)
		 {
			 logger.info("Labour amount is displayed successfully in project report!!");
			 Assert.assertTrue(true);
		 }
		 else
		 {			
			 captureScreen(driver, "Labour  amount is displayed incorrectly in project report!!");
			 Assert.assertTrue(false,"Labour amount is displayed incorrectly in project report");
		 }
		 
		 
	 }
	
	 @Test
	 public void VerifyPurchaseBillAmountInPjtReport() throws InterruptedException, ParseException, IOException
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
		 LocalDate todate=fromdate.plusMonths(1);
		 Thread.sleep(2000);
		/* PurchasePage pupge=new PurchasePage(driver);
		 pupge.Gotopubill();
		 Thread.sleep(2000);
		 pupge.Getpubillfilter(cmpnyname, pjtnme, vndrnme,fromdate,todate);
		 Thread.sleep(2000);
		 int totalpubillamount=pupge.Gettotalamountofpubill(cmpnyname);
		  logger.info("Expecting the total purchase bill amount from the purchase bill table  "+totalpubillamount);
		 Thread.sleep(2000);*/
		 String [] Date=fromdate.toString().split("[-]");
		 String year=Date[0].toString();
		 System.out.println("year is "+year);
		 String month=Date[1].toString();
		 System.out.println("month is "+month);
		 String day=Date[2].toString();
		 String frmdate=day+"-"+month+"-"+year;
		 DayBookPage daybokpge=new DayBookPage(driver);
		 daybokpge.Gotodaybookstr(frmdate);
		 Thread.sleep(2000);
		int totalamntwrtbillndvnr= daybokpge.Gettotalamntwrtvndrpubill3(cmpnyname, pjtnme, vndrnme,frmdate);
		 Thread.sleep(2000);
		 logger.info(totalamntwrtbillndvnr);
		 logger.info("Expecting the total purchase bill amount from the daybook   table  "+totalamntwrtbillndvnr);
		 Thread.sleep(2000);
		 ReportDownloadPage rptpge=new ReportDownloadPage(driver);
		 rptpge.GotoProjectreportPage();
		 Thread.sleep(2000);
		 rptpge.GetProjectreportFilterwithdate(cmpnyname,pjtnme,fromdate);
		 Thread.sleep(2000);
		 int pjtrptpubiltotalamnt=rptpge.Getpjtrptpubilltotalamnt();
		 Thread.sleep(2000);
		 logger.info("Actual total amount of daybook transaction w.r.to the purchase bill in the daybook  "+pjtrptpubiltotalamnt);
		 Thread.sleep(2000);
		 if(totalamntwrtbillndvnr==pjtrptpubiltotalamnt)
		 {
			 logger.info("Total amount of daybook transaction w.r.to Purchase bill is displayed successfully in project report!!");
			 Assert.assertTrue(true);
		 }
		 else
		 {
			 captureScreen(driver, "Purchase bill total amount is incorrectly displayed in project report!!");
			 Thread.sleep(2000);
			 logger.info("Purchase bill total amount is incorrectly displayed in project report!!");
			 Assert.assertTrue(false, "Purchase bill total amount is incorrectly displayed in project report!!");
		 }
	 }
	
	 @Test
	 public void VerifySubcontractorPaymentInPjtReport() throws InterruptedException, IOException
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
		 SubcontractorPage subcntrpge=new SubcontractorPage(driver);
		 int totalsubcntrpaymntamnt=subcntrpge.Gettotalamountofsubcontractorpayment(cmpnyname);
		 logger.info("Total payment amount from the subcontractor payment  "+totalsubcntrpaymntamnt);
		 String date=subcntrpge.Getsubcntrpaymntdate();
		 logger.info("Getting the payment date "+date);
		 Thread.sleep(2000);
		 ReportDownloadPage rptpge=new ReportDownloadPage(driver);
		 rptpge.GotoProjectreportPage();
		 Thread.sleep(2000);
		 rptpge.GetProjectreportFilter(cmpnyname,pjtnme,date);
		 Thread.sleep(2000);
		 logger.info("Expected payment amount from the subcontractor payment  "+totalsubcntrpaymntamnt);
		 int pjtrptsubcntrpaymntamnt=rptpge.Getpjtrptsubcntrpaymnt1();
		 Thread.sleep(2000);
		 logger.info("Actual payment amount from the subcontractor payment  "+pjtrptsubcntrpaymntamnt);
		 Thread.sleep(2000);
		 if(totalsubcntrpaymntamnt==pjtrptsubcntrpaymntamnt)
		 {
			 logger.info("Subcontractor payment amount is displayed successfully in project report!!");
			 Assert.assertTrue(true);
		 }
		 else
		 {
			 captureScreen(driver, "Subcontractor payment amount is displayed successfully in project report!!");
			 logger.info("Subcontractor payment amount is displayed successfully in project report");
		 }
	 }
	
	 @Test
	 public void VerifySalesquotationInPjtReport() throws InterruptedException, IOException, ParseException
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
		 ClientPage clintpge=new ClientPage(driver);
		 mstr.clicksettingsmenu();
		 Thread.sleep(2000);
		 clintpge.Gotoclientpage();
		 Thread.sleep(2000);
		 String clientname=clintpge.Getclientname(cmpnyname);
		 Thread.sleep(2000);
		 LocalDate fromdate=java.time.LocalDate.now();
		 Thread.sleep(2000);
		 LocalDate todate=fromdate.plusMonths(1);
		 Thread.sleep(2000);
		 SalesPage salespge=new SalesPage(driver);
		 salespge.clickSalesmenu();
		 Thread.sleep(2000);
		 salespge.clickquotation();
		 Thread.sleep(2000);
		 salespge.Getsalesquotationfilter(pjtnme,clientname,fromdate,todate);
		 Thread.sleep(2000);
		 int totalquotationamount=salespge.Gettotalamount(cmpnyname);
		 Thread.sleep(2000);
		 logger.info("Total quotation amount from the sales quotation  "+totalquotationamount);
		 Thread.sleep(2000);
		 ReportDownloadPage rptpge=new ReportDownloadPage(driver);
		 rptpge.GotoProjectreportPage();
		 Thread.sleep(2000);
		 rptpge.GetProjectreportFilterwithdate(cmpnyname,pjtnme,fromdate);
		 Thread.sleep(2000);
		 int pjtrptsalesquotationtotalamnt=rptpge.Getpjtrptsalesquotationtotalamnt();
		 boolean status=rptpge.Verifysalesquotationamount(pjtrptsalesquotationtotalamnt);
		 logger.info("Actual total amount from the sales quotation   "+pjtrptsalesquotationtotalamnt);
		 Thread.sleep(2000);
		 if(status==true)
		 {
			 if(totalquotationamount==pjtrptsalesquotationtotalamnt)
		 
		 {
			 logger.info("Sales quotation total amount is displayed successfully in project report!!");
			 Assert.assertTrue(true);
		 }
		 }
		 else
		 {
			 captureScreen(driver, "Sales quotation total amount is incorrectly displayed in project report!!");
			 logger.info("Sales quotation total amount is incorrectly displayed in project report!!");
		 }
	 
		 
	 }
	
	 
	 @Test
	 public void VerifyDaybookwithoutpubillInPjtReportCash() throws InterruptedException, IOException, ParseException, AWTException
	 {
		 LocalDate todaydate=java.time.LocalDate.now();
		 String date=todaydate.toString();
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
		 logger.info("----------Getting project name-----------");
		  rptpge=new ReportDownloadPage(driver);
		 rptpge.GotoProjectreportPage();
		 Thread.sleep(2000);
		 rptpge.GetProjectreportFilter(cmpnyname,pjtnme,date);
		 Thread.sleep(2000);
		 int pjtrptdaybooktotalamntwithoutpubill=rptpge.Getpjtrptdaybooktotalamntwithoutpubill();
		 logger.info("---------Current Total amount of daybook expense from the project report"+pjtrptdaybooktotalamntwithoutpubill);
		 daybookpge=new DayBookPage(driver);
		 daybookpge.clickdaybook();
		  logger.info("Getting the payment date "+date);
		 Thread.sleep(2000); 
		 int amntnobill=daybookpge.Getdaybookexpwitoutbill1(cmpnyname, "");
		 Thread.sleep(2000);
		 System.out.println("Total Amount without a bill "+amntnobill);
		 DaybookTestNoBill dbnb=new DaybookTestNoBill();
		 dbnb.DaybookCashtransaction();
		 Thread.sleep(2000);
		 int daybookcashamnt=daybookpge.Getdaybookamount();
		 Thread.sleep(2000);
		 int expamnt=pjtrptdaybooktotalamntwithoutpubill+daybookcashamnt;
		 logger.info("---------Expected Total amount of daybook expense from the project report"+expamnt);
		  rptpge=new ReportDownloadPage(driver);
		 rptpge.GotoProjectreportPage();
		 Thread.sleep(2000);
		 rptpge.GetProjectreportFilter(cmpnyname,pjtnme,date);
		 Thread.sleep(2000);
		 int actpjtrptdaybooktotalamntwithoutpubill=rptpge.Getpjtrptdaybooktotalamntwithoutpubill();
		 Thread.sleep(2000);
		 if(expamnt==actpjtrptdaybooktotalamntwithoutpubill)
		 {
			 logger.info("---------Actual Total amount of daybook expense from the project report"+expamnt);
			 logger.info("Daybook cash transaction without a purchase bill is successfully displayed in the project report"+actpjtrptdaybooktotalamntwithoutpubill);
			 Assert.assertTrue(true);
		 }
		 else
		 {
			 logger.info("Daybook cash transaction without a purchase bill is incorrectly displayed in the project report");
			 Assert.assertTrue(false,"Daybook cash transaction without a purchase bill is incorrectly displayed in the project report");
		 }
	 }
	  	
				 
	 @Test
	 public void VerifyDaybookwithoutpubillInPjtReportCredit() throws InterruptedException, IOException, ParseException, AWTException
	 {
		 LocalDate todaydate=java.time.LocalDate.now();
		 String date=todaydate.toString();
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
		 logger.info("----------Getting project name-----------");
		  rptpge=new ReportDownloadPage(driver);
		 rptpge.GotoProjectreportPage();
		 Thread.sleep(2000);
		 rptpge.GetProjectreportFilter(cmpnyname,pjtnme,date);
		 Thread.sleep(2000);
		 int pjtrptdaybooktotalamntwithoutpubill=rptpge.Getpjtrptdaybooktotalamntwithoutpubill();
		 logger.info("---------Current Total amount of daybook expense from the project report"+pjtrptdaybooktotalamntwithoutpubill);
		 daybookpge=new DayBookPage(driver);
		 daybookpge.clickdaybook();
		 Thread.sleep(2000); 
		  logger.info("Getting the payment date "+date);
		 Thread.sleep(2000); 
		 int amntnobill=daybookpge.Getdaybookexpwitoutbill1(cmpnyname, "");
		 Thread.sleep(2000);
		 System.out.println("Total Amount without a bill "+amntnobill);
		 DaybookTestNoBill dbnb=new DaybookTestNoBill();
		 dbnb.DaybookCredittransaction();
		 Thread.sleep(2000);
		 int daybookcashamnt=daybookpge.Getdaybookamount();
		 Thread.sleep(2000);
		 int expamnt=pjtrptdaybooktotalamntwithoutpubill+daybookcashamnt;
		 logger.info("---------Expected Total amount of daybook expense from the project report"+expamnt);
		  rptpge=new ReportDownloadPage(driver);
		 rptpge.GotoProjectreportPage();
		 Thread.sleep(2000);
		 rptpge.GetProjectreportFilter(cmpnyname,pjtnme,date);
		 Thread.sleep(2000);
		 int actpjtrptdaybooktotalamntwithoutpubill=rptpge.Getpjtrptdaybooktotalamntwithoutpubill();
		 Thread.sleep(2000);
		 if(expamnt==actpjtrptdaybooktotalamntwithoutpubill)
		 {
			 logger.info("---------Actual Total amount of daybook expense from the project report"+expamnt);
			 logger.info("Daybook Credit transaction without a purchase bill is successfully displayed in the project report"+actpjtrptdaybooktotalamntwithoutpubill);
			 Assert.assertTrue(true);
		 }
		 else
		 {
			 logger.info("Daybook credit transaction without a purchase bill is incorrectly displayed in the project report");
			 Assert.assertTrue(false,"Daybook credit transaction without a purchase bill is incorrectly displayed in the project report");
		 }
	 }	
	 
	
	 @Test
	 public void VerifyDaybookwithoutpubillInPjtReportCheque() throws InterruptedException, IOException, ParseException, AWTException
	 {
		 LocalDate todaydate=java.time.LocalDate.now();
		 String date=todaydate.toString();
		 mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 logger.info("----------user click settings-----------");
		// Config con=new Config(pr);
		// String username=con.Getusername();
		 Thread.sleep(2000);
		 cmpnypge=new CompanyPage(driver);
		 cmpnypge.clickcompany();
		 logger.info("----------user click company-----------");
		 String cmpnyname=cmpnypge.getlastcmpnyname();//Getselecmpnynme(username);//getlastcmpnyname();
		 Thread.sleep(2000);
		 mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 Thread.sleep(2000);
		 pjtpge=new ProjectcreationPage(driver);
		 pjtpge.clicksettingspjt();
		 Thread.sleep(2000);
		 String pjtnme=pjtpge.getlastprojectname();
		 Thread.sleep(2000);
		 logger.info("----------Getting project name-----------");
		  rptpge=new ReportDownloadPage(driver);
		 rptpge.GotoProjectreportPage();
		 Thread.sleep(2000);
		 rptpge.GetProjectreportFilter(cmpnyname,pjtnme,date);
		 Thread.sleep(2000);
		 rptpge.clickunreconciledbtn();
		 Thread.sleep(2000);
		 int pjtrptdaybooktotalamntwithoutpubill=rptpge.Getpjtrptdaybooktotalamntnobillchqueunreconciled();
		 Thread.sleep(2000);
		 logger.info("---------Current Total amount of daybook cheque unreconciled amount from the project report"+pjtrptdaybooktotalamntwithoutpubill);
		  daybookpge=new DayBookPage(driver);
		 daybookpge.clickdaybook();
		 Thread.sleep(2000); 
		  logger.info("Getting the payment date "+date);
		  Thread.sleep(2000); 
		 int amntnobill=daybookpge.Getdaybookexpwitoutbillcheque1(cmpnyname, "");
		 Thread.sleep(2000);
		 System.out.println("Total Amount without a bill "+amntnobill);
		 Thread.sleep(2000); 
		 DaybookTestNoBill dbnb=new DaybookTestNoBill();
		 dbnb.DaybookChequetransaction();
		 Thread.sleep(2000);
		 int daybookcashamnt=daybookpge.Getdaybookamount();
		 Thread.sleep(2000);
		 int expamnt=pjtrptdaybooktotalamntwithoutpubill+daybookcashamnt;
		 logger.info("---------Expected Total amount of daybook expense from the project report"+expamnt);
		  rptpge=new ReportDownloadPage(driver);
		 rptpge.GotoProjectreportPage();
		 Thread.sleep(2000);
		 rptpge.GetProjectreportFilter(cmpnyname,pjtnme,date);
		 Thread.sleep(2000);
		 rptpge.clickunreconciledbtn();
		 Thread.sleep(2000);
		 int actpjtrptdaybooktotalamntwithoutpubillunreconciled=rptpge.Getpjtrptdaybooktotalamntnobillchqueunreconciled();
		 System.out.println(actpjtrptdaybooktotalamntwithoutpubillunreconciled);
		 if(expamnt==actpjtrptdaybooktotalamntwithoutpubillunreconciled)
		 {
			 logger.info("---------Actual Total amount of daybook expense from the project report"+expamnt);
			 logger.info("Daybook cheque transaction without a purchase bill is successfully displayed in the unreconciled section of the project report"+actpjtrptdaybooktotalamntwithoutpubillunreconciled);
			 Assert.assertTrue(true);
		 }
		 else
		 {
			 logger.info("Daybook cheque transaction without a purchase bill is incorrectly displayed in the unreconciled section of the project report");
		 }	
		 daybookpge=new DayBookPage(driver);
		 daybookpge.clickdaybook();
		 String chqno=daybookpge.Getchecqueno();
		 HomePage hmpge=new HomePage(driver);
		 hmpge.clickhomebtn();
		 Thread.sleep(2000);
		 hmpge.clickpendingreconciiation();
		 Thread.sleep(2000);
		 hmpge.Reconciliationfilter(cmpnyname, chqno, "Pending");
		 hmpge.typeadddate(chqno);
		 Thread.sleep(2000);
		 hmpge.clicksavebutton();
		 Thread.sleep(2000);
		 rptpge=new ReportDownloadPage(driver);
		 Thread.sleep(2000);
		 rptpge.GotoProjectreportPage();
		 Thread.sleep(2000);
		 rptpge.GetProjectreportFilter(cmpnyname,pjtnme,date);
		 Thread.sleep(2000);
		 rptpge.clickunreconciledbtn();
		 Thread.sleep(2000);
		 int unreconciledamnt=actpjtrptdaybooktotalamntwithoutpubillunreconciled-daybookcashamnt;
		 Thread.sleep(2000);
		 int actpjtrptdaybooktotalamntwithoutpubillunreconciled1=rptpge.Getpjtrptdaybooktotalamntnobillchquereconciled();
		 Thread.sleep(2000);
		 logger.info("Daybook cheque transaction without a purchase bill reconciliation process successfully done");
		 System.out.println(actpjtrptdaybooktotalamntwithoutpubillunreconciled1);
		 Thread.sleep(2000);
		 if(actpjtrptdaybooktotalamntwithoutpubillunreconciled1==unreconciledamnt)
		 {
			 logger.info("Daybook cheque transaction without a purchase bill reconciliation process successfully done");
			 Assert.assertTrue(true);
		 }
		 
	 }
 
@Test
public void VerifyexpenseSummary() throws InterruptedException
{
	LocalDate todaydate=java.time.LocalDate.now();
	String date=todaydate.toString();
	 mstr=new Masterpage(driver);
	 mstr.clicksettingsmenu();
	 logger.info("----------user click settings-----------");
	// Config con=new Config(pr);
	// String username=con.Getusername();
	 Thread.sleep(2000);
	 cmpnypge=new CompanyPage(driver);
	 cmpnypge.clickcompany();
	 logger.info("----------user click company-----------");
	 String cmpnyname=cmpnypge.getlastcmpnyname();//Getselecmpnynme(username);//getlastcmpnyname();
	 Thread.sleep(2000);
	 mstr=new Masterpage(driver);
	 mstr.clicksettingsmenu();
	 Thread.sleep(2000);
	 pjtpge=new ProjectcreationPage(driver);
	 pjtpge.clicksettingspjt();
	 Thread.sleep(2000);
	 String pjtnme=pjtpge.getlastprojectname();
	 Thread.sleep(2000);
	 logger.info("----------Getting project name-----------");
	  rptpge=new ReportDownloadPage(driver);
	 rptpge.GotoProjectreportPage();
	 Thread.sleep(2000);
	 rptpge.GetProjectreportFilter(cmpnyname,pjtnme,date);
	 Thread.sleep(2000);
	 int totalamnt=rptpge.calculationpjtrptexpsummarytotalamnt();
	 logger.info("Total amount of expense summary from the project report "+totalamnt);
	int actualtotalamnt=rptpge.Getpjtrptexpsummarytotalamnt();
	logger.info("Actual Total amount of expense summary from the project report "+actualtotalamnt);
	if(totalamnt==actualtotalamnt)
	{
		logger.info("Expected and Actual total amount of expense summary in the project report are equal"+totalamnt);
		Assert.assertTrue(true);
	}
	else
	{
		logger.info("Expected and Actual total amount of expense summary in the project report are not equal"+totalamnt);
		Assert.assertTrue(false,"Expected and Actual total amount of expense summary in the project report are not equal");
	}
}

@Test
public void Verifydaybookexpense() throws InterruptedException
{
	LocalDate todaydate=java.time.LocalDate.now();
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
	 vndrpage=new VendorPage(driver);
	 vndrpage.clickvendorsmenu();
	  Thread.sleep(2000);
	  vndrpage.clickvendorslist();
	  Thread.sleep(2000);
	  String vndrnme=vndrpage.getvndorname(cmpnyname);
	  Thread.sleep(2000);
	  daybookpge=new DayBookPage(driver);
	  daybookpge.clickdaybook();
	  int totalamnt=daybookpge.Gettotalamountwrtvndr(cmpnyname, pjtnme, vndrnme);
	  Thread.sleep(2000);
	  logger.info("Total amount of daybook transaction "+totalamnt);
	  Thread.sleep(2000);
	  rptpge=new ReportDownloadPage(driver);
	  rptpge.GotoProjectreportPage();
	  Thread.sleep(2000);
	  rptpge.GetProjectreportFilterwithdateft(cmpnyname, pjtnme, todaydate);
	  Thread.sleep(2000);
	  int daybookexpamnt=rptpge.Getpjtrptdaybooktotalamntwithoutpubill();
	  Thread.sleep(2000);
	  logger.info("Daybook expense amount is "+daybookexpamnt);
	  Thread.sleep(2000);
}

@Test
public void Verifypurchasereturnamount() throws InterruptedException
{
	LocalDate todaydate=java.time.LocalDate.now();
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
	 daybookpge=new DayBookPage(driver);
	  daybookpge.clickdaybook();
	  int totalamnt=daybookpge.Getpurchasereturntotalamount(cmpnyname, pjtnme);
	  Thread.sleep(2000);
	  logger.info("Total amount of purchase return by daybook transaction "+totalamnt);
	  Thread.sleep(2000);
	  rptpge=new ReportDownloadPage(driver);
	  rptpge.GotoProjectreportPage();
	  Thread.sleep(2000);
	  rptpge.GetProjectreportFilterwithdateft(cmpnyname, pjtnme, todaydate);
	  Thread.sleep(2000);
	  int daybookpuramnt=rptpge.Getpjtrptpurchasertrntotalamnt();
	  Thread.sleep(2000);
	  logger.info("Purchase return Daybook expense amount in the project report is "+daybookpuramnt);
	  Thread.sleep(2000);
	  if(totalamnt==daybookpuramnt)
	  {
		  logger.info("Purchase return total amount from the daybook displayed in the project report successfully");
		  Assert.assertTrue(true);
	  }
	  else
	  {
		  logger.info("Purchase return total amount from the daybook displayed in the project report failed");
		  Assert.assertTrue(false,"Purchase return total amount from the daybook displayed in the project report failed");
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
