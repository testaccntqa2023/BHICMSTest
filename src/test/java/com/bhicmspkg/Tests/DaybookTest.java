package com.bhicmspkg.Tests;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.util.List;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.bhicmspkg.Config.Config;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Pages.CashbalancePage;
import com.bhicmspkg.Pages.CompanyPage;
import com.bhicmspkg.Pages.DayBookPage;
import com.bhicmspkg.Pages.HomePage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.Pages.Masterpage;
import com.bhicmspkg.Pages.ProjectcreationPage;
import com.bhicmspkg.Pages.PurchasePage;
import com.bhicmspkg.Pages.SubcontractorPage;
import com.bhicmspkg.Pages.VendorPage;
import com.bhicmspkg.TestBase.TestBase;

public class DaybookTest extends TestBase{
	 Masterpage mstr;
	 DayBookPage daybookpge;
	 CompanyPage cmpnypge;
	 PurchasePage puchpge;
	 JavascriptHelper js;
	 VendorPage vndrpage;
	 SubcontractorPage subcntr;
	 ProjectcreationPage pjtpge;
	 WharehouseTest_pmwbwrwd whtst;
	 Robot robo;
	Config con;
	 PurchaseTest puchtest;
		private static Logger logger=LoggerHelper.getLogger(DaybookTest.class);
		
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
		 public void DaybookCashtransaction() throws InterruptedException, IOException, AWTException
		 {		
						
			 Daybook_AddEntries();
			 impliciteWait(30);
		 	 daybookpge.seldbtranshead("Cash");
		 	impliciteWait(50);
		 	 daybookpge.typedaybookdescr();
		 	 impliciteWait(50);
		 	 daybookpge.seldbpurtype("Full Paid");
		 	impliciteWait(90);
		 	daybookpge.clickdbaddbtn();
		 	impliciteWait(50);
		 	logger.info("-------Daybook cash transaction done successfully!!-----------");
		 	
	 		//Assert.assertTrue(true);
		 }
	 
		 @Test
		 public void DaybookCredittransaction() throws InterruptedException, IOException, AWTException
		 {
			
			 Daybook_AddEntries();
			 impliciteWait(30);
			 impliciteWait(30);
		 	 daybookpge.seldbtranshead("Credit");
		 	impliciteWait(30);
		 	 daybookpge.typedaybookdescr();
		 	 impliciteWait(30);
		 	daybookpge.clickdbaddbtn();
		 	impliciteWait(50);
		 	logger.info("-------Daybook Credit transaction done successfully!!-----------");
		 	
	 		//Assert.assertTrue(true);
		 }
		 //Date :-16-09-2022
		 //New feature - If you want to add daybook entry before you should create warehouse receipt for the purchase bill
		 public void CreatewarehousereceptForBill()
		 {
			 
		 }
		 	
		 public void Daybook_AddEntries() throws InterruptedException, IOException, AWTException
		 {
			Config  con=new Config(pr);
			 String cmpnyname= con.Getcompanyname();
			 String pjtname=con.Getactionproject();
			 String vndrname =con.Getvendorname();
			 robo=new Robot();
			 robo.keyPress(KeyEvent.VK_CONTROL);
			 robo.keyPress(KeyEvent.VK_MINUS);
			 impliciteWait(30);
			 robo.keyRelease(KeyEvent.VK_CONTROL);
			 impliciteWait(30);
			 robo.keyRelease(KeyEvent.VK_MINUS);
			 impliciteWait(30);
			 puchpge=new PurchasePage(driver);
			 String lastbillno=puchpge.Getpubillno1();
			impliciteWait(30);
			String lastbillvndr=puchpge.Getpubillvndrname();
			impliciteWait(30);
			 daybookpge=new DayBookPage(driver);
		 	 daybookpge.clickdaybook();
		 	impliciteWait(30);
		 	daybookpge.clickdaybookadd();
		 	impliciteWait(30);
		 	daybookpge.clickdaybookselcmpny();
		 	Thread.sleep(2000);
		 	impliciteWait(30);
		 	daybookpge.typevalue(cmpnyname);
		 	Thread.sleep(2000);
		 	 daybookpge.seldayproject(pjtname);
		 	Thread.sleep(2000);
		 	daybookpge.seldbbillno(lastbillno);
		 	Thread.sleep(2000);
		 	// daybookpge.seldbbillno();
		 	impliciteWait(30);
		 	 js=new JavascriptHelper(driver);
			 js.scrollDownByPixel();
			 Thread.sleep(2000);
			
			 
		 }
 	 
