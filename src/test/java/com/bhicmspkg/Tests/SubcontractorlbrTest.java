package com.bhicmspkg.Tests;

import java.awt.Robot;
import java.io.IOException;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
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
import com.helger.commons.state.EContinue;

public class SubcontractorlbrTest extends TestBase{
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
	 
	private static Logger logger=LoggerHelper.getLogger(SubcontractorlbrTest.class);
	
	 @BeforeMethod
	  public void Login() throws InterruptedException, IOException {
		  LoginPage bhilogin=new LoginPage(driver);
		  Config con=new Config(pr);
		  bhilogin.Login(con.Getusername(), con.Getpassword());
		  bhilogin.clickloginbtn();
		  impliciteWait(30);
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
	 public void SubcontractorlbrCashpaymnt() throws InterruptedException
	 {
	/*	SubcontractorTest subcntrtest=new SubcontractorTest();
		subcntrtest.SubcontractorCreation();
		impliciteWait(30);*/
		
	 LabourReportTest lbrtest=new LabourReportTest();
		lbrtest.LabourreportCreate();
		impliciteWait(30);
		 Addsubcontrpaymententries();
		 impliciteWait(30);
		 js=new JavascriptHelper(driver);
		 js.scrollDownByPixel();
		 impliciteWait(30);
		 subcntr.selsubcntrpaymnttypecash("Cash");
		 subcntr.typesubcntrpaymntdescr();
		 impliciteWait(30);
		 logger.info("----type subcontractor payment description-------");
		 subcntr.clicksubcntrpaymntaddbtn();
		 impliciteWait(30);
		 logger.info("----click subcontractor cash payment add button-------");
		 logger.info("-----subcntractor cash payment created successfully!!!--------");
		 js=new JavascriptHelper(driver);
		 js.scrollDownVertically();
		 impliciteWait(30);
		 try {
			 WebElement elem=driver.findElement(By.xpath("//table//tbody//tr[1]//td[14]//button[text()='Approve']"));
			 String apprbtn=elem.getText();
			 if(apprbtn.equals("Approve"))
			 {
				 elem.click();
				 impliciteWait(30);
				 AlertHelper alert=new AlertHelper(driver);
				 alert.AcceptAlertIfPresent();
				 impliciteWait(30);
			 }
		 }
			 catch(Exception ex)
			 {
				 logger.info("no approval need...");
			 }
	
		//SubcontractorTest subcntrtest=new SubcontractorTest();
		//subcntrtest.SubcontractorQuotationapprove();
		impliciteWait(30);
	 }
	 
	 @Test
	 public void SubcontractorlbrChequepaymnt() throws InterruptedException
	 {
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
		 mstr.clickbankname();
		 impliciteWait(30);
		 String bankname=mstr.getbankname(cmpnyname);
		 impliciteWait(30); 
		 Addsubcontrpaymententries();
		 impliciteWait(30);
		 js=new JavascriptHelper(driver);
		 js.scrollDownByPixel();
		 impliciteWait(30);
		 subcntr.selsubcntrpaymnttypecash("Cheque/Online Payment");
		 impliciteWait(30);
		 subcntr.selsubcntrpaymntbnknme(bankname);
		 impliciteWait(30);
		 subcntr.typesubcntrchqno();
		 impliciteWait(30);
		 subcntr.typesubcntrpaymntdescr();
		 impliciteWait(30);
		 logger.info("----type subcontractor payment description-------");
		 subcntr.clicksubcntrpaymntaddbtn();
		 impliciteWait(30);
		 logger.info("----click subcontractor cheque payment add button-------");
		 logger.info("-----subcntractor cheque payment created successfully!!!--------");
		 js=new JavascriptHelper(driver);
		 js.scrollDownVertically();
		 impliciteWait(30);
		 try {
			 WebElement elem=driver.findElement(By.xpath("//table//tbody//tr[1]//td[14]//button[text()='Approve']"));
			 String apprbtn=elem.getText();
			 if(apprbtn.equals("Approve"))
			 {
				 elem.click();
				 impliciteWait(30);
				 AlertHelper alert=new AlertHelper(driver);
				 alert.AcceptAlertIfPresent();
				 impliciteWait(30);
				 
			 }
		 }
			 catch(Exception ex)
			 {
				 logger.info("no approval need...");
			 }
	
		//SubcontractorTest subcntrtest=new SubcontractorTest();
		//subcntrtest.SubcontractorQuotationapprove();
		impliciteWait(30);
		String chqno=subcntr.Getchqno(cmpnyname);
		impliciteWait(30);
		HomePage hmpge=new HomePage(driver);
		hmpge.clickhomebtn();
		impliciteWait(30);
		hmpge.clickpendingreconciiation();
		hmpge.switchWindow();
		impliciteWait(30);
		hmpge.typeadddate(chqno);
		impliciteWait(30);
		js=new JavascriptHelper(driver);
		js.scrollDownByPixel();
		impliciteWait(30);
		hmpge.clicksavebutton();
		impliciteWait(30);
	 }
	
	 @Test
	 public void SubcontractorlbrCreditpaymnt() throws InterruptedException
	 {
		 mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 logger.info("----------user click settings-----------");
		 cmpnypge=new CompanyPage(driver);
		 cmpnypge.clickcompany();
		 logger.info("----------user click company-----------");
		 String cmpnyname=cmpnypge.getlastcmpnyname();
		 impliciteWait(30);
		/* mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 impliciteWait(30);
		 mstr.clickbankname();
		 impliciteWait(30);
		 String bankname=mstr.getbankname(cmpnyname);
		 impliciteWait(30); */
		 
	 Addsubcontrpaymententries();
		 impliciteWait(30);
		 js=new JavascriptHelper(driver);
		 js.scrollDownByPixel();
		 impliciteWait(30);
		 subcntr.selsubcntrpaymnttypecash("Credit");
		 impliciteWait(30);
		 subcntr.typesubcntrpaymntdescr();
		 impliciteWait(30);
		 logger.info("----type subcontractor payment description-------");
		 subcntr.clicksubcntrpaymntaddbtn();
		 impliciteWait(30);
		 logger.info("----click subcontractor cash payment add button-------");
		 logger.info("-----subcntractor credit payment created successfully!!!--------");
		 js=new JavascriptHelper(driver);
		 js.scrollDownVertically();
		 impliciteWait(30);
		 try {
			 WebElement elem=driver.findElement(By.xpath("//table//tbody//tr[1]//td[14]//button[text()='Approve']"));
			 String apprbtn=elem.getText();
			 if(apprbtn.equals("Approve"))
			 {
				 elem.click();
				 impliciteWait(30);
				 AlertHelper alert=new AlertHelper(driver);
				 alert.AcceptAlertIfPresent();
				 impliciteWait(30);
				 
			 }
		 }
			 catch(Exception ex)
			 {
				 logger.info("no approval need...");
			 }
	
		impliciteWait(30);
		
	 }

	 public void Addsubcontrpaymententries() throws InterruptedException
	 {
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
		// pjtpge.clicksettingspjt();
		 impliciteWait(30);
		 String pjtnme=pjtpge.getlastprojectname();
		 impliciteWait(30);
		 LabourReportPage lbrpge=new LabourReportPage(driver);
		 int lbramnt=lbrpge.Getlabouramount();
		 impliciteWait(30);
		 logger.info("Getting labour amount from labour entry table "+lbramnt);
		 subcntr=new SubcontractorPage(driver);
		 subcntr.clicksubcntrmenu();
		 impliciteWait(30);
		 logger.info("-----click subcontractor menu------");
		 subcntr.clicksubcntrlst();
		  impliciteWait(30);
		 String newsubcntrnme=subcntr.Getsubcontractorname1(cmpnyname);
		 impliciteWait(30);
		 subcntr.clicksubcntrmenu();
		 impliciteWait(30);
		 subcntr.clicksubcntrpaymnt();
		 impliciteWait(30);
		 logger.info("----click subcontractor payments-------");
		 subcntr.clickaddentries();
		 impliciteWait(30);
		 logger.info("----click add entries-------");
		 subcntr.selsubcntrpaycmpny(cmpnyname);
		 impliciteWait(30);
		 logger.info("----select company name-------");
		
		// subcntr.selsubcntrpaymntnmeindx();
		// impliciteWait(30);
		// subcntr.selsubcntrpaymntnme(newsubcntrnme);
		 impliciteWait(30);
		 subcntr.selsubcntrquotstatus("No");
		 impliciteWait(30);
		 subcntr.selsubcntrpaymntnme(newsubcntrnme);
		 impliciteWait(30);
		 logger.info("----select subcontractor name-------");
		 subcntr.selsubcntrpaymntpjt(pjtnme);
		 impliciteWait(30);
		 subcntr.typesubcntrpaymntlbramnt(lbramnt); 
		impliciteWait(30);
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
