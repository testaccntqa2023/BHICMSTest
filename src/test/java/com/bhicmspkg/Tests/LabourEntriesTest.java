package com.bhicmspkg.Tests;

import java.io.IOException;

import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.bhicmspkg.Config.Config;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Pages.LabourEntriesPage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.TestBase.TestBase;

public class LabourEntriesTest extends TestBase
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
  @Test(priority=1)
  public void AddLabourentyryNOsubcontractor() throws InterruptedException {
	  
	  con=new Config(pr);
	  String projectname=con.Getactionproject();
	  String companyname=con.Getcompanyname();
	  String subcntrname=con.Getsubcontractorname();
	  LabourEntriesPage labour=new LabourEntriesPage(driver);
	  labour.clickrmsmenu();
	  labour.Clicklabourentries();
	  labour.Clickaddlabourentriesbtn();
	  labour.sellabourcompany(companyname);
	  labour.sellabourproject(projectname);
	  labour.sellaboursubcontractor("No SubContractor");
	  labour.sellabourexphead("Toughen glass work");
	  labour.typelabrdescr();
	  labour.sellabourprojtemp("Civil");
	  labour.typenooflabours();
	  labour.clicklaboursubmit();
		  
  }
  @Test(priority=2)
  public void AddLabourentyryWithSubcontractor() throws InterruptedException {
	  
	  con=new Config(pr);
	  String projectname=con.Getactionproject();
	  String companyname=con.Getcompanyname();
	  String subcntrname=con.Getsubcontractorname();
	  LabourEntriesPage labour=new LabourEntriesPage(driver);
	  labour.clickrmsmenu();
	  labour.Clicklabourentries();
	  labour.Clickaddlabourentriesbtn();
	  labour.sellabourcompany(companyname);
	  labour.sellabourproject(projectname);
	  Thread.sleep(2000);
	  labour.sellaboursubcontractor("sree");
	  labour.sellabourexphead("Toughen glass work");
	  labour.typelabrdescr();
	  labour.sellabourprojtemp("AMSTSCQ/2025/SCQ-059");
	  labour.typenooflabours();
	  labour.clicklaboursubmit();
		  
  }
  @Test(priority=3)
  public void AddLabourentyrySubcontractorApprove() throws InterruptedException {
	  
	  con=new Config(pr);
	  String projectname=con.Getactionproject();
	  String companyname=con.Getcompanyname();
	  String subcntrname=con.Getsubcontractorname();
	  LabourEntriesPage labour=new LabourEntriesPage(driver);
	  labour.clickrmsmenu();
	  labour.Clicklabourentries();
	  labour.clickalllabourentries();
	  labour.clicklabouractionmenu();
	
  }
  @Test(priority=4)
  public void AddLabourentyrySubcontractorReject()
  {
	  con=new Config(pr);
	  String projectname=con.Getactionproject();
	  String companyname=con.Getcompanyname();
	  String subcntrname=con.Getsubcontractorname();
	  LabourEntriesPage labour=new LabourEntriesPage(driver);
	  labour.clickrmsmenu();
	  labour.Clicklabourentries();
	  labour.clickalllabourentries();
	  labour.clicklabouractionmenuReject();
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
