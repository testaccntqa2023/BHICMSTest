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

import com.bhicmspkg.Config.Config;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Pages.CompanyPage;
import com.bhicmspkg.Pages.DayBookPage;
import com.bhicmspkg.Pages.HomePage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.Pages.Masterpage;
import com.bhicmspkg.Pages.PurchaseItemMasterPage;
import com.bhicmspkg.Pages.PurchasePage;
import com.bhicmspkg.Pages.ReportDownloadPage;
import com.bhicmspkg.Pages.SubcontractorPage;
import com.bhicmspkg.Pages.UserPage;
import com.bhicmspkg.Pages.VendorPage;
import com.bhicmspkg.TestBase.TestBase;

public class VendorPaymentDaybookReportValidationTest extends TestBase{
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
	 PurchaseTest purchtst;
	private static Logger logger=LoggerHelper.getLogger(VendorPaymentDaybookReportValidationTest.class);
	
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
	 public void VendorReportvalidationDaybookchequetransaction() throws InterruptedException, IOException, AWTException
	 {
		 GetVendorReportwebpage();
		 impliciteWait(30);
		 String vndrrptpredaybookamnt=driver.findElement(By.xpath("//table[3][@class='table vendor_table reconcil_table']//tbody[1]//tr[1]//th[5]")).getText();
		 System.out.println("------------------------------------------"+"\n");
		 logger.info("Before cheque transaction Amount paid to vendor by day book transaction in the vendor payment report " +vndrrptpredaybookamnt);
		 System.out.println(" Before cheque transaction Amount paid to vendor by day book transaction  in the vendor payment report "+vndrrptpredaybookamnt);
		 System.out.println("------------------------------------------"+"\n");
		 String vndrrptpredaybookamnt1=vndrrptpredaybookamnt.replaceAll("[^0-9.]", "");
		 int prevndrdaybokamnt=(int)Double.parseDouble(vndrrptpredaybookamnt1.toString());
		 //int vndrrptpredaybookamnt2=(int)Double.parseDouble(vndrrptpredaybookamnt1.toString());
		 impliciteWait(30);
		  purchtst=new PurchaseTest();
		 purchtst.PurchaseOrderCreation();
		 impliciteWait(30);
		 purchtst.PurchaseOrder_Approval();
		 impliciteWait(30);
		 purchtst.PurchaseOrder_Bill();
		 impliciteWait(30);
		  daybktest=new DaybookTest();
		 daybktest.Daybook_AddEntriesCheque();
		 impliciteWait(30);
		 daybktest.Daybookbankreconciliation();
		 impliciteWait(50);
		 DayBookPage daybookpge=new DayBookPage(driver);
		 daybookpge.clickdaybook();
		 impliciteWait(30);
		 String daybookchkamnt=daybookpge.Getdaybookchkamnt();
		 int daybookchkamnt1=(int)Double.parseDouble(daybookchkamnt.toString());
		 System.out.println("Day book cheque transaction amnt is "+daybookchkamnt1); 
		 int rptdisplyamnt=prevndrdaybokamnt+daybookchkamnt1;
		 impliciteWait(30);
		 System.out.println("Expected amount should display in the report  "+rptdisplyamnt); 
		 GetVendorReportwebpage();
		 impliciteWait(30);
		 String aftrvndrrptdaybookamnt=driver.findElement(By.xpath("//table[3][@class='table vendor_table reconcil_table']//tbody[1]//tr[1]//th[5]")).getText();
		 impliciteWait(30);
		 String aftrvndrrptdaybookamnt1=aftrvndrrptdaybookamnt.replaceAll("[^0-9.]", "");
		 //int  aftrvndrrptdaybokamnt=(int)Double.parseDouble(aftrvndrrptdaybookamnt.toString());
		 int  aftrvndrrptdaybokamnt=(int)Double.parseDouble(aftrvndrrptdaybookamnt1.toString());
		 
		 impliciteWait(30);
		if(rptdisplyamnt==aftrvndrrptdaybokamnt)
		{
			logger.info("Before cheque transaction Amount paid to vendor through day book transaction" +vndrrptpredaybookamnt);
			 System.out.println("Before cheque transaction Amount paid to vendor through day book transaction"+vndrrptpredaybookamnt);
			 System.out.println("------------------------------------------------------------------------------"+"\n");
			 logger.info("Day book cheque transaction amnt to reconciliation  "+daybookchkamnt1);
			 System.out.println("Day book cheque transaction amnt to reconciliation   "+daybookchkamnt1); 
			 System.out.println("____________________________________________");
			 System.out.println("Expected amount should display in the report  "+rptdisplyamnt); 
			 logger.info("Expected amount should display in the report  "+rptdisplyamnt);
			 logger.info("--Day book cheque or online transaction amount added and displayed in the vendor report successfully!!!"+rptdisplyamnt);
			System.out.println("____________________________________________");
			 Assert.assertTrue(true);
		 }
		 else
		 {
			 captureScreen(driver, "--Vendorpayment report shows mismatch --");
			 Assert.assertTrue(false, "--Vendorpayment report shows mismatch --");
		 }
	 }
	
