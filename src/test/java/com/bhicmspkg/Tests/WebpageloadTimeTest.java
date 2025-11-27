package com.bhicmspkg.Tests;

import java.awt.Robot;
import java.io.IOException;
import java.text.DecimalFormat;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.bhicmspkg.Config.Config;
import com.bhicmspkg.Helper.GenericHelper;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Pages.CompanyPage;
import com.bhicmspkg.Pages.DailyExpensePage;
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
import com.bhicmspkg.Pages.Sales_QuotationGeneratorPage;
import com.bhicmspkg.Pages.SubcontractorPage;
import com.bhicmspkg.Pages.VendorPage;
import com.bhicmspkg.Pages.WarehousePage;
import com.bhicmspkg.TestBase.TestBase;


public class WebpageloadTimeTest  extends TestBase{
	 Masterpage mstr;
	 DayBookPage daybookpge;
	 HomePage homepage;
	 SalesPage salespge;
	 CompanyPage cmpnypge;
	 PurchasePage puchpge;
	 JavascriptHelper js;
	 VendorPage vndrpage;
	 SubcontractorPage subcntr;
	 ProjectcreationPage pjtpge;
	 WharehouseTest_pmwbwrwd whtst;
	 DailyExpensePage dailyexppge;
	 PurchasePage purchpge;
	 WarehousePage warehoupge;
	 LabourReportPage lbrrptpge;
	 VendorPage vendorpge;
	 SubcontractorPage subcntrpge;
	 Masterpage mstrpge;
	 ReportDownloadPage rptpage;
	 Robot robo;
	Config con;
	LogoutPage logout;
	 PurchaseTest puchtest;
		private static Logger log=LoggerHelper.getLogger(WebpageloadTimeTest.class);
		
@BeforeMethod
		  public void Login() throws InterruptedException, IOException {
	  con=new Config(pr);
			  LoginPage bhilogin=new LoginPage(driver);
			
			  bhilogin.Login(con.Getusername(), con.Getpassword());
			  bhilogin.clickloginbtn();
			 // impliciteWait(40);
			  log.info("--------Login is doing------------");
			  
			 boolean status=bhilogin.verifysuccessfull();
			  	  if(status==true){
					Assert.assertTrue(true);
					//impliciteWait(30);
					log.info("==============login is sucessful=========================");
					
				}
				else{
					//captureScreenshot(screenshotsSubFolderName);
					captureScreen(driver,"loginTest");
					 // Assert.assertTrue(false);
					Assert.assertTrue(false, "==============login is not sucessful=========================");
				}
	 }
@Test(priority=1)
public void CheckLoadTime_HomePage() throws InterruptedException
	 {
	 	homepage=new HomePage(driver);
	 // Record the start time
        long startTime = System.currentTimeMillis();

	 	homepage.clickhomebtn();
	 	 long endTime = System.currentTimeMillis();

	        // Calculate the load time
	        long loadTime = endTime - startTime;
	     // Convert milliseconds to seconds
	        double currentloadtime = loadTime / 1000.0;
	        
	        // Format the time to two decimal places
	        DecimalFormat df = new DecimalFormat("#.00");
	        String formattedTime = df.format(currentloadtime);
	        // Output the load time
	        System.out.println("Home Page load time : " + formattedTime + " milliseconds");
	 	
	 	 	log.info("---------HOME PAGE load time  verified-----------");
	 	
		if(currentloadtime>3)
		{
			log.info("Home Page Took "+loadTime+"  milliseconds to load" );
			Assert.assertTrue(false, "Home Page Took "+loadTime+"  milliseconds to load");
			
		}
		else
		{
			log.info("Home Page Took "+loadTime+"  milliseconds to load");
			Assert.assertTrue(true, "Home Page Took "+loadTime+"  milliseconds to load");
			
		}
	 	
	 }
@Test(priority=2)
public void CheckLoadTime_PurchaseOrder() throws InterruptedException
	 {
		GenericHelper genh=new GenericHelper();
	 	homepage=new HomePage(driver);
	 	PurchasePage purchpge=new PurchasePage(driver);
	 	purchpge.clickpurchasemenu();
	 	long startTime = System.currentTimeMillis();
	 	purchpge.clickpurchaseorders();
	    genh.isDisplayed(purchpge.AddpoByQuantitybtn);
	 	long endTime = System.currentTimeMillis();
        long loadTime = endTime - startTime;
	    double currentloadtime = loadTime / 1000.0;
	    // Format the time to two decimal places
	    DecimalFormat df = new DecimalFormat("#.00");
	    String formattedTime = df.format(currentloadtime);
	    System.out.println("PurchaseOrder Page load time : " + formattedTime + " milliseconds");
	 	log.info("---------PurchaseOrder PAGE load time  verified-----------");
	 	if(currentloadtime>3)
		{
			log.info("PurchaseOrder Page Took "+loadTime+"  milliseconds to load" );
			Assert.assertTrue(false, "PurchaseOrder Page Took "+loadTime+"  milliseconds to load");
			
		}
		else
		{
			log.info("PurchaseOrder Page Took "+loadTime+"  milliseconds to load");
			Assert.assertTrue(true, "PurchaseOrder Page Took "+loadTime+"  milliseconds to load");
			
		}
	 	
	 }
@Test(priority=3)
public void CheckLoadTime_PurchaseBill() throws InterruptedException
	 {
		GenericHelper genh=new GenericHelper();
	 	homepage=new HomePage(driver);
	 	PurchasePage purchpge=new PurchasePage(driver);
	 	purchpge.clickpurchasemenu();
	 	long startTime = System.currentTimeMillis();
	 	purchpge.clickpurchasebill();
	    genh.isDisplayed(purchpge.addbillbtn);
	 	long endTime = System.currentTimeMillis();
        long loadTime = endTime - startTime;
	    double currentloadtime = loadTime / 1000.0;
	    // Format the time to two decimal places
	    DecimalFormat df = new DecimalFormat("#.00");
	    String formattedTime = df.format(currentloadtime);
	    System.out.println("PurchaseBill Page load time : " + formattedTime + " milliseconds");
	 	log.info("---------PurchaseBill PAGE load time  verified-----------");
	 	if(currentloadtime>3)
		{
			log.info("PurchaseBill Page Took "+loadTime+"  milliseconds to load" );
			Assert.assertTrue(false, "PurchaseBill Page Took "+loadTime+"  milliseconds to load");
			
		}
		else
		{
			log.info("PurchaseBill Page Took "+loadTime+"  milliseconds to load");
			Assert.assertTrue(true, "PurchaseBill Page Took "+loadTime+"  milliseconds to load");
			
		}
	 	
	 }
@Test(priority=4)
public void CheckLoadTime_MaterialRequisition() throws InterruptedException
	 {
		GenericHelper genh=new GenericHelper();
	 	homepage=new HomePage(driver);
	 	PurchasePage purchpge=new PurchasePage(driver);
	 	purchpge.clickpurchasemenu();
	 	long startTime = System.currentTimeMillis();
	 	purchpge.clickmaterialrequisition();
	    genh.isDisplayed(purchpge.Addmaterialrequisitionbtn);
	 	long endTime = System.currentTimeMillis();
        long loadTime = endTime - startTime;
	    double currentloadtime = loadTime / 1000.0;
	    // Format the time to two decimal places
	    DecimalFormat df = new DecimalFormat("#.00");
	    String formattedTime = df.format(currentloadtime);
	    System.out.println("MaterialRequisition Page load time : " + formattedTime + " milliseconds");
	 	log.info("---------MaterialRequisition PAGE load time  verified-----------");
	 	if(currentloadtime>3)
		{
			log.info("MaterialRequisition Page Took "+loadTime+"  milliseconds to load" );
			Assert.assertTrue(false, "MaterialRequisition Page Took "+loadTime+"  milliseconds to load");
			
		}
		else
		{
			log.info("MaterialRequisition Page Took "+loadTime+"  milliseconds to load");
			Assert.assertTrue(true, "MaterialRequisition Page Took "+loadTime+"  milliseconds to load");
			
		}
	 	
	 }
@Test(priority=5)
public void CheckLoadTime_Itemestimation() throws InterruptedException
	 {
		GenericHelper genh=new GenericHelper();
	 	homepage=new HomePage(driver);
	 	PurchasePage purchpge=new PurchasePage(driver);
	 	purchpge.clickpurchasemenu();
	 	long startTime = System.currentTimeMillis();
	 	purchpge.clickitemestimation();
	    genh.isDisplayed(purchpge.addestimation);
	 	long endTime = System.currentTimeMillis();
        long loadTime = endTime - startTime;
	    double currentloadtime = loadTime / 1000.0;
	    // Format the time to two decimal places
	    DecimalFormat df = new DecimalFormat("#.00");
	    String formattedTime = df.format(currentloadtime);
	    System.out.println("Itemestimation Page load time : " + formattedTime + " milliseconds");
	 	log.info("---------Itemestimation PAGE load time  verified-----------");
	 	if(currentloadtime>3)
		{
			log.info("Itemestimation Page Took "+loadTime+"  milliseconds to load" );
			Assert.assertTrue(false, "Itemestimation Page Took "+loadTime+"  milliseconds to load");
			
		}
		else
		{
			log.info("Itemestimation Page Took "+loadTime+"  milliseconds to load");
			Assert.assertTrue(true, "Itemestimation Page Took "+loadTime+"  milliseconds to load");
			
		}
	 	
	 }
@Test(priority=6)
public void CheckLoadTime_QuotationGenerationList() throws InterruptedException
	 {
		GenericHelper genh=new GenericHelper();
	 	homepage=new HomePage(driver);
	 	Sales_QuotationGeneratorPage quotgenpge=new Sales_QuotationGeneratorPage(driver);
	 	quotgenpge.clicksalesmenu();
	 	long startTime = System.currentTimeMillis();
	 	quotgenpge.clickquotationgenerator();
	 	
	    genh.isDisplayed(quotgenpge.AddQuotationbtn);
	 	long endTime = System.currentTimeMillis();
        long loadTime = endTime - startTime;
	    double currentloadtime = loadTime / 1000.0;
	    // Format the time to two decimal places
	    DecimalFormat df = new DecimalFormat("#.00");
	    String formattedTime = df.format(currentloadtime);
	    System.out.println("QuotationGeneration Listing Page load time : " + currentloadtime + " seconds");
	 	log.info("---------QuotationGeneration Listing PAGE load time  verified-----------");
	 	if(currentloadtime>3)
		{
			log.info("QuotationGeneration Listing Page Took "+currentloadtime+"  seconds to load" );
			Assert.assertTrue(false, "QuotationGeneration  Listing Page Took "+currentloadtime+"  seconds to load");
			
		}
		else
		{
			log.info("QuotationGeneration Listing Page Took "+currentloadtime+"  seconds to load");
			Assert.assertTrue(true, "QuotationGeneration Listing Page Took "+currentloadtime+"  seconds to load");
			
		}
	 	
	 }
@Test(priority=7)
public void CheckLoadTime_QuotationGeneration_View() throws InterruptedException
	 {
		GenericHelper genh=new GenericHelper();
	 	homepage=new HomePage(driver);
	 	Sales_QuotationGeneratorPage quotgenpge=new Sales_QuotationGeneratorPage(driver);
	 	quotgenpge.clicksalesmenu();
	 	quotgenpge.clickquotationgenerator();
	 	quotgenpge.clicksqgaction();
	 	long startTime = System.currentTimeMillis();
	 	quotgenpge.clickviewoption();
	 	genh.isDisplayed(quotgenpge.headingquotation);
	 	long endTime = System.currentTimeMillis();
	 	double currentloadtime=quotgenpge.LoadTimecalculation(startTime,endTime);
	 	
	    System.out.println(" Load time of Quotation View  Page is: " + currentloadtime + " seconds");
	 	log.info("---------Load time of Quotation View  Page is verified-----------");
	 	if(currentloadtime>3)
		{
			log.info("Load time of Quotation View  Page is"+currentloadtime+"  seconds to load" );
			Assert.assertTrue(false, "Quotation View   Page Took "+currentloadtime+"  seconds to load");
			
		}
		else
		{
			log.info("Quotation View  Page Took "+currentloadtime+"  seconds to load");
			Assert.assertTrue(true, "Quotation View  Page Took "+currentloadtime+"  seconds to load");
			
		}
	 	
	 }
@Test(priority=8)
public void CheckLoadTime_QuotationGeneration_Edit() throws InterruptedException
	 {
		GenericHelper genh=new GenericHelper();
	 	homepage=new HomePage(driver);
	 	Sales_QuotationGeneratorPage quotgenpge=new Sales_QuotationGeneratorPage(driver);
	 	quotgenpge.clicksalesmenu();
	 	quotgenpge.clickquotationgenerator();
	 	quotgenpge.clicksqgaction();
	 	long startTime = System.currentTimeMillis();
	 	quotgenpge.clickeditoption();
	 	genh.isDisplayed(quotgenpge.quotationdetails);
	 	long endTime = System.currentTimeMillis();
	 	double currentloadtime=quotgenpge.LoadTimecalculation(startTime,endTime);
	    System.out.println(" Load time of Quotation Edit  Page is: " + currentloadtime + " seconds");
	 	log.info("---------Load time of Quotation Edit  Page is verified-----------");
	 	if(currentloadtime>4)
		{
			log.info("Load time of Quotation Edit  Page is"+currentloadtime+"  seconds to load" );
			Assert.assertTrue(false, "Quotation Edit   Page Took "+currentloadtime+"  seconds to load");
			
		}
		else
		{
			log.info("Quotation Edit  Page Took "+currentloadtime+"  seconds to load");
			Assert.assertTrue(true, "Quotation Edit  Page Took "+currentloadtime+"  seconds to load");
			
		}
	 	
	 }

@Test(priority=9)
public void CheckLoadTime_DayBook() throws InterruptedException
	 {
		GenericHelper genh=new GenericHelper();
	 	homepage=new HomePage(driver);
	 	DayBookPage daybookpge=new DayBookPage(driver);
	 	daybookpge.clickdaybook();
	 	long startTime = System.currentTimeMillis();
	 	genh.isDisplayed(daybookpge.dbaddbtn);
	 	long endTime = System.currentTimeMillis();
	 	double currentloadtime=daybookpge.LoadTimecalculation(startTime,endTime);
	    System.out.println(" Load time of Daybook  Page is: " + currentloadtime + " seconds");
	 	log.info("---------Load time of Daybook   Page is verified-----------");
	 	if(currentloadtime>4)
		{
			log.info("Load time of Daybook  Page is"+currentloadtime+"  seconds to load" );
			Assert.assertTrue(false, "Daybook  Page Took "+currentloadtime+"  seconds to load");
			
		}
		else
		{
			log.info("Daybook  Page Took "+currentloadtime+"  seconds to load");
			Assert.assertTrue(true, "Daybook  Page Took "+currentloadtime+"  seconds to load");
			
		}
	 	
	 }

@Test(priority=10)
public void CheckLoadTime_WarehouseReceipt() throws InterruptedException
	 {
		GenericHelper genh=new GenericHelper();
	 	homepage=new HomePage(driver);
	 	WarehousePage warehousepge=new WarehousePage(driver);
	 	warehousepge.clickwarehousemenu();
	 	warehousepge.clickwhreceipt();
	 	long startTime = System.currentTimeMillis();
	 	genh.isDisplayed(warehousepge.addreceiptbtn);
	 	long endTime = System.currentTimeMillis();
	 	double currentloadtime=warehousepge.LoadTimecalculation(startTime,endTime);
	    System.out.println(" Load time of Warehouse Receipt Page is: " + currentloadtime + " seconds");
	 	log.info("---------Load time of Warehouse Receipt Page is verified-----------");
	 	if(currentloadtime>4)
		{
			log.info("Load time of Warehouse Receipt Page is"+currentloadtime+"  seconds to load" );
			Assert.assertTrue(false, "Warehouse Receipt Page Took "+currentloadtime+"  seconds to load");
			
		}
		else
		{
			log.info("Warehouse Receipt Page Took "+currentloadtime+"  seconds to load");
			Assert.assertTrue(true, "Warehouse Receipt  Page Took "+currentloadtime+"  seconds to load");
			
		}
	 	
	 }
@Test(priority=11)
public void CheckLoadTime_WarehouseDespatch() throws InterruptedException
{
	GenericHelper genh=new GenericHelper();
	homepage=new HomePage(driver);
	WarehousePage warehousepge=new WarehousePage(driver);
	warehousepge.clickwarehousemenu();
	warehousepge.Clickwarehousedespatch();
	long startTime = System.currentTimeMillis();
	genh.isDisplayed(warehousepge.adddespatchbtn);
	long endTime = System.currentTimeMillis();
	double currentloadtime=warehousepge.LoadTimecalculation(startTime,endTime);
   System.out.println(" Load time of Warehouse Despatch Page is: " + currentloadtime + " seconds");
	log.info("---------Load time of Warehouse Despatch Page is verified-----------");
	if(currentloadtime>4)
	{
		log.info("Load time of Warehouse Despatch Page is"+currentloadtime+"  seconds to load" );
		Assert.assertTrue(false, "Warehouse Despatch Page Took "+currentloadtime+"  seconds to load");
		
	}
	else
	{
		log.info("Warehouse Despatch Page Took "+currentloadtime+"  seconds to load");
		Assert.assertTrue(true, "Warehouse Despatch  Page Took "+currentloadtime+"  seconds to load");
		
	}
	
}
@Test(priority=12,description = "Load Time of subcontractor Quotation")
public void CheckLoadTime_SubcontractorQuotation() throws InterruptedException
{
	GenericHelper genh=new GenericHelper();
	homepage=new HomePage(driver);
	SubcontractorPage subcntrpge=new SubcontractorPage(driver);
	subcntrpge.clicksubcntrmenu();
	subcntrpge.clicksubcontractorquotation();
	long startTime = System.currentTimeMillis();
	genh.isDisplayed(subcntrpge.addquotationbtn);
	long endTime = System.currentTimeMillis();
	double currentloadtime=subcntrpge.LoadTimecalculation(startTime,endTime);
   System.out.println(" Load time of SubcontractorQuotation Page is: " + currentloadtime + " seconds");
	log.info("---------Load time of SubcontractorQuotation Page is verified-----------");
	if(currentloadtime>4)
	{
		log.info("Load time of SubcontractorQuotation Page is"+currentloadtime+"  seconds to load" );
		Assert.assertTrue(false, "SubcontractorQuotation Page Took "+currentloadtime+"  seconds to load");
		
	}
	else
	{
		log.info("SubcontractorQuotation Page Took "+currentloadtime+"  seconds to load");
		Assert.assertTrue(true, "SubcontractorQuotation Page Took "+currentloadtime+"  seconds to load");
		
	}
	
}

@AfterMethod
public void Logout(ITestResult result) throws InterruptedException
{
	 
	   logout=new LogoutPage(driver);
	  logout.clickusericon();
	  logout.clickLogout();
	  //impliciteWait(30);
}
}
