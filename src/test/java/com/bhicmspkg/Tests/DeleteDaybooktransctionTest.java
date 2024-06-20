package com.bhicmspkg.Tests;

import java.awt.Robot;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.bhicmspkg.Config.Config;
import com.bhicmspkg.Helper.AlertHelper;
import com.bhicmspkg.Helper.JavascriptHelper;
import com.bhicmspkg.Helper.LoggerHelper;
import com.bhicmspkg.Pages.CompanyPage;
import com.bhicmspkg.Pages.DayBookPage;
import com.bhicmspkg.Pages.LoginPage;
import com.bhicmspkg.Pages.LogoutPage;
import com.bhicmspkg.Pages.Masterpage;
import com.bhicmspkg.Pages.ProjectcreationPage;
import com.bhicmspkg.Pages.PurchasePage;
import com.bhicmspkg.Pages.SubcontractorPage;
import com.bhicmspkg.Pages.VendorPage;
import com.bhicmspkg.TestBase.TestBase;

public class DeleteDaybooktransctionTest extends TestBase{
	 Masterpage mstr;
	 DayBookPage daybookpge;
	 CompanyPage cmpnypge;
	 PurchasePage puchpge;
	 JavascriptHelper js;
	 VendorPage vndrpage;
	 SubcontractorPage subcntr;
	 ProjectcreationPage pjtpge;
	 Robot robo;
		private static Logger logger=LoggerHelper.getLogger(DeleteDaybooktransctionTest.class);
		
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
		 @Test(invocationCount = 2)
		 public void Deletedaybookentries() throws InterruptedException
		 {/*
			 LocalDate date= java.time.LocalDate.now();
			  Config con=new Config(pr);
			 String cmpnyname=con.Getcompanyname();
			 Thread.sleep(2000);
			 System.out.println("company name "+cmpnyname);
			 Thread.sleep(2000);
			 pjtpge=new ProjectcreationPage(driver);
			 String pjtnme=pjtpge.Getprojectname();
			 Thread.sleep(2000);*/
			 DayBookPage daybkpge=new DayBookPage(driver);
			 daybkpge.clickdaybook();
			 Thread.sleep(2000);
			 DeleteDaybookEntries();
			 Thread.sleep(3000);
				logger.info("Daybook deletion successfully!!");
			// daybkpge.Senddate1(date);
			 //daybkpge.Senddate2("12-07-2022");
			 
			 // Deletedaybooktransaction1();
			// daybkpge. Deletedaybooktransaction(cmpnyname,pjtnme);
			 
			 
		 }
		 
		 public void DeleteDaybookEntries()
		 {
		 	AlertHelper alert;
		 	try 
		 	{
		 		
		 		List<WebElement>daybookentries=driver.findElements(By.xpath("//table[@id='fixTable']//tbody//tr"));
		 		int cnt=daybookentries.size();
		 		for(int i=1;i<=cnt;i++)
		 		{
		 			
		 				
		 					WebElement actionelem=driver.findElement(By.xpath("//table[@id='fixTable']//tbody//tr["+i+"]//td[1]//span"));
		 					js=new JavascriptHelper(driver);
		 					js.executeScript("arguments[0].click();",actionelem);
		 					Thread.sleep(2000);
		 					WebElement deleteelem=driver.findElement(By.xpath("//*[@class='popover-content']//ul//li//button[text()='Delete']"));
		 					js=new JavascriptHelper(driver);
		 					js.executeScript("arguments[0].click();",deleteelem);
		 					Thread.sleep(2000);
		 					
		 					alert=new AlertHelper(driver);
		 					 String alerttxt=alert.getAlertText();
		 					 if(alerttxt.equals("Can't delete !Reconciled Entry"))
		 					 {
		 						 alert.AcceptAlertIfPresent();
		 						 driver.navigate().refresh();
		 						 
		 					 }
		 					 else 
		 					 {
		 						 alert.AcceptAlertIfPresent();
		 						Thread.sleep(2000);
		 						 driver.navigate().refresh();
		 						Thread.sleep(2000);
		 						 i=i-1;
		 						 cnt=cnt-1;
		 					 }
		 			
		 		}}
		 				catch(Exception ex)
		 			 	{
		 			 		logger.info("Something went wrong .deletion is not possible");
		 			 	}
		 	}
		 
		 
		 
		 
		 
		 public void Deletedaybooktransaction1() throws InterruptedException
		 {
		 	try {
		 	List<WebElement>lst=driver.findElements(By.xpath("//table//tbody//tr//td[2]"));
		 	for(int i=1;i<lst.size();i++)
		 	{
		 		try {
		 		driver.findElement(By.xpath("//table//tbody//tr//td[23]//span")).click();
		 		Thread.sleep(2000);
		 		driver.findElement(By.xpath("//*[@class='popover-content']//ul//li//button[text()='Delete']")).click();
		 		AlertHelper alert=new AlertHelper(driver);
		 		alert.AcceptAlertIfPresent();
		 		Thread.sleep(2000);
		 		}
		 		catch (Exception e) {
		 			driver.findElement(By.xpath("//table//tbody[2]//tr[1]//td[23]//span")).click();
		 			Thread.sleep(2000);
			 		driver.findElement(By.xpath("//*[@class='popover-content']//ul//li//button[text()='Delete']")).click();
			 		AlertHelper alert=new AlertHelper(driver);
			 		alert.AcceptAlertIfPresent();
			 		Thread.sleep(2000);
				}
		 	}
		 	}
		 	catch(Exception ex)
		 	{
		 		
		 	}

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