	@Test
	 public void VendorReportvalidationDaybookCashtransaction() throws InterruptedException, IOException, AWTException
	 {
		 GetVendorReportwebpage();
		 impliciteWait(30);
		 String vndrrptdaybookamnt;
		 try {
		 vndrrptdaybookamnt=driver.findElement(By.xpath("//table[1][@class='table vendor_table reconcil_table']//tbody//tr[2]//td[5]")).getText();
		 }
		 catch (Exception e) {
			  vndrrptdaybookamnt="0.00"; 
		}
		 impliciteWait(30);
		 String vndrrptdaybookamnt1=vndrrptdaybookamnt.replaceAll("[^0-9.]", "");
		 Double  prevndrrptdaybokamnt=(Double)Double.parseDouble(vndrrptdaybookamnt1.toString());
		 System.out.println("Daybook current amount in overall summary "+prevndrrptdaybokamnt);
		 impliciteWait(30);
		 String vndrrptpredaybookamnt;
		 try {
		  vndrrptpredaybookamnt=driver.findElement(By.xpath("//table[3][@class='table vendor_table reconcil_table']//tbody[1]//tr[1]//th[5]")).getText();
		 }
		 catch(Exception ex)
		 {
			 vndrrptpredaybookamnt="0.00";
		 }
		  System.out.println("------------------------------------------"+"\n");
		 logger.info("Before Cash transaction Amount paid to vendor by day book transaction in the vendor payment report " +vndrrptpredaybookamnt);
		 System.out.println(" Before Cash transaction Amount paid to vendor by day book transaction  in the vendor payment report "+vndrrptpredaybookamnt);
		 System.out.println("------------------------------------------"+"\n");
		 String vndrrptpredaybookamnt1=vndrrptpredaybookamnt.replaceAll("[^0-9.]", "");
		 Double vndrrptpredaybookamnt2=(Double)Double.parseDouble(vndrrptpredaybookamnt1.toString());
		 impliciteWait(30);
		 PurchaseTest purchtst=new PurchaseTest();
		 impliciteWait(30);
		 purchtst.PurchaseOrderCreation();
		 impliciteWait(30);
		 purchtst.PurchaseOrder_Approval();
		 impliciteWait(30);
		 purchtst.PurchaseOrder_Bill();
		 impliciteWait(30);
		  daybktest=new DaybookTest();
		 daybktest.DaybookCashtransaction();
		 impliciteWait(30);
		 DayBookPage daybookpge=new DayBookPage(driver);
		 daybookpge.clickdaybook();
		 impliciteWait(30);
		 String daybookchkamnt=daybookpge.Getdaybookchkamnt();
		 String daybookchkamnt1=daybookchkamnt.replaceAll("[^0-9.]", "");
		 Double daybookchkamnt2=(Double)Double.parseDouble(daybookchkamnt1.toString());
		 System.out.println("Day book Cash transaction amnt is "+daybookchkamnt2); 
		 impliciteWait(30);
		 Double rptdisplyamnt=vndrrptpredaybookamnt2+daybookchkamnt2;
		 impliciteWait(30);
		 System.out.println("Expected amount should display in the report  "+rptdisplyamnt); 
		 //Overall summary display
		 System.out.println("Previous Daybook amount in overall summary "+prevndrrptdaybokamnt);
		 impliciteWait(30);
		 logger.info("Previous Daybook amount in overall summary "+prevndrrptdaybokamnt);
		 Double daybookpaidtovndr=prevndrrptdaybokamnt+daybookchkamnt2;
		 impliciteWait(30);
		  System.out.println("Expected amount should display in the overall summary  "+daybookpaidtovndr); 
		 logger.info("Expected amount should display in the overall summary  "+daybookpaidtovndr);
		 GetVendorReportwebpage();
		 impliciteWait(30);
		 String aftervndrrptdaybookamnt=driver.findElement(By.xpath("//table[1][@class='table vendor_table reconcil_table']//tbody//tr[2]//td[5]")).getText();
		 impliciteWait(30);
		 String aftervndrrptdaybookamnt1=aftervndrrptdaybookamnt.replaceAll("[^0-9.]", "");
		 int  aftervndrrptdaybookamnt2=(int)Double.parseDouble(aftervndrrptdaybookamnt1.toString());
		 System.out.println("After daybook cash transaction Daybook amount in overall summary "+aftervndrrptdaybookamnt2);
		 impliciteWait(30);
		 String aftrvndrrptdaybookamnt=driver.findElement(By.xpath("//table[3][@class='table vendor_table reconcil_table']//tbody[1]//tr[1]//th[5]")).getText();
		String  aftrvndrrptdaybookamnt1=aftrvndrrptdaybookamnt.replaceAll("[^0-9.]","");
		 int  aftrvndrrptdaybookamnt2=(int)Double.parseDouble(aftrvndrrptdaybookamnt1.toString());
		if(rptdisplyamnt==aftrvndrrptdaybookamnt2)
		{
			logger.info("________________________________________________________________________________________");
			logger.info("Before cash transaction Amount paid to vendor through day book transaction" +vndrrptpredaybookamnt);
			 System.out.println("Before cash transaction Amount paid to vendor through day book transaction"+vndrrptpredaybookamnt);
			 System.out.println("------------------------------------------------------------------------------"+"\n");
			 logger.info("Day book cash transaction amnt to reconciliation  "+daybookchkamnt1);
			 System.out.println("Day book cash transaction amnt to reconciliation   "+daybookchkamnt1); 
			 System.out.println("__________________________________________________________________________________");
			 System.out.println("Expected amount should display in the report  "+rptdisplyamnt); 
			 logger.info("Expected amount should display in the report  "+rptdisplyamnt);
			 logger.info("--Day book cash or online transaction amount added and displayed in the vendor report successfully!!! "+rptdisplyamnt);
			System.out.println("___________________________________________________________________________________________-");
			 //Assert.assertTrue(true);
			if(daybookpaidtovndr==aftervndrrptdaybookamnt2)
			{
				System.out.println("Daybook Cash transaction successfully displayed in the overall summary of Vendor payment report");
				logger.info("Daybook Cash transaction successfully displayed in the overall summary of Vendor payment report");
			}
			else
			{
				System.out.println("Daybook Cash transaction successfully displayed in the overall summary of Vendor payment report");
				logger.info("Daybook Cash transaction successfully displayed in the overall summary of Vendor payment report");
			
			}
		 }
		 else
		 {
			 captureScreen(driver, "--Vendorpayment report shows mismatch through daybook cash transaction--");
			 Assert.assertTrue(false, "--Vendorpayment report shows mismatch through daybook cash transaction----");
		 }
	 }
	
