package com.bhicmspkg.Tests;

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

public class FinancialReportTest extends TestBase{
	 CompanyPage cmpnypge;
	 Masterpage mstr;
	 Robot robo;
	 LogoutPage logout;
	 Config con;
	 JavascriptHelper js;
	 AlertHelper alert;
	 ProjectcreationPage pjtpge;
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
	 @Test
	 public void Verifyfinancialrptexpense() throws InterruptedException
	 
	 {
		 LocalDate todaydate=java.time.LocalDate.now();
			String date=todaydate.toString();
			 mstr=new Masterpage(driver);
			 mstr.clicksettingsmenu();
			 logger.info("----------user click settings-----------");
			// Config con=new Config(pr);
			// String username=con.Getusername();
			 impliciteWait(30);
			 cmpnypge=new CompanyPage(driver);
			 cmpnypge.clickcompany();
			 logger.info("----------user click company-----------");
			 String cmpnyname=cmpnypge.getlastcmpnyname();//Getselecmpnynme(username);//getlastcmpnyname();
			 impliciteWait(30);
			 mstr=new Masterpage(driver);
			 mstr.clicksettingsmenu();
			 impliciteWait(30);
			 pjtpge=new ProjectcreationPage(driver);
			 pjtpge.clicksettingspjt();
			 impliciteWait(30);
			 String pjtnme=pjtpge.getlastprojectname();
			 impliciteWait(30);
			 logger.info("----------Getting project name-----------");
			  rptpge=new ReportDownloadPage(driver);
			 rptpge.GotoFinancialreportPage();
			 impliciteWait(30);
			 int totalexpamnt=rptpge.GetFinancialexpenseamnt(cmpnyname,pjtnme);
			 impliciteWait(30);
			 logger.info("Total expense amount from the financial report  "+totalexpamnt);
			 impliciteWait(30);
			 int totalinvoiceamnt=rptpge.GetFinancialinvoiceamnt(cmpnyname, pjtnme);
			 impliciteWait(30);
			 logger.info("Total invoice amount from the financial report  "+totalinvoiceamnt);
			 impliciteWait(30);
			 int totalreceiptamnt=rptpge.GetFinancialreceiptamnt(cmpnyname,pjtnme);
			 impliciteWait(30);
			 logger.info("Total receipt amount from the financial report  "+totalreceiptamnt);
			 impliciteWait(30);
			 int balanceamounts=rptpge.GetFinancialbalanceamnt(cmpnyname, pjtnme);
			 impliciteWait(30);
			 if(totalinvoiceamnt>totalexpamnt)
			 {
				 int balanceamnt=totalreceiptamnt-totalinvoiceamnt;
				 logger.info("Invoice amount is greater than expense amount, then Balance amount is "+balanceamnt);
				 if(balanceamounts==balanceamnt)
				 {
					 logger.info("financial report balance amount displayed successfully!!"+balanceamnt);
					 Assert.assertTrue(true);
				 }
			 }
			 else
			 {
				 int balanceamount=totalreceiptamnt-totalexpamnt;
				 logger.info("Invoice amount is greater than expense amount, then Balance amount is "+balanceamount);
				 if(balanceamounts==balanceamount)
				 {
					 logger.info("financial report balance amount displayed successfully!!"+balanceamount);
					 Assert.assertTrue(true);
				 }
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
