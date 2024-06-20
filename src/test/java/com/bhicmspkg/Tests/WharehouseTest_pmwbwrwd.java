package com.bhicmspkg.Tests;

import java.awt.AWTException;
import java.awt.Robot;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import org.apache.commons.lang.RandomStringUtils;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.bhicmspkg.Config.Config;
import com.bhicmspkg.Helper.AlertHelper;
import com.bhicmspkg.Helper.GenericHelper;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Pages.CompanyPage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.Pages.Masterpage;
import com.bhicmspkg.Pages.ProjectcreationPage;
import com.bhicmspkg.Pages.PurchaseItemMasterPage;
import com.bhicmspkg.Pages.PurchasePage;
import com.bhicmspkg.Pages.ReportDownloadPage;
import com.bhicmspkg.Pages.VendorPage;
import com.bhicmspkg.Pages.WarehousePage;
import com.bhicmspkg.TestBase.TestBase;

public class WharehouseTest_pmwbwrwd extends TestBase{
	PurchaseItemMasterPage purchasemstr;
	 CompanyPage cmpnypge;
	 Robot robo;
	 LogoutPage logout;
	 Config con;
	 JavascriptHelper js;
	 GenericHelper gh;
	 WarehousePage whse;
	 PurchasePage puchpge;
	 VendorPage vndrpage;
	 Masterpage mstr;
	 
	private static Logger logger=LoggerHelper.getLogger(WharehouseTest_pmwbwrwd.class);
	
