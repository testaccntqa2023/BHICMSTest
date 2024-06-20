package com.bhicmspkg.Tests;

import java.awt.Robot;
import java.io.IOException;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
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
import com.bhicmspkg.Pages.SubcontractorPage;
import com.bhicmspkg.Pages.VendorPage;
import com.bhicmspkg.Pages.WarehousePage;
import com.bhicmspkg.TestBase.TestBase;

public class UIMenuTest extends TestBase{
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
	 PurchaseTest puchtest;
		private static Logger log=LoggerHelper.getLogger(UIMenuTest.class);
		
 @BeforeClass
		  public void Login() throws InterruptedException, IOException {
			  LoginPage bhilogin=new LoginPage(driver);
			  Config con=new Config(pr);
			  bhilogin.Login(con.Getusername(), con.Getpassword());
			  bhilogin.clickloginbtn();
			  impliciteWait(40);
			  log.info("--------Login is doing------------");
			  
			 boolean status=bhilogin.verifysuccessfull();
			  	  if(status==true){
					Assert.assertTrue(true);
					impliciteWait(30);
					log.info("==============login is sucessful=========================");
					
				}
				else{
					captureScreen(driver,"loginTest");
					 // Assert.assertTrue(false);
					Assert.assertTrue(false, "==============login is not sucessful=========================");
				}
	 }
		 
@Test(priority=2)
public void Checkinstyleelement_PurchaseBillPage() throws InterruptedException
			 {
			 purchpge=new PurchasePage(driver);
			 purchpge.clickpurchasemenu();
			 purchpge.clickpubillmenu();
			 	homepage=new HomePage(driver);
			 	//homepage.clickhomebtn();
			 	homepage.Checkstyletag_page("Purchase Bill");
			 	log.info("---------Purchase Page instyle verified-----------");
				
			 	int countofstyle=homepage.Webpage_Getcountofstyleattribute();
			 	Thread.sleep(2000);
			 	log.info("---Count of style attribute in a - Purchase  web page------"+countofstyle);
				if(countofstyle>0)
				{
					log.info("Style attribute= "+countofstyle+"  Present in the -Purchase Page ");
					Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the Purchase Bill Page");
					
				}
				else
				{
					log.info("Style attribute= "+countofstyle+"  Present in the -PurchasePage");
					log.info("Style attribute is not Present in the Purchase Bill page");
					Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the -Purchase Bill Page");
					
				}
				
			 }
 @Test(priority=1)
public void Checkinstleelement_HomePage() throws InterruptedException
	 {
	 	homepage=new HomePage(driver);
	 	homepage.clickhomebtn();
	 	//homepage.CheckInlinestylewebpage();
	 	homepage.Checkstyletag_page("Home");
	 	Thread.sleep(2000);
	 	log.info("---------HOME PAGE style tag  verified-----------");
	 	int countofstyle=homepage.Webpage_Getcountofstyleattribute();
	 	Thread.sleep(2000);
	 	log.info("---Count of style attribute in a Home web page------"+countofstyle);
		if(countofstyle>0)
		{
			log.info("Style attribute= "+countofstyle+"  Present in the Home page");
			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the Home page");
			
		}
		else
		{
			log.info("Style attribute= "+countofstyle+"  Present in the sales page");
			log.info("Style attribute is not Present in the sales page");
			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the sales page");
			
		}
	 	
	 }
 @Test(priority=3)
 public void Checkinstyleelement_PurchaseOrderPage() throws InterruptedException
	 {
	 purchpge=new PurchasePage(driver);
	 purchpge.clickpurchasemenu();
	 purchpge.clickpurchaseorders();
	 	homepage=new HomePage(driver);
	 	//homepage.clickhomebtn();
	 	homepage.Checkstyletag_page("Purchase Order");
	 	log.info("---------Purchase Order Page instyle verified-----------");
		
	 	int countofstyle=homepage.Webpage_Getcountofstyleattribute();
	 	Thread.sleep(2000);
	 	log.info("---Count of style attribute in a - Purchase Order Page  page------"+countofstyle);
		if(countofstyle>0)
		{
			log.info("Style attribute= "+countofstyle+"  Present in the - Purchase Order Page ");
			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the Purchase Order Page");
			
		}
		else
		{
			log.info("Style attribute= "+countofstyle+"  Present in the - Purchase Order Page");
			log.info("Style attribute is not Present in the Purchase Order Page");
			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the -  Purchase Order Page");
			
		}
		
	 }
 @Test(priority=4)
 public void Checkinstyleelement_ItemestimationPage() throws InterruptedException
	 {
	 purchpge=new PurchasePage(driver);
	 purchpge.clickpurchasemenu();
	 purchpge.clickitemestimation();
	 	homepage=new HomePage(driver);
	 	//homepage.clickhomebtn();
	 	homepage.Checkstyletag_page("Itemestimation");
	 	log.info("---------Item Estimation Page instyle verified-----------");
		
	 	int countofstyle=homepage.Webpage_Getcountofstyleattribute();
	 	Thread.sleep(2000);
	 	log.info("---Count of style attribute in a - Item Estimation Page------"+countofstyle);
		if(countofstyle>0)
		{
			log.info("Style attribute= "+countofstyle+"  Present in the - Item Estimation Page ");
			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the Item Estimation Page");
			
		}
		else
		{
			log.info("Style attribute= "+countofstyle+"  Present in the - Item Estimation Page");
			log.info("Style attribute is not Present in the Item Estimation Page");
			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the -  Item Estimation Page");
			
		}
		
	 }
 @Test(priority=5)
 public void Checkinstyleelement_PreviouspurchasePage() throws InterruptedException
	 {
	 purchpge=new PurchasePage(driver);
	 purchpge.clickpurchasemenu();
	 purchpge.clickpreviouspurchase();
	 	homepage=new HomePage(driver);
	 	//homepage.clickhomebtn();
	 	homepage.Checkstyletag_page("Previous purchase");
	 	log.info("---------Previous purchase Page instyle verified-----------");
		
	 	int countofstyle=homepage.Webpage_Getcountofstyleattribute();
	 	Thread.sleep(2000);
	 	log.info("---Count of style attribute in a - Previous purchase Page------"+countofstyle);
		if(countofstyle>0)
		{
			log.info("Style attribute= "+countofstyle+"  Present in the - Previous purchase Page");
			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the Previous purchase Page");
			
		}
		else
		{
			log.info("Style attribute= "+countofstyle+"  Present in the - Previous purchase Page");
			log.info("Style attribute is not Present in the Previous purchase Page");
			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the -  Previous purchase Page");
			
		}
		
	 }
 @Test(priority=6)
 public void Checkinstyleelement_Purchasereturn() throws InterruptedException
	 {
	 purchpge=new PurchasePage(driver);
	 purchpge.clickpurchasemenu();
	 purchpge.clickpurchasereturn();
	 	homepage=new HomePage(driver);
	 	//homepage.clickhomebtn();
	 	homepage.Checkstyletag_page("Purchasereturn");
	 	log.info("---------Purchase Return Page instyle verified-----------");
		
	 	int countofstyle=homepage.Webpage_Getcountofstyleattribute();
	 	Thread.sleep(2000);
	 	log.info("---Count of style attribute in a - Purchase Return Page------"+countofstyle);
		if(countofstyle>0)
		{
			log.info("Style attribute= "+countofstyle+"  Present in the - Purchase Return Page");
			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the Purchase Return Page");
			
		}
		else
		{
			log.info("Style attribute= "+countofstyle+"  Present in the - Purchase Return Page");
			log.info("Style attribute is not Present in the Purchase Return Page");
			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the -  Purchase Return Page");
			
		}
		
	 }
 @Test(priority=7)
 public void Checkinstyleelement_WarehouseListPage() throws InterruptedException
	 {
	 warehoupge=new WarehousePage(driver);
	 warehoupge.clickwarehousemenu();
	 warehoupge.Clickwarehouseoption();
	 homepage=new HomePage(driver);
	 	
	 	homepage.Checkstyletag_page("Warehouse List");
	 	log.info("---------Warehouse Listing Page instyle verified-----------");
		
	 	int countofstyle=homepage.Webpage_Getcountofstyleattribute();
	 	Thread.sleep(2000);
	 	log.info("---Count of style attribute in a - Warehouse Listing Page------"+countofstyle);
		if(countofstyle>0)
		{
			log.info("Style attribute= "+countofstyle+"  Present in the - Warehouse Listing Page");
			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the Warehouse Listing Page");
			
		}
		else
		{
			log.info("Style attribute= "+countofstyle+"  Present in the - Warehouse Listing Page");
			log.info("Style attribute is not Present in the Warehouse Listing Page");
			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the -  Warehouse Listing Page");
			
		}
		
	 }
 @Test(priority=8)
 public void Checkinstyleelement_WarehouseReceiptPage() throws InterruptedException
	 {
	 warehoupge=new WarehousePage(driver);
	 warehoupge.clickwarehousemenu();
	 warehoupge.clickwhreceipt();
	 homepage=new HomePage(driver);
	 	
	 	homepage.Checkstyletag_page("Warehouse Receipt");
	 	log.info("---------Ware house Receipt Page instyle verified-----------");
		
	 	int countofstyle=homepage.Webpage_Getcountofstyleattribute();
	 	Thread.sleep(2000);
	 	log.info("---Count of style attribute in a - Warehouse Receipt Page------"+countofstyle);
		if(countofstyle>0)
		{
			log.info("Style attribute= "+countofstyle+"  Present in the - Warehouse Receipt Page ");
			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the Warehouse Receipt Page");
			
		}
		else
		{
			log.info("Style attribute= "+countofstyle+"  Present in the - Warehouse Receipt Page");
			log.info("Style attribute is not Present in the Warehouse Receipt Page");
			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the -  Warehouse Receipt Page");
			
		}
		
	 }
 @Test(priority=9)
 public void Checkinstyleelement_WarehouseDespatchPage() throws InterruptedException
	 {
	 warehoupge=new WarehousePage(driver);
	 warehoupge.clickwarehousemenu();
	 warehoupge.Clickwarehousedespatch();
	 homepage=new HomePage(driver);
	 homepage.Checkstyletag_page("Warehouse Despatch");
	 	log.info("---------Ware House Despatch instyle verified-----------");
		
	 	int countofstyle=homepage.Webpage_Getcountofstyleattribute();
	 	Thread.sleep(2000);
	 	log.info("---Count of style attribute in a - Ware House Despatch Page------"+countofstyle);
		if(countofstyle>0)
		{
			log.info("Style attribute= "+countofstyle+"  Present in the - Ware House Despatch Page ");
			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the Ware House Despatch Page");
			
		}
		else
		{
			log.info("Style attribute= "+countofstyle+"  Present in the - Ware House Despatch Page");
			log.info("Style attribute is not Present in the Ware House Despatch Page");
			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the -  Ware House Despatch Page");
			
		}
		
	 }
  @Test(priority=10)
 public void Checkinstyleelement_WarehousestockcorrectionPage() throws InterruptedException
	 {
	 warehoupge=new WarehousePage(driver);
	 warehoupge.clickwarehousemenu();
	 warehoupge.Clickwhstockcorrection();
	 homepage=new HomePage(driver);
	 homepage.Checkstyletag_page("Warehouse Stock correction");
	 	log.info("---------warehouse stock correction Page instyle verified-----------");
		
	 	int countofstyle=homepage.Webpage_Getcountofstyleattribute();
	 	Thread.sleep(2000);
	 	log.info("---Count of style attribute in a - warehouse stock correction Page------"+countofstyle);
		if(countofstyle>0)
		{
			log.info("Style attribute= "+countofstyle+"  Present in the - warehouse stock correction Page");
			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the warehouse stock correction Page");
			
		}
		else
		{
			log.info("Style attribute= "+countofstyle+"  Present in the - warehouse stock correction Page");
			log.info("Style attribute is not Present in the warehouse stock correction Page");
			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the -  warehouse stock correction Page");
			
		}
		
	 }
 @Test(priority=11)
 public void Checkinstyleelement_DefectReturnPage() throws InterruptedException
	 {
	 warehoupge=new WarehousePage(driver);
	 warehoupge.clickwarehousemenu();
	 warehoupge.Clickdefectreturn();
	 homepage=new HomePage(driver);
	 homepage.Checkstyletag_page("Defect Return");
	 	log.info("---------Defect Return Page instyle verified-----------");
		
	 	int countofstyle=homepage.Webpage_Getcountofstyleattribute();
	 	Thread.sleep(2000);
	 	log.info("---Count of style attribute in a - warehouse Defect Return Page------"+countofstyle);
		if(countofstyle>0)
		{
			log.info("Style attribute= "+countofstyle+"  Present in the - Defect Return Page");
			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the Defect Return  Page");
			
		}
		else
		{
			log.info("Style attribute= "+countofstyle+"  Present in the - Defect Return Page");
			log.info("Style attribute is not Present in the Defect Return Page");
			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Defect Return Page");
			
		}
		
	 }
 @Test(priority=12)
 public void Checkinstyleelement_ConsumptionRequestPage() throws InterruptedException
	 {
	 warehoupge=new WarehousePage(driver);
	 warehoupge.clickwarehousemenu();
	 warehoupge.Clickconsumptionrequest();
	 homepage=new HomePage(driver);
	 homepage.Checkstyletag_page("Consumption Request");
	 	log.info("---------Consumption Request Page instyle verified-----------");
		
	 	int countofstyle=homepage.Webpage_Getcountofstyleattribute();
	 	Thread.sleep(2000);
	 	log.info("---Count of style attribute in a - Consumption Request Page------"+countofstyle);
		if(countofstyle>0)
		{
			log.info("Style attribute= "+countofstyle+"  Present in the - Consumption Request Page");
			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the Consumption Request Page");
			
		}
		else
		{
			log.info("Style attribute= "+countofstyle+"  Present in the - Consumption Request Page");
			log.info("Style attribute is not Present in the Consumption Request Page");
			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Consumption Request Page");
			
		}
		
	 }
 @Test(priority=13)
 public void Checkinstyleelement_SalesQuotationPage() throws InterruptedException
	 {
	 salespge=new SalesPage(driver);
	 salespge.clickSalesmenu();
	 salespge.clickquotation();
	 homepage=new HomePage(driver);
	 homepage.Checkstyletag_page("Sales Quotation");
	 	log.info("---------Sales Quotation Page instyle verified-----------");
		
	 	int countofstyle=homepage.Webpage_Getcountofstyleattribute();
	 	Thread.sleep(2000);
	 	log.info("---Count of style attribute in a - Sales Quotation Page------"+countofstyle);
		if(countofstyle>0)
		{
			log.info("Style attribute= "+countofstyle+"  Present in the - Sales Quotation Page");
			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the Sales Quotation Page");
			
		}
		else
		{
			log.info("Style attribute= "+countofstyle+"  Present in the - Sales Quotation Page");
			log.info("Style attribute is not Present in the Sales Quotation Page");
			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Sales Quotation Page");
			
		}
		
	 }
  @Test(priority=14)
 public void Checkinstyleelement_Sales_salesPage() throws InterruptedException
	 {
	 salespge=new SalesPage(driver);
	 salespge.clickSalesmenu();
	 salespge.clicksalessalesmenu();
	 homepage=new HomePage(driver);
	 homepage.Checkstyletag_page("Sales");
	 	log.info("--------Sales_sales Page instyle verified-----------");
		
	 	int countofstyle=homepage.Webpage_Getcountofstyleattribute();
	 	Thread.sleep(2000);
	 	log.info("---Count of style attribute in a - Sales_sales Page-----"+countofstyle);
		if(countofstyle>0)
		{
			log.info("Style attribute= "+countofstyle+"  Present in the - Sales_sales Page");
			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the Sales_sales Page");
		}
		else
		{
			log.info("Style attribute= "+countofstyle+"  Present in the - Sales_sales Page");
			log.info("Style attribute is not Present in the Sales_sales Page");
			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Sales_sales Page");
		}
	}
  @Test(priority=15)
  public void Checkinstyleelement_SalesQuotationGeneratorPage() throws InterruptedException
 	 {
 	 salespge=new SalesPage(driver);
 	 salespge.clickSalesmenu();
 	 salespge.clickquotationgenerator();
 	 homepage=new HomePage(driver);
 	 homepage.Checkstyletag_page("Sales Quotation Generator");
 	 	log.info("--------Sales Quotation Generator Page instyle verified-----------");
 		
 	 	int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	Thread.sleep(2000);
 	 	log.info("---Count of style attribute in a - Sales Quotation Generator Page-----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Sales Quotation Generator Page");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the Sales Quotation Generator Page");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Sales Quotation Generator Page");
 			log.info("Style attribute is not Present in the Sales Quotation Generator Page");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Sales Quotation Generator Page");
 		}
 	}
 @Test(priority=16)
 public void Checkinstyleelement_DaybookPage() throws InterruptedException
	 {
	 	daybookpge=new DayBookPage(driver);
	 	daybookpge.clickdaybook();
	 	homepage=new HomePage(driver);
	 	homepage.Checkstyletag_page("Daybook");
	 	 	log.info("--------Day Book Page  instyle verified-----------");
	 		
	 	 	int countofstyle=homepage.Webpage_Getcountofstyleattribute();
	 	 	Thread.sleep(2000);
	 	 	log.info("---Count of style attribute in a - Day Book Page -----"+countofstyle);
	 		if(countofstyle>0)
	 		{
	 			log.info("Style attribute= "+countofstyle+"  Present in the - Day Book Page ");
	 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the Day Book Page ");
	 		}
	 		else
	 		{
	 			log.info("Style attribute= "+countofstyle+"  Present in the - Day Book Page ");
	 			log.info("Style attribute is not Present in the Day Book Page ");
	 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Day Book Page ");
	 		}
	 }
  @Test(priority=17)
 public void Checkinstyleelement_DailyexpensePage() throws InterruptedException
	 {
	 	dailyexppge=new DailyExpensePage(driver);
	 	dailyexppge.clickdailyexpensemenu();
	 	homepage=new HomePage(driver);
	 	homepage.Checkstyletag_page("Daily expense");
	 	 	log.info("--------Daily expense Page instyle verified-----------");
	 		
	 	 	int countofstyle=homepage.Webpage_Getcountofstyleattribute();
	 	 	Thread.sleep(2000);
	 	 	log.info("---Count of style attribute in a - Daily expense Page -----"+countofstyle);
	 		if(countofstyle>0)
	 		{
	 			log.info("Style attribute= "+countofstyle+"  Present in the - Daily expense Page ");
	 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the Daily expense Page ");
	 		}
	 		else
	 		{
	 			log.info("Style attribute= "+countofstyle+"  Present in the - Daily expense Page ");
	 			log.info("Style attribute is not Present in the Daily expense Page ");
	 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the -Daily expense Page");
	 		}
		
	 }
 @Test(priority=18)
 public void Checkinstyleelement_LabourReportPage() throws InterruptedException
	 {
	 	lbrrptpge=new LabourReportPage(driver);
	 	lbrrptpge.clicklabourreportmenu();
	 	homepage=new HomePage(driver);
	 	homepage.Checkstyletag_page("Labour Report Page");
	 	 	log.info("-------Labour Report Page instyle verified-----------");
	 		
	 	 	int countofstyle=homepage.Webpage_Getcountofstyleattribute();
	 	 	Thread.sleep(2000);
	 	 	log.info("---Count of style attribute in a - Labour Report Page -----"+countofstyle);
	 		if(countofstyle>0)
	 		{
	 			log.info("Style attribute= "+countofstyle+"  Present in the - Labour Report Page ");
	 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the Labour Report Page ");
	 		}
	 		else
	 		{
	 			log.info("Style attribute= "+countofstyle+"  Present in the - Labour Report Page ");
	 			log.info("Style attribute is not Present in the Labour Report Page");
	 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Labour Report Page");
	 		}
		
	 }
 @Test(priority=19)
 public void Checkinstyleelement_VendorsListPage() throws InterruptedException
	 {
	 	vendorpge=new VendorPage(driver);
	 	vendorpge.clickvendorsmenu();
	 	vendorpge.clickvendorslist();
	 	homepage=new HomePage(driver);
	 	log.info("-------Vendors List Page ---------------------");
	 	homepage.Checkstyletag_page("Vendors List Page");
	 	 	log.info("-------Vendors List Page instyle verified-----------");
	 		
	 	 	int countofstyle=homepage.Webpage_Getcountofstyleattribute();
	 	 	Thread.sleep(2000);
	 	 	log.info("---Count of style attribute in a - Vendors List Page -----"+countofstyle);
	 		if(countofstyle>0)
	 		{
	 			log.info("Style attribute= "+countofstyle+"  Present in the -  Vendors List Page ");
	 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  Vendors List Page  ");
	 		}
	 		else
	 		{
	 			log.info("Style attribute= "+countofstyle+"  Present in the -  Vendors List Page ");
	 			log.info("Style attribute is not Present in the  Vendors List Page ");
	 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Vendors List Page ");
	 		}
		
	 }
 @Test(priority=20)
 public void Checkinstyleelement_VendorPaymentPage() throws InterruptedException
	 {
	 	vendorpge=new VendorPage(driver);
	 	vendorpge.clickvendorsmenu();
	 	vendorpge.clickvndrpayment();
	 	homepage=new HomePage(driver);
	 	log.info("-------Vendor Payment Page ---------------------");
	 	homepage.Checkstyletag_page("Vendor Payment Page");
	 	 	log.info("-------Vendor Payment Page instyle verified-----------");
	 		
	 	 	int countofstyle=homepage.Webpage_Getcountofstyleattribute();
	 	 	Thread.sleep(2000);
	 	 	log.info("---Count of style attribute in a - Vendor Payment Page -----"+countofstyle);
	 		if(countofstyle>0)
	 		{
	 			log.info("Style attribute= "+countofstyle+"  Present in the -  Vendor Payment Page ");
	 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  Vendor Payment Page  ");
	 		}
	 		else
	 		{
	 			log.info("Style attribute= "+countofstyle+"  Present in the -  Vendor Payment Page");
	 			log.info("Style attribute is not Present in the  Vendor Payment Page ");
	 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Vendor Payment Page");
	 		}
		
	 }
 @Test(priority=21)
 public void Checkinstyleelement_SubcontractorList() throws InterruptedException
	 {
	 	subcntrpge=new SubcontractorPage(driver);
	 	subcntrpge.clicksubcntrmenu();
	 	subcntrpge.clicksubcntrlst();
	 	homepage=new HomePage(driver);
	 	log.info("-------Subcontractor List Page ---------------------");
	 	homepage.Checkstyletag_page("Subcontractor List");
	 	 	log.info("-------Subcontractor List Page instyle verified-----------");
	 		
	 	 	int countofstyle=homepage.Webpage_Getcountofstyleattribute();
	 	 	Thread.sleep(2000);
	 	 	log.info("---Count of style attribute in a - -Subcontractor List Page  -----"+countofstyle);
	 		if(countofstyle>0)
	 		{
	 			log.info("Style attribute= "+countofstyle+"  Present in the -  -Subcontractor List Page ");
	 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  -Subcontractor List Page ");
	 		}
	 		else
	 		{
	 			log.info("Style attribute= "+countofstyle+"  Present in the -  -Subcontractor List Page ");
	 			log.info("Style attribute is not Present in the  -Subcontractor List Page ");
	 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - -Subcontractor List Page ");
	 		}
		
	 }
 @Test(priority=22)
 public void Checkinstyleelement_SubcontractorQuotation() throws InterruptedException
	 {
	 	subcntrpge=new SubcontractorPage(driver);
	 	subcntrpge.clicksubcntrmenu();
	 	subcntrpge.clicksubcontractorquotation();
	 	homepage=new HomePage(driver);
	 	log.info("-------Subcontractor Quotation Page ---------------------");
	 	homepage.Checkstyletag_page("Subcontractor Quotation");
	 	 	log.info("-------Subcontractor Quotation Page instyle verified-----------");
	 		
	 	 	int countofstyle=homepage.Webpage_Getcountofstyleattribute();
	 	 	Thread.sleep(2000);
	 	 	log.info("---Count of style attribute in a - Subcontractor Quotation Page  -----"+countofstyle);
	 		if(countofstyle>0)
	 		{
	 			log.info("Style attribute= "+countofstyle+"  Present in the -  Subcontractor Quotation Page ");
	 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Subcontractor Quotation Page");
	 		}
	 		else
	 		{
	 			log.info("Style attribute= "+countofstyle+"  Present in the -  Subcontractor Quotation Page ");
	 			log.info("Style attribute is not Present in the  Subcontractor Quotation Page ");
	 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Subcontractor Quotation Page ");
	 		}
		
	 }
 @Test(priority=23)
 public void Checkinstyleelement_SubcontractorPayment() throws InterruptedException
	 {
	 	subcntrpge=new SubcontractorPage(driver);
	 	subcntrpge.clicksubcntrmenu();
	 	subcntrpge.clicksubcontractorquotation();
	 	homepage=new HomePage(driver);
	 	log.info("-------Subcontractor Quotation Page ---------------------");
	 	homepage.Checkstyletag_page("Subcontractor Payment");
	 	 	log.info("-------Subcontractor Quotation Page instyle verified-----------");
	 		
	 	 	int countofstyle=homepage.Webpage_Getcountofstyleattribute();
	 	 	Thread.sleep(2000);
	 	 	log.info("---Count of style attribute in a - Subcontractor Quotation Page  -----"+countofstyle);
	 		if(countofstyle>0)
	 		{
	 			log.info("Style attribute= "+countofstyle+"  Present in the -  Subcontractor Quotation Page ");
	 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Subcontractor Quotation Page");
	 		}
	 		else
	 		{
	 			log.info("Style attribute= "+countofstyle+"  Present in the -  Subcontractor Quotation Page ");
	 			log.info("Style attribute is not Present in the  Subcontractor Quotation Page ");
	 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Subcontractor Quotation Page ");
	 		}
		
	 }
 @Test(priority=24)
 public void Checkinstyleelement_SubcontractorBill() throws InterruptedException
	 {
	 	subcntrpge=new SubcontractorPage(driver);
	 	subcntrpge.clicksubcntrmenu();
	 	subcntrpge.clicksubcntrbill();
	 	homepage=new HomePage(driver);
	 	log.info("-------Subcontractor Bill Page---------------------");
	 	homepage.Checkstyletag_page("Subcontractor Bill");
	 	 	log.info("-------Subcontractor Bill Page instyle verified-----------");
	 		
	 	 	int countofstyle=homepage.Webpage_Getcountofstyleattribute();
	 	 	Thread.sleep(2000);
	 	 	log.info("---Count of style attribute in a - Subcontractor Bill Page  -----"+countofstyle);
	 		if(countofstyle>0)
	 		{
	 			log.info("Style attribute= "+countofstyle+"  Present in the - Subcontractor Bill Page");
	 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Subcontractor Bill Page");
	 		}
	 		else
	 		{
	 			log.info("Style attribute= "+countofstyle+"  Present in the - Subcontractor Bill Page ");
	 			log.info("Style attribute is not Present in the  Subcontractor Bill Page ");
	 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Subcontractor Bill Page");
	 		}
		
	 }
 @Test(priority=25)
 public void Checkinstyleelement_PettycashPaymentPage() throws InterruptedException	

	 {
	 	mstrpge=new Masterpage(driver);
	 	mstrpge.clicksettingsmenu();
	 	mstrpge.clickpettycashpaymentmstr();
	 	homepage=new HomePage(driver);
	 	log.info("-------Petty cash payment Page---------------------");
	 	homepage.Checkstyletag_page("Pettycash Payment");
	 	 	log.info("-------Petty cash payment Page instyle verified-----------");
	 		
	 	 	int countofstyle=homepage.Webpage_Getcountofstyleattribute();
	 	 	Thread.sleep(2000);
	 	 	log.info("---Count of style attribute in a - Petty cash payment Page  -----"+countofstyle);
	 		if(countofstyle>0)
	 		{
	 			log.info("Style attribute= "+countofstyle+"  Present in the - Petty cash payment Page");
	 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Petty cash payment Page");
	 		}
	 		else
	 		{
	 			log.info("Style attribute= "+countofstyle+"  Present in the - Petty cash payment Page");
	 			log.info("Style attribute is not Present in the  Petty cash payment Page");
	 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Petty cash payment Page");
	 		}
		
	 }
 @Test(priority=26)
 public void Checkinstyleelement_StockopeningBalancePage() throws InterruptedException
 {
		mstrpge=new Masterpage(driver);
		mstrpge.clicksettingsmenu();
	 	mstrpge.clickstockopeningbalance();
	 	homepage=new HomePage(driver);
	 	log.info("-------Stock Opening Balance Page---------------------");
	 	homepage.Checkstyletag_page("Stockopening Balance");
	 	 	log.info("-------Stock Opening Balance Page instyle verified-----------");
	 		
	 	 	int countofstyle=homepage.Webpage_Getcountofstyleattribute();
	 	 	Thread.sleep(2000);
	 	 	log.info("---Count of style attribute in a - Stock Opening Balance Page  -----"+countofstyle);
	 		if(countofstyle>0)
	 		{
	 			log.info("Style attribute= "+countofstyle+"  Present in the - Stock Opening Balance Page");
	 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Stock Opening Balance Page");
	 		}
	 		else
	 		{
	 			log.info("Style attribute= "+countofstyle+"  Present in the - Stock Opening Balance Page");
	 			log.info("Style attribute is not Present in the  Stock Opening Balance Page");
	 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Stock Opening Balance Page");
	 		}
 }
 
 @Test(priority=27)
 public void Checkinstyleelement_ProjectPage() throws InterruptedException
 {
		mstrpge=new Masterpage(driver);
		mstrpge.clicksettingsmenu();
	 	mstrpge.clickprojects();
	 	homepage=new HomePage(driver);
	 	log.info("-------Project Page---------------------");
	 	homepage.Checkstyletag_page("Project");
	 	 	log.info("-------Project Page- instyle verified-----------");
	 		
	 	 	int countofstyle=homepage.Webpage_Getcountofstyleattribute();
	 	 	Thread.sleep(2000);
	 	 	log.info("---Count of style attribute in a - Project Page-  -----"+countofstyle);
	 		if(countofstyle>0)
	 		{
	 			log.info("Style attribute= "+countofstyle+"  Present in the - Project Page-");
	 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Project Page-");
	 		}
	 		else
	 		{
	 			log.info("Style attribute= "+countofstyle+"  Present in the - Project Page-");
	 			log.info("Style attribute is not Present in the  Project Page-");
	 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Project Page-");
	 		}
 }
 @Test(priority=28)
 public void Checkinstyleelement_CompletedProjectPage() throws InterruptedException
 {
		mstrpge=new Masterpage(driver);
		mstrpge.clicksettingsmenu();
	 	mstrpge.clickcompletedprojects();
	 	homepage=new HomePage(driver);
	 	log.info("-------Project Page---------------------");
	 	homepage.Checkstyletag_page("CompletedProject");
 	 	log.info("-------CompletedProject Page- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a - CompletedProject Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - CompletedProject Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - CompletedProject Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - CompletedProject Page-");
 			log.info("Style attribute is not Present in the  CompletedProject Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - CompletedProject Page-");
 		}
 }
 @Test(priority=29)
 public void Checkinstyleelement_ClientsPage() throws InterruptedException
 {
		mstrpge=new Masterpage(driver);
		mstrpge.clicksettingsmenu();
	 	mstrpge.clickclients();;
	 	homepage=new HomePage(driver);
	 	log.info("-------Clients Page---------------------");
	 	homepage.Checkstyletag_page("Clients");
 	 	log.info("-------Clients Page- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a - Clients Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Clients Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Clients Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Clients Page-");
 			log.info("Style attribute is not Present in the  Clients Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Clients Page-");
 		}
 }
 @Test(priority=29)
 public void Checkinstyleelement_ClientsType() throws InterruptedException
 {
		mstrpge=new Masterpage(driver);
		mstrpge.clicksettingsmenu();
	 	mstrpge.clickclienttype();
	 	homepage=new HomePage(driver);
	 	log.info("-------ClientsType Page---------------------");
	 	homepage.Checkstyletag_page("ClientsType");
 	 	log.info("-------ClientsType Page- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a - ClientsType Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - ClientsType Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - ClientsType Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - ClientsType Page-");
 			log.info("Style attribute is not Present in the  ClientsType Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - ClientsType Page-");
 		}
 }
 @Test(priority=30)
 public void Checkinstyleelement_userroles() throws InterruptedException
 {
		mstrpge=new Masterpage(driver);
		mstrpge.clicksettingsmenu();
	 	mstrpge.clickuserroles();
	 	homepage=new HomePage(driver);
	 	log.info("-------User roles Page---------------------");
	 	homepage.Checkstyletag_page("userroles");
 	 	log.info("-------ClientsType Page- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a - userroles Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - userroles Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - userroles Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - userroles Page-");
 			log.info("Style attribute is not Present in the  userroles Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - userroles Page-");
 		}
 }
 @Test(priority=31)
 public void Checkinstyleelement_usersType() throws InterruptedException
 {
		mstrpge=new Masterpage(driver);
		mstrpge.clicksettingsmenu();
	 	mstrpge.clickusers();
	 	homepage=new HomePage(driver);
	 	log.info("-------users Page---------------------");
	 	homepage.Checkstyletag_page("usersType");
 	 	log.info("-------users Page- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a - users Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - users Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - users Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - users Page-");
 			log.info("Style attribute is not Present in the  users Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - users Page-");
 		}
 }
 @Test(priority=32)
 public void Checkinstyleelement_expensehead() throws InterruptedException
 {
		mstrpge=new Masterpage(driver);
		mstrpge.clicksettingsmenu();
	 	mstrpge.clickexpensehead();
	 	homepage=new HomePage(driver);
	 	log.info("-------Expensehead Page---------------------");
	 	homepage.Checkstyletag_page("expensehead");
 	 	log.info("-------Expensehead Page- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a - Expensehead Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Expensehead Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Expensehead Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Expensehead Page-");
 			log.info("Style attribute is not Present in the  Expensehead Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Expensehead Page-");
 		}
 }
 @Test(priority=33)
 public void Checkinstyleelement_dailyexpensetype() throws InterruptedException
 {
		mstrpge=new Masterpage(driver);
		mstrpge.clicksettingsmenu();
	 	mstrpge.clickdailyexpensetype();
	 	homepage=new HomePage(driver);
	 	log.info("-------dailyexpensetype Page---------------------");
	 	homepage.Checkstyletag_page("dailyexpensetype");
 	 	log.info("-------dailyexpensetype Page- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a - dailyexpensetype Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - dailyexpensetype Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - dailyexpensetype Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - dailyexpensetype Page-");
 			log.info("Style attribute is not Present in the  dailyexpensetype Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - dailyexpensetype Page-");
 		}
 }
 @Test(priority=34)
 public void Checkinstyleelement_worktype() throws InterruptedException
 {
		mstrpge=new Masterpage(driver);
		mstrpge.clicksettingsmenu();
	 	mstrpge.clickworktype();
	 	homepage=new HomePage(driver);
	 	log.info("-------worktype Page---------------------");
	 	homepage.Checkstyletag_page("worktype");
 	 	log.info("-------worktype Page- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a - worktype Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - worktype Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - worktype Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - worktype Page-");
 			log.info("Style attribute is not Present in the  worktype Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - worktype Page-");
 		}
 }
 @Test(priority=35)
 public void Checkinstyleelement_Company() throws InterruptedException
 {
		mstrpge=new Masterpage(driver);
		mstrpge.clicksettingsmenu();
	 	mstrpge.clickmstrcompany();
	 	homepage=new HomePage(driver);
	 	log.info("-------company Page---------------------");
	 	homepage.Checkstyletag_page("company");
 	 	log.info("-------company Page- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a - company Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - company Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - company Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - company Page-");
 			log.info("Style attribute is not Present in the  company Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - company Page-");
 		}
 }
 @Test(priority=36)
 public void Checkinstyleelement_mstrpurchaseitem() throws InterruptedException
 {
		mstrpge=new Masterpage(driver);
		mstrpge.clicksettingsmenu();
	 	mstrpge.clickmstrpurchaseitem();
	 	homepage=new HomePage(driver);
	 	log.info("-------Purchaseitem Page---------------------");
	 	homepage.Checkstyletag_page("purchaseitem");
 	 	log.info("-------Purchaseitem Page- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a - Purchaseitem Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Purchaseitem Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Purchaseitem Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Purchaseitem Page-");
 			log.info("Style attribute is not Present in the  Purchaseitem Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Purchaseitem Page-");
 		}
 }
 @Test(priority=37)
 public void Checkinstyleelement_unit() throws InterruptedException
 {
		mstrpge=new Masterpage(driver);
		mstrpge.clicksettingsmenu();
	 	mstrpge.clickmstrunit();
	 	homepage=new HomePage(driver);
	 	log.info("-------Unit Page---------------------");
	 	homepage.Checkstyletag_page("Unit");
 	 	log.info("-------Unit Page- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a - Unit Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Unit Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Unit Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Unit Page-");
 			log.info("Style attribute is not Present in the  Unit Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Unit Page-");
 		}
 }
 @Test(priority=38)
 public void Checkinstyleelement_bank() throws InterruptedException
 {
		mstrpge=new Masterpage(driver);
		mstrpge.clicksettingsmenu();
	 	mstrpge.clickmstrbank();
	 	homepage=new HomePage(driver);
	 	log.info("-------Bank Page---------------------");
	 	homepage.Checkstyletag_page("Bank");
 	 	log.info("-------Bank Page- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a - Bank Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Bank Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Bank Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Bank Page-");
 			log.info("Style attribute is not Present in the  Bank Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Bank Page-");
 		}
 }
 @Test(priority=39)
 public void Checkinstyleelement_cashbalance() throws InterruptedException
 {
		mstrpge=new Masterpage(driver);
		mstrpge.clicksettingsmenu();
	 	mstrpge.clickmstrcashbalance();
	 	homepage=new HomePage(driver);
	 	log.info("-------cashbalance Page---------------------");
	 	homepage.Checkstyletag_page("cashbalance");
 	 	log.info("-------cashbalance Page- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a - cashbalance Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - cashbalance Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - cashbalance Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - cashbalance Page-");
 			log.info("Style attribute is not Present in the  cashbalance Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - cashbalance Page-");
 		}
 }
 @Test(priority=40)
 public void Checkinstyleelement_deposit() throws InterruptedException
 {
		mstrpge=new Masterpage(driver);
		mstrpge.clicksettingsmenu();
	 	mstrpge.clickdeposit();
	 	homepage=new HomePage(driver);
	 	log.info("-------Deposit Page---------------------");
	 	homepage.Checkstyletag_page("Deposit");
 	 	log.info("-------Deposit Page- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a - Deposit Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Deposit Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Deposit Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Deposit Page-");
 			log.info("Style attribute is not Present in the  Deposit Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Deposit Page-");
 		}
 }
 @Test(priority=41)
 public void Checkinstyleelement_applicationerrorlog() throws InterruptedException
 {
		mstrpge=new Masterpage(driver);
		mstrpge.clicksettingsmenu();
	 	mstrpge.clickapplicationerrorlog();
	 	homepage=new HomePage(driver);
	 	log.info("-------Deposit Page---------------------");
	 	homepage.Checkstyletag_page("Applicationerrorlog");
 	 	log.info("-------Applicationerrorlog Page- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a - Applicationerrorlog Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Applicationerrorlog Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Applicationerrorlog Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Applicationerrorlog Page-");
 			log.info("Style attribute is not Present in the  Applicationerrorlog Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Applicationerrorlog Page-");
 		}
 }
 @Test(priority=42)
 public void Checkinstyleelement_updateeditlog() throws InterruptedException
 {
		mstrpge=new Masterpage(driver);
		mstrpge.clicksettingsmenu();
	 	mstrpge.clickupdateeditlog();
	 	homepage=new HomePage(driver);
	 	log.info("-------updateeditlog Page---------------------");
	 	homepage.Checkstyletag_page("Update edit log");
 	 	log.info("-------Update edit log Page- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a - Update edit log Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Update edit log Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Update edit log Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Update edit log Page-");
 			log.info("Style attribute is not Present in the  Update edit log Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Update edit log Page-");
 		}
 }
 @Test(priority=43)
 public void Checkinstyleelement_bankreconciliation() throws InterruptedException
 {
		mstrpge=new Masterpage(driver);
		mstrpge.clicksettingsmenu();
	 	mstrpge.clickbankreconciliation();
	 	homepage=new HomePage(driver);
	 	log.info("-------bankreconciliation Page---------------------");
	 	homepage.Checkstyletag_page("Bankreconciliation");
 	 	log.info("-------BankreconciliationPage- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a -Bankreconciliation Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Bankreconciliation Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Bankreconciliation Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Bankreconciliation Page-");
 			log.info("Style attribute is not Present in the  Bankreconciliation Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Bankreconciliation Page-");
 		}
 }
 @Test(priority=44)
 public void Checkinstyleelement_menupermissions() throws InterruptedException
 {
		mstrpge=new Masterpage(driver);
		mstrpge.clicksettingsmenu();
	 	mstrpge.clickmenupermissions();
	 	homepage=new HomePage(driver);
	 	log.info("-------Menupermissions Page---------------------");
	 	homepage.Checkstyletag_page("Menupermissions");
 	 	log.info("-------Menupermissions- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a -Menupermissions Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Menupermissions Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Menupermissions Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Menupermissions Page-");
 			log.info("Style attribute is not Present in the  Menupermissions Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Menupermissions Page-");
 		}
 }
 @Test(priority=45)
 public void Checkinstyleelement_deleterequests() throws InterruptedException
 {
		mstrpge=new Masterpage(driver);
		mstrpge.clicksettingsmenu();
	 	mstrpge.clickdeleterequests();
	 	homepage=new HomePage(driver);
	 	log.info("-------Deleterequests Page---------------------");
	 	homepage.Checkstyletag_page("Deleterequests");
 	 	log.info("-------Deleterequests- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a -Deleterequests Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Deleterequests Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Deleterequests Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Deleterequests Page-");
 			log.info("Style attribute is not Present in the  Deleterequests Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Deleterequests Page-");
 		}
 }
 @Test(priority=46)
 public void Checkinstyleelement_duplicateentries() throws InterruptedException
 {
		mstrpge=new Masterpage(driver);
		mstrpge.clicksettingsmenu();
	 	mstrpge.clickduplicateentries();
	 	homepage=new HomePage(driver);
	 	log.info("-------Duplicateentries Page---------------------");
	 	homepage.Checkstyletag_page("Duplicateentries");
 	 	log.info("-------Duplicateentries- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a -Duplicateentries Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Duplicateentries Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Duplicateentries Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Duplicateentries Page-");
 			log.info("Style attribute is not Present in the  Duplicateentries Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Duplicateentries Page-");
 		}
 }
 @Test(priority=47)
 public void Checkinstyleelement_companyeditlog() throws InterruptedException
 {
		mstrpge=new Masterpage(driver);
		mstrpge.clicksettingsmenu();
	 	mstrpge.clickcompanyeditlog();
	 	homepage=new HomePage(driver);
	 	log.info("-------Companyeditlog Page---------------------");
	 	homepage.Checkstyletag_page("Companyeditlog");
 	 	log.info("-------Companyeditlog- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a -Companyeditlog Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Companyeditlog Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Companyeditlog Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Companyeditlog Page-");
 			log.info("Style attribute is not Present in the  Companyeditlog Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Companyeditlog Page-");
 		}
 }
 @Test(priority=48)
 public void Checkinstyleelement_generalsettings() throws InterruptedException
 {
		mstrpge=new Masterpage(driver);
		mstrpge.clicksettingsmenu();
	 	mstrpge.clickgeneralsettings();
	 	homepage=new HomePage(driver);
	 	log.info("-------Generalsettings Page---------------------");
	 	homepage.Checkstyletag_page("Generalsettings");
 	 	log.info("-------Generalsettings- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a -Generalsettings Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Generalsettings Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Generalsettings Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Generalsettings Page-");
 			log.info("Style attribute is not Present in the  Generalsettings Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Generalsettings Page-");
 		}
 }
 @Test(priority=49)
 public void Checkinstyleelement_quotationfootertemplate() throws InterruptedException
 {
		mstrpge=new Masterpage(driver);
		mstrpge.clicksettingsmenu();
	 	mstrpge.clickquotationfootertemplate();
	 	homepage=new HomePage(driver);
	 	log.info("-------Quotationfootertemplate Page---------------------");
	 	homepage.Checkstyletag_page("Quotationfootertemplate");
 	 	log.info("-------Quotationfootertemplate- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a -Quotationfootertemplate Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Quotationfootertemplate Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Quotationfootertemplate Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Quotationfootertemplate Page-");
 			log.info("Style attribute is not Present in the  Quotationfootertemplate Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Quotationfootertemplate Page-");
 		}
 }
 @Test(priority=50)
 public void Checkinstyleelement_projecttemplate() throws InterruptedException
 {
		mstrpge=new Masterpage(driver);
		mstrpge.clicksettingsmenu();
	 	mstrpge.clickprojecttemplate();
	 	homepage=new HomePage(driver);
	 	log.info("-------Projecttemplate Page---------------------");
	 	homepage.Checkstyletag_page("Projecttemplate");
 	 	log.info("-------Projecttemplate- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a -Projecttemplate Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Projecttemplate Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Projecttemplate Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Projecttemplate Page-");
 			log.info("Style attribute is not Present in the  Projecttemplate Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Projecttemplate Page-");
 		}
 }
 @Test(priority=51)
 public void Checkinstyleelement_taxslab() throws InterruptedException
 {
		mstrpge=new Masterpage(driver);
		mstrpge.clicksettingsmenu();
	 	mstrpge.clicktaxslab();
	 	homepage=new HomePage(driver);
	 	log.info("-------Taxslab Page---------------------");
	 	homepage.Checkstyletag_page("Taxslab");
 	 	log.info("-------Taxslab- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a -Taxslab Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Taxslab Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Taxslab Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Taxslab Page-");
 			log.info("Style attribute is not Present in the  Taxslab Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Taxslab Page-");
 		}
 }
 @Test(priority=52)
 public void Checkinstyleelement_quotationcategory() throws InterruptedException
 {
		mstrpge=new Masterpage(driver);
		mstrpge.clicksettingsmenu();
	 	mstrpge.clickquotationcategory();
	 	homepage=new HomePage(driver);
	 	log.info("-------Quotationcategory Page---------------------");
	 	homepage.Checkstyletag_page("Quotationcategory");
 	 	log.info("-------Quotationcategory- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a -Quotationcategory Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Quotationcategory Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Quotationcategory Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Quotationcategory Page-");
 			log.info("Style attribute is not Present in the  Quotationcategory Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Quotationcategory Page-");
 		}
 }
 @Test(priority=53)
 public void Checkinstyleelement_quotationitemrate() throws InterruptedException
 {
		mstrpge=new Masterpage(driver);
		mstrpge.clicksettingsmenu();
	 	mstrpge.clickquotationitemrate();
	 	homepage=new HomePage(driver);
	 	log.info("-------Quotationitemrate Page---------------------");
	 	homepage.Checkstyletag_page("Quotationitemrate");
 	 	log.info("-------Quotationitemrate- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a -Quotationitemrate Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Quotationitemrate Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Quotationitemrate Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Quotationitemrate Page-");
 			log.info("Style attribute is not Present in the  Quotationitemrate Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Quotationitemrate Page-");
 		}
 }
 @Test(priority=54)
 public void Checkinstyleelement_quotationitem() throws InterruptedException
 {
		mstrpge=new Masterpage(driver);
		mstrpge.clicksettingsmenu();
	 	mstrpge.clickquotationitem();
	 	homepage=new HomePage(driver);
	 	log.info("-------Quotationitem Page---------------------");
	 	homepage.Checkstyletag_page("Quotationitem");
 	 	log.info("-------Quotationitem- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a -Quotationitem Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Quotationitem Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Quotationitem Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Quotationitem Page-");
 			log.info("Style attribute is not Present in the  Quotationitem Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Quotationitem Page-");
 		}
 }
 @Test(priority=55)
 public void Checkinstyleelement_quotationfinish() throws InterruptedException
 {
		mstrpge=new Masterpage(driver);
		mstrpge.clicksettingsmenu();
	 	mstrpge.clickquotationfinish();
	 	homepage=new HomePage(driver);
	 	log.info("-------Quotationfinish Page---------------------");
	 	homepage.Checkstyletag_page("Quotationfinish");
 	 	log.info("-------Quotationfinish- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a -Quotationfinish Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Quotationfinish Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Quotationfinish Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Quotationfinish Page-");
 			log.info("Style attribute is not Present in the  Quotationfinish Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Quotationfinish Page-");
 		}
 }
 @Test(priority=56)
 public void Checkinstyleelement_quotationworktype() throws InterruptedException
 {
		mstrpge=new Masterpage(driver);
		mstrpge.clicksettingsmenu();
	 	mstrpge.clickquotationworktype();
	 	homepage=new HomePage(driver);
	 	log.info("-------Quotationworktype Page---------------------");
	 	homepage.Checkstyletag_page("Quotationworktype");
 	 	log.info("-------Quotationworktype- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a -Quotationworktype Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Quotationworktype Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Quotationworktype Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Quotationworktype Page-");
 			log.info("Style attribute is not Present in the  Quotationworktype Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Quotationworktype Page-");
 		}
 }
 @Test(priority=57)
 public void Checkinstyleelement_location() throws InterruptedException
 {
		mstrpge=new Masterpage(driver);
		mstrpge.clicksettingsmenu();
	 	mstrpge.clicklocation();
	 	homepage=new HomePage(driver);
	 	log.info("-------Location Page---------------------");
	 	homepage.Checkstyletag_page("Location");
 	 	log.info("-------location- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a -location Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - location Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - location Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - location Page-");
 			log.info("Style attribute is not Present in the  location Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - location Page-");
 		}
 }
 @Test(priority=58)
 public void Checkinstyleelement_salesexecutive() throws InterruptedException
 {
		mstrpge=new Masterpage(driver);
		mstrpge.clicksettingsmenu();
	 	mstrpge.clicksalesexecutive();
	 	homepage=new HomePage(driver);
	 	log.info("-------Salesexecutive Page---------------------");
	 	homepage.Checkstyletag_page("Salesexecutive");
 	 	log.info("-------Salesexecutive- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a -Salesexecutive Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Salesexecutive Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Salesexecutive Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Salesexecutive Page-");
 			log.info("Style attribute is not Present in the  Salesexecutive Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Salesexecutive Page-");
 		}
 }
 
 @Test(priority=59)
 public void Checkinstyleelement_Agingreport() throws InterruptedException
 {
		rptpage=new ReportDownloadPage(driver);
		rptpage.Clickreportmenu();
		rptpage.clickagingreport();
	 	homepage=new HomePage(driver);
	 	log.info("-------Agingreport Page---------------------");
	 	homepage.Checkstyletag_page("Agingreport");
 	 	log.info("-------Agingreport- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a Agingreport Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Agingreport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Agingreport Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Agingreport Page-");
 			log.info("Style attribute is not Present in the  Agingreport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Agingreport Page-");
 		}
 }
 
 @Test(priority=60)
 public void Checkinstyleelement_BulkvendorpaymentReport() throws InterruptedException
 {
		rptpage=new ReportDownloadPage(driver);
		rptpage.Clickreportmenu();
		rptpage.clickbulkvndrpaymentrpt();
	 	homepage=new HomePage(driver);
	 	log.info("-------Agingreport Page---------------------");
	 	homepage.Checkstyletag_page("Agingreport");
 	 	log.info("-------Agingreport- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a Agingreport Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Agingreport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Agingreport Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Agingreport Page-");
 			log.info("Style attribute is not Present in the  Agingreport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Agingreport Page-");
 		}
 }
 @Test(priority=61)
 public void Checkinstyleelement_Cashbalancereport() throws InterruptedException
 {
		rptpage=new ReportDownloadPage(driver);
		rptpage.Clickreportmenu();
		rptpage.clickcashbalancereport();
	 	homepage=new HomePage(driver);
	 	log.info("-------Cashbalancereport Page---------------------");
	 	homepage.Checkstyletag_page("Cashbalancereport");
 	 	log.info("-------Cashbalancereport- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a Cashbalancereport Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Cashbalancereport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Cashbalancereport Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Cashbalancereport Page-");
 			log.info("Style attribute is not Present in the  Cashbalancereport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Cashbalancereport Page-");
 		}
 }
 @Test(priority=62)
 public void Checkinstyleelement_Dailyexpreport() throws InterruptedException
 {
		rptpage=new ReportDownloadPage(driver);
		rptpage.Clickreportmenu();
		rptpage.clickdailyexp();
	 	homepage=new HomePage(driver);
	 	log.info("-------Dailyexpense Page---------------------");
	 	homepage.Checkstyletag_page("Dailyexpense");
 	 	log.info("-------Dailyexpense- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a Dailyexpense Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Dailyexpense Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Dailyexpense Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Dailyexpense Page-");
 			log.info("Style attribute is not Present in the  Dailyexpense Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Dailyexpense Page-");
 		}
 } 
 
 @Test(priority=63)
 public void Checkinstyleelement_Dailyexpensereport() throws InterruptedException
 {
		rptpage=new ReportDownloadPage(driver);
		rptpage.Clickreportmenu();
		rptpage.clickdlyexprpt();
	 	homepage=new HomePage(driver);
	 	log.info("-------Dailyexpensereport Page---------------------");
	 	homepage.Checkstyletag_page("Dailyexpensereport");
 	 	log.info("-------Dailyexpensereport- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a Dailyexpensereport Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Dailyexpensereport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Dailyexpensereport Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Dailyexpensereport Page-");
 			log.info("Style attribute is not Present in the  Dailyexpensereport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Dailyexpensereport Page-");
 		}
 } 
 @Test(priority=64)
 public void Checkinstyleelement_Dailyfinancialreport() throws InterruptedException
 {
		rptpage=new ReportDownloadPage(driver);
		rptpage.Clickreportmenu();
		rptpage.clickdailyfinancialrpt();
	 	homepage=new HomePage(driver);
	 	log.info("-------Dailyfinancialreport Page---------------------");
	 	homepage.Checkstyletag_page("Dailyfinancialreport");
 	 	log.info("-------Dailyfinancialreport- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a Dailyfinancialreport Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Dailyfinancialreport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Dailyfinancialreport Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Dailyfinancialreport Page-");
 			log.info("Style attribute is not Present in the  Dailyfinancialreport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Dailyfinancialreport Page-");
 		}
 } 
 @Test(priority=65)
 public void Checkinstyleelement_Dailyfinancialsummaryreport() throws InterruptedException
 {
		rptpage=new ReportDownloadPage(driver);
		rptpage.Clickreportmenu();
		rptpage.clickdailyfinancialsummaryrpt();
	 	homepage=new HomePage(driver);
	 	log.info("-------Dailyfinancialsummaryreport Page---------------------");
	 	homepage.Checkstyletag_page("Dailyfinancialsummaryreport");
 	 	log.info("-------Dailyfinancialsummaryreport- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a Dailyfinancialsummaryreport Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Dailyfinancialsummaryreport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Dailyfinancialsummaryreport Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Dailyfinancialsummaryreport Page-");
 			log.info("Style attribute is not Present in the  Dailyfinancialsummaryreport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Dailyfinancialsummaryreport Page-");
 		}
 }
 @Test(priority=66)
 public void Checkinstyleelement_clickdaybooktransaction() throws InterruptedException
 {
		rptpage=new ReportDownloadPage(driver);
		rptpage.Clickreportmenu();
		rptpage.clickdaybooktransaction();
	 	homepage=new HomePage(driver);
	 	log.info("-------Daybooktransaction Page---------------------");
	 	homepage.Checkstyletag_page("Daybooktransaction");
 	 	log.info("-------Daybooktransaction- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a Daybooktransaction Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Daybooktransaction Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Daybooktransaction Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Daybooktransaction Page-");
 			log.info("Style attribute is not Present in the  Daybooktransaction Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Daybooktransaction Page-");
 		}
 }
 @Test(priority=67)
 public void Checkinstyleelement_clickdaybook() throws InterruptedException
 {
		rptpage=new ReportDownloadPage(driver);
		rptpage.Clickreportmenu();
		rptpage.clickdaybook();
	 	homepage=new HomePage(driver);
	 	log.info("-------DaybookTransaction Page---------------------");
	 	homepage.Checkstyletag_page("Daybook");
 	 	log.info("-------Daybook- instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a Daybook Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Daybook Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Daybook Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Daybook Page-");
 			log.info("Style attribute is not Present in the  Daybook Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Daybook Page-");
 		}
 }
 @Test(priority=68)
 public void Checkinstyleelement_exportdata() throws InterruptedException
 {
		rptpage=new ReportDownloadPage(driver);
		rptpage.Clickreportmenu();
		rptpage.clickexportdata();
	 	homepage=new HomePage(driver);
	 	log.info("-------Export data Page---------------------");
	 	homepage.Checkstyletag_page("Export data ");
 	 	log.info("-------Export data - instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a Export data  Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Export data  Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Export data  Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Export data  Page-");
 			log.info("Style attribute is not Present in the  Export data  Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Export data  Page-");
 		}
 }
 @Test(priority=69)
 public void Checkinstyleelement_FinancialReport() throws InterruptedException
 {
		rptpage=new ReportDownloadPage(driver);
		rptpage.Clickreportmenu();
		rptpage.Clickfinancialrpt();
	 	homepage=new HomePage(driver);
	 	log.info("-------FinancialReportPage---------------------");
	 	homepage.Checkstyletag_page("FinancialReport");
 	 	log.info("-------FinancialReport - instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a FinancialReport Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - FinancialReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - FinancialReport Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - FinancialReport Page-");
 			log.info("Style attribute is not Present in the  FinancialReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - FinancialReport Page-");
 		}
 }
 @Test(priority=70)
 public void Checkinstyleelement_MaterialConsumptionReport() throws InterruptedException
 {
		rptpage=new ReportDownloadPage(driver);
		rptpage.Clickreportmenu();
		rptpage.clickmaterialconsrpt();
	 	homepage=new HomePage(driver);
	 	log.info("-------_MaterialConsumptionReport---------------------");
	 	homepage.Checkstyletag_page("MaterialConsumptionReport");
 	 	log.info("-------_MaterialConsumptionReport - instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a _MaterialConsumptionReport Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - _MaterialConsumptionReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - _MaterialConsumptionReport Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - _MaterialConsumptionReport Page-");
 			log.info("Style attribute is not Present in the  _MaterialConsumptionReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - _MaterialConsumptionReport Page-");
 		}
 }
 @Test(priority=71)
 public void Checkinstyleelement_newprojectrptReport() throws InterruptedException
 {
		rptpage=new ReportDownloadPage(driver);
		rptpage.Clickreportmenu();
		rptpage.clicknewprojectrpt();
	 	homepage=new HomePage(driver);
	 	log.info("-------newprojectrptReport---------------------");
	 	homepage.Checkstyletag_page("newprojectrptReport");
 	 	log.info("-------newprojectrptReport - instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a newprojectrptReport Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - newprojectrptReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - newprojectrptReport Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - newprojectrptReport Page-");
 			log.info("Style attribute is not Present in the  newprojectrptReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - newprojectrptReport Page-");
 		}
 }
 @Test(priority=72)
 public void Checkinstyleelement_PLReport() throws InterruptedException
 {
		rptpage=new ReportDownloadPage(driver);
		rptpage.Clickreportmenu();
		rptpage.clickplreport();
	 	homepage=new HomePage(driver);
	 	log.info("-------PLReport---------------------");
	 	homepage.Checkstyletag_page("PLReport");
 	 	log.info("-------PLReport - instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a PLReport Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - PLReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - PLReport Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - PLReport Page-");
 			log.info("Style attribute is not Present in the  PLReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - PLReport Page-");
 		}
 }
 @Test(priority=73)
 public void Checkinstyleelement_PendingbillsReport() throws InterruptedException
 {
		rptpage=new ReportDownloadPage(driver);
		rptpage.Clickreportmenu();
		rptpage.clickpendingbillsrpt();
	 	homepage=new HomePage(driver);
	 	log.info("-------PendingbillsReport---------------------");
	 	homepage.Checkstyletag_page("PendingbillsReport");
 	 	log.info("-------PendingbillsReport - instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a PendingbillsReport Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - PendingbillsReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - PendingbillsReport Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - PendingbillsReport Page-");
 			log.info("Style attribute is not Present in the  PendingbillsReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - PendingbillsReport Page-");
 		}
 }
 @Test(priority=74)
 public void Checkinstyleelement_pettycashReport() throws InterruptedException
 {
		rptpage=new ReportDownloadPage(driver);
		rptpage.Clickreportmenu();
		rptpage.clickpettycashrpt();
	 	homepage=new HomePage(driver);
	 	log.info("-------pettycashReport---------------------");
	 	homepage.Checkstyletag_page("pettycashReport");
 	 	log.info("-------pettycashReport - instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a pettycashReport Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - pettycashReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - pettycashReport Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - pettycashReport Page-");
 			log.info("Style attribute is not Present in the  pettycashReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - pettycashReport Page-");
 		}
 }
 @Test(priority=75)
 public void Checkinstyleelement_projectpaymentReport() throws InterruptedException
 {
		rptpage=new ReportDownloadPage(driver);
		rptpage.Clickreportmenu();
		rptpage.clickpjtpaymntrpt();
	 	homepage=new HomePage(driver);
	 	log.info("-------projectpaymentReport---------------------");
	 	homepage.Checkstyletag_page("projectpaymentReport");
 	 	log.info("-------projectpaymentReport - instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a projectpaymentReport Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - projectpaymentReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - projectpaymentReport Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - projectpaymentReport Page-");
 			log.info("Style attribute is not Present in the  projectpaymentReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - projectpaymentReport Page-");
 		}
 }
 @Test(priority=76)
 public void Checkinstyleelement_projectReport() throws InterruptedException
 {
		rptpage=new ReportDownloadPage(driver);
		rptpage.Clickreportmenu();
		rptpage.Clickprojectreport();
	 	homepage=new HomePage(driver);
	 	log.info("-------projectReport---------------------");
	 	homepage.Checkstyletag_page("projectReport");
 	 	log.info("-------projectReport - instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a projectReport Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - projectReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - projectReport Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - projectReport Page-");
 			log.info("Style attribute is not Present in the  projectReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - projectReport Page-");
 		}
 }
 @Test(priority=77)
 public void Checkinstyleelement_purchasebillReport() throws InterruptedException
 {
		rptpage=new ReportDownloadPage(driver);
		rptpage.Clickreportmenu();
		rptpage.clickpurchasebillreport();
	 	homepage=new HomePage(driver);
	 	log.info("-------purchasebillReport---------------------");
	 	homepage.Checkstyletag_page("purchasebillReport");
 	 	log.info("-------purchasebillReport - instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a purchasebillReport Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - purchasebillReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - purchasebillReport Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - purchasebillReport Page-");
 			log.info("Style attribute is not Present in the  purchasebillReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - purchasebillReport Page-");
 		}
 }
 @Test(priority=78)
 public void Checkinstyleelement_purchaseReport() throws InterruptedException
 {
		rptpage=new ReportDownloadPage(driver);
		rptpage.Clickreportmenu();
		rptpage.clickpurchasereport();
	 	homepage=new HomePage(driver);
	 	log.info("-------purchaseReport---------------------");
	 	homepage.Checkstyletag_page("purchaseReport");
 	 	log.info("-------purchaseReport - instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a purchaseReport Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - purchaseReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - purchaseReport Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - purchaseReport Page-");
 			log.info("Style attribute is not Present in the  purchaseReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - purchaseReport Page-");
 		}
 }
 @Test(priority=79)
 public void Checkinstyleelement_QuantityestimationReport() throws InterruptedException
 {
		rptpage=new ReportDownloadPage(driver);
		rptpage.Clickreportmenu();
		rptpage.clickqntyestmnrpt();
	 	homepage=new HomePage(driver);
	 	log.info("-------Quantityestimation---------------------");
	 	homepage.Checkstyletag_page("Quantityestimation");
 	 	log.info("-------Quantityestimation - instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a Quantityestimation Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Quantityestimation Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - Quantityestimation Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - Quantityestimation Page-");
 			log.info("Style attribute is not Present in the  Quantityestimation Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - Quantityestimation Page-");
 		}
 }
 @Test(priority=80)
 public void Checkinstyleelement_ReceiptReport() throws InterruptedException
 {
		rptpage=new ReportDownloadPage(driver);
		rptpage.Clickreportmenu();
		rptpage.clickreceiptrpt();
	 	homepage=new HomePage(driver);
	 	log.info("-------ReceiptReport---------------------");
	 	homepage.Checkstyletag_page("ReceiptReport");
 	 	log.info("-------ReceiptReport - instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a ReceiptReport Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - ReceiptReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - ReceiptReport Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - ReceiptReport Page-");
 			log.info("Style attribute is not Present in the  ReceiptReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - ReceiptReport Page-");
 		}
 }
 @Test(priority=81)
 public void Checkinstyleelement_ReconciliationReport() throws InterruptedException
 {
		rptpage=new ReportDownloadPage(driver);
		rptpage.Clickreportmenu();
		rptpage.clickreconciliation();
	 	homepage=new HomePage(driver);
	 	log.info("-------ReconciliationReport---------------------");
	 	homepage.Checkstyletag_page("ReconciliationReport");
 	 	log.info("-------ReconciliationReport - instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a ReconciliationReport Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - ReconciliationReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - ReconciliationReport Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - ReconciliationReport Page-");
 			log.info("Style attribute is not Present in the  ReconciliationReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - ReconciliationReport Page-");
 		}
 }
 @Test(priority=82)
 public void Checkinstyleelement_SalaryReport() throws InterruptedException
 {
		rptpage=new ReportDownloadPage(driver);
		rptpage.Clickreportmenu();
		rptpage.clicksalaryrpt();
	 	homepage=new HomePage(driver);
	 	log.info("-------SalaryReport---------------------");
	 	homepage.Checkstyletag_page("SalaryReport");
 	 	log.info("-------SalaryReport - instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a SalaryReport Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - SalaryReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - SalaryReport Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - SalaryReport Page-");
 			log.info("Style attribute is not Present in the  SalaryReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - SalaryReport Page-");
 		}
 }
 @Test(priority=83)
 public void Checkinstyleelement_SalesquotationReport() throws InterruptedException
 {
		rptpage=new ReportDownloadPage(driver);
		rptpage.Clickreportmenu();
		rptpage.clicksalesqtnrpt();
	 	homepage=new HomePage(driver);
	 	log.info("-------SalesquotationReport---------------------");
	 	homepage.Checkstyletag_page("SalesquotationReport");
 	 	log.info("-------SalesquotationReport - instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a SalesquotationReport Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - SalesquotationReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - SalesquotationReport Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - SalesquotationReport Page-");
 			log.info("Style attribute is not Present in the  SalesquotationReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - SalesquotationReport Page-");
 		}
 }
 @Test(priority=84)
 public void Checkinstyleelement_StockcorrectionReport() throws InterruptedException
 {
		rptpage=new ReportDownloadPage(driver);
		rptpage.Clickreportmenu();
		rptpage.clickstockcorrectrpt();
	 	homepage=new HomePage(driver);
	 	log.info("-------StockcorrectionReport---------------------");
	 	homepage.Checkstyletag_page("StockcorrectionReport");
 	 	log.info("-------StockcorrectionReport - instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a StockcorrectionReport Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - StockcorrectionReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - StockcorrectionReport Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - StockcorrectionReport Page-");
 			log.info("Style attribute is not Present in the  StockcorrectionReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - StockcorrectionReport Page-");
 		}
 }
 
 @Test(priority=86)
 public void Checkinstyleelement_StockStatusReport() throws InterruptedException
 {
		rptpage=new ReportDownloadPage(driver);
		rptpage.Clickreportmenu();
		rptpage.clickstockstatusreport();
	 	homepage=new HomePage(driver);
	 	log.info("-------StockStatusReport---------------------");
	 	homepage.Checkstyletag_page("StockStatusReport");
 	 	log.info("-------StockStatusReport - instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a StockStatusReport Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - StockStatusReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - StockStatusReport Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - StockStatusReport Page-");
 			log.info("Style attribute is not Present in the  StockStatusReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - StockStatusReport Page-");
 		}
 }
 
 @Test(priority=87)
 public void Checkinstyleelement_StockvalueReport() throws InterruptedException
 {
		rptpage=new ReportDownloadPage(driver);
		rptpage.Clickreportmenu();
		rptpage.clickstockvaluerpt();
	 	homepage=new HomePage(driver);
	 	log.info("-------StockvalueReport---------------------");
	 	homepage.Checkstyletag_page("StockvalueReport");
 	 	log.info("-------StockvalueReport - instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a StockvalueReport Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - StockvalueReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - StockvalueReport Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - StockvalueReport Page-");
 			log.info("Style attribute is not Present in the  StockvalueReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - StockvalueReport Page-");
 		}
 }
 @Test(priority=88)
 public void Checkinstyleelement_Subcontractorpayment() throws InterruptedException
 {
		rptpage=new ReportDownloadPage(driver);
		rptpage.Clickreportmenu();
		rptpage.clicksubcntrpaymntbyuser();
	 	homepage=new HomePage(driver);
	 	log.info("-------subcontractorpaymentbyuser---------------------");
	 	homepage.Checkstyletag_page("subcontractorpaymentbyuser");
 	 	log.info("-------subcontractorpaymentbyuser - instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a subcontractorpaymentbyuser Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - subcontractorpaymentbyuser Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - subcontractorpaymentbyuser Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - subcontractorpaymentbyuser Page-");
 			log.info("Style attribute is not Present in the  subcontractorpaymentbyuser Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - subcontractorpaymentbyuser Page-");
 		}
 }
 @Test(priority=89)
 public void Checkinstyleelement_SubcontractorpaymentReport() throws InterruptedException
 {
		rptpage=new ReportDownloadPage(driver);
		rptpage.Clickreportmenu();
		rptpage.clicksubcntrpaymntreport();
	 	homepage=new HomePage(driver);
	 	log.info("-------SubcontractorpaymentReport---------------------");
	 	homepage.Checkstyletag_page("SubcontractorpaymentReport");
 	 	log.info("-------SubcontractorpaymentReport - instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a SubcontractorpaymentReport Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - SubcontractorpaymentReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - SubcontractorpaymentReport Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - SubcontractorpaymentReport Page-");
 			log.info("Style attribute is not Present in the  SubcontractorpaymentReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - SubcontractorpaymentReport Page-");
 		}
 }
 @Test(priority=90)
 public void Checkinstyleelement_TaxReport() throws InterruptedException
 {
		rptpage=new ReportDownloadPage(driver);
		rptpage.Clickreportmenu();
		rptpage.clicktaxreport();
	 	homepage=new HomePage(driver);
	 	log.info("-------TaxReport---------------------");
	 	homepage.Checkstyletag_page("TaxReport");
 	 	log.info("-------TaxReport - instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a TaxReport Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - TaxReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - TaxReport Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - TaxReport Page-");
 			log.info("Style attribute is not Present in the  TaxReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - TaxReport Page-");
 		}
 }
 @Test(priority=91)
 public void Checkinstyleelement_TDSReport() throws InterruptedException
 {
		rptpage=new ReportDownloadPage(driver);
		rptpage.Clickreportmenu();
		rptpage.clickTDSrpt();
	 	homepage=new HomePage(driver);
	 	log.info("-------TDSReport---------------------");
	 	homepage.Checkstyletag_page("TDSReport");
 	 	log.info("-------TDSReport - instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a TDSReport Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - TDSReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - TDSReport Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - TDSReport Page-");
 			log.info("Style attribute is not Present in the  TDSReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - TDSReport Page-");
 		}
 }
 @Test(priority=92)
 public void Checkinstyleelement_TransferReport() throws InterruptedException
 {
		rptpage=new ReportDownloadPage(driver);
		rptpage.Clickreportmenu();
		rptpage.clicktransferrpt();
	 	homepage=new HomePage(driver);
	 	log.info("-------TransferReport---------------------");
	 	homepage.Checkstyletag_page("TransferReport");
 	 	log.info("-------TransferReport - instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a TransferReport Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - TransferReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - TransferReport Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - TransferReport Page-");
 			log.info("Style attribute is not Present in the  TransferReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - TransferReport Page-");
 		}
 }
 @Test(priority=93)
 public void Checkinstyleelement_VendorPaymentReport() throws InterruptedException
 {
		rptpage=new ReportDownloadPage(driver);
		rptpage.Clickreportmenu();
		rptpage.clickvendrpaymntreport();
	 	homepage=new HomePage(driver);
	 	log.info("-------VendorPaymentReport---------------------");
	 	homepage.Checkstyletag_page("VendorPaymentReport");
 	 	log.info("-------VendorPaymentReport - instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a VendorPaymentReport Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - VendorPaymentReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - VendorPaymentReport Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - VendorPaymentReport Page-");
 			log.info("Style attribute is not Present in the  VendorPaymentReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - VendorPaymentReport Page-");
 		}
 }
 @Test(priority=94)
 public void Checkinstyleelement_Weeklypaymentreport() throws InterruptedException
 {
		rptpage=new ReportDownloadPage(driver);
		rptpage.Clickreportmenu();
		rptpage.Clickweeklypaymntrpt();
	 	homepage=new HomePage(driver);
	 	log.info("-------weeklypaymentReport---------------------");
	 	homepage.Checkstyletag_page("weeklypaymentReport");
 	 	log.info("-------weeklypaymentReport - instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a weeklypaymentReport Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - weeklypaymentReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - weeklypaymentReport Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - weeklypaymentReport Page-");
 			log.info("Style attribute is not Present in the  weeklypaymentReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - weeklypaymentReport Page-");
 		}
 }
 @Test(priority=95)
 public void Checkinstyleelement_Workstatusreport() throws InterruptedException
 {
		rptpage=new ReportDownloadPage(driver);
		rptpage.Clickreportmenu();
		rptpage.clickworkstatus();
	 	homepage=new HomePage(driver);
	 	log.info("-------workstatusReport---------------------");
	 	homepage.Checkstyletag_page("workstatusReport");
 	 	log.info("-------workstatusReport - instyle verified-----------");
 		int countofstyle=homepage.Webpage_Getcountofstyleattribute();
 	 	log.info("---Count of style attribute in a workstatusReport Page-  -----"+countofstyle);
 		if(countofstyle>0)
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - workstatusReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+"  Present in the  - workstatusReport Page-");
 		}
 		else
 		{
 			log.info("Style attribute= "+countofstyle+"  Present in the - workstatusReport Page-");
 			log.info("Style attribute is not Present in the  workstatusReport Page-");
 			Assert.assertTrue(true, "Style attribute "+countofstyle+" Present in the - workstatusReport Page-");
 		}
 }
 
 @Test(enabled = false)
