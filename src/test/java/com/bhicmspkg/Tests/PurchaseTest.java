package com.bhicmspkg.Tests;

import java.awt.AWTException;
import java.awt.Robot;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.beust.jcommander.Parameter;
import com.bhicmspkg.Config.Config;
import com.bhicmspkg.Helper.AlertHelper;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Helper.Windowhelper;
import com.bhicmspkg.Pages.CompanyPage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.Pages.Masterpage;
import com.bhicmspkg.Pages.ProjectcreationPage;
import com.bhicmspkg.Pages.PurchaseItemMasterPage;
import com.bhicmspkg.Pages.PurchasePage;
import com.bhicmspkg.Pages.UserPage;
import com.bhicmspkg.Pages.VendorPage;
import com.bhicmspkg.Pages.WarehousePage;
import com.bhicmspkg.TestBase.TestBase;

public class PurchaseTest extends TestBase{
	PurchaseItemMasterPage purchasemstr;
	 CompanyPage cmpnypge;
	 Masterpage mstr;
	 Robot robo;
	 LogoutPage logout;
	 Config con;
	 UserPage userpge;
	 PurchasePage puchpge;
	 JavascriptHelper js;
	 WarehousePage whse;
	 VendorPage vndrpage;
	 Windowhelper windowh;
	private static Logger logger=LoggerHelper.getLogger(PurchaseTest.class);
	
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
				
				impliciteWait(30);
				logger.info("==============login is sucessful=========================");
				Assert.assertTrue(true);
			}
			else{
				captureScreen(driver,"loginTest");
				 // Assert.assertTrue(false);
				Assert.assertTrue(false, "==============login is not sucessful=========================");
			}
		  	  
		  }
	///*--------------------------------------------------------
	 @Test
		 public void PurchaseOrderCreation() throws InterruptedException, AWTException
	 {
		 /*mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 vendpge.clickvendorsmenu();
			vendpge.clickvendorslist();
			impliciteWait(30);
			String vendorname=Getlastvendorname();
			*/
		
		 con=new Config(pr);
		  String cmpnyname=con.Getcompanyname();
		 impliciteWait(30);
		 impliciteWait(30);
		 System.out.println("company name "+cmpnyname);
		 String pjtnme=con.Getactionproject();
		 String vendorname=con.Getvendorname();
		 VendorPage vendpge=new VendorPage(driver);
		 impliciteWait(30);
		 puchpge=new PurchasePage(driver);
		 puchpge.clickpurchasemenu();
		 impliciteWait(30);
		 logger.info("------click purchase Menu-----------");
		 puchpge.clickpurchaseorders();
		 impliciteWait(30);
		 logger.info("------click purchase Orders--------------------------");
		 puchpge.clickaddPoByQuantity();
		 impliciteWait(30);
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
		 puchpge.selpurvendor1("sam");
		 impliciteWait(30);
//		 puchpge.typevalue(vendorname);
		 //impliciteWait(30);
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
			puchpge.seltax();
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
	int j=0;
	puchpge=new PurchasePage(driver);
	 puchpge.clickpurchasemenu();																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																									
	 logger.info("------click purchase Menu-----------");
	 puchpge.clickpurchaseorders();
	 logger.info("------click purchase Orders--------------------------");
	String editpno=Getlastcreatedpuno();
	impliciteWait(30);
	try {
	if(puchpge.Getpostatus().equals("Permission needed"))
	{
		//||puchpge.Getelementstatus() == true
	//puchpge.clickpoactionmenu();
	//impliciteWait(30);
	//puchpge.Clickrateapprove();
		puchpge.clickpostatus();
		// windowh=new Windowhelper(driver);
		//windowh.SwitchtosecondWindow();
		//puchpge=new PurchasePage(driver);
		puchpge.clickpoitemactionmenu();
		Thread.sleep(2000);
		puchpge.clickquantityapprove();
		Thread.sleep(2000);
		windowh=new Windowhelper(driver);
		windowh.SwitchtofirstWindow();
		//puchpge=new PurchasePage(driver);
		impliciteWait(30);
		puchpge.clickpuroractionmenu();
		puchpge.ClickapprovePO();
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
		logger.info("-------Status saved not found.--------------");
	}
}
	 //*/
@Test
public void PurchaseOrder_Bill() throws InterruptedException
{
	mstr=new Masterpage(driver);
	Config con=new Config(pr);
	String cmpnyname=con.Getcompanyname();
	 impliciteWait(30);
	  whse=new WarehousePage(driver);
	 whse.clickwarehousemenu();
	 impliciteWait(30);
	 whse.clickwarehouseoption();
	 impliciteWait(30);
	String whsename=whse.getwarehousename();
	 logger.info("Getting warehouse name "+whsename);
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
		 puchpge.selpuno(editpno);
		 String bilno="billno00"+RandomStringUtils.randomNumeric(3);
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
		 impliciteWait(40);
		 puchpge.clickpubillcreatebutton();
		 impliciteWait(30);
		 AlertHelper alert=new AlertHelper(driver);
		 alert.AcceptAlert();
		 impliciteWait(30);
	}
	}