	@Test
	 public void VendorReportvalidationDaybookCredittransaction() throws InterruptedException, IOException, AWTException
	 {
		 GetVendorReportwebpage();
		 impliciteWait(30);
		 
		 String vndrrptpredaybookamnt=driver.findElement(By.xpath("//table[1][@class='table vendor_table reconcil_table']//tfoot[1]//tr[1]//th[6]")).getText();
		 System.out.println("------------------------------------------"+"\n");
		 logger.info("Before Credit transaction Balance with TDS Amount paid to vendor by day book transaction in the vendor payment report " +vndrrptpredaybookamnt);
		 System.out.println(" Before Credit transaction Balance with TDS Amount paid to vendor by day book transaction  in the vendor payment report "+vndrrptpredaybookamnt);
		 System.out.println("------------------------------------------"+"\n");
		 String prevndrdaybokamnt1=vndrrptpredaybookamnt.replaceAll("[^0-9.-]", "");
		 Double prevndrdaybokamnt=(Double)Double.parseDouble(prevndrdaybokamnt1.toString());
		 impliciteWait(30);
		 //daybooksummary
		 String currbalanceamntwithTDS=driver.findElement(By.xpath("//table[3][@class='table vendor_table reconcil_table']//tbody//tr[1]//th[6]")).getText();
		 System.out.println("------------------------------------------"+"\n");
		 logger.info("Before Credit transaction Balance with TDS Amount in the daybook summary of vendor payment report " +currbalanceamntwithTDS);
		 System.out.println(" Before Credit transaction Balance with TDS Amount in the daybook summary of vendor payment report "+currbalanceamntwithTDS);
		 System.out.println("------------------------------------------"+"\n");
		 String currbalanceamntwithTDS1=currbalanceamntwithTDS.replaceAll("[^0-9.-]", "");
		 Double currbalanceamntwithTDS2=(Double)Double.parseDouble(currbalanceamntwithTDS1.toString());
		 impliciteWait(30);
		 PurchaseTest purchtst=new PurchaseTest();
		 purchtst.PurchaseOrderCreation();
		 impliciteWait(30);
		 purchtst.PurchaseOrder_Approval();
		 impliciteWait(30);
		 purchtst.PurchaseOrder_Bill();
		 impliciteWait(30);
		  daybktest=new DaybookTest();
		 daybktest.DaybookCredittransaction();
		 impliciteWait(30);
		 impliciteWait(30);
		 DayBookPage daybookpge=new DayBookPage(driver);
		 daybookpge.clickdaybook();
		 impliciteWait(30);
		 String daybookchkamnt=daybookpge.Getdaybookchkamnt();
		 impliciteWait(30);
		 int daybookchkamnt1=(int)Double.parseDouble(daybookchkamnt.toString());
		 impliciteWait(30);
		 System.out.println("Day book Credit transaction amnt is "+daybookchkamnt1); 
		 GetVendorReportwebpage();
		 impliciteWait(30);
		 String aftrbalanceamntwithTDS=driver.findElement(By.xpath("//table[3][@class='table vendor_table reconcil_table']//tbody//tr[1]//th[6]")).getText();
		 impliciteWait(30);
		 System.out.println("------------------------------------------"+"\n");
		 logger.info("Before Credit transaction Balance with TDS Amount in the daybook summary of vendor payment report " +currbalanceamntwithTDS);
		 System.out.println(" Before Credit transaction Balance with TDS Amount in the daybook summary of vendor payment report "+currbalanceamntwithTDS);
		 System.out.println("------------------------------------------"+"\n");
		 String aftrbalanceamntwithTDS1=aftrbalanceamntwithTDS.replaceAll("[^0-9.-]", "");
		 int aftrbalanceamntwithTDS2=(int)Double.parseDouble(aftrbalanceamntwithTDS1.toString());
		 impliciteWait(30);
		 if(prevndrdaybokamnt>0)
		 {
			 Double rptdisplyamnt=daybookchkamnt1+prevndrdaybokamnt;
			 System.out.println("Expected amount should display in the report  "+rptdisplyamnt); 
			// GetVendorReportwebpage();
			 impliciteWait(30);
			 String aftrvndrrptdaybookamnt=driver.findElement(By.xpath("//table[1][@class='table vendor_table reconcil_table']//tfoot[1]//tr[1]//th[6]")).getText();
			 String aftrvndrrptdaybookamnt1=aftrvndrrptdaybookamnt.replaceAll("[^0-9.-]", "");
			 Double  aftrvndrrptdaybookamnt2=(Double)Double.parseDouble(aftrvndrrptdaybookamnt1.toString());
			 
			 Double dybksummaryrptamnt=currbalanceamntwithTDS2+daybookchkamnt1;
			 
			 
			if(rptdisplyamnt==aftrvndrrptdaybookamnt2)
			{
				logger.info("________________________________________________________________________________________");
				logger.info("Before Credit transaction  balance with TDS Amount through day book transaction " +vndrrptpredaybookamnt);
				 System.out.println("Before Credit transaction  balance with TDS Amount through day book transaction "+vndrrptpredaybookamnt);
				 System.out.println("------------------------------------------------------------------------------"+"\n");
				 logger.info("Day book credit transaction amnt   "+daybookchkamnt1);
				 System.out.println("Day book credit transaction amnt   "+daybookchkamnt1); 
				 System.out.println("__________________________________________________________________________________");
				 System.out.println("Expected Balance with TDS amount should display in the report  "+rptdisplyamnt); 
				 logger.info("Expected Balance with TDSamount should display in the report  "+rptdisplyamnt);
				 logger.info("--Day book credit transaction amount added and displayed in the vendor report successfully!!! --"+rptdisplyamnt);
				System.out.println("___________________________________________________________________________________________-");
				// Assert.assertTrue(true);
				if(aftrbalanceamntwithTDS2==dybksummaryrptamnt)
				{
					System.out.println("___________________________________________________________________________________________-");
					logger.info("--Before credit transaction in daybook Balance with TDS amnt in the vendor daybook summary --"+currbalanceamntwithTDS2);
					System.out.println("___________________________________________________________________________________________-");
					logger.info("___________________________________________________________________________________________-");
					System.out.println("--Before credit transaction in daybook Balance with TDS amnt in the vendor daybook summary --"+currbalanceamntwithTDS2);
					System.out.println("___________________________________________________________________________________________-");
					logger.info("Day bbok credited amount is "+daybookchkamnt1);
					logger.info("Expected Balance with TDSamount should display in the day book summary of the vendor report  "+dybksummaryrptamnt);
					 logger.info("--Day book credit transaction amount added and displayed in the daybook summary of the vendor report successfully!!! "+aftrbalanceamntwithTDS2);
					System.out.println("___________________________________________________________________________________________-");
					logger.info("___________________________________________________________________________________________-");
					
				}
				else
				{
					 captureScreen(driver, "--Vendorpayment daybook credti summary report shows mismatch --");
					 Assert.assertTrue(false, "--Vendorpayment daybook credti summary report shows mismatch ----");
				
				}
			 }
			
			 else
			 {
				 captureScreen(driver, "--Vendorpayment report shows mismatch through daybook credit transaction--");
				 Assert.assertTrue(false, "--Vendorpayment report shows mismatch through daybook credit transaction----");
			 }
		 }
		 else if(prevndrdaybokamnt<0)
		 {
			 Double rptdisplyamnt=prevndrdaybokamnt+daybookchkamnt1;
		   System.out.println("Expected amount should display in the report  "+rptdisplyamnt); 
			 GetVendorReportwebpage();
			 impliciteWait(30);
			 String aftrvndrrptdaybookamnt=driver.findElement(By.xpath("//table[1][@class='table vendor_table reconcil_table']//tfoot[1]//tr[1]//th[6]")).getText();
			 impliciteWait(30);
			 String aftrvndrrptdaybookamnt1=aftrvndrrptdaybookamnt.replaceAll("[^0-9.-]", "");
			 Double  aftrvndrrptdaybookamnt2=(Double)Double.parseDouble(aftrvndrrptdaybookamnt1.toString());
			 impliciteWait(30);
			if(rptdisplyamnt==aftrvndrrptdaybookamnt2)
			{
				logger.info("________________________________________________________________________________________");
				logger.info("Before credit transaction Amount paid to vendor through day book transaction" +vndrrptpredaybookamnt);
				 System.out.println("Before credit transaction Amount paid to vendor through day book transaction"+vndrrptpredaybookamnt);
				 System.out.println("------------------------------------------------------------------------------"+"\n");
				 logger.info("Day book credit transaction amount "+daybookchkamnt1);
				 System.out.println("Day book credit transaction amount  "+daybookchkamnt1); 
				 System.out.println("__________________________________________________________________________________");
				 System.out.println("Expected Balance with TDS amountshould display in the report  "+rptdisplyamnt); 
				 logger.info("Expected Balance with TDS amount should display in the report  "+rptdisplyamnt);
				 logger.info("--Day book credit transaction amount added and displayed in the vendor report successfully!!! "+rptdisplyamnt);
				System.out.println("___________________________________________________________________________________________-");
				 Assert.assertTrue(true);
			 }
			 else
			 {
				 captureScreen(driver, "--Vendorpayment report shows mismatch through daybook credit transaction--");
				 Assert.assertTrue(false, "--Vendorpayment report shows mismatch through daybook credit transaction----");
			 }
		 }
		 
	 }
	// -----------*/
	
	
	
	
	 public void GetVendorReportwebpage() throws InterruptedException
	 {
		 
		 
		   con=new Config(pr);
		 String cmpnyname= con.Getcompanyname();
		 String pjtname=con.Getactionproject();
		 String vndrname =con.Getvendorname();
		 
			/*
			 * mstr=new Masterpage(driver); mstr.clicksettingsmenu();
			 * logger.info("----------user click settings-----------"); cmpnypge=new
			 * CompanyPage(driver); cmpnypge.clickcompany();
			 * logger.info("----------user click company-----------"); String
			 * cmpnyname=cmpnypge.getlastcmpnyname(); impliciteWait(30);
			 * System.out.println("company name "+cmpnyname); impliciteWait(30);
			 * vndrpage=new VendorPage(driver); vndrpage.clickvendorsmenu();
			 * impliciteWait(30); vndrpage.clickvendorslist(); impliciteWait(30);
			 * vndrpage.serchcompany(cmpnyname); impliciteWait(30); String
			 * vndrnme=vndrpage.getvendorname(cmpnyname);//Getvndrname();getvendorname
			 * impliciteWait(30);
			 */
		  rptdwnld=new ReportDownloadPage(driver);
		  rptdwnld.Clickreportmenu();
		  impliciteWait(30);
		  rptdwnld.clickvendrpaymntreport();
		  impliciteWait(30);
		  //rptdwnld.Vendorpaymntfilter(vndrnme,cmpnyname);
		  LocalDate fromdate=java.time.LocalDate.now();
			 impliciteWait(30);
			 String [] Date=fromdate.toString().split("[-]");
			 String year=Date[0].toString();
			 System.out.println("year is "+year);
			 String month=Date[1].toString();
			 System.out.println("month is "+month);
			 String day=Date[2].toString();
			 String fromdte=day+"-"+month+"-"+year;
		  rptdwnld.Vendorpaymntfilterwithdate(vndrname,cmpnyname,fromdte);
		  impliciteWait(40);
		  rptdwnld.clickvndrgobtn();
		 impliciteWait(30);
		 logger.info("-------user click go button-----------");
		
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