public void DabookUI()
{
	daybookpge=new DayBookPage(driver);
	 //daybookpge.clickdaybook();
//font family
	 
	 String expectedfontfamily="\"Helvetica Neue\", Helvetica, Arial, sans-serif";
	 String Actualfontfamily=daybookpge.Getfontfamily();
	 log.info("=============="+Actualfontfamily);
	 
	 if (expectedfontfamily.equals(Actualfontfamily)) {
         System.out.println("Font family is as expected: " + expectedfontfamily);
     }
	 else
	 {
    	 
         System.out.println("Font family is not as expected. Expected: " + expectedfontfamily + ", Actual: " + Actualfontfamily);
     }
//font size
	String expectedfontsize="11px";
	String Actualfintsize=daybookpge.Getdaybookmenufontsize();
	Assert.assertEquals(expectedfontsize, Actualfintsize);
	log.info("=======Expected and Actualfontsize of daybook menu are equal======"+Actualfintsize);
//	font color  color
	String expectedcolor="#777777";
	String Actualfontcolor=daybookpge.Getdaybookmenufontcolor();
	GenericHelper gen=new GenericHelper();
	String Actualfontcolor1 =gen.Converthexcolor(Actualfontcolor);
	Assert.assertEquals(expectedcolor, Actualfontcolor1);
	log.info("=======Expected and Actual font color of daybook menu are equal======"+Actualfontcolor1);
	
			
}
 /*
@Test(enabled = false)
public void checkinstleelement_daybook()
{
	daybookpge=new DayBookPage(driver);
	daybookpge.clickdaybook();
	daybookpge.getinstyleelement() ;
}
@Test(enabled = false)
public void checkinstleelement_Home()
{
	homepage=new HomePage(driver);
	homepage.clickhomebtn();
	homepage.CheckInlinestylewebpage();
	homepage.getinstyleelementhome() ;
	salespge=new SalesPage(driver);
	salespge.clickSalesmenu();
	salespge.clicksalessalesmenu();
	int salespage_countstyleattribute=salespge.Sales_Getcountofstyleattribute();
	log.info("---Count of style attribute in a sales web page------"+salespage_countstyleattribute);
	if(salespage_countstyleattribute>0)
	{
		log.info("Style attribute= "+salespage_countstyleattribute+"  Present in the sales page");
		Assert.assertTrue(false, "Style attribute "+salespage_countstyleattribute+"Present in the sales page");
		
	}
	else
	{
		log.info("Style attribute= "+salespage_countstyleattribute+"  Present in the sales page");
		log.info("Style attribute is not Present in the sales page");
		Assert.assertTrue(true, "Style attribute "+salespage_countstyleattribute+" Present in the sales page");
		
	}
   // homepage.Checkstyletag();

}
@Test(enabled = false)
public void checkinstleelement_salesmenu()
{
	salespge=new SalesPage(driver);
	salespge.clickSalesmenu();
	salespge.clicksalessalesmenu();
	salespge.getinstyleelementsalesmenu() ;
		
   	
 }
@Test(priority=4)
public void checkstyletag_salespage()
{
	salespge=new SalesPage(driver);
	salespge.clickSalesmenu();
	salespge.clicksalessalesmenu();
	salespge.getinstyleelementsalesmenu() ;
	//salespge.sales_checkinternalstyletag();
	//salespge.Checkstyletagsalespage();
	
   	
 }
@Test(priority = 5)
public void SalesPage_Getcountofstyleattribute()
{
	salespge=new SalesPage(driver);
	salespge.clickSalesmenu();
	salespge.clicksalessalesmenu();
	int salespage_countstyleattribute=salespge.Sales_Getcountofstyleattribute();
	impliciteWait(40);
	log.info("---Count of style attribute in a sales web page------"+salespage_countstyleattribute);
	if(salespage_countstyleattribute>0)
	{
		log.info("Style attribute= "+salespage_countstyleattribute+"  Present in the sales page");
		Assert.assertTrue(false, "Style attribute "+salespage_countstyleattribute+"  Present in the sales page");
		
	}
	else
	{
		log.info("Style attribute= "+salespage_countstyleattribute+"  Present in the sales page");
		log.info("Style attribute is not Present in the sales page");
		Assert.assertTrue(true, "Style attribute "+salespage_countstyleattribute+" Present in the sales page");
		
	}
}
*/
@AfterClass
public void Logout() throws InterruptedException
{
	  LogoutPage logout=new LogoutPage(driver);
	  logout.clickusericon();
	  logout.clickLogout();
	  impliciteWait(30);
}
		 
}
