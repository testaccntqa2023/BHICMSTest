package com.bhicmspkg.Tests;

import java.io.IOException;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.bhicmspkg.Config.Config;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Pages.CashbalancePage;
import com.bhicmspkg.Pages.CompanyPage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.Pages.Masterpage;
import com.bhicmspkg.TestBase.TestBase;

public class CashbalanceTest extends TestBase{
	private static Logger logger=LoggerHelper.getLogger(CashbalanceTest.class);
	Config con;
	CompanyPage cmpnypge;
	Masterpage mstrpge;
	CashbalancePage cashblnce;
	JavascriptHelper js;//=new JavascriptHelper(driver);
	 @BeforeMethod
		public void Login() throws InterruptedException, IOException 
		{
		  LoginPage bhilogin=new LoginPage(driver);
		   con=new Config(pr);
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
				Assert.assertTrue(false, "==============login is not sucessful=========================");
			}
		  }
	
  @Test
  public void Addcashbalance() throws InterruptedException {
	  mstrpge=new Masterpage(driver);
	  mstrpge.clicksettingsmenu();
	  Thread.sleep(2000);
		 logger.info("----------user click settings-----------");
		 con=new Config(pr);
		 
		 String cmpnyname=con.Getcompanyname();
		 Thread.sleep(2000);
		 mstrpge.clicksettingsmenu();
		 Thread.sleep(2000);
		 mstrpge.clickbankname();
		 Thread.sleep(2000);
		 String bank=mstrpge.getbankname(cmpnyname);
		 
		 {
			 if(bank==null)
			 {
				 BankTest bnktst=new BankTest();
				 bnktst.CreateBank();
				 Thread.sleep(2000);
				 Addcashbalance();
			 }
			 }
		 Thread.sleep(2000);
		  mstrpge.clicksettingsmenu();
		 Thread.sleep(2000);
	   cashblnce=new CashbalancePage(driver);
	   cashblnce.clickcashbalance();
	   Thread.sleep(2000);
	   logger.info("----------user click cash balance-----------");
	   cashblnce.clickaddcashbalance();
	   Thread.sleep(2000);
	   logger.info("----------user click add cash balance-----------");
	   Thread.sleep(2000);
	   cashblnce.selcashbalancecmpny(cmpnyname);
	   Thread.sleep(2000);
	   logger.info("----------user select cash company-----------");
	  cashblnce.selcashbalancetype("Bank");
	  Thread.sleep(2000);
	  logger.info("----------user select bank-----------");
	  cashblnce.typecashbalancedate();
	  Thread.sleep(2000);
	  cashblnce.selcashbankname(bank);
	  Thread.sleep(2000);
	  logger.info("----------user select bank name----------");
	  cashblnce.typeopeningbalance();
	  Thread.sleep(2000);
	  logger.info("----------user type opening balance----------");
	  cashblnce.clickcreatebtn();
	  Thread.sleep(3000);
	  logger.info("----------user click create button-----------");
  	}
    @Test
  public void AddcashbalanceInHandtype() throws InterruptedException {
	  mstrpge=new Masterpage(driver);
	  Thread.sleep(2000);
		 logger.info("----------user click settings-----------");
		 /*
		 cmpnypge=new CompanyPage(driver);
		 cmpnypge.clickcompany();
		 Thread.sleep(2000);
		 logger.info("----------user click company-----------");
		 String cmpnyname=cmpnypge.getlastcmpnyname();
		 */
		 Config con=new Config(pr);
		  String cmpnyname=con.Getcompanyname();
		 Thread.sleep(2000);
		 mstrpge.clicksettingsmenu();
		 Thread.sleep(2000);
		 mstrpge.clickbankname();
		 Thread.sleep(2000);
		 String bank=mstrpge.getbankname(cmpnyname);
		 
		 {
			 if(bank==null)
			 {
				 BankTest bnktst=new BankTest();
				 bnktst.CreateBank();
				 Thread.sleep(2000);
				// Addcashbalance();
			 }
			 }
		 Thread.sleep(2000);
		  mstrpge.clicksettingsmenu();
		 Thread.sleep(2000);
	   cashblnce=new CashbalancePage(driver);
	   cashblnce.clickcashbalance();
	   Thread.sleep(2000);
	   logger.info("----------user click cash balance-----------");
	   cashblnce.clickaddcashbalance();
	   Thread.sleep(2000);
	   logger.info("----------user click add cash balance-----------");
	   Thread.sleep(2000);
	   cashblnce.selcashbalancecmpny(cmpnyname);
	   Thread.sleep(2000);
	   logger.info("----------user select cash company-----------");
	  cashblnce.selcashbalancetype("In Hand");
	  Thread.sleep(2000);
	  logger.info("----------user select bank-----------");
	  cashblnce.typecashbalancedate();
	  Thread.sleep(2000);
	//  cashblnce.selcashbankname(bank);
	  Thread.sleep(2000);
	  logger.info("----------user select bank name----------");
	  cashblnce.typeinhandopeningbalance();
	  Thread.sleep(2000);
	  logger.info("----------user type opening balance----------");
	  cashblnce.clickcreatebtn();
	  Thread.sleep(3000);
	  logger.info("----------user click create button-----------");
  	}
  @AfterMethod
  public void Logout() throws InterruptedException
  {
	 //driver.findElement(By.xpath("//li//a[text()='Home']")).click();
	   LogoutPage logout = new LogoutPage(driver);
	  logout.clickusericon();
	  logout.clickLogout();
	  Thread.sleep(2000);
  }
}
