package com.bhicmspkg.Tests;

import java.awt.Robot;
import java.io.IOException;
import java.util.List;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.bhicmspkg.Config.Config;
import com.bhicmspkg.Helper.AlertHelper;
import com.bhicmspkg.Helper.GenericHelper;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Pages.CompanyPage;
import com.bhicmspkg.Pages.DailyExpensePage;
import com.bhicmspkg.Pages.LabourReportPage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.Pages.Masterpage;
import com.bhicmspkg.Pages.PurchasePage;
import com.bhicmspkg.Pages.WarehousePage;
import com.bhicmspkg.TestBase.TestBase;

public class DeleteProject  extends TestBase{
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
	 AlertHelper alert;
	private static Logger logger=LoggerHelper.getLogger(DeleteProject.class);
	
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
	}
	 @Test
	 public void Deleteproject() throws InterruptedException
	 {
		 mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 logger.info("----------user click settings-----------");
		 cmpnypge=new CompanyPage(driver);
		 cmpnypge.clickcompany();
		 logger.info("----------user click company-----------");
		 String cmpnyname=cmpnypge.getlastcmpnyname();
		 Thread.sleep(2000);
		 deleteproject();
	     logger.info("Project deleted succcessfully!!!");
		 
	 }
	 public void deleteproject()
	   {
		   try {
			   List<WebElement>lstlbr=driver.findElements(By.xpath("//table//tbody//tr//td[20]//span"));
			   for(int i=1;i<=lstlbr.size();i++)
			   {
				   driver.findElement(By.xpath("//table//tbody//tr//td[20]//span")).click();
				   this.deletebtn.click();
				   Thread.sleep(2000);
				   AlertHelper alert=new AlertHelper(driver);
					 alert.AcceptAlertIfPresent();
					 Thread.sleep(2000);
			   }
		   }
		   catch (Exception e)
		   {
			   logger.info("No elements present to delete");
		   }
		   
	   }
}