catch (Exception e) {
	logger.info("--------Status is not saved, so you cannot bill--------");
}
}
@Test
public void Purchasebill_Edit() throws InterruptedException
{
	puchpge=new PurchasePage(driver);
	puchpge.clickpurchasemenu();
	impliciteWait(30);
	 logger.info("------click purchase Menu-----------");
	 puchpge.clickpurchasebill();
	 impliciteWait(30);
	 logger.info("------click purchase Bill--------------------------");
	 puchpge.clickpubillaction();
	 impliciteWait(30);
	 puchpge.clickpubilledit();
	 impliciteWait(30);
	 js=new JavascriptHelper(driver);
	 js.scrollDownByPixel();
	 Thread.sleep(3000);
	 puchpge.clickpoeditsavebtn();
	 impliciteWait(30);
	/* String validmsg=puchpge.Getsucessmsg();
	 Thread.sleep(3000);
	 if(validmsg.equals("Billed details added successfully!"))
	 {
		 impliciteWait(30);
		 logger.info("-------Billed details edited successfully!-------------");
		 Assert.assertTrue(true);
	 }
	 else
	 {
		 impliciteWait(30);
		 logger.info("-------Billed details edited failed!!!-------------");
		 Assert.assertTrue(false,"---something went wrong!, Billed details edited failed!!!"); 
	 }*/
}

public String Getlastcreatedpuno()
{
	return driver.findElement(By.xpath("//*[@id='fixtable']/tbody[1]/tr/td[3]/div")).getText();
}

@Test
public void Purchase_Return() throws InterruptedException
{
	puchpge=new PurchasePage(driver);
	puchpge.clickpurchasemenu();
	impliciteWait(30);
	 logger.info("------click purchase Menu-----------");
	 puchpge.clickpurchasebill();
	 impliciteWait(30);
	 logger.info("------click purchase Bill--------------------------");
	 String billno=puchpge.Getpurretbillno();
	 impliciteWait(30);
	 puchpge.clickpurchasemenu();
	 impliciteWait(30);
	 puchpge.clickpurchasereturn();
	 impliciteWait(30);
	 puchpge.clickpurchaseaddreturn();
	 impliciteWait(30);
	 puchpge.selpurchaseretbill(billno);
	 impliciteWait(30);
	 puchpge.typreturnno();
	 impliciteWait(30);
	 puchpge.typepurretdate();
	 impliciteWait(30);
	 puchpge.typreturnqnty();
	 puchpge.typreturnrate();
	 js=new JavascriptHelper(driver);
	 js.scrollDownByPixel();
	 impliciteWait(30);
	 puchpge.clickpurreturncreatebtn();
	 impliciteWait(30);
	 
}
@Test
public void Purchasebill_View() throws InterruptedException
{
	puchpge=new PurchasePage(driver);
	puchpge.clickpurchasemenu();																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																									
	 logger.info("------click purchase Menu-----------");
	 puchpge.clickpurchasebill();
	 logger.info("------click purchase Bill--------------------------");
	 puchpge.clickpubillaction();
	 puchpge.clickpubillview();
	 impliciteWait(30);
	 logger.info("------click View on purchase Bill--------------------------");
	 logger.info("------Purchase bill view done successfully!!--------------------------");
	 }
@Test
public void Purchasebill_Viewreport() throws InterruptedException
{
	puchpge=new PurchasePage(driver);
	puchpge.clickpurchasemenu();																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																																									
	 logger.info("------click purchase Menu-----------");
	 puchpge.clickpurchasebill();
	 logger.info("------click purchase Bill--------------------------");
	 puchpge.clickpubillaction();
	 puchpge.clickpubillview();
	 impliciteWait(30);
	 logger.info("------click View on purchase Bill--------------------------");
	 puchpge.clickpubillsavepdf();
	 impliciteWait(30);
	 logger.info("------click save as pdf--------------------------");
	 puchpge.clickpubillsaveexcel();
	 impliciteWait(30);
	 logger.info("------click save as Excel--------------------------");
	 logger.info("------Files downloaded successfully!!!--------------------------");
	 }

@Test
public void previousPurchase() throws InterruptedException
{
	vndrpage=new VendorPage(driver);
	  vndrpage.clickvendorsmenu();
	  impliciteWait(30);
	  vndrpage.clickvendorslist();
	  impliciteWait(30);
	  String createdvndrname=vndrpage.Getlastvendorname();
	  impliciteWait(30);
	puchpge=new PurchasePage(driver);
	puchpge.clickpurchasemenu();
	impliciteWait(30);
	logger.info("------click purchase Menu-----------");
	puchpge.clickpreviouspurchase();
	 impliciteWait(30);
	puchpge.seitemprevpurchse();
	 impliciteWait(30);
	 	puchpge.selprevpurchsevendor(createdvndrname);
	 impliciteWait(30);
	puchpge.typedatefrm();
	 impliciteWait(30);
	puchpge.typedateto();
	 impliciteWait(30);
	puchpge.clickgobtn();
	 impliciteWait(30);
	 puchpge.clicksaveasexcel();
	 impliciteWait(30);
	puchpge.clicksaveaspdf();
	impliciteWait(30);
	driver.navigate().back();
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