	 @BeforeMethod
	  public void Login() throws InterruptedException, IOException {
		  LoginPage bhilogin=new LoginPage(driver);
		   con=new Config(pr);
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
	/*---------------- 
	 @Test
	 public void AddspecificationPurchaseItems() throws InterruptedException
	 {
		mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 logger.info("----------user click settings-----------");
		 cmpnypge=new CompanyPage(driver);
		 cmpnypge.clickcompany();
		 logger.info("----------user click company-----------");
		 String cmpnyname=cmpnypge.getlastcmpnyname();
		 impliciteWait(30);
		con=new Config(pr);
		 purchasemstr=new PurchaseItemMasterPage(driver);
		 purchasemstr.clicksettings();
		 impliciteWait(30);
		 logger.info("----------user click settings-----------");
		 purchasemstr.clickpurchaseitems();
		 impliciteWait(30);
		 logger.info("----------user click purchase items from settings menu-----------");
		 purchasemstr.clickitemlist();
		 impliciteWait(30);
		 logger.info("----------user click itemlist----------");
		 String categoryname=purchasemstr.getcategoryname();
		 impliciteWait(30);
		
		 purchasemstr.clickaddbrandlist();
		 impliciteWait(30);
		 logger.info("----------click add brand list ------------------");
		 String brandname=purchasemstr.getbrandname();
		 impliciteWait(30);
		 purchasemstr.clickspecificationlst();
		 impliciteWait(30);
		 logger.info("----------user click specification list button-----------");
		 purchasemstr.clickaddspecification();
		 impliciteWait(30);
		 logger.info("----------user click add specification button-----------");
		 purchasemstr.typesearchitemspec(categoryname);
		 impliciteWait(30);
		 logger.info("----------user select category-----------");
		 purchasemstr.typesearchbrandspec(brandname);
		 impliciteWait(30);
		 logger.info("----------user select brand name-----------");
		 purchasemstr.typesearchquantityspec("By Length");
		 impliciteWait(30);
		 logger.info("----------user search quantity-----------");
		 purchasemstr.typespecification();
		 impliciteWait(30);
		 logger.info("----------user search specification-----------");
		 purchasemstr.selunit("SQFT");
		 impliciteWait(30);
		 logger.info("----------user click add specification button-----------");
		 purchasemstr.typehsncode("HSN09"+RandomStringUtils.randomNumeric(2));
		 impliciteWait(30);
		 logger.info("----------user enter hsn code for purchase-----------");
		 purchasemstr.selpurchasespeccompany(cmpnyname);
		 impliciteWait(30);
		 logger.info("----------user select the company-----------");
		 
		 purchasemstr.clickpurchasesavebutton();
		 impliciteWait(30);
		 logger.info("----------user click purchase save button-----------");
		 logger.info("----------user created specification successfully-----------");
		 Assert.assertTrue(true);
		 }
		
	 ------------------------------*/
	/*-- 
	 @Test
	 public void PurchaseOrderCreation() throws InterruptedException, AWTException
	 {
		 mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 logger.info("----------user click settings-----------");
		 cmpnypge=new CompanyPage(driver);
		 cmpnypge.clickcompany();
		 logger.info("----------user click company-----------");
		 String cmpnyname=cmpnypge.getlastcmpnyname();
		 impliciteWait(30);
		 System.out.println("company name "+cmpnyname);
		 impliciteWait(30);
		 mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 impliciteWait(30);
		 ProjectcreationPage pjtpge=new ProjectcreationPage(driver);
		 pjtpge.clicksettingspjt();
		 impliciteWait(30);
		 String pjtnme=pjtpge.getlastprojectname();
		 impliciteWait(30);
		 js=new JavascriptHelper(driver);
		 js.scrollDownByPixel();
		 impliciteWait(30);
		 pjtpge.clickeditpjtname();
		 impliciteWait(30);
		 pjtpge.clickcompany(cmpnyname);
		 impliciteWait(30);
		 js=new JavascriptHelper(driver);
		 js.scrollDownByPixel();
		 pjtpge.clicksavepjtbtn();
		 impliciteWait(30);
		 VendorPage vendpge=new VendorPage(driver);
			vendpge.clickvendorsmenu();
			vendpge.clickvendorslist();
			impliciteWait(30);
			 String vendorname=Getlastvendorname();
			 impliciteWait(30);
		 puchpge=new PurchasePage(driver);
		 puchpge.clickpurchasemenu();																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																									
		 logger.info("------click purchase Menu-----------");
		 puchpge.clickpurchaseorders();
		 logger.info("------click purchase Orders--------------------------");
		 puchpge.clickaddPoByQuantity();
		 logger.info("------user click addPO By Quantity-------------------------");
		 puchpge.selpurcompany();
		 impliciteWait(30);
		 logger.info("------user select the company--------------------------");
		 puchpge.typevalue(cmpnyname);
		 impliciteWait(30);
		 puchpge.selpurproject();
		 impliciteWait(30);
		 puchpge.typevalue(pjtnme);
		 impliciteWait(30);
		 logger.info("------user select the project--------------------------");
		 puchpge.selpurchexpehead();
		 impliciteWait(30);
		 String expensehead=driver.findElement(By.xpath("//*[@id='select2-expense_head-results']//li[2]")).getText();
		  puchpge.typevalue(expensehead);
		 impliciteWait(30);
		 logger.info("------user select the expense head--------------------------");
		 puchpge.selpurvendor();
		 impliciteWait(30);
		 puchpge.typevalue(vendorname);
		 impliciteWait(30);
		 logger.info("------user select the vendor--------------------------");
		 String puno="pno"+RandomStringUtils.randomNumeric(4);
		 puchpge.typepurchaseno(puno);
		 logger.info("------user type the purchase number--------------------------");
		 puchpge.typecontno("98"+RandomStringUtils.randomNumeric(8));
		 puchpge.typeaddr(" Hospital junction 0987");
		 impliciteWait(30);
		 logger.info("-----user type the address--------------------------");
		 impliciteWait(30);
		    js=new JavascriptHelper(driver);
			js.scrollDownByPixel();
			impliciteWait(30);
			puchpge.selectpoitm();
			impliciteWait(30);
			puchpge.typepuitmquantity("1");
			impliciteWait(30);
			puchpge.typerate("100");
			impliciteWait(30);
			puchpge.typediscount("2");
			impliciteWait(30);
			puchpge.typediscount("1");
			impliciteWait(30);
			puchpge.clickpuitmsavebtn();
			impliciteWait(30);
		 
	 }
	 private void Getpurchaseno(String puno) throws InterruptedException {
		String newpno=driver.findElement(By.xpath("//*[@id='fixtable']/tbody[1]/tr/td[2]/div")).getText();
		impliciteWait(30);
		if(puno.equals(newpno))
		{
			logger.info("--------purchase order created successfully!!------");
			Assert.assertTrue(true);
		}
		else
		{
			logger.info("----------purchase order creaed failed-------------");
			Assert.assertTrue(false, "----------something went wrong!Purchase order created failed!--------------------");
		}
		
	}
	
	public String Getlastvendorname() throws InterruptedException
		{
			List<WebElement>vndrlst=driver.findElements(By.xpath("//table[@id='vendortable']//tbody//tr//td[2]"));
			
			impliciteWait(30);
			int vndrlstcnt=vndrlst.size();
			WebElement elem=driver.findElement(By.xpath("//table[@id='vendortable']/tbody//tr["+vndrlstcnt+"]//td[2]"));
			String vendorname=elem.getText();
			return vendorname;
		}
		
		
@Test
public void PurchaseOrder_Approval() throws InterruptedException
{
	puchpge=new PurchasePage(driver);
	 puchpge.clickpurchasemenu();																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																									
	 logger.info("------click purchase Menu-----------");
	 puchpge.clickpurchaseorders();
	 logger.info("------click purchase Orders--------------------------");
	String editpno=Getlastcreatedpuno();
	impliciteWait(30);
	try {
	if(puchpge.Getpostatus().equals("Approval needed")||puchpge.Getelementstatus() == true)
	{
	puchpge.clickpoactionmenu();
	impliciteWait(30);
	puchpge.Clickrateapprove();
	impliciteWait(30);
	}
	 if(puchpge.Getelementstatus() == true)
	{
		logger.info("------status is Draft -------------");
		puchpge.clickdraftstatus();
		impliciteWait(30);
		AlertHelper alrt=new AlertHelper(driver);
		alrt.AcceptAlertIfPresent();
		logger.info("------status changed to saved -------------");
	}
	else
	{
		logger.info("------status is saved. -------------");
	}
	}
	catch(Exception ex)
	{
		logger.info("-------Status is saved.--------------");
	}
}
	 
@Test
public void PurchaseOrder_Bill() throws InterruptedException
{
	mstr=new Masterpage(driver);
	 mstr.clicksettingsmenu();
	 impliciteWait(30);
	 logger.info("----------user click settings-----------");
	 cmpnypge=new CompanyPage(driver);
	 cmpnypge.clickcompany();
	 impliciteWait(30);
	 logger.info("----------user click company-----------");
	 String cmpnyname=cmpnypge.getlastcmpnyname();
	 impliciteWait(30);
	 whse=new WarehousePage(driver);
	 whse.clickwarehousemenu();
	 impliciteWait(30);
	 whse.clickwarehouseoption();
	 impliciteWait(30);
	String whsename=whse.getwarehousename();
	impliciteWait(30);
 	con=new Config(pr);
 	whse.whassignee(con.Getcompanyusername());
 	impliciteWait(30);
	puchpge=new PurchasePage(driver);
	 puchpge.clickpurchasemenu();
	 impliciteWait(30);
	 logger.info("------click purchase Menu-----------");
	 puchpge.clickpurchaseorders();
	 impliciteWait(30);
	 logger.info("------click purchase Orders--------------------------");
	String editpno=Getlastcreatedpuno();
	impliciteWait(30);
	try
	{
	if(puchpge.Getposavedstatus().equals("Saved"))
	{
		 puchpge.clickpurchasemenu();
		 impliciteWait(30);
		 logger.info("------click purchase Menu-----------");
		 puchpge.clickpurchasebill();
		 impliciteWait(30);
		 logger.info("------click purchase Bill--------------------------");
		 puchpge.clickaddbill();
		 impliciteWait(30);
		 logger.info("-----click add bill-----------------");
		 puchpge.clickselcmpnybill();
		 impliciteWait(30);
		 logger.info("-------select company-----------");
		 puchpge.typevalue(cmpnyname);
		 impliciteWait(30);
		// puchpge.typeselcmpny(cmpnyname);
		 puchpge.clickpubill();
		 impliciteWait(30);
		 puchpge.typevalue(editpno);
		 impliciteWait(30);
		 String bilno="billno"+RandomStringUtils.randomNumeric(2);
		 impliciteWait(30);
		 puchpge.typebillno(bilno);
		 impliciteWait(30);
		 puchpge.clickselwarehouse();
		 impliciteWait(30);
		 puchpge.typevalue(whsename);
		 impliciteWait(30);
		 puchpge.typequantity("1");
		 impliciteWait(30);
		 js=new JavascriptHelper(driver);
		 js.scrollDownByPixel();
		 impliciteWait(30);
		 puchpge.clickpubillcreatebutton();
		 impliciteWait(30);
	}
	}
catch (Exception e) {
	logger.info("--------Status is not saved, so you cannot bill--------");
}


}

@Test
	 public void CreateWarehouse() throws InterruptedException, AWTException
	 {
		 LocalDate Today_date=java.time.LocalDate.now();	
		 WarehousePage wh=new WarehousePage(driver);
		 wh.clickwarehousemenu();
		 impliciteWait(30);
		 wh.clickwarehouseoption();
		 impliciteWait(30);
		 wh.clickaddwarehouse();
		 impliciteWait(30);
		 String whnme="BHI warehouse"+RandomStringUtils.randomAlphabetic(2)+Today_date;
		 wh.typewarehousename(whnme);
		 String whplace="whplace"+RandomStringUtils.randomAlphabetic(2);
		 wh.typewarehouseplace(whplace);
		 con=new Config(pr);
		 wh.selwarehouseinchrge(con.Getcompanyusername());//Getcompanyusername()
		 selassgnto(con.Getcompanyusername());
		 impliciteWait(30);
		 wh.typewhaddr();
		 js=new JavascriptHelper(driver);
		 js.scrollDownByPixel();
		 wh.clickcrestebtn();
		 impliciteWait(30);
		 String newwh=Getnewwarehouse();
		 impliciteWait(30);
		 if(newwh.equals(whnme))
		 {
			 logger.info("-------new warehouse created successfully!!!------");
			 Assert.assertTrue(true);
		 }
		 else
		 {
			 logger.info("---------warehouse could not created---------------");
			 Assert.assertTrue(false, "something went wrong, warehouse created failed");
		 }
		 
	 }
	  ---*/
	/*
	 @Test
	 public void PurchaseOrder_BillwithoutPO() throws InterruptedException, AWTException
	 {
		 vndrpage=new VendorPage(driver);
		  vndrpage.clickvendorsmenu();
		  impliciteWait(30);
		  vndrpage.clickvendorslist();
		  impliciteWait(30);
		  String vndrnme=vndrpage.Getvndrname();
		  impliciteWait(30);
		mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 impliciteWait(30);
		 logger.info("----------user click settings-----------");
		  cmpnypge=new CompanyPage(driver);
		 cmpnypge.clickcompany();
		 impliciteWait(30);
		 logger.info("----------user click company-----------");
		 String cmpnyname=cmpnypge.getlastcmpnyname();
		 impliciteWait(30);
		 mstr.clicksettingsmenu();
		  impliciteWait(30);
		 ProjectcreationPage pjtpge=new ProjectcreationPage(driver);
		 pjtpge.clicksettingspjt();
		 impliciteWait(30);
		 String pjtnme=pjtpge.getlastprojectname();
		 impliciteWait(30);
		  whse=new WarehousePage(driver);
		 whse.clickwarehousemenu();
		 impliciteWait(30);
		 whse.clickwarehouseoption();
		 impliciteWait(30);
		String whsename=whse.getwarehousename();
		impliciteWait(30);
		con=new Config(pr);
	 	whse.whassignee(con.Getcompanyusername());
	 	impliciteWait(30);
	 	js=new JavascriptHelper(driver);
		 js.scrollDownByPixel();
		 whse.clickwhsavebtn();
		 impliciteWait(30);
		puchpge=new PurchasePage(driver);
		 puchpge.clickpurchasemenu();
		 impliciteWait(30);
		 logger.info("------click purchase Menu-----------");
		 puchpge.clickpurchasebill();
		 impliciteWait(30);
		 puchpge.clickaddbillwithoutpo();
		 impliciteWait(30);
		 puchpge.selpowithoutpocmpny(cmpnyname);//cmpnyname
		 impliciteWait(30);
		 puchpge.selpowithoutpopjt(pjtnme);
		 Thread.sleep(3000);
		 puchpge.selpowithoutpoexphead();
		 impliciteWait(30);
		 puchpge.selpowithoutpovndr(vndrnme);
		 impliciteWait(30);
		// String newwh=Getnewwarehouse();
		 puchpge.selpowithoutpowarehse(whsename);
		 impliciteWait(30);
		 puchpge.typebillno();
		 impliciteWait(30);
		// puchpge.clickitmwithoutpo();
		 //Thread.sleep(3000);
		//driver.findElement(By.xpath("//*[@id='select2-description-container']")).click();
		//impliciteWait(30);
		 puchpge.selitmwithoutpo();
		 Thread.sleep(3000);
		 puchpge.typeqnty("1");
		 impliciteWait(30);
		 puchpge.typewithoutpobillrate("1");
		 impliciteWait(30);
		 puchpge.selunits("nos");
		 impliciteWait(30);
		 js=new JavascriptHelper(driver);
		 js.scrollDownByPixel();
		 impliciteWait(30);
		 js.scrollDownByPixel();
		 impliciteWait(30);
		 puchpge.clickwithoutpobillsave();
		 impliciteWait(30);
	 }
*/
		// puchpge.clickitmwithoutpo();
		// impliciteWait(30);
		// puchpge.typeitem(warehseitem);
		// impliciteWait(30);

///*--	
	 @Test
	 public void WarehouseReceiptAdd() throws InterruptedException, AWTException
	 {
		 
		 puchpge=new PurchasePage(driver);
			puchpge.clickpurchasemenu();																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																									
			 logger.info("------click purchase Menu-----------");
			 puchpge.clickpurchasebill();
			 logger.info("------click purchase Bill--------------------------");
		String pubillno=puchpge.Getpubillno();
		 impliciteWait(30);
		String warehousename=puchpge.Getpubillwarehouse();
		 con=new Config(pr);
		String clrknme=con.GetAssignedusername();//con.GetAssignedusername();
		 WarehousePage wh=new WarehousePage(driver);
		 wh.clickwarehousemenu();
		 impliciteWait(30);
		 wh.clickwarehouseoption();
		 impliciteWait(30);
		 LocalDate Today_date=java.time.LocalDate.now();	
		// WarehousePage wh=new WarehousePage(driver);
		// wh.clickwarehousemenu();
		 impliciteWait(30);
		 String newwh=Getnewwarehouse();
		 wh.clickwarehousemenu();
		 impliciteWait(30);
		 wh.clickwhreceipt();
		 impliciteWait(30);
		 wh.clickaddreceipt();
		 impliciteWait(30);
		 wh.clickselwh();
		 wh.typwhname(warehousename);//newwh
		 impliciteWait(30);
		 wh.clickreceiptclrk();
		  wh.selwhrecptclrk(clrknme);
		 impliciteWait(30);
		 //wh.typclrkname(con.Getcompanyusername());
		
		 String receiptno="Rc_"+RandomStringUtils.randomNumeric(4);
		 wh.typereceiptno(receiptno);
		 impliciteWait(30);
		 wh.clicktransfertype();
		 impliciteWait(30);
		 wh.typetransfertype("Purchase Bill");
		 impliciteWait(30);
		 wh.clickpubill();
		 //String pubillno="pubill"+RandomStringUtils.randomNumeric(3);
		 wh.selwarepurchbill(pubillno);
		 impliciteWait(30);
		 wh.typermks("Wharehouse receipt created!!!");
		 impliciteWait(30);
		 WebElement elem=driver.findElement(By.xpath("//*[@id='receivedquantity_0']//input"));
		 Actions act=new Actions(driver);
		 act.moveToElement(elem);
		 impliciteWait(30);
		  wh.typewhquantity();
		 impliciteWait(30);
		// wh.typewhacceptedquantity();
		 //impliciteWait(30);
		 wh.typewhrmks();
		 impliciteWait(30);
		 js=new JavascriptHelper(driver);
		 js.scrollDownByPixel();
		 impliciteWait(30);
		 wh.clickcreatewhrbtn();
		 impliciteWait(30);
	 }
	//*/
	 @Test
	 public void WarehouseReceiptdespatchadd() throws InterruptedException, AWTException
	 {
		
		 ReportDownloadPage rptdwnld=new ReportDownloadPage(driver);
		rptdwnld.Clickreportmenu();
		 impliciteWait(30);
		 rptdwnld.clickstockstatusreport();
		 impliciteWait(30);
		 logger.info("------click stock status report-------");
		 String warehousename=rptdwnld.Getwarehousename();
		 impliciteWait(30);
		 WarehousePage wh=new WarehousePage(driver);
		  wh.clickwarehousemenu();
		 impliciteWait(30);
		 wh.clickwarehouseoption();
		 impliciteWait(30);
		 String newwh=Getnewwarehouse();
		 impliciteWait(30);
		 String whto=Getnewwarehouseto();
		 impliciteWait(30);
		 wh.clickwarehousemenu();
		 impliciteWait(30);
		 wh.clickaddespatch();
		 impliciteWait(30);
		  wh.clickaddespatchbtn();
		  impliciteWait(30);
		  wh.clickchoosewh();
		  impliciteWait(30);
		 wh.searchwh(warehousename);
		impliciteWait(30); 
		 logger.info("--------Getting warehouse where the stock is available--------------");
		 wh.clickchoosewhto();
		 impliciteWait(30);
		 wh.searchwhto(whto);
		 impliciteWait(30);
		 impliciteWait(30);
		 wh.clickclrkreceipt();
		 impliciteWait(30);
		 con=new Config(pr);
		 wh.searchclerk(con.GetAssignedusername());//Getcompanyusername()
		 impliciteWait(30); 
		 wh.typedespatchno("desp2345"+RandomStringUtils.randomNumeric(2));
		 impliciteWait(30);
		 wh.typedespatchrmks("Despatchrmks");
		 Thread.sleep(3000);
		 logger.info("-----------");
		 wh.seldespatchitm();
		 impliciteWait(30);
		 wh.clickdespatchitm();
		 impliciteWait(30);
		//wh.searchdespatchitm(despatchitm);
		// System.out.println("Despatch item "+despatchitm);
		 impliciteWait(30); 
		 wh.typedesquantity("1");
		 impliciteWait(30);
		 wh.typedesrmks("wh despatch remarks");
		 impliciteWait(30);
		 wh.clickwhdespatchsavebtn();
		 impliciteWait(30);
	 }
	 public void selassgnto(String expuser)
		{
			List<WebElement> userlist=driver.findElements(By.xpath("//*[@id='Warehouse_assigned_to']//li"));
			int userlistcnt=userlist.size();
			//String expuser=con.GetAssignedusername();//Getcompanyusername()
			for(int i=1;i<=userlistcnt;i++)
			{
			String lstdusernme=driver.findElement(By.xpath("//*[@id='Warehouse_assigned_to']//li["+i+"]//label")).getText();
			if(expuser.equals(lstdusernme))
			{
				WebElement elem=driver.findElement(By.xpath("//*[@id='Warehouse_assigned_to']//li["+i+"]//input"));
				if(!elem.isSelected())
				{
				driver.findElement(By.xpath("//*[@id='Warehouse_assigned_to']//li["+i+"]//input")).click();
				}
			}
			}
		} 
	 public String Getnewwarehouse()
	 {
		 String whname=driver.findElement(By.xpath("//*[@id='myTable']//tbody//tr[1]//td[2]")).getText();
		 return whname;
	 }
	 public String Getnewwarehouseto()
	 {
		 String whname=driver.findElement(By.xpath("//*[@id='myTable']//tbody//tr[2]//td[2]")).getText();
		 return whname;
	 }
	 public String Getlastcreatedpuno()
	 {
	 	return driver.findElement(By.xpath("//*[@id='fixtable']/tbody[1]/tr/td[2]/div")).getText();
	 }
	 @AfterMethod
	 public void Logout() throws InterruptedException
	 {
	 	 
	 	   logout=new LogoutPage(driver);
	 	  logout.clickusericon();
	 	  logout.clickLogout();
	 	  impliciteWait(30);
	 }
	 
}
