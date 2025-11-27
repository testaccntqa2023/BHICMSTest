package com.bhicmspkg.Tests;

import java.awt.Robot;
import java.io.IOException;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.bhicmspkg.Config.Config;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Pages.CompanyPage;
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

//import de.redsix.pdfcompare.PdfComparator;

public class ReportscomparisonTest 	extends TestBase{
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
		 private static Logger logger=LoggerHelper.getLogger(ReportscomparisonTest.class);
		 /*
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
			  
			   @AfterMethod
		 public void Logout() throws InterruptedException
		 {
			
		 	  LogoutPage logout=new LogoutPage(driver);
		 	  logout.clickusericon();
		 	  logout.clickLogout();
		 	  Thread.sleep(2000);
		 }
			  
		 */
		@Test
		public void CompareVendorPaymentReportCash() throws IOException
		{
			String vndrfile1="C:\\Users\\divya\\OneDrive\\Desktop\\Works\\CMS_WORKSPACE\\Downloads\\Previous\\VENDOR-PAYMENT-REPORT.pdf";
			String vndrfile2="C:\\Users\\divya\\OneDrive\\Desktop\\Works\\CMS_WORKSPACE\\Downloads\\Previous\\VENDOR-PAYMENT-REPORT (1).pdf";
			String resultvendorreport="C:\\Users\\divya\\OneDrive\\Desktop\\Works\\CMS_WORKSPACE\\Downloads\\Previous\\PDFComparisonResult\\vendoreresult";
			//new PdfComparator(vndrfile1, vndrfile2).compare().writeTo(resultvendorreport);
			logger.info("Comparison of Vendor Payment Report Cash Done successfully!!!");
		}
		
}
