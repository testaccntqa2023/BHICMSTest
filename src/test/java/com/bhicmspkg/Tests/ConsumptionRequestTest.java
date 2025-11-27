package com.bhicmspkg.Tests;

import java.io.IOException;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.bhicmspkg.Config.Config;
import com.bhicmspkg.Helper.AlertHelper;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Pages.ConsumptionRequestPage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.TestBase.TestBase;

public class ConsumptionRequestTest extends TestBase
{	
 
private static Logger logger=LoggerHelper.getLogger(ConsumptionRequestTest.class);
Config con;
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
  @Test(priority = 1)
  public void Createconsumption() throws InterruptedException, IOException 
  {
	  con=new Config(pr);
	  String projectname=con.Getactionproject();
	  String warehousename=con.getwarehousename();
	  ConsumptionRequestPage consumption=new ConsumptionRequestPage(driver);
	  consumption.Addconsumption();
	  consumption.selconsumptionpjt(projectname);
	  Thread.sleep(2000);
	  consumption.selconsumptionwarehouse(warehousename);
	  consumption.selconsumptionexpensehead("ceiling");
	  consumption.typedate();
	  consumption.selconsumptionmaterialname();
	  Thread.sleep(2000);
	  consumption.selspecificationname();
	  consumption.selspecificationrate();
	  consumption.typematerialqnty();
	  consumption.clickcreateconsumption();
	  Thread.sleep(2000);
	  boolean status=consumption.verifysuccessfull();
	  Thread.sleep(2000);
  	  if(status==true){
  		logger.info("==============login is sucessful=========================");
		Assert.assertTrue(true);
		Thread.sleep(2000);
		logger.info("Title is "+driver.getTitle());
		
	}
	else{
		captureScreen(driver,"Create Consumption");
		 // Assert.assertTrue(false);
		Assert.assertTrue(false, "==============login is not sucessful=========================");
	}
  
  }
  
  @Test(priority = 2)
  public void ApproveConsumption() throws InterruptedException, IOException
  {
	  con=new Config(pr);
	  String projectname=con.Getactionproject();
	  String warehousename=con.getwarehousename();
	  ConsumptionRequestPage consumption=new ConsumptionRequestPage(driver);
	  consumption.GotoConsumptionrequestList();
	  consumption.searchconsproject(projectname);
	  consumption.ApproveConsumption(projectname);
	  boolean status=consumption.verifysuccessfull();
  	  if(status==true){
  		AlertHelper alert=new AlertHelper(driver);
		consumption.ClcikApprovealertbutton();
  		logger.info("==============Approve Consumption is sucessful=========================");
		Assert.assertTrue(true);
		Thread.sleep(2000);
		logger.info("Title is "+driver.getTitle());
		
	}
	else{
		captureScreen(driver,"Create Consumption");
		 // Assert.assertTrue(false);
		Assert.assertTrue(false, "==============login is not sucessful=========================");
	}
  }
  @Test(priority = 3)
  public void ConsumptionEdit()
  {
	  con=new Config(pr);
	  String projectname=con.Getactionproject();
	  String warehousename=con.getwarehousename();
	  ConsumptionRequestPage consumption=new ConsumptionRequestPage(driver);
	  consumption.GotoConsumptionrequestList();
	  consumption.searchconsproject(projectname);
	  consumption.EditConsumption(projectname);
  }
  @Test(priority = 4)
  public void ConsumptionView()
  {
	  con=new Config(pr);
	  String projectname=con.Getactionproject();
	  String warehousename=con.getwarehousename();
	  ConsumptionRequestPage consumption=new ConsumptionRequestPage(driver);
	  consumption.GotoConsumptionrequestList();
	  consumption.searchconsproject(projectname);
	  consumption.ViewConsumption(projectname);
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