	 @Test
		 public void Daybook_AddEntriesCheque() throws InterruptedException, IOException, AWTException
		 {
		 	 con=new Config(pr);
		 String cmpnyname= con.Getcompanyname();
			    // cmpnypge=new CompanyPage(driver);
			// String cmpnyname=cmpnypge.Getcompanyname();
			 impliciteWait(30);
			 System.out.println("company name "+cmpnyname);
			 impliciteWait(30);
			 mstr=new Masterpage(driver);
			 mstr.clicksettingsmenu();
			 impliciteWait(30);
			 mstr.clickbankname();
			 impliciteWait(30);
			 String bank=mstr.getbankname(cmpnyname);
			 impliciteWait(30);
						 
			 Daybook_AddEntries();
			 impliciteWait(30);
		 	 daybookpge.seldbtranshead("Cheque/Online Payment");
		 	impliciteWait(30);
		 	 daybookpge.typedaybookdescr();
		 	 impliciteWait(30);
		 	 daybookpge.seldbpurtype("Full Paid");
		 	impliciteWait(30);
		 	 daybookpge.seldbbank1(bank);
		 	impliciteWait(30);
		 	 daybookpge.typechkno();
		 	impliciteWait(30);
		 	daybookpge.clickdbaddbtn();
		 	impliciteWait(30);
		 	//String daybookbillno=daybookpge.resultbillno();
		 	//impliciteWait(30);
		/* 	if(daybookbillno.equals(lastbillno))
		 	{
		 		logger.info("-------Daybook entries added successfully!!-----------");
		 		Assert.assertTrue(true);
		 	}
		 	else
		 	{
		 		logger.info("--------Daybook entries added failed!!----------");
		 		captureScreen(driver, "------Daybook entries added failed!!----------");
		 		Assert.assertTrue(false, "------Daybook entries added failed!!----------");
		 	}*/
}	
	 
 
		 
