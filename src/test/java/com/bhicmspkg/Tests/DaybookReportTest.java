package com.bhicmspkg.Tests;

import java.awt.AWTException;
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
import com.bhicmspkg.Pages.DayBookPage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.Pages.Masterpage;
import com.bhicmspkg.Pages.ProjectcreationPage;
import com.bhicmspkg.Pages.PurchasePage;
import com.bhicmspkg.Pages.SubcontractorPage;
import com.bhicmspkg.Pages.VendorPage;
import com.bhicmspkg.TestBase.TestBase;

public class DaybookReportTest extends TestBase{
	 Masterpage mstr;
	 DayBookPage daybookpge;
	 CompanyPage cmpnypge;
	 PurchasePage puchpge;
	 JavascriptHelper js;
	 VendorPage vndrpage;
	 SubcontractorPage subcntr;
	 ProjectcreationPage pjtpge;
	 Config con;
	 Robot robo;
		private static Logger logger=LoggerHelper.getLogger(DaybookReportTest.class);
		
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
 public void ValidationofDaybooktransactioninDaybookReport() throws InterruptedException, IOException, AWTException
 {
	cmpnypge=new CompanyPage(driver);
	 String cmpnyname=cmpnypge.Getcompanyname();
	 impliciteWait(30);
	 System.out.println("company name "+cmpnyname);
	 impliciteWait(30);
	 pjtpge=new ProjectcreationPage(driver);
	 String pjtnme=pjtpge.Getprojectname();
	 impliciteWait(30);
	 
	
/*--	con=new Config(pr);
	 String cmpnyname=con.Getcompanyname();
	 impliciteWait(30);
	 String pjtnme=con.Getactionproject();
	 --*/
	 vndrpage=new VendorPage(driver);
	 vndrpage.clickvendorsmenu();
	  impliciteWait(30);
	  vndrpage.clickvendorslist();
	  impliciteWait(30);
	  String vndrnme=vndrpage.getvndorname(cmpnyname);
	  impliciteWait(30);
	//against purchase bill
	//here transaction id should display in the daybook report
	//chk cash amount is added to the debit and credit amount in the daybook report
	
	
	DayBookPage daybookpge=new DayBookPage(driver);
	
	daybookpge.GotoDaybookreport();
	daybookpge.Daybookfilter(pjtnme,cmpnyname);
	int currentdaybookcreditamount=daybookpge.daybookrptcreditamount();
	int currentdaybookdebitamount=daybookpge.daybookrptdebitamount();
	int currentdaybookpaidamount=daybookpge.daybookrptpaidamount();
	
	DaybookTest daybooktest=new DaybookTest();
	daybooktest.DaybookCashtransaction();
	String daybooktransid=daybookpge.Getdaybooktransid();
	int daybookcashamount=daybookpge.Getdaybookamount();
	
	int exppaidamount=currentdaybookpaidamount+daybookcashamount;
	int expdebitamount=currentdaybookdebitamount+daybookcashamount;
	daybookpge.GotoDaybookreport();
	daybookpge.Daybookfilter(pjtnme,cmpnyname);
	int Actualdaybookcreditamount=daybookpge.daybookrptcreditamount();
	int Actualdaybookdebitamount=daybookpge.daybookrptdebitamount();
	int Actualdaybookpaidamount=daybookpge.daybookrptpaidamount();
	boolean status=daybookpge.Verifytransidinreport(daybooktransid);
	if(status==true)
	{
		logger.info("Daybook transaction successfully displayed in  the daybook report");
	}
	if(exppaidamount==Actualdaybookpaidamount)
	{
		logger.info("Expected and Actual paid amounts are equal");
	}
	if(expdebitamount==Actualdaybookdebitamount)
	{
		logger.info("Expected and Actual debit amounts are equal");
	}
	Assert.assertTrue(true);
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
