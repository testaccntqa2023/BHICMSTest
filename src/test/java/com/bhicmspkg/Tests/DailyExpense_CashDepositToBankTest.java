package com.bhicmspkg.Tests;

import java.awt.Robot;
import java.io.IOException;

import org.apache.commons.lang.RandomStringUtils;
import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.bhicmspkg.Config.Config;
import com.bhicmspkg.Helper.GenericHelper;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Pages.CompanyPage;
import com.bhicmspkg.Pages.DailyExpensePage;
import com.bhicmspkg.Pages.HomePage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.Pages.Masterpage;
import com.bhicmspkg.Pages.PurchaseItemMasterPage;
import com.bhicmspkg.Pages.PurchasePage;
import com.bhicmspkg.Pages.UserPage;
import com.bhicmspkg.Pages.WarehousePage;
import com.bhicmspkg.TestBase.TestBase;

public class DailyExpense_CashDepositToBankTest extends TestBase{
	PurchaseItemMasterPage purchasemstr;
	 CompanyPage cmpnypge;
	 Robot robo;
	 LogoutPage logout;
	 Config con;
	 JavascriptHelper js;
	 GenericHelper gh;
	 WarehousePage whse;
	 PurchasePage puchpge;
	 Masterpage mstr;
	 DailyExpensePage dexppge;
	 UserPage userpge;
	 HomePage hmpge;
	private static Logger logger=LoggerHelper.getLogger(DailyExpenseTest.class);
	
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
		  	  String cmpnyname=con.Getcompanyname();
		  	  logger.info("---------company name is ----"+cmpnyname);
		  }
	 /* 
	  * Daily Expense - Cash Deposit To Bank Transaction Type - Cash
	  */
  @Test
  public void DailyEXp_CashDepoToBnkCash() throws InterruptedException 
  {
	  Config con=new Config(pr);
	  String cmpnyname=con.Getcompanyname();
	  logger.info("----------Company name is ----"+cmpnyname);
	  dexppge=new DailyExpensePage(driver);
		 dexppge.clickdailyexpensemenu();
		 Thread.sleep(2000);
		 logger.info("-----Click Daily expense menu--------------");
		 dexppge.clickaddentriesdailyexp();
		 Thread.sleep(2000);
		 logger.info("-----Click Daily expense Addd entries button--------------");
		 dexppge.seldlyexpcmpny(cmpnyname);
		 Thread.sleep(2000);
		 logger.info("-----select company-------------");
		 String dlyexpbillno=RandomStringUtils.randomNumeric(3);
		 dexppge.typedlyexpbillno(dlyexpbillno);
		 Thread.sleep(2000);
		 logger.info("-----Enter Daily expense billnumber--------------");
		 dexppge.seldlyexptrhead_CDB("Cash Deposit To Bank");
		 Thread.sleep(2000);
		 logger.info("-----Select transaction head as cash Deposit to bank--------------");
		 dexppge.seldlyexptrtype1(2);//Cash
		 Thread.sleep(2000);
		 js=new JavascriptHelper(driver);
		 js.scrollDownByPixel();
		 Thread.sleep(2000);
		 dexppge.seldlyexpbank();
		 Thread.sleep(2000);
		 logger.info("-----Select bank--------------");
		 dexppge.typechkno();
		 Thread.sleep(2000);
		 logger.info("-----Enter Daily expense checknumber--------------");
		 //dexppge.selpettycashuser();
		// Thread.sleep(2000);
		// logger.info("-----Select petty cash user--------------");
		 dexppge.typeamount("1000");
		 Thread.sleep(2000);
		 logger.info("-----Enter amount--------------");
		 js=new JavascriptHelper(driver);
		 js.scrollDownByPixel();
		 dexppge.seldlyexppurtype();
		 Thread.sleep(2000);
		 logger.info("-----Select purchase type.--------------");
		 dexppge.typedlyexpdescr();
		 Thread.sleep(2000);
		 logger.info("-----Enter Daily expense Description--------------");
		 dexppge.clickadddlyexpbtn();
		 Thread.sleep(2000);
		 logger.info("----Click Add Daily expense button--------------");
		boolean status= dexppge.GetInsufficientbalancestatus();
		if(status==true)
		{
			logger.info("------Dailyexpense entries Cash deposit to BAnk added failed!!!-----------");
			 Assert.assertTrue(false, "Dailyexpense entries by cash deposit to bank  failed!!!");
		}
		else
		{
			Assert.assertTrue(true);
		 logger.info("---- Daily expense Cash deposit to BAnk added successfully--------------");
		}
  }
  
    /* 
	  * Daily Expense - Cash Deposit To Bank Transaction Type - Cheque/Online
	  */
