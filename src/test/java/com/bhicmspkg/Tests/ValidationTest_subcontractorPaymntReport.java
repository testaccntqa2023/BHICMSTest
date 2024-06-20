                  package com.bhicmspkg.Tests;

import java.awt.Robot;
import java.io.IOException;

import org.apache.log4j.Logger;
import org.testng.Assert;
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

public class ValidationTest_subcontractorPaymntReport extends TestBase{
	 CompanyPage cmpnypge;
	 Masterpage mstr;
	 Robot robo;
	 LogoutPage logout;
	 Config con;
	 UserPage userpge;
	 PurchasePage puchpge;
	 JavascriptHelper js;
	  SubcontractorPage subcntr;
	 AlertHelper alert;
	 HomePage hmpge;
	 ProjectcreationPage pjtpge;
	 SubcontractorPage subcntrpge;
	 LabourReportPage lbrpge;
	private static Logger logger=LoggerHelper.getLogger(ValidationTest_subcontractorPaymntReport.class);
	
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
	 public void ValidationofSubcntrPaymntReport() throws InterruptedException
	 {
		 cmpnypge=new CompanyPage(driver);
			String cmpnyname=cmpnypge.Getcompanyname();
			 Thread.sleep(2000);
			 System.out.println("company name "+cmpnyname);
			 Thread.sleep(2000);
			 pjtpge=new ProjectcreationPage(driver);
			 String pjtnme=pjtpge.Getprojectname();
			 Thread.sleep(2000);
			  subcntrpge=new SubcontractorPage(driver);
			 String subcontrname=subcntrpge.Getsubcontractorname1(cmpnyname); 
		 subcntrpge=new SubcontractorPage(driver);
		 subcntrpge.Gotosubcntrquotpge();
		 subcntrpge.Subcontractorquotationfilter(cmpnyname, pjtnme, subcontrname);
		 int quotationamnt=subcntrpge.Getsubcontrquotationamnt1(cmpnyname,pjtnme,subcontrname);
		 logger.info("Quoration amount is "+quotationamnt);
		 subcntrpge.Gotosubcntrpaymentpge();
		 int totalsubcntrpaymntamnt=subcntrpge.Gettotalsubcntrpaymntamnt(cmpnyname, subcontrname, pjtnme);
		 logger.info("Total amount of subcontractor payment amount from the table"+totalsubcntrpaymntamnt);
		 int totalsubcntrpaymntamntnoquot=subcntrpge.Gettotalsubcntrpaymntamntnoquot(cmpnyname, subcontrname, pjtnme);
		 
		 LabourReportPage lbrrptpge=new LabourReportPage(driver);
		 int totallabouramnt=lbrrptpge.Gettotalamountoflabournoquot(cmpnyname, pjtnme,subcontrname);
		 logger.info("Total amount o labour amount from the table without a quotation "+totallabouramnt);
		 int expbalancenoquot=totalsubcntrpaymntamntnoquot-totallabouramnt;
		 logger.info("Expected balance amount of subcontractor payment from the table  without a quotation "+ expbalancenoquot);
		 subcntrpge.Gotosubcntrpaymentrptpge();
		 logger.info("Go to subcontractor payment report page");
		 subcntrpge.Getsubcontractorpaymntfilterreport(subcontrname,cmpnyname,pjtnme);
		 Thread.sleep(2000);
		 logger.info("subcontractor payment filter report");
		 //against a quotation
		 if(quotationamnt>0)
		 {
		 int expbalanceamntrpt=quotationamnt-totalsubcntrpaymntamnt;
		 logger.info("Expected balance amount of subcontractor payment against quotation "+expbalanceamntrpt);
		 //verify this balance is displayed in subcntr paymnt report
		 boolean status=subcntrpge.Getbalanceamntsubcntrpaymntrpt(expbalanceamntrpt);
		 logger.info("Verify the balance amount "+expbalanceamntrpt+"of subcontractor payment against quotation");
		 
		  if(status==true)
		 {
			 logger.info("Balance amount is successfully displayed in the subcontractor payment report");
			 Assert.assertTrue(true);
		 }
		 boolean status1=subcntrpge.Gettotatlamntsubcntrpaymntrpt(totalsubcntrpaymntamnt);
		 if(status1==true)
		 {
			 logger.info("Total amount is successfully displayed in the subcontractor payment report");
			 Assert.assertTrue(true); 
		 }
		 }
		 //without a quotation
		 boolean statusnoquottotal=subcntrpge.Gettotallbramntsubcntrrptnoquot(totalsubcntrpaymntamntnoquot);//ch
		 logger.info("Verify the total amount "+totalsubcntrpaymntamntnoquot+" of the subcontractor payment without quotation is displayed correctly");
		 if(statusnoquottotal==true)
		 {
			 logger.info("Total labour amount "+totalsubcntrpaymntamntnoquot+" without a quotation is displayed correctly in the subcontractor payment report");
			 Assert.assertTrue(true);
		 }
		 else
		 {
			 logger.info("Total labour amount "+totalsubcntrpaymntamntnoquot+" without a quotation is displayed incorrectly in the subcontractor payment report");
			 Assert.assertTrue(false,"Total labour amount "+totalsubcntrpaymntamntnoquot+" without a quotation is displayed incorrectly in the subcontractor payment report");
		 }
		 boolean statusnoquotbalance=subcntrpge.Getbalanceamntsubcntrpaymntnoquotrpt(expbalancenoquot);
		 logger.info("Verify the balance amount "+expbalancenoquot+" of the subcontractor payment without quotation is displayed correctly");
		 if(statusnoquotbalance==true)
		 {
			 logger.info("Balance labour amount "+expbalancenoquot+" without a quotation is displayed correctly in the subcontractor payment report");
			 Assert.assertTrue(true);
		 }
		 else
		 {
			 logger.info("Balance labour amount "+expbalancenoquot+" without a quotation is displayed incorrectly in the subcontractor payment report");
			 Assert.assertTrue(false,"Balance labour amount "+expbalancenoquot+"  without a quotation is displayed incorrectly in the subcontractor payment report");
		 }
	 }
}
