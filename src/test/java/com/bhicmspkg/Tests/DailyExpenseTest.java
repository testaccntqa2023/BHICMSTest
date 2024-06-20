package com.bhicmspkg.Tests;

import java.awt.Robot;
import java.io.IOException;
import java.util.List;
import org.apache.commons.lang.RandomStringUtils;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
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

public class DailyExpenseTest extends TestBase{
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
		/*
		 * mstr.clicksettingsmenu(); cmpnypge=new CompanyPage(driver);
		 * cmpnypge.clickcompany(); String cmpnyname=cmpnypge.getlastcmpnyname();
		 * impliciteWait(30);
		 */
	private static Logger logger=LoggerHelper.getLogger(DailyExpenseTest.class);
	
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
		  	  String cmpnyname=con.Getcompanyname();
		  	  logger.info("---------company name is ----"+cmpnyname);
		  }
	/*---------------------------
	 @Test
	 public void CreatePettycashuser() throws InterruptedException
	 {
		 mstr=new Masterpage(driver);
		
		 
			 con=new Config(pr);
			  String cmpnyname=con.Getcompanyname();
			 impliciteWait(30);
			 System.out.println("company name "+cmpnyname);
			 impliciteWait(30); 
			  //mstr=new Masterpage(driver);
			 mstr.clicksettingsmenu();
			 impliciteWait(30);
			 logger.info("----------user click settings-----------");
			 userpge=new UserPage(driver);
			 userpge.clicksettingsusers();
			 impliciteWait(30);
			 logger.info("----------user click users from settings menu-----------");
			 userpge.clickadduserbtn();
			 impliciteWait(30);
			 logger.info("----------user click add user button-----------");
			 impliciteWait(30);
			  //userpge.typefirstname("bhiuser"+RandomStringUtils.randomAlphabetic(2));
			  userpge.typefirstname("Aron");
			 logger.info("----------user type first name-----------");
			 //userpge.typelastname("bhi"+RandomStringUtils.randomAlphabetic(2));
			 //logger.info("----------user type last name-----------");
			 String uname="aronbhi";
			 userpge.typeusername(uname);
			 logger.info("----------user type username-----------");
			 userpge.typeuserpassword("aronbhi"+123);
			 logger.info("----------user type password-----------");
			 userpge.typeuseremail("aronbhi"+"@bhiemail.com");
			 logger.info("----------user type email-----------");
			 JavascriptHelper js=new JavascriptHelper(driver);
			 js.scrollDownByPixel();
			 userpge.typeuserphoneno("8576723423");
			 logger.info("----------user type user phone number-----------");
			 userpge.selusertype("Accountant");
			 impliciteWait(30);
			 logger.info("----------select user type -----------");
			 impliciteWait(30);
			 userpge.ClickCompany(cmpnyname);
		//	 selreportperson();
			// logger.info("----------select report person -----------");
			 //impliciteWait(30);
			// SelectLastCompanyname();
			// selectcompanyuser();
			 impliciteWait(30);
			 js=new JavascriptHelper(driver);
			 js.scrollUpByPixel();
			 //impliciteWait(30);
			 logger.info("----------select company -----------");
			 userpge.clickactivestatus();
			 logger.info("----------user click active status-----------");
			 userpge.clickcreatebtn();
			 logger.info("---------user click create button -----------");
			 impliciteWait(30);
			 Getusername(uname);
			 impliciteWait(30);
		 
		 
	 }
	 
	 */
	 @Test
	 public void DailyexpenseEntries_ByCheque() throws InterruptedException
	 {
		 Config con=new Config(pr);
		 String cmpnyname=con.Getcompanyname();
		 mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 logger.info("----------user click settings-----------");
		 cmpnypge=new CompanyPage(driver);
		 cmpnypge.clickcompany();
		 logger.info("----------user click company-----------");
		//String cmpnyname=con.Getcompanyname();
				//cmpnypge.getlastcmpnyname();
		 impliciteWait(30);
		 System.out.println("company name "+cmpnyname);
		 dexppge=new DailyExpensePage(driver);
		 dexppge.clickdailyexpensemenu();
		 impliciteWait(30);
		 dexppge.clickaddentriesdailyexp();
		 impliciteWait(30);
		 dexppge.seldlyexpcmpny(cmpnyname);
		 impliciteWait(30);
		 String dlyexpbillno=RandomStringUtils.randomNumeric(3);
		 dexppge.typedlyexpbillno(dlyexpbillno);
		 impliciteWait(30);
		 dexppge.seldlyexptrhead();
		 impliciteWait(30);
		 dexppge.seldlyexptrtype1(2);
		 impliciteWait(30);
		 js=new JavascriptHelper(driver);
		 js.scrollDownByPixel();
		 impliciteWait(30);
		 dexppge.seldlyexpbank();
		 impliciteWait(30);
		 dexppge.typechkno();
		 impliciteWait(30);
		// dexppge.selpettycashuser();
		 impliciteWait(30);
		 dexppge.typeamount("1000");
		 impliciteWait(30);
		 js=new JavascriptHelper(driver);
		 js.scrollDownByPixel();
		 dexppge.seldlyexppurtype();
		 impliciteWait(30);
		 dexppge.typedlyexpdescr();
		 impliciteWait(30);
		 dexppge.clickadddlyexpbtn();
		 impliciteWait(30);
		 String newbillno=dexppge.getdlyexpbillno();
		 impliciteWait(30);
		 if(newbillno.equals(dlyexpbillno))
		 {
			 logger.info("------Dailyexpense entries by cheque successfully done!!!-----------");
			 Assert.assertTrue(true);
		 }
		 else
		 {
			 logger.info("------Dailyexpense entries by cheque failed!!!-----------");
			 Assert.assertTrue(false, "Dailyexpense entries by cheque failed!!!");
		 }
	 }
	
	 @Test
	 public void DailyexpenseEntries_ByCredit() throws InterruptedException
	 {
		 Config con=new Config(pr);
		 String cmpnyname=con.Getcompanyname();
		 mstr=new Masterpage(driver);
		// mstr.clicksettingsmenu();
		 logger.info("----------user click settings-----------");
		 //cmpnypge=new CompanyPage(driver);
		// cmpnypge.clickcompany();
		 //logger.info("----------user click company-----------");
		 //String cmpnyname=con.Getcompanyname();
				 //cmpnypge.getlastcmpnyname();
		 impliciteWait(30);
		 System.out.println("company name "+cmpnyname);
		 dexppge=new DailyExpensePage(driver);
		 dexppge.clickdailyexpensemenu();
		 dexppge.clickaddentriesdailyexp();
		 impliciteWait(30);
		 dexppge.seldlyexpcmpny(cmpnyname);
		 impliciteWait(30);
		 String dlyexpbillno="dlyexpbillno"+RandomStringUtils.randomNumeric(3);
		 impliciteWait(30);
		 dexppge.typedlyexpbillno(dlyexpbillno);
		 impliciteWait(30);
		 dexppge.seldlyexptrhead();
		 impliciteWait(30);
		 dexppge.seldlyexptrtype("Credit");
		 impliciteWait(30);
		 js=new JavascriptHelper(driver);
		 js.scrollDownByPixel();
		 impliciteWait(30);
		// dexppge.selpettycashuser();
		 dexppge.typeamount("1000");
		// js=new JavascriptHelper(driver);
		// js.scrollDownByPixel();
		 dexppge.seldlyexppurtype();
		 impliciteWait(30);
		 dexppge.typedlyexpdescr();
		 dexppge.clickadddlyexpbtn();
		 impliciteWait(30);
		 String newbillno=dexppge.getdlyexpbillno();
		 impliciteWait(30);
		 if(newbillno.equals(dlyexpbillno))
		 {
			 logger.info("------Dailyexpense entries by credit successfully done!!!-----------");
			 Assert.assertTrue(true);
		 }
		 else
		 {
			 logger.info("------Dailyexpense entries by credit failed!!!-----------");
			 Assert.assertTrue(false, "Dailyexpense entries by credit failed!!!");
		 }
	 }
	
	 @Test
	 public void DailyexpenseEntries_ByCash() throws InterruptedException
	 {
		 Config con=new Config(pr);
		 String cmpnyname=con.Getcompanyname();
		 mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 logger.info("----------user click settings-----------");
		 cmpnypge=new CompanyPage(driver);
		 cmpnypge.clickcompany();
		 logger.info("----------user click company-----------");
		
				 //cmpnypge.getlastcmpnyname();
		 impliciteWait(30);
		 System.out.println("company name "+cmpnyname);
		 dexppge=new DailyExpensePage(driver);
		 dexppge.clickdailyexpensemenu();
		 dexppge.clickaddentriesdailyexp();
		 impliciteWait(30);
		 dexppge.seldlyexpcmpny(cmpnyname);
		 impliciteWait(30);
		 String dlyexpbillno=RandomStringUtils.randomNumeric(3);
		 dexppge.typedlyexpbillno(dlyexpbillno);
		 impliciteWait(30);
		 dexppge.seldlyexptrhead();
		 impliciteWait(30);
		 dexppge.seldlyexptrtype("Cash");
		 Thread.sleep(2000);
		 js=new JavascriptHelper(driver);
		 js.scrollDownByPixel();
		 impliciteWait(30);
		 //dexppge.selpettycashuser();
		 //impliciteWait(30);
		 dexppge.typeamount("1000");
		 Thread.sleep(2000);
		 dexppge.seldlyexppurtype();
		 impliciteWait(30);
		 dexppge.typedlyexpdescr();
		 impliciteWait(30);
		 dexppge.clickadddlyexpbtn();
		 impliciteWait(30);
		 String newbillno=dexppge.getdlyexpbillno();
		 impliciteWait(30);
		 if(newbillno.equals(dlyexpbillno))
		 {
			 logger.info("------Dailyexpense entries by cash successfully done!!!-----------");
			 Assert.assertTrue(true);
		 }
		 else
		 {
			 logger.info("------Dailyexpense entries by cash failed!!!-----------");
			 Assert.assertTrue(false, "Insufficient amount .Dailyexpense entries by cash failed!!!");
		 }
	 }
	 
	 @Test
	 public void DailyexpenseEntries_ByPettyCash() throws InterruptedException
	 {
		 Config con=new Config(pr);
		 String cmpnyname=con.Getcompanyname();
		 String pettycasuser=con.Getpettycashuser();
		 mstr=new Masterpage(driver);
		 //mstr.clicksettingsmenu();
		// logger.info("----------user click settings-----------");
		// cmpnypge=new CompanyPage(driver);
		// cmpnypge.clickcompany();
		// logger.info("----------user click company-----------");
		 //String cmpnyname=con.Getcompanyname();
				 //cmpnypge.getlastcmpnyname();
		 impliciteWait(30);
		 System.out.println("company name "+cmpnyname);
		 dexppge=new DailyExpensePage(driver);
		 dexppge.clickdailyexpensemenu();
		 dexppge.clickaddentriesdailyexp();
		 impliciteWait(30);
		 dexppge.seldlyexpcmpny(cmpnyname);
		 impliciteWait(30);
		 String dlyexpbillno="dlyexpbillno"+RandomStringUtils.randomNumeric(3);
		 dexppge.typedlyexpbillno(dlyexpbillno);
		 dexppge.seldlyexptrhead();
		 impliciteWait(30);
		 dexppge.seldlyexptrtype("Petty Cash");
		 impliciteWait(30);
		 js=new JavascriptHelper(driver);
		 js.scrollDownByPixel();
		 impliciteWait(30);	
		 dexppge.selpettycashuser1(pettycasuser);
		 impliciteWait(30);
		 dexppge.typeamount("1000");
	//	 js=new JavascriptHelper(driver);
		// js.scrollDownByPixel();
		 impliciteWait(30);
		 dexppge.seldlyexppurtype();
		 impliciteWait(30);
		 dexppge.typedlyexpdescr();
		 impliciteWait(30);
		 dexppge.clickadddlyexpbtn();
		 impliciteWait(30);
		 String newbillno=dexppge.getdlyexpbillno();
		 impliciteWait(30);
		 if(newbillno.equals(dlyexpbillno))
		 {
			 logger.info("------Dailyexpense entries by petty cash successfully done!!!-----------");
			 Assert.assertTrue(true);
		 }
		 else
		 {
			 logger.info("------Dailyexpense entries by petty cash failed!!!-----------");
			 Assert.assertTrue(false, "Dailyexpense entries by cash failed!!!");
		 }
	 }
	
	 @Test
	 public void DailyexpenseEntries_Edit() throws InterruptedException
	 {
		 dexppge=new DailyExpensePage(driver);
		 dexppge.clickdailyexpensemenu();
		 impliciteWait(30);
		 int rowno=dexppge.getrowno();
		 impliciteWait(30);
		 if(rowno>1)
		 {
			 dexppge.clickdlyexpaction();
			 impliciteWait(30);
			 dexppge.clickdlyexpeditbtn();
			 impliciteWait(30);
			 dexppge.typeamount(RandomStringUtils.randomNumeric(1)+"000");
			 impliciteWait(30);
			// js=new JavascriptHelper(driver);
			// js.scrollDownByPixel();
			 impliciteWait(30);
			 dexppge.typedlyexpdescr();
			 impliciteWait(30);
			dexppge.clickupdatebtn();
			 impliciteWait(30);
		 }
	 }
	
	 @Test
	 public void DailyexpenseFundTransferByBank() throws InterruptedException
	 {
		 Config con=new Config(pr);
		 String cmpnyname=con.Getcompanyname();
		 mstr=new Masterpage(driver);
		// mstr.clicksettingsmenu();
		 //logger.info("----------user click settings-----------");
		 //cmpnypge=new CompanyPage(driver);
		 //cmpnypge.clickcompany();
		 //logger.info("----------user click company-----------");
		// String cmpnyname=con.Getcompanyname();
				 //cmpnypge.getlastcmpnyname();
		 impliciteWait(30);
		 System.out.println("company name "+cmpnyname);
		 dexppge=new DailyExpensePage(driver);
		 dexppge.clickdailyexpensemenu();
		 impliciteWait(30);
		 dexppge.clickfundtransfer();
		 impliciteWait(30);
		 dexppge.selfndtrcmpny(cmpnyname);
		 impliciteWait(30);
		 dexppge.selfndtrpaymnttype("Bank");
		 impliciteWait(30);
		 dexppge.selfndtrbnknme();
		 impliciteWait(30);
		 dexppge.typechqno(RandomStringUtils.randomNumeric(4));
		 js=new JavascriptHelper(driver);
		 js.scrollDownByPixel();
		 impliciteWait(30);
		 dexppge.selbcmpny();
		 impliciteWait(30);
		 dexppge.selbpaytype("Cash");
		 impliciteWait(30);
		// dexppge.selfndtrtoBbnknme();
		 //dexppge.typeBchqno("chq1"+RandomStringUtils.randomNumeric(3));
		 dexppge.typeBamnt();
		 dexppge.typedescr();
		 impliciteWait(30);
		// js=new JavascriptHelper(driver);
		// js.scrollDownByPixel();
		 impliciteWait(30);
		 dexppge.clickaddbtn();
		 impliciteWait(30);
	 }
	//------------------------------------------*/
	 @Test
	 public void Dailyexpense_Reconciliation() throws InterruptedException
	 {  
		 Config con=new Config(pr);
		 String cmpnyname=con.Getcompanyname();
		 mstr=new Masterpage(driver);
		// mstr.clicksettingsmenu();
		// cmpnypge=new CompanyPage(driver);
		// cmpnypge.clickcompany();
		 //String cmpnyname=con.Getcompanyname();
				 //cmpnypge.getlastcmpnyname();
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
		 js.scrollDownByPixel();
		 impliciteWait(30);
		 //Closing balance calculation
		 String closingbalance1=mstr.Getclosingbalance1(bankname,cmpnyname);
		 impliciteWait(30);
		 String closebalance=closingbalance1.replaceAll("[^0-9.]", "");
		 int closebalancexpense=(int)Double.parseDouble(closebalance.toString());
		 System.out.println("Closing balance is"+closebalancexpense);
		 impliciteWait(30);
		 dexppge=new DailyExpensePage(driver);
		 dexppge.clickdailyexpensemenu();
		 impliciteWait(30);
		// String chqno=dexppge.Getchqno(cmpnyname);
		 mstr.clicksettingsmenu();
		 impliciteWait(30);
		 mstr.clickbnkreconciliation();
		 impliciteWait(30);
		 
		  hmpge=new HomePage(driver);
		// hmpge.clickhomebtn();
		// impliciteWait(30);
		 //hmpge.clickpendingreconciiation();
		// impliciteWait(30);
		 
		 String recchqno= hmpge.Getchecquenodlyexp(cmpnyname);
		 impliciteWait(30);
		 logger.info("------Getting reconciliation cheque number from home page----------");
		 String reconamnt=hmpge.GetReconciliationamount(cmpnyname,recchqno);
		 impliciteWait(30);
		 logger.info("------Getting reconciliation amountfrom home page----------");
		 String dlyexpamount=reconamnt.replaceAll("[^0-9.]", "");
		 int dailexpense=(int)Double.parseDouble(dlyexpamount.toString());
		 impliciteWait(30);
		 logger.info("------Getting daily expense amount----------");
		 hmpge.typeadddate(recchqno);
		 impliciteWait(30);
		 js=new JavascriptHelper(driver);
		 js.scrollDownByPixel();
		 impliciteWait(30);
		 hmpge.clicksavebutton();
		 Thread.sleep(4000);
		 impliciteWait(30);
		 impliciteWait(30);
		  mstr.clicksettingsmenu();
		  impliciteWait(30);
		 mstr.clickcashbalance();
		// CashbalancePage cashblncpge=new CashbalancePage(driver);
		 int  Actclosingbalance=closebalancexpense-dailexpense;
		 System.out.println("Closing amount is  "+Actclosingbalance);
		 impliciteWait(30);
		 String ARclosingbalance1=mstr.Getclosingbalance1(bankname,cmpnyname);
		 impliciteWait(30);
		 String ARclosebalance=ARclosingbalance1.replaceAll("[^0-9.]", "");
		 int ARclosebalancexpense=(int)Double.parseDouble(ARclosebalance.toString());
		 impliciteWait(30);
		 System.out.println("Closing balance is"+ARclosebalancexpense);
		 impliciteWait(30);
		 if(Actclosingbalance==ARclosebalancexpense&&ARclosebalancexpense>=0)
		 {
			 logger.info("-----Reconciliation done successfully and closing balance is correct-------");
			 Assert.assertTrue(true);
		 }
		 else if(Actclosingbalance<0)
		 {
			 logger.info("------something went wrong!-----------");
			 Assert.assertTrue(false,"--something went wrong!--Reconciliation failed,Insufficient balance");
		 }
	 }
	 @AfterMethod
	 public void Logout() throws InterruptedException
	 {
	 	 
	 	   logout=new LogoutPage(driver);
	 	  logout.clickusericon();
	 	  logout.clickLogout();
	 	  impliciteWait(30);
	 }
	 public void SelectLastCompanyname() throws InterruptedException
	 {
	   int cmpnycnt=driver.findElements(By.xpath("//*[@id='Users_company_id']//li//label")).size();
	   try {
	 	  WebElement cmpny=driver.findElement(By.xpath("//*[@id='Users_company_id']//li["+cmpnycnt+"]//label"));
	 	  	  if(cmpny.getAttribute("checked")==null)
	 	  {
	 		  cmpny.click();
	 		  impliciteWait(30);
	 		  JavascriptHelper js=new JavascriptHelper(driver);
	 		  js.scrollDownByPixel();
	 		  userpge.clicksavebutton();
	 	  }
	 	   if(cmpny.getAttribute("checked").contains("checked"))
	 	  {
	 		
	       }
	 	  }
	   catch (Exception e) {
	 	// TODO Auto-generated catch block
	 	e.printStackTrace();
	 }
	 }
	 public void Getusername(String uname) {
			
	     List<WebElement> userslst=driver.findElements(By.xpath("//*[@id='usertable']//tbody//tr//td[2]"));
	     for(WebElement we:userslst)
	     {
	    	 if(we.getText().equals(uname))
	    	 {
	    		 logger.info("-------------User created successfully!!-------------------------");
	    		 Assert.assertTrue(true);
	    	 }
	     }
			
		}
}