@Test
public void DailyEXp_CashDepoToBnkCheque() throws InterruptedException 
{
	  Config con=new Config(pr);
	  String cmpnyname=con.Getcompanyname();
	  logger.info("----------Company name is ----"+cmpnyname);
	  dexppge=new DailyExpensePage(driver);
		 dexppge.clickdailyexpensemenu();
		 Thread.sleep(2000);
		 logger.info("-----Click Daily expense menu--------------");
		 dexppge.clickaddentriesdailyexp();
		 Thread.sleep(2000);
		 logger.info("-----Click Daily expense Addd entries button--------------");
		 dexppge.seldlyexpcmpny(cmpnyname);
		 Thread.sleep(2000);
		 logger.info("-----select company-------------");
		 String dlyexpbillno=RandomStringUtils.randomNumeric(3);
		 dexppge.typedlyexpbillno(dlyexpbillno);
		 Thread.sleep(2000);
		 logger.info("-----Enter Daily expense billnumber--------------");
		 dexppge.seldlyexptrhead_CDB("Cash Deposit To Bank");
		 Thread.sleep(2000);
		 logger.info("-----Select transaction head as cash Deposit to bank--------------");
		 dexppge.seldlyexptrtype1(1);//Cheque/Online
		 Thread.sleep(2000);
		 js=new JavascriptHelper(driver);
		 js.scrollDownByPixel();
		 Thread.sleep(2000);
		 dexppge.seldlyexpbank();
		 Thread.sleep(2000);
		 logger.info("-----Select bank--------------");
		 dexppge.typechkno();
		 Thread.sleep(2000);
		 logger.info("-----Enter Daily expense checknumber--------------");
		 //dexppge.selpettycashuser();
		// Thread.sleep(2000);
		// logger.info("-----Select petty cash user--------------");
		 dexppge.typeamount("1000");
		 Thread.sleep(2000);
		 logger.info("-----Enter amount--------------");
		 js=new JavascriptHelper(driver);
		 js.scrollDownByPixel();
		 dexppge.seldlyexppurtype();
		 Thread.sleep(2000);
		 logger.info("-----Select purchase type.--------------");
		 dexppge.typedlyexpdescr();
		 Thread.sleep(2000);
		 logger.info("-----Enter Daily expense Description--------------");
		 dexppge.clickadddlyexpbtn();
		 Thread.sleep(2000);
		 logger.info("----Click Add Daily expense button--------------");
		boolean status= dexppge.GetInsufficientbalancestatus();
		if(status==true)
		{
			logger.info("------Dailyexpense entries Cash deposit to BAnk by cheque added failed!!!-----------");
			 Assert.assertTrue(false, "Dailyexpense entries by cash deposit to bank  by cheque failed!!!");
		}
		else
		{
			Assert.assertTrue(true);
		 logger.info("---- Daily expense Cash deposit to BAnk  by cheque added successfully--------------");
		}
}
/* 
 * Daily Expense - Withdraw from the Bank Transaction Type - Cheque/Online
 */
@Test
public void DailyEXp_WithdrawfrmBnkCheque() throws InterruptedException 
{
 Config con=new Config(pr);
 String cmpnyname=con.Getcompanyname();
 logger.info("----------Company name is ----"+cmpnyname);
 dexppge=new DailyExpensePage(driver);
	 dexppge.clickdailyexpensemenu();
	 Thread.sleep(2000);
	 logger.info("-----Click Daily expense menu--------------");
	 dexppge.clickaddentriesdailyexp();
	 Thread.sleep(2000);
	 logger.info("-----Click Daily expense Addd entries button--------------");
	 dexppge.seldlyexpcmpny(cmpnyname);
	 Thread.sleep(2000);
	 logger.info("-----select company-------------");
	 String dlyexpbillno=RandomStringUtils.randomNumeric(3);
	 dexppge.typedlyexpbillno(dlyexpbillno);
	 Thread.sleep(2000);
	 logger.info("-----Enter Daily expense billnumber--------------");
	 dexppge.seldlyexptrhead_CDB("Withdrawal From Bank");
	 Thread.sleep(2000);
	 logger.info("-----Select transaction head as cash Deposit to bank--------------");
	 dexppge.seldlyexptrtype1(1);//Cheque/Online
	 Thread.sleep(2000);
	 js=new JavascriptHelper(driver);
	 js.scrollDownByPixel();
	 Thread.sleep(2000);
	 dexppge.seldlyexpbank();
	 Thread.sleep(2000);
	 logger.info("-----Select bank--------------");
	 dexppge.typechkno();
	 Thread.sleep(2000);
	 logger.info("-----Enter Daily expense checknumber--------------");
	 //dexppge.selpettycashuser();
	// Thread.sleep(2000);
	// logger.info("-----Select petty cash user--------------");
	 dexppge.typeamount("1000");
	 Thread.sleep(2000);
	 logger.info("-----Enter amount--------------");
	 js=new JavascriptHelper(driver);
	 js.scrollDownByPixel();
	 dexppge.seldlyexppurtype();
	 Thread.sleep(2000);
	 logger.info("-----Select purchase type.--------------");
	 dexppge.typedlyexpdescr();
	 Thread.sleep(2000);
	 logger.info("-----Enter Daily expense Description--------------");
	 dexppge.clickadddlyexpbtn();
	 Thread.sleep(2000);
	 logger.info("----Click Add Daily expense button--------------");
	boolean status= dexppge.GetInsufficientbalancestatus();
	if(status==true)
	{
		logger.info("------Dailyexpense entries Withdrawal From Bank by cheque added failed!!!-----------");
		 Assert.assertTrue(false, "Dailyexpense entries Withdrawal From Bank by cheque failed!!!");
	}
	else
	{
		Assert.assertTrue(true);
	 logger.info("---- Daily expense Withdrawal From Bank by cheque added successfully--------------");
	}
}
/* 
 * Daily Expense - Cash Deposit To Bank Transaction Type - Cash
 */
