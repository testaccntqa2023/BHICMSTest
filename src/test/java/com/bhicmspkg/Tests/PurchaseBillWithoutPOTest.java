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

public class PurchaseBillWithoutPOTest extends TestBase{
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
	private static Logger logger=LoggerHelper.getLogger(PurchaseTest.class);
	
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
				
				Thread.sleep(2000);
				logger.info("==============login is sucessful=========================");
				Assert.assertTrue(true);
			}
			else{
				captureScreen(driver,"loginTest");
				 // Assert.assertTrue(false);
				Assert.assertTrue(false, "==============login is not sucessful=========================");
			}
		  	  
		  }
	 
	 @Test
	 public void PurchaseOrder_BillwithoutPO() throws InterruptedException
	 {
	 	mstr=new Masterpage(driver);
	 	 mstr.clicksettingsmenu();
	 	 Thread.sleep(2000);
	 	 logger.info("----------user click settings-----------");
	 	 cmpnypge=new CompanyPage(driver);
	 	 cmpnypge.clickcompany();
	 	 Thread.sleep(2000);
	 	 logger.info("----------user click company-----------");
	 	 String cmpnyname=cmpnypge.getlastcmpnyname();
	 	 Thread.sleep(2000);
	 	 mstr=new Masterpage(driver);
	 	 mstr.clicksettingsmenu();
	 	 Thread.sleep(2000);
	 	 ProjectcreationPage pjtpge=new ProjectcreationPage(driver);
	 	 Thread.sleep(2000);
	 	 pjtpge.clicksettingspjt();
	 	 Thread.sleep(2000);
	 	 String pjtnme=pjtpge.getlastprojectname();
	 	 Thread.sleep(2000);
	 	 whse=new WarehousePage(driver);
	 	 whse.clickwarehousemenu();
	 	 Thread.sleep(2000);
	 	 whse.clickwarehouseoption();
	 	 Thread.sleep(2000);
	 	String whsename=whse.getwarehousename();
	 	Thread.sleep(2000);
	 	whse.whassignee("annbhi");
	  	Thread.sleep(2000);
	  	 vndrpage=new VendorPage(driver);
	 	 vndrpage.clickvendorsmenu();
	 	  Thread.sleep(2000);
	 	  vndrpage.clickvendorslist();
	 	  Thread.sleep(2000);
	 	  String vndrnme=vndrpage.getvndorname(cmpnyname);
	 	  Thread.sleep(2000);
	 	puchpge=new PurchasePage(driver);
	 	 puchpge.clickpurchasemenu();
	 	 Thread.sleep(2000);
	 	 logger.info("------click purchase Menu-----------");
	 	 puchpge.clickpurchasebill();
	 	 Thread.sleep(2000);
	 	 logger.info("------click purchase Bill--------------------------");
	 	 puchpge.clickadbillwithoutpo();
	 	 Thread.sleep(2000);
	 	 logger.info("-----click add bill-----------------");
	 	 puchpge.selpowithoutpocmpny(cmpnyname);
	 	 Thread.sleep(2000);
	 	puchpge.selpowithoutpopjt(pjtnme);
	 	Thread.sleep(2000);
	 	puchpge.selpowithoutpoexphead();
	 	Thread.sleep(2000);
	 	puchpge.selpowithoutpovndr(vndrnme);
	 	Thread.sleep(2000);
	 	puchpge.selpowithoutpowarehse(whsename);
	 	Thread.sleep(2000);
	 	puchpge.typebillno();
	 	Thread.sleep(2000);
	 	js=new JavascriptHelper(driver);
	 	js.scrollDownByPixel();
	 	Thread.sleep(2000);
	 	puchpge.selectpoitm();
	 	Thread.sleep(2000);
	 	puchpge.typepuitmquantitynobill("1");
	 	Thread.sleep(2000);
	 	puchpge.typewithoutpobillrate("100");
	 	Thread.sleep(2000);
	 	js=new JavascriptHelper(driver);
	 	js.scrollDownByPixel();
	 	puchpge.clickwithoutpobillsave();
	 	Thread.sleep(2000);
	 	logger.info("Purchase bill added without purchase order.");
	 	Assert.assertTrue(true);
	 }
	 @AfterMethod
	 public void Logout() throws InterruptedException
	 {
	 	  LogoutPage logout=new LogoutPage(driver);
	 	  logout.clickusericon();
	 	  logout.clickLogout();
	 	  Thread.sleep(2000);
	 }
}
