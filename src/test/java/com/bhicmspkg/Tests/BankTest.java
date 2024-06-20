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
import com.bhicmspkg.Pages.CompanyPage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.Pages.Masterpage;
import com.bhicmspkg.TestBase.TestBase;

public class BankTest extends TestBase{
	private static Logger logger=LoggerHelper.getLogger(BankTest.class);
	Config con;
	CompanyPage cmpnypge;
	Masterpage mstrpge;
	JavascriptHelper js;//=new JavascriptHelper(driver);
	 @BeforeMethod
		public void Login() throws InterruptedException, IOException 
		{
		  LoginPage bhilogin=new LoginPage(driver);
		   con=new Config(pr);
		   Thread.sleep(4000);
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
	 public void CreateBank() throws InterruptedException
	 {
		 mstrpge=new Masterpage(driver);
		  logger.info("----------user click settings-----------");
		/*
		 cmpnypge=new CompanyPage(driver);
		 cmpnypge.clickcompany();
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
		 mstrpge.clickaddbank();
		 Thread.sleep(2000);
		 mstrpge.typebankname();
		 Thread.sleep(2000);
		 mstrpge.selbankcompany(cmpnyname);
		 Thread.sleep(2000);
		 mstrpge.clickbankcreatebtn();
		 Thread.sleep(2000);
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