		 @Test
		 public void Daybookbankreconciliation() throws InterruptedException, IOException
		 {
			 mstr=new Masterpage(driver);
			 logger.info("----------user click settings-----------");
			  con=new Config(pr);
			 String cmpnyname= con.Getcompanyname();
			 impliciteWait(30);
			 mstr.clicksettingsmenu();
			 impliciteWait(30);
			 mstr.clickbankname();	
			 impliciteWait(30);
		 String bankname=mstr.getbankname(cmpnyname);
			 impliciteWait(30);
			 mstr.clicksettingsmenu();
			 impliciteWait(30);
			 mstr.clickcashbalance();
			 impliciteWait(30);
			 js=new JavascriptHelper(driver);
			 js.scrollDownByPixel();
			 impliciteWait(30);
			 String closingbalance1=mstr.Getclosingbalance1(bankname,cmpnyname);
			 impliciteWait(60);
			 String closebalance=closingbalance1.replaceAll("[^0-9.]", "");
			// int closebalancexpense=(int)Double.parseDouble(closebalance.toString());
			 Double closebalancexpense=(Double)Double.parseDouble(closebalance.toString());
			 impliciteWait(30);
			 System.out.println("Closing balance is"+closebalancexpense);
			 impliciteWait(30);
			  daybookpge=new DayBookPage(driver);
			 daybookpge.clickdaybook();
			 impliciteWait(30);
			String amount= daybookpge.Getdaybookamnt();
			impliciteWait(30);
			String daybookamount=amount.replaceAll("[^0-9.]", "");
			Double daybookexpense=(Double)Double.parseDouble(daybookamount.toString());
			 impliciteWait(30);
			String chqno=daybookpge.Getchecqueno();//get cheque no
			impliciteWait(30);
			 mstr=new Masterpage(driver);
			 mstr.clicksettingsmenu();
			 HomePage homepge=new HomePage(driver);
			// homepge.clickhomebtn();
			 mstr.clickbnkreconciliation();
			 impliciteWait(30);
     		// homepge.clickpendingreconciiation();
			// impliciteWait(30);
			 homepge.switchWindow();
			 impliciteWait(30);
			 homepge.selreconcompany(cmpnyname);
			 impliciteWait(30);
			 homepge.clickgobtn();
			 impliciteWait(30);
			 homepge.typeadddate(chqno);//check with cheque no for reconciliation before type date to reconciliation
			 impliciteWait(30);
			 impliciteWait(30);
			 js=new JavascriptHelper(driver);
			 js.scrollDownByPixel();
			 impliciteWait(30);
			 homepge.clicksavebutton();
			 Thread.sleep(2000);
			 Masterpage mstr=new Masterpage(driver);
			 mstr.clicksettingsmenu();
			 impliciteWait(70);
			 mstr.clickcashbalance();
			 impliciteWait(30);
			 CashbalancePage cashblncpge=new CashbalancePage(driver);
			 Double  Actclosingbalance=closebalancexpense-daybookexpense;//add in pureturn
			 impliciteWait(50);
			 System.out.println("Closing amount is  "+Actclosingbalance);
			 impliciteWait(30);
			 String ARclosingbalance1=mstr.Getclosingbalance1(bankname,cmpnyname);
			 impliciteWait(30);
			 String ARclosebalance=ARclosingbalance1.replaceAll("[^0-9.]","");
			 Double ARclosebalancexpense=(Double)Double.parseDouble(ARclosebalance.toString());
			 System.out.println("Closing balance is"+ARclosebalancexpense);
			 impliciteWait(30);
			 
			 if(Actclosingbalance.equals(ARclosebalancexpense))
			 {
				 logger.info("-----Reconciliation done successfully and closing balance is correct-------");
				 Assert.assertTrue(true);
			 }
			 else
			 {
				 logger.info("------something went wrong!-----------");
				 Assert.assertTrue(false,"--something went wrong!--Reconciliation/cash balance calculation validation failed");
			 }
			
	 }
		
public String Getlastcreatedpuno()
		 {
		 	return driver.findElement(By.xpath("//*[@id='fixtable']/tbody[1]/tr/td[2]/div")).getText();
		 }
public void PurchaseTest() throws InterruptedException
{
	mstr=new Masterpage(driver);
	 Config  con=new Config(pr);
	  String cmpnyname=con.Getcompanyname();
	 impliciteWait(30);
	 impliciteWait(30);
	 System.out.println("company name "+cmpnyname);
	 String pjtnme=con.Getactionproject();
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
	 puchpge.selpjt(pjtnme);
	// puchpge.selpurproject();
	// impliciteWait(30);
	// puchpge.typevalue(pjtnme);
	// impliciteWait(30);
	 logger.info("------user select the project--------------------------");
	 //puchpge. selpowithoutpoexphead2();
	puchpge.selpowithoutpoexphead1("Painting");
	// puchpge.selpurchexpehead();
	 impliciteWait(30);
	//puchpge.selpurchexpehead();
	// impliciteWait(30);
	 //  String expensehead=driver.findElement(By.xpath("//*[@id='select2-expense_head-container']")).getText();
	  //puchpge.typevalue(expensehead);
	 //impliciteWait(30);
	 logger.info("------user select the expense head--------------------------");
	 puchpge.selpurvendor();
	 impliciteWait(30);
	 puchpge.typevalue(vendorname);
	 impliciteWait(30);
	 logger.info("------user select the vendor--------------------------");
	 String puno="Pno"+RandomStringUtils.randomAlphabetic(2)+RandomStringUtils.randomNumeric(2);
	 puchpge.typepurchaseno(puno);
	 logger.info("------user type the purchase number--------------------------");
	 puchpge.typecontno("89"+RandomStringUtils.randomNumeric(8));
	 puchpge.typedelivrydate();
	 impliciteWait(30);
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
public String Getlastvendorname() throws InterruptedException
{
	List<WebElement>vndrlst=driver.findElements(By.xpath("//table[@id='vendortable']//tbody//tr//td[2]"));
	
	impliciteWait(30);
	int vndrlstcnt=vndrlst.size();
	WebElement elem=driver.findElement(By.xpath("//table[@id='vendortable']/tbody//tr["+vndrlstcnt+"]//td[2]"));
	String vendorname=elem.getText();
	return vendorname;
}
/*
@Test
public void AddPurchasereturntodaybookBycash() throws InterruptedException, AWTException
{
	
	PurchaseTest puchtest=new PurchaseTest();
	puchtest.PurchaseOrderCreation();
	impliciteWait(30);
	puchtest.PurchaseOrder_Approval();
	impliciteWait(30);
	puchtest.PurchaseOrder_Bill();
	impliciteWait(30);
	puchpge=new PurchasePage(driver);
	
	String lastbillno=puchpge.Getpubillno1();
	impliciteWait(30);
	String lastbillvndr=puchpge.Getpubillvndrname();
	impliciteWait(30);
	 puchtest=new PurchaseTest();
	puchtest.Purchase_Return();
	impliciteWait(30);
	puchpge=new PurchasePage(driver);
	puchpge.Gotopurchasereturn();
	//.clickpurchaseaddreturn();
	//puchpge.searchpurrtrnno();
	//puchpge.clickgobtn();
	 String returnno=puchpge.Getreturnno(lastbillno);
	impliciteWait(30);
	cmpnypge=new CompanyPage(driver);
	 String cmpnyname=cmpnypge.Getcompanyname();
	 impliciteWait(30);
	 System.out.println("company name "+cmpnyname);
	 impliciteWait(30);
	 pjtpge=new ProjectcreationPage(driver);
	 //String pjtnme=pjtpge.Getprojectname();
	 String pjtnme=pjtpge.Getlastprojectname(cmpnyname);
	 impliciteWait(30);
	 vndrpage=new VendorPage(driver);
	 vndrpage.clickvendorsmenu();
	  impliciteWait(30);
	  vndrpage.clickvendorslist();
	  impliciteWait(30);
	  String vndrnme=vndrpage.getvndorname(cmpnyname);
	  impliciteWait(30);
	//  vndrpage.clickvendoredit(lastbillvndr);
	 // impliciteWait(30);
	 // js=new JavascriptHelper(driver);
	 // js.scrollDownByPixel();
	 // impliciteWait(30);
	//  vndrpage.selcompany(cmpnyname);
	 // impliciteWait(30);
	 // js=new JavascriptHelper(driver);
	// js.scrollDownByPixel();
	//impliciteWait(30);
	 // vndrpage.clickvndrsavebtn();
	 // impliciteWait(30);
	  daybookpge=new DayBookPage(driver);
 	 daybookpge.clickdaybook();
 	impliciteWait(30);
 	daybookpge.clickdaybookadd();
 	impliciteWait(30);
 	daybookpge.clickdaybookselcmpny();
 	impliciteWait(30);
 	daybookpge.typevalue(cmpnyname);
 	 impliciteWait(30);
 	 daybookpge.seldayproject(pjtnme);
 	 impliciteWait(30);
 	 daybookpge.seldbbillno(returnno);
 	impliciteWait(30);
 	 daybookpge.seldbtranshead("Cash");
 	impliciteWait(30);
 	daybookpge.typedaybookdescr();
 	impliciteWait(30);
 	 daybookpge.seldbpurtype("Full Paid");
 	impliciteWait(30);
 	daybookpge.clickdbaddbtn();
 	logger.info("Purchase return to daybook add successfully!!!");
 	 
}
*/
@AfterMethod
public void Logout() throws InterruptedException
{
	  LogoutPage logout=new LogoutPage(driver);
	  logout.clickusericon();
	  logout.clickLogout();
	  impliciteWait(30);
}

}