@Test
public void DailyEXp_WithdrawfrmBnkCash() throws InterruptedException 
{
 Config con=new Config(pr);
 String cmpnyname=con.Getcompanyname();
 logger.info("----------Company name is ----"+cmpnyname);
 dexppge=new DailyExpensePage(driver);
	 dexppge.clickdailyexpensemenu();
	 Thread.sleep(2000);
	 logger.info("-----Click Daily expense menu--------------");
	 dexppge.clickaddentriesdailyexp();
	 Thread.sleep(2000);
	 logger.info("-----Click Daily expense Addd entries button--------------");
	 dexppge.seldlyexpcmpny(cmpnyname);
	 Thread.sleep(2000);
	 logger.info("-----select company-------------");
	 String dlyexpbillno=RandomStringUtils.randomNumeric(3);
	 dexppge.typedlyexpbillno(dlyexpbillno);
	 Thread.sleep(2000);
	 logger.info("-----Enter Daily expense billnumber--------------");
	 dexppge.seldlyexptrhead_CDB("Withdrawal From Bank");
	 Thread.sleep(2000);
	 logger.info("-----Select transaction head as cash Deposit to bank--------------");
	 dexppge.seldlyexptrtype1(2);//Cash
	 Thread.sleep(2000);
	 js=new JavascriptHelper(driver);
	 js.scrollDownByPixel();
	 Thread.sleep(2000);
	 dexppge.seldlyexpbank();
	 Thread.sleep(2000);
	 logger.info("-----Select bank--------------");
	 dexppge.typechkno();
	 Thread.sleep(2000);
	 logger.info("-----Enter Daily expense checknumber--------------");
	 //dexppge.selpettycashuser();
	// Thread.sleep(2000);
	// logger.info("-----Select petty cash user--------------");
	 dexppge.typeamount("1000");
	 Thread.sleep(2000);
	 logger.info("-----Enter amount--------------");
	 js=new JavascriptHelper(driver);
	 js.scrollDownByPixel();
	 dexppge.seldlyexppurtype();
	 Thread.sleep(2000);
	 logger.info("-----Select purchase type.--------------");
	 dexppge.typedlyexpdescr();
	 Thread.sleep(2000);
	 logger.info("-----Enter Daily expense Description--------------");
	 dexppge.clickadddlyexpbtn();
	 Thread.sleep(2000);
	 logger.info("----Click Add Daily expense button--------------");
	boolean status= dexppge.GetInsufficientbalancestatus();
	if(status==true)
	{
		logger.info("------Dailyexpense entries Withdrawal From Bank by cash added failed!!!-----------");
		 Assert.assertTrue(false, "Dailyexpense entries Withdrawal From Bank by cash  failed!!!");
	}
	else
	{
		Assert.assertTrue(true);
	 logger.info("---- Daily expense Withdrawal From Bank by cash added successfully--------------");
	}
}
  @AfterMethod
	 public void Logout() throws InterruptedException
	 {
	 	 
	 	   logout=new LogoutPage(driver);
	 	  logout.clickusericon();
	 	  logout.clickLogout();
	 	  Thread.sleep(2000);
	 }
}
