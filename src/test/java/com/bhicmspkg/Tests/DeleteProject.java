package com.bhicmspkg.Tests;

import org.testng.annotations.Test;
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
import com.bhicmspkg.Pages.ProjectcreationPage;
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
		 con=new Config(pr);
		 String userowner=con.GetAssignedusername();
		 mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 Thread.sleep(2000);
		 logger.info("----------user click settings-----------");
		 ProjectcreationPage pjtpge=new ProjectcreationPage(driver);
		 Thread.sleep(2000);
		 
		 pjtpge.clicksettingspjt();
		 Thread.sleep(2000);
		 
		 List<WebElement> pjtlst=driver.findElements(By.xpath("//table//tbody//tr//td[19]"));
		 for(int i=1;i<pjtlst.size();i++)
		 {
			 String pjtname;
			 try {
			  pjtname=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[2]")).getText();
			 Thread.sleep(2000);
			 }
			 catch(Exception ex)
			 {
				 WebElement elem=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[2]"));
				 JavascriptHelper js=new JavascriptHelper(driver);
				 js.scrollIntoView(elem);
				 Thread.sleep(2000);
				 pjtname =elem.getText();
				 
			 }
			 String createdby=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[19]")).getText();
			 Thread.sleep(2000);
			 if(userowner.equals(createdby)) 
			 {
				 WebElement elem=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[20]//span"));
				 JavascriptHelper js=new JavascriptHelper(driver);
				 js.executeScript("arguments[0].click();",elem);
				 Thread.sleep(2000);
				 AlertHelper alert=new AlertHelper(driver);
				 alert.AcceptAlertIfPresent();
				 Thread.sleep(2000);
				// break;
			 }
		 }
		
		// deleteproject();
		 
	 }
	 
	 public void deleteproject() throws InterruptedException
	   {
		 mstr=new Masterpage(driver);
		 mstr.clicksettingsmenu();
		 Thread.sleep(2000);
		 logger.info("----------user click settings-----------");
		 ProjectcreationPage pjtpge=new ProjectcreationPage(driver);
		 Thread.sleep(2000);
		 
		 pjtpge.clicksettingspjt();
		 Thread.sleep(2000);
		 
		 List<WebElement> pjtlst=driver.findElements(By.xpath("//table//tbody//tr//td[2]"));
		 for(int i=1;i<pjtlst.size();i++)
		 {
			 String pjtname=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[2]")).getText();
			 mstr.clicksettingsmenu();
			 Thread.sleep(2000);
			 cmpnypge=new CompanyPage(driver);
			 cmpnypge.clickcompany();
			 Thread.sleep(2000);
			 logger.info("----------user click company-----------");
			 List<WebElement>cmplst=driver.findElements(By.xpath("//table//tbody//tr//td[2]"));
			 Thread.sleep(2000);
			 String cmpname=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[2]")).getText();
			 Thread.sleep(2000);
			 for(int j=1;j<cmplst.size();j++)
			 {
				
				pjtpge=new ProjectcreationPage(driver);
                 Thread.sleep(2000);
				 mstr.clicksettingsmenu();
				 Thread.sleep(2000);
				 pjtpge.clicksettingspjt();
				 Thread.sleep(2000);
				String  projecttname=driver.findElement(By.xpath("//table//tbody//tr["+i+"]//td[2]")).getText();
				 Thread.sleep(2000);
				 String Cmpnme=driver.findElement(By.xpath("//table//tbody//tr["+j+"]//td[3]")).getText();
				 Thread.sleep(2000);
				 if(pjtname.equals(projecttname))
				 {
					 WebElement elem=driver.findElement(By.xpath("//table//tbody//tr["+j+"]//td[20]//span"));
					 JavascriptHelper js=new JavascriptHelper(driver);
					 js.executeScript("arguments[0].click();",elem);
					 //js.scrollIntoView(elem);
					 Thread.sleep(2000);
					// elem.click();
					  Thread.sleep(2000);
					   AlertHelper alert=new AlertHelper(driver);
						 alert.AcceptAlertIfPresent();
						 Thread.sleep(2000);
						 break;
				 }
			 }
		 }
		 
		   
	   }
	/*
	 public void deleteproject()
	   {
		   try {
			   List<WebElement>lstlbr=driver.findElements(By.xpath("//table//tbody//tr//td[20]//span"));
			   for(int i=1;i<=lstlbr.size();i++)
			   {
				   driver.findElement(By.xpath("//table//tbody//tr//td[20]//span")).click();
				  // this.deletebtn.click();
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
	   */
}

