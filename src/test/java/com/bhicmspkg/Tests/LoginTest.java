package com.bhicmspkg.Tests;

import java.io.IOException;
import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Config.Config;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.TestBase.TestBase;


public class LoginTest extends TestBase{
	private static Logger loger=LoggerHelper.getLogger(LoginTest.class);
	Config con;
  @BeforeMethod
  public void Login() throws InterruptedException, IOException {
	  LoginPage bhilogin=new LoginPage(driver);
	  Config con=new Config(pr);
	  bhilogin.Login(con.Getusername(), con.Getpassword());
	  bhilogin.clickloginbtn();
	  Thread.sleep(4000);
	  loger.info("--------Login is doing------------");
	  boolean status=bhilogin.verifysuccessfull();
	  	  if(status==true){
	  		loger.info("==============login is sucessful=========================");
			Assert.assertTrue(true);
			Thread.sleep(2000);
			loger.info("Title is "+driver.getTitle());
			
		}
		else{
			captureScreen(driver,"loginTest");
			 // Assert.assertTrue(false);
			Assert.assertTrue(false, "==============login is not sucessful=========================");
		}
	  	//con.Geturl();
	 }
  @Test
  public void LoginAsNormaluser() throws InterruptedException, IOException {
	    
	  LoginPage bhilogin=new LoginPage(driver);
	  con=new Config(pr); 
	  bhilogin.Login(con.GetNormalusername(), con.GetNormaluserpassword());
	  bhilogin.clickloginbtn();
	  Thread.sleep(4000);
	  loger.info("--------Login is doing------------");
	  boolean status=bhilogin.verifysuccessfull();
	  	  if(status==true){
	  		loger.info("==============login is sucessful=========================");
			Assert.assertTrue(true);
			Thread.sleep(2000);
			loger.info("Title is "+driver.getTitle());
			
		}
		else{
			captureScreen(driver,"loginTest");
			 // Assert.assertTrue(false);
			Assert.assertTrue(false, "==============login is not sucessful=========================");
		}
	  	//con.Geturl();
	 }
  
  
  @Test(priority = 1)
  public void Verifytitle()
  {
	  loger.info("Title is "+driver.getTitle());
	  
	  String expectedtitle="AGAG Interiors:Cost Management System - Dashboard";
	  Assert.assertTrue(driver.getTitle().equals(expectedtitle), "Expected and actual title is different.");
  }
  @AfterMethod
  public void Logout(ITestResult result) throws InterruptedException
  {
	  LogoutPage logout=new LogoutPage(driver);
	  logout.clickusericon();
	  logout.clickLogout();
	  Thread.sleep(2000);
	  
  }
}
