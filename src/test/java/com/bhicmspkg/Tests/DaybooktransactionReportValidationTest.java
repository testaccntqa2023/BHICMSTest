package com.bhicmspkg.Tests;

import java.awt.AWTException;
import java.awt.Robot;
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

public class DaybooktransactionReportValidationTest extends TestBase {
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
	private static Logger logger=LoggerHelper.getLogger(DaybooktransactionReportValidationTest.class);
	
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
	 public void VendorReportvalidationDaybook() throws InterruptedException, IOException, AWTException
	 {
		 GetVendorReportwebpage();
		 Thread.sleep(2000);
		 String vndrrptpredaybookamnt="0.00";
		  vndrrptpredaybookamnt=driver.findElement(By.xpath("//table[3][@class='table vendor_table reconcil_table']//tbody[1]//tr[1]//th[5]")).getText();
		 System.out.println("------------------------------------------"+"\n");
		 logger.info("--Amount paid to vendor by day book transaction" +vndrrptpredaybookamnt);
		 System.out.println("--Amount paid to vendor by day book transaction"+vndrrptpredaybookamnt);
		 System.out.println("------------------------------------------"+"\n");
		 int prevndrdaybokamnt=(int)Double.parseDouble(vndrrptpredaybookamnt.toString());
		 Thread.sleep(2000);
		 PurchaseTest purchtst=new PurchaseTest();
		 purchtst.PurchaseOrderCreation();
		 Thread.sleep(2000);
		 purchtst.PurchaseOrder_Approval();
		 Thread.sleep(2000);
		 purchtst.PurchaseOrder_Bill();
		 Thread.sleep(2000);
		  daybktest=new DaybookTest();
		 daybktest.Daybook_AddEntriesCheque();
		 Thread.sleep(2000);
		daybktest.Daybookbankreconciliation();
		 Thread.sleep(2000);
		 DayBookPage daybookpge=new DayBookPage(driver);
		 daybookpge.clickdaybook();
		 Thread.sleep(2000);
		 String daybookchkamnt=daybookpge.Getdaybookchkamnt();
		 Thread.sleep(2000);
		 int daybookchkamnt1=(int)Double.parseDouble(daybookchkamnt.toString());
		 System.out.println("Day book cheque transaction amnt is "+daybookchkamnt1); 
		 int rptdisplyamnt=prevndrdaybokamnt+daybookchkamnt1;
		 Thread.sleep(2000);
		 System.out.println("Expected amount should display in the report  "+rptdisplyamnt); 
		 GetVendorReportwebpage();
		 Thread.sleep(2000);
		 String aftrvndrrptdaybookamnt=driver.findElement(By.xpath("//table[3][@class='table vendor_table reconcil_table']//tbody[1]//tr[1]//th[5]")).getText();
		 Thread.sleep(2000);
		 int  aftrvndrrptdaybokamnt=(int)Double.parseDouble(aftrvndrrptdaybookamnt.toString());
		if(rptdisplyamnt==aftrvndrrptdaybokamnt)
		{
			System.out.println("------------------------------------------"+"\n");
			System.out.println("____________________________________________");
			System.out.println("-Before reconciliation paid to vendor by day book transaction"+vndrrptpredaybookamnt);
			 System.out.println("------------------------------------------"+"\n");
			 System.out.println("Day book cheque transaction amnt is "+daybookchkamnt1); 
			 System.out.println("------------------------------------------"+"\n");
			 System.out.println("Expected amount should display in the report after Reconciliation "+rptdisplyamnt); 
			 System.out.println("------------------------------------------"+"\n");
			 System.out.println("____________________________________________");
			 logger.info("--Day book cheque or online transaction amount added and displayed in the vendor report successfully!!! --");
			System.out.println("____________________________________________");
			 Assert.assertTrue(true);
		 }
		 else
		 {
			 captureScreen(driver, "--Daybook transaction report shows mismatch --");
			 Assert.assertTrue(false, "--Daybook transaction report shows mismatch --");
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
		 Thread.sleep(2000);
		 System.out.println("company name "+cmpnyname);
		 Thread.sleep(2000);
		  vndrpage=new VendorPage(driver);
		  vndrpage.clickvendorsmenu();
		  Thread.sleep(2000);
		  vndrpage.clickvendorslist();
		  Thread.sleep(2000);
		  vndrpage.serchcompany(cmpnyname);
		  Thread.sleep(2000);
		  String vndrnme=vndrpage.getvendorname(cmpnyname); //Getvndrname();
		  Thread.sleep(2000);
		  rptdwnld=new ReportDownloadPage(driver);
		  rptdwnld.Clickreportmenu();
		  Thread.sleep(2000);
		  rptdwnld.clickvendrpaymntreport();
		  Thread.sleep(2000);
		  rptdwnld.Vendorpaymntfilter(vndrnme,cmpnyname);
		  rptdwnld.clickvndrgobtn();
		 Thread.sleep(2000);
		 logger.info("-------user click go button-----------");
		 //js=new JavascriptHelper(driver);
		// js.scrollDownVertically();
		// Thread.sleep(2000);
		// String vndrpaymnttxt1=driver.findElement(By.xpath("//table[@class='table vendor_table reconcil_table']//thead//tr//th[text()='Direct Vendor Payment']")).getText();
		/* String currentrptamntcredit;
		 int currentrptamount=0;
		 currentrptamntcredit=driver.findElement(By.xpath("//table[10][@class='table vendor_table reconcil_table']//tbody//th[4]//b[1]")).getText();
			  String currentrptamntrecredit=currentrptamntcredit.replaceAll("[^0-9.]", "");
			  currentrptamount=(int)Double.parseDouble(currentrptamntrecredit.toString());
			  Thread.sleep(2000);
			  System.out.println("____________________________________________");
			  System.out.println("Present vendor report amount is "+currentrptamount);
			  System.out.println("____________________________________________");
			  */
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